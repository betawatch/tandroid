// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class i5a implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u6a b;
    public final /* synthetic */ c1c c;
    public final /* synthetic */ k6a d;

    public /* synthetic */ i5a(u6a u6aVar, c1c c1cVar, k6a k6aVar, byte b) {
        this.a = b;
        this.b = u6aVar;
        this.c = c1cVar;
        this.d = k6aVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, bvb bvbVar) {
        switch (this.a) {
            case 0:
                final byte b = 1;
                final u6a u6aVar = this.b;
                final c1c c1cVar = this.c;
                final k6a k6aVar = this.d;
                pm.h3(new Runnable() { // from class: w5a
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x0096  */
                    /* JADX WARN: Removed duplicated region for block: B:66:0x013f  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        qnc qncVar;
                        n57 n57Var;
                        bmf bmfVar;
                        f1c f1cVar;
                        hzb hzbVar;
                        byte b2 = b;
                        c1c c1cVar2 = c1cVar;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject2 instanceof zec;
                                k6a k6aVar2 = k6aVar;
                                if (!z) {
                                    k6aVar2.c();
                                    break;
                                } else {
                                    TLRPC.Photo photo = ((zec) tLObject2).photo;
                                    h3c h3cVar = new h3c((byte) 0);
                                    h3cVar.id = photo.id;
                                    h3cVar.access_hash = photo.access_hash;
                                    h3cVar.file_reference = photo.file_reference;
                                    if (c1cVar2 instanceof w1c) {
                                        c1cVar2.video_cover = h3cVar;
                                    } else if (c1cVar2 instanceof f1c) {
                                        c1cVar2.video_cover = h3cVar;
                                    }
                                    c1c c1cVar3 = k6aVar2.t;
                                    if (c1cVar3 instanceof w1c) {
                                        c1cVar3.video_cover = h3cVar;
                                    }
                                    boolean z2 = k6aVar2.p;
                                    u6a u6aVar2 = u6aVar;
                                    if (!z2 || c1cVar2.thumb != null || (qncVar = k6aVar2.g) == null || qncVar.location == null || ((n57Var = k6aVar2.m) != null && (bmfVar = n57Var.r0) != null && bmfVar.O)) {
                                        u6aVar2.M(k6aVar2.c, k6aVar2.m, k6aVar2.f, k6aVar2, k6aVar2.K, null, k6aVar2.H);
                                        break;
                                    } else {
                                        u6aVar2.L(k6aVar2, -1);
                                        break;
                                    }
                                }
                            default:
                                if (tLObject2 != null) {
                                    fec fecVar = (fec) tLObject2;
                                    if ((c1cVar2 instanceof x1c) && (fecVar instanceof zec)) {
                                        x1c x1cVar = (x1c) c1cVar2;
                                        o1c o1cVar = new o1c();
                                        h3c h3cVar2 = new h3c((byte) 0);
                                        o1cVar.id = h3cVar2;
                                        TLRPC.Photo photo2 = fecVar.photo;
                                        h3cVar2.id = photo2.id;
                                        h3cVar2.access_hash = photo2.access_hash;
                                        h3cVar2.file_reference = photo2.file_reference;
                                        o1cVar.spoiler = c1cVar2.spoiler;
                                        if (x1cVar.live_photo && (hzbVar = x1cVar.video) != null) {
                                            o1cVar.live_photo = true;
                                            o1cVar.video = hzbVar;
                                        }
                                        boolean z3 = i21.a;
                                        xc4.b("set uploaded photo");
                                        f1cVar = o1cVar;
                                    } else if ((c1cVar2 instanceof w1c) && (fecVar instanceof kec)) {
                                        f1c f1cVar2 = new f1c();
                                        izb izbVar = new izb((byte) 0);
                                        f1cVar2.id = izbVar;
                                        dsb dsbVar = fecVar.document;
                                        izbVar.id = dsbVar.id;
                                        izbVar.access_hash = dsbVar.access_hash;
                                        izbVar.file_reference = dsbVar.file_reference;
                                        f1cVar2.spoiler = c1cVar2.spoiler;
                                        TLRPC.Photo photo3 = fecVar.video_cover;
                                        if (photo3 != null) {
                                            h3c h3cVar3 = new h3c((byte) 0);
                                            h3cVar3.id = photo3.id;
                                            h3cVar3.access_hash = photo3.access_hash;
                                            h3cVar3.file_reference = photo3.file_reference;
                                            f1cVar2.video_cover = h3cVar3;
                                        }
                                        boolean z4 = i21.a;
                                        xc4.b("set uploaded document");
                                        f1cVar = f1cVar2;
                                    }
                                    k6a k6aVar3 = k6aVar;
                                    if (f1cVar != null) {
                                        k6aVar3.c();
                                        break;
                                    } else {
                                        int i = c1cVar2.ttl_seconds;
                                        if (i != 0) {
                                            f1cVar.ttl_seconds = i;
                                            f1cVar.flags |= 1;
                                        }
                                        TLMethod tLMethod = k6aVar3.c;
                                        if (tLMethod instanceof efe) {
                                            efe efeVar = (efe) tLMethod;
                                            int i2 = 0;
                                            while (true) {
                                                if (i2 < efeVar.multi_media.size()) {
                                                    if (efeVar.multi_media.get(i2).media == c1cVar2) {
                                                        efeVar.multi_media.get(i2).media = f1cVar;
                                                    } else {
                                                        i2++;
                                                    }
                                                }
                                            }
                                        } else {
                                            if (tLMethod instanceof cfe) {
                                                c1c c1cVar4 = ((cfe) tLMethod).media;
                                                if (c1cVar4 instanceof m1c) {
                                                    m1c m1cVar = (m1c) c1cVar4;
                                                    int i3 = 0;
                                                    while (true) {
                                                        if (i3 < m1cVar.extended_media.size()) {
                                                            if (m1cVar.extended_media.get(i3) == c1cVar2) {
                                                                m1cVar.extended_media.set(i3, f1cVar);
                                                            } else {
                                                                i3++;
                                                            }
                                                        }
                                                    }
                                                } else if (c1cVar4 instanceof r1c) {
                                                    r1c r1cVar = (r1c) c1cVar4;
                                                    i88.j0(r1cVar, i88.V(r1cVar, c1cVar2), f1cVar);
                                                }
                                            }
                                            if (tLMethod instanceof d6e) {
                                                c1c c1cVar5 = ((d6e) tLMethod).media;
                                                if (c1cVar5 instanceof m1c) {
                                                    m1c m1cVar2 = (m1c) c1cVar5;
                                                    int i4 = 0;
                                                    while (true) {
                                                        if (i4 < m1cVar2.extended_media.size()) {
                                                            if (m1cVar2.extended_media.get(i4) == c1cVar2) {
                                                                m1cVar2.extended_media.set(i4, f1cVar);
                                                            } else {
                                                                i4++;
                                                            }
                                                        }
                                                    }
                                                } else if (c1cVar5 instanceof r1c) {
                                                    r1c r1cVar2 = (r1c) c1cVar5;
                                                    i88.j0(r1cVar2, i88.V(r1cVar2, c1cVar2), f1cVar);
                                                }
                                            }
                                        }
                                        u6aVar.s0(k6aVar3, false);
                                        break;
                                    }
                                }
                                f1cVar = null;
                                k6a k6aVar32 = k6aVar;
                                if (f1cVar != null) {
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 0;
                final u6a u6aVar2 = this.b;
                final c1c c1cVar2 = this.c;
                final k6a k6aVar2 = this.d;
                pm.h3(new Runnable() { // from class: w5a
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x0096  */
                    /* JADX WARN: Removed duplicated region for block: B:66:0x013f  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        qnc qncVar;
                        n57 n57Var;
                        bmf bmfVar;
                        f1c f1cVar;
                        hzb hzbVar;
                        byte b22 = b2;
                        c1c c1cVar22 = c1cVar2;
                        TLObject tLObject2 = tLObject;
                        switch (b22) {
                            case 0:
                                boolean z = tLObject2 instanceof zec;
                                k6a k6aVar22 = k6aVar2;
                                if (!z) {
                                    k6aVar22.c();
                                    break;
                                } else {
                                    TLRPC.Photo photo = ((zec) tLObject2).photo;
                                    h3c h3cVar = new h3c((byte) 0);
                                    h3cVar.id = photo.id;
                                    h3cVar.access_hash = photo.access_hash;
                                    h3cVar.file_reference = photo.file_reference;
                                    if (c1cVar22 instanceof w1c) {
                                        c1cVar22.video_cover = h3cVar;
                                    } else if (c1cVar22 instanceof f1c) {
                                        c1cVar22.video_cover = h3cVar;
                                    }
                                    c1c c1cVar3 = k6aVar22.t;
                                    if (c1cVar3 instanceof w1c) {
                                        c1cVar3.video_cover = h3cVar;
                                    }
                                    boolean z2 = k6aVar22.p;
                                    u6a u6aVar22 = u6aVar2;
                                    if (!z2 || c1cVar22.thumb != null || (qncVar = k6aVar22.g) == null || qncVar.location == null || ((n57Var = k6aVar22.m) != null && (bmfVar = n57Var.r0) != null && bmfVar.O)) {
                                        u6aVar22.M(k6aVar22.c, k6aVar22.m, k6aVar22.f, k6aVar22, k6aVar22.K, null, k6aVar22.H);
                                        break;
                                    } else {
                                        u6aVar22.L(k6aVar22, -1);
                                        break;
                                    }
                                }
                            default:
                                if (tLObject2 != null) {
                                    fec fecVar = (fec) tLObject2;
                                    if ((c1cVar22 instanceof x1c) && (fecVar instanceof zec)) {
                                        x1c x1cVar = (x1c) c1cVar22;
                                        o1c o1cVar = new o1c();
                                        h3c h3cVar2 = new h3c((byte) 0);
                                        o1cVar.id = h3cVar2;
                                        TLRPC.Photo photo2 = fecVar.photo;
                                        h3cVar2.id = photo2.id;
                                        h3cVar2.access_hash = photo2.access_hash;
                                        h3cVar2.file_reference = photo2.file_reference;
                                        o1cVar.spoiler = c1cVar22.spoiler;
                                        if (x1cVar.live_photo && (hzbVar = x1cVar.video) != null) {
                                            o1cVar.live_photo = true;
                                            o1cVar.video = hzbVar;
                                        }
                                        boolean z3 = i21.a;
                                        xc4.b("set uploaded photo");
                                        f1cVar = o1cVar;
                                    } else if ((c1cVar22 instanceof w1c) && (fecVar instanceof kec)) {
                                        f1c f1cVar2 = new f1c();
                                        izb izbVar = new izb((byte) 0);
                                        f1cVar2.id = izbVar;
                                        dsb dsbVar = fecVar.document;
                                        izbVar.id = dsbVar.id;
                                        izbVar.access_hash = dsbVar.access_hash;
                                        izbVar.file_reference = dsbVar.file_reference;
                                        f1cVar2.spoiler = c1cVar22.spoiler;
                                        TLRPC.Photo photo3 = fecVar.video_cover;
                                        if (photo3 != null) {
                                            h3c h3cVar3 = new h3c((byte) 0);
                                            h3cVar3.id = photo3.id;
                                            h3cVar3.access_hash = photo3.access_hash;
                                            h3cVar3.file_reference = photo3.file_reference;
                                            f1cVar2.video_cover = h3cVar3;
                                        }
                                        boolean z4 = i21.a;
                                        xc4.b("set uploaded document");
                                        f1cVar = f1cVar2;
                                    }
                                    k6a k6aVar32 = k6aVar2;
                                    if (f1cVar != null) {
                                        k6aVar32.c();
                                        break;
                                    } else {
                                        int i = c1cVar22.ttl_seconds;
                                        if (i != 0) {
                                            f1cVar.ttl_seconds = i;
                                            f1cVar.flags |= 1;
                                        }
                                        TLMethod tLMethod = k6aVar32.c;
                                        if (tLMethod instanceof efe) {
                                            efe efeVar = (efe) tLMethod;
                                            int i2 = 0;
                                            while (true) {
                                                if (i2 < efeVar.multi_media.size()) {
                                                    if (efeVar.multi_media.get(i2).media == c1cVar22) {
                                                        efeVar.multi_media.get(i2).media = f1cVar;
                                                    } else {
                                                        i2++;
                                                    }
                                                }
                                            }
                                        } else {
                                            if (tLMethod instanceof cfe) {
                                                c1c c1cVar4 = ((cfe) tLMethod).media;
                                                if (c1cVar4 instanceof m1c) {
                                                    m1c m1cVar = (m1c) c1cVar4;
                                                    int i3 = 0;
                                                    while (true) {
                                                        if (i3 < m1cVar.extended_media.size()) {
                                                            if (m1cVar.extended_media.get(i3) == c1cVar22) {
                                                                m1cVar.extended_media.set(i3, f1cVar);
                                                            } else {
                                                                i3++;
                                                            }
                                                        }
                                                    }
                                                } else if (c1cVar4 instanceof r1c) {
                                                    r1c r1cVar = (r1c) c1cVar4;
                                                    i88.j0(r1cVar, i88.V(r1cVar, c1cVar22), f1cVar);
                                                }
                                            }
                                            if (tLMethod instanceof d6e) {
                                                c1c c1cVar5 = ((d6e) tLMethod).media;
                                                if (c1cVar5 instanceof m1c) {
                                                    m1c m1cVar2 = (m1c) c1cVar5;
                                                    int i4 = 0;
                                                    while (true) {
                                                        if (i4 < m1cVar2.extended_media.size()) {
                                                            if (m1cVar2.extended_media.get(i4) == c1cVar22) {
                                                                m1cVar2.extended_media.set(i4, f1cVar);
                                                            } else {
                                                                i4++;
                                                            }
                                                        }
                                                    }
                                                } else if (c1cVar5 instanceof r1c) {
                                                    r1c r1cVar2 = (r1c) c1cVar5;
                                                    i88.j0(r1cVar2, i88.V(r1cVar2, c1cVar22), f1cVar);
                                                }
                                            }
                                        }
                                        u6aVar2.s0(k6aVar32, false);
                                        break;
                                    }
                                }
                                f1cVar = null;
                                k6a k6aVar322 = k6aVar2;
                                if (f1cVar != null) {
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
