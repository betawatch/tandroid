// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class u9a implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hba b;
    public final /* synthetic */ v2c c;
    public final /* synthetic */ waa d;

    public /* synthetic */ u9a(hba hbaVar, v2c v2cVar, waa waaVar, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = v2cVar;
        this.d = waaVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, jxb jxbVar) {
        switch (this.a) {
            case 0:
                final byte b = 1;
                final hba hbaVar = this.b;
                final v2c v2cVar = this.c;
                final waa waaVar = this.d;
                pm.h3(new Runnable() { // from class: haa
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x009c  */
                    /* JADX WARN: Removed duplicated region for block: B:66:0x0145  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        TLRPC.PhotoSize photoSize;
                        z77 z77Var;
                        bmf bmfVar;
                        y2c y2cVar;
                        c1c c1cVar;
                        byte b2 = b;
                        v2c v2cVar2 = v2cVar;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject2 instanceof fgc;
                                waa waaVar2 = waaVar;
                                if (!z) {
                                    waaVar2.c();
                                    break;
                                } else {
                                    TLRPC.Photo photo = ((fgc) tLObject2).photo;
                                    x4c x4cVar = new x4c((byte) 0);
                                    x4cVar.id = photo.id;
                                    x4cVar.access_hash = photo.access_hash;
                                    x4cVar.file_reference = photo.file_reference;
                                    if (v2cVar2 instanceof n3c) {
                                        v2cVar2.flags |= 64;
                                        v2cVar2.video_cover = x4cVar;
                                    } else if (v2cVar2 instanceof y2c) {
                                        v2cVar2.flags |= 8;
                                        v2cVar2.video_cover = x4cVar;
                                    }
                                    v2c v2cVar3 = waaVar2.t;
                                    if (v2cVar3 instanceof n3c) {
                                        v2cVar3.flags |= 64;
                                        v2cVar3.video_cover = x4cVar;
                                    }
                                    boolean z2 = waaVar2.p;
                                    hba hbaVar2 = hbaVar;
                                    if (!z2 || v2cVar2.thumb != null || (photoSize = waaVar2.g) == null || photoSize.location == null || ((z77Var = waaVar2.m) != null && (bmfVar = z77Var.r0) != null && bmfVar.O)) {
                                        hbaVar2.M(waaVar2.c, waaVar2.m, waaVar2.f, waaVar2, waaVar2.K, null, waaVar2.H);
                                        break;
                                    } else {
                                        hbaVar2.L(waaVar2, -1);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (tLObject2 != null) {
                                    mfc mfcVar = (mfc) tLObject2;
                                    if ((v2cVar2 instanceof o3c) && (mfcVar instanceof fgc)) {
                                        o3c o3cVar = (o3c) v2cVar2;
                                        f3c f3cVar = new f3c();
                                        x4c x4cVar2 = new x4c((byte) 0);
                                        f3cVar.id = x4cVar2;
                                        TLRPC.Photo photo2 = mfcVar.photo;
                                        x4cVar2.id = photo2.id;
                                        x4cVar2.access_hash = photo2.access_hash;
                                        x4cVar2.file_reference = photo2.file_reference;
                                        f3cVar.spoiler = v2cVar2.spoiler;
                                        if (o3cVar.live_photo && (c1cVar = o3cVar.video) != null) {
                                            f3cVar.live_photo = true;
                                            f3cVar.video = c1cVar;
                                        }
                                        boolean z3 = n21.a;
                                        qe4.b("set uploaded photo");
                                        y2cVar = f3cVar;
                                    } else if ((v2cVar2 instanceof n3c) && (mfcVar instanceof rfc)) {
                                        y2c y2cVar2 = new y2c();
                                        d1c d1cVar = new d1c((byte) 0);
                                        y2cVar2.id = d1cVar;
                                        TLRPC.Document document = mfcVar.document;
                                        d1cVar.id = document.id;
                                        d1cVar.access_hash = document.access_hash;
                                        d1cVar.file_reference = document.file_reference;
                                        y2cVar2.spoiler = v2cVar2.spoiler;
                                        TLRPC.Photo photo3 = mfcVar.video_cover;
                                        if (photo3 != null) {
                                            x4c x4cVar3 = new x4c((byte) 0);
                                            x4cVar3.id = photo3.id;
                                            x4cVar3.access_hash = photo3.access_hash;
                                            x4cVar3.file_reference = photo3.file_reference;
                                            y2cVar2.flags |= 8;
                                            y2cVar2.video_cover = x4cVar3;
                                        }
                                        boolean z4 = n21.a;
                                        qe4.b("set uploaded document");
                                        y2cVar = y2cVar2;
                                    }
                                    waa waaVar3 = waaVar;
                                    if (y2cVar != null) {
                                        waaVar3.c();
                                        break;
                                    } else {
                                        int i = v2cVar2.ttl_seconds;
                                        if (i != 0) {
                                            y2cVar.ttl_seconds = i;
                                            y2cVar.flags |= 1;
                                        }
                                        TLMethod tLMethod = waaVar3.c;
                                        if (tLMethod instanceof wee) {
                                            wee weeVar = (wee) tLMethod;
                                            int i2 = 0;
                                            while (true) {
                                                if (i2 < weeVar.multi_media.size()) {
                                                    if (weeVar.multi_media.get(i2).media == v2cVar2) {
                                                        weeVar.multi_media.get(i2).media = y2cVar;
                                                    } else {
                                                        i2++;
                                                    }
                                                }
                                            }
                                        } else {
                                            if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                                v2c v2cVar4 = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                                                if (v2cVar4 instanceof d3c) {
                                                    d3c d3cVar = (d3c) v2cVar4;
                                                    int i3 = 0;
                                                    while (true) {
                                                        if (i3 < d3cVar.extended_media.size()) {
                                                            if (d3cVar.extended_media.get(i3) == v2cVar2) {
                                                                d3cVar.extended_media.set(i3, y2cVar);
                                                            } else {
                                                                i3++;
                                                            }
                                                        }
                                                    }
                                                } else if (v2cVar4 instanceof i3c) {
                                                    i3c i3cVar = (i3c) v2cVar4;
                                                    sm8.k(i3cVar, sm8.a(i3cVar, v2cVar2), y2cVar);
                                                }
                                            }
                                            if (tLMethod instanceof y5e) {
                                                v2c v2cVar5 = ((y5e) tLMethod).media;
                                                if (v2cVar5 instanceof d3c) {
                                                    d3c d3cVar2 = (d3c) v2cVar5;
                                                    int i4 = 0;
                                                    while (true) {
                                                        if (i4 < d3cVar2.extended_media.size()) {
                                                            if (d3cVar2.extended_media.get(i4) == v2cVar2) {
                                                                d3cVar2.extended_media.set(i4, y2cVar);
                                                            } else {
                                                                i4++;
                                                            }
                                                        }
                                                    }
                                                } else if (v2cVar5 instanceof i3c) {
                                                    i3c i3cVar2 = (i3c) v2cVar5;
                                                    sm8.k(i3cVar2, sm8.a(i3cVar2, v2cVar2), y2cVar);
                                                }
                                            }
                                        }
                                        hbaVar.s0(waaVar3, false);
                                        break;
                                    }
                                }
                                y2cVar = null;
                                waa waaVar32 = waaVar;
                                if (y2cVar != null) {
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 0;
                final hba hbaVar2 = this.b;
                final v2c v2cVar2 = this.c;
                final waa waaVar2 = this.d;
                pm.h3(new Runnable() { // from class: haa
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x009c  */
                    /* JADX WARN: Removed duplicated region for block: B:66:0x0145  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        TLRPC.PhotoSize photoSize;
                        z77 z77Var;
                        bmf bmfVar;
                        y2c y2cVar;
                        c1c c1cVar;
                        byte b22 = b2;
                        v2c v2cVar22 = v2cVar2;
                        TLObject tLObject2 = tLObject;
                        switch (b22) {
                            case 0:
                                boolean z = tLObject2 instanceof fgc;
                                waa waaVar22 = waaVar2;
                                if (!z) {
                                    waaVar22.c();
                                    break;
                                } else {
                                    TLRPC.Photo photo = ((fgc) tLObject2).photo;
                                    x4c x4cVar = new x4c((byte) 0);
                                    x4cVar.id = photo.id;
                                    x4cVar.access_hash = photo.access_hash;
                                    x4cVar.file_reference = photo.file_reference;
                                    if (v2cVar22 instanceof n3c) {
                                        v2cVar22.flags |= 64;
                                        v2cVar22.video_cover = x4cVar;
                                    } else if (v2cVar22 instanceof y2c) {
                                        v2cVar22.flags |= 8;
                                        v2cVar22.video_cover = x4cVar;
                                    }
                                    v2c v2cVar3 = waaVar22.t;
                                    if (v2cVar3 instanceof n3c) {
                                        v2cVar3.flags |= 64;
                                        v2cVar3.video_cover = x4cVar;
                                    }
                                    boolean z2 = waaVar22.p;
                                    hba hbaVar22 = hbaVar2;
                                    if (!z2 || v2cVar22.thumb != null || (photoSize = waaVar22.g) == null || photoSize.location == null || ((z77Var = waaVar22.m) != null && (bmfVar = z77Var.r0) != null && bmfVar.O)) {
                                        hbaVar22.M(waaVar22.c, waaVar22.m, waaVar22.f, waaVar22, waaVar22.K, null, waaVar22.H);
                                        break;
                                    } else {
                                        hbaVar22.L(waaVar22, -1);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (tLObject2 != null) {
                                    mfc mfcVar = (mfc) tLObject2;
                                    if ((v2cVar22 instanceof o3c) && (mfcVar instanceof fgc)) {
                                        o3c o3cVar = (o3c) v2cVar22;
                                        f3c f3cVar = new f3c();
                                        x4c x4cVar2 = new x4c((byte) 0);
                                        f3cVar.id = x4cVar2;
                                        TLRPC.Photo photo2 = mfcVar.photo;
                                        x4cVar2.id = photo2.id;
                                        x4cVar2.access_hash = photo2.access_hash;
                                        x4cVar2.file_reference = photo2.file_reference;
                                        f3cVar.spoiler = v2cVar22.spoiler;
                                        if (o3cVar.live_photo && (c1cVar = o3cVar.video) != null) {
                                            f3cVar.live_photo = true;
                                            f3cVar.video = c1cVar;
                                        }
                                        boolean z3 = n21.a;
                                        qe4.b("set uploaded photo");
                                        y2cVar = f3cVar;
                                    } else if ((v2cVar22 instanceof n3c) && (mfcVar instanceof rfc)) {
                                        y2c y2cVar2 = new y2c();
                                        d1c d1cVar = new d1c((byte) 0);
                                        y2cVar2.id = d1cVar;
                                        TLRPC.Document document = mfcVar.document;
                                        d1cVar.id = document.id;
                                        d1cVar.access_hash = document.access_hash;
                                        d1cVar.file_reference = document.file_reference;
                                        y2cVar2.spoiler = v2cVar22.spoiler;
                                        TLRPC.Photo photo3 = mfcVar.video_cover;
                                        if (photo3 != null) {
                                            x4c x4cVar3 = new x4c((byte) 0);
                                            x4cVar3.id = photo3.id;
                                            x4cVar3.access_hash = photo3.access_hash;
                                            x4cVar3.file_reference = photo3.file_reference;
                                            y2cVar2.flags |= 8;
                                            y2cVar2.video_cover = x4cVar3;
                                        }
                                        boolean z4 = n21.a;
                                        qe4.b("set uploaded document");
                                        y2cVar = y2cVar2;
                                    }
                                    waa waaVar32 = waaVar2;
                                    if (y2cVar != null) {
                                        waaVar32.c();
                                        break;
                                    } else {
                                        int i = v2cVar22.ttl_seconds;
                                        if (i != 0) {
                                            y2cVar.ttl_seconds = i;
                                            y2cVar.flags |= 1;
                                        }
                                        TLMethod tLMethod = waaVar32.c;
                                        if (tLMethod instanceof wee) {
                                            wee weeVar = (wee) tLMethod;
                                            int i2 = 0;
                                            while (true) {
                                                if (i2 < weeVar.multi_media.size()) {
                                                    if (weeVar.multi_media.get(i2).media == v2cVar22) {
                                                        weeVar.multi_media.get(i2).media = y2cVar;
                                                    } else {
                                                        i2++;
                                                    }
                                                }
                                            }
                                        } else {
                                            if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                                v2c v2cVar4 = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                                                if (v2cVar4 instanceof d3c) {
                                                    d3c d3cVar = (d3c) v2cVar4;
                                                    int i3 = 0;
                                                    while (true) {
                                                        if (i3 < d3cVar.extended_media.size()) {
                                                            if (d3cVar.extended_media.get(i3) == v2cVar22) {
                                                                d3cVar.extended_media.set(i3, y2cVar);
                                                            } else {
                                                                i3++;
                                                            }
                                                        }
                                                    }
                                                } else if (v2cVar4 instanceof i3c) {
                                                    i3c i3cVar = (i3c) v2cVar4;
                                                    sm8.k(i3cVar, sm8.a(i3cVar, v2cVar22), y2cVar);
                                                }
                                            }
                                            if (tLMethod instanceof y5e) {
                                                v2c v2cVar5 = ((y5e) tLMethod).media;
                                                if (v2cVar5 instanceof d3c) {
                                                    d3c d3cVar2 = (d3c) v2cVar5;
                                                    int i4 = 0;
                                                    while (true) {
                                                        if (i4 < d3cVar2.extended_media.size()) {
                                                            if (d3cVar2.extended_media.get(i4) == v2cVar22) {
                                                                d3cVar2.extended_media.set(i4, y2cVar);
                                                            } else {
                                                                i4++;
                                                            }
                                                        }
                                                    }
                                                } else if (v2cVar5 instanceof i3c) {
                                                    i3c i3cVar2 = (i3c) v2cVar5;
                                                    sm8.k(i3cVar2, sm8.a(i3cVar2, v2cVar22), y2cVar);
                                                }
                                            }
                                        }
                                        hbaVar2.s0(waaVar32, false);
                                        break;
                                    }
                                }
                                y2cVar = null;
                                waa waaVar322 = waaVar2;
                                if (y2cVar != null) {
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
