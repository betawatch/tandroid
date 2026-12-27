// default package

import android.content.Intent;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Stories.recorder.StoryUploadingService;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class mpb implements a38 {
    public long H;
    public vh7 I;
    public sje J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final long N;
    public vh7 O;
    public q1c P;
    public final /* synthetic */ npb Q;
    public final boolean b;
    public final urb c;
    public boolean d;
    public String e;
    public final String f;
    public float h;
    public float n;
    public float r;
    public boolean s;
    public boolean w;
    public int x;
    public long y = -1;
    public final long a = Utilities.b.nextLong();

    public mpb(npb npbVar, urb urbVar) {
        this.Q = npbVar;
        this.c = urbVar;
        this.b = urbVar.g;
        File file = urbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = urbVar.w;
        this.L = z;
        this.M = z;
        long j = urbVar.J0;
        if (j != 0) {
            this.N = j;
            return;
        }
        if (urbVar.g) {
            this.N = urbVar.e;
            return;
        }
        TLRPC.InputPeer inputPeer = urbVar.v0;
        if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
            this.N = mfe.h(npbVar.a).n;
        } else {
            this.N = dm3.m(inputPeer);
        }
    }

    public final void a() {
        npb npbVar = this.Q;
        int i = npbVar.a;
        boolean z = this.M;
        urb urbVar = this.c;
        if (z) {
            npbVar.w.b(urbVar);
            ((ArrayList) npbVar.b.f(this.N)).remove(this);
        }
        this.w = true;
        if (urbVar.D()) {
            MediaController.x().c(this.I);
        }
        hk4.I(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        cu0 cu0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        cu0 cu0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        npb npbVar = this.Q;
        int i = npbVar.a;
        e38.f(i).n(this, e38.W1);
        e38.f(i).n(this, e38.X1);
        e38.f(i).n(this, e38.Y1);
        e38.f(i).n(this, e38.e2);
        e38.f(i).n(this, e38.c2);
        e38.f(i).n(this, e38.d2);
        boolean z = this.M;
        long j = this.N;
        if (!z && (arrayList = (ArrayList) npbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) npbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                npbVar.d = 0;
            } else {
                npbVar.d++;
            }
        }
        boolean z2 = this.b;
        urb urbVar = this.c;
        if (z2 && (hashMap = (HashMap) npbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(urbVar.f));
        }
        if (this.P != null) {
            fpb z3 = npbVar.z(4, -1, this.N, false);
            if (urbVar == null || !urbVar.g) {
                if (z3 instanceof zob) {
                    ((zob) z3).I(this.P);
                }
                String str = urbVar.K0;
                q1c q1cVar = this.P;
                LongSparseArray longSparseArray5 = cu0.J;
                if (longSparseArray5 != null && (longSparseArray2 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    zob zobVar = (zob) longSparseArray2.get(j);
                    int i2 = zobVar.c;
                    ArrayList arrayList3 = zobVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(zobVar.E, str)) {
                            zobVar.I(q1cVar);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            cpb cpbVar = zobVar.q;
                            an.r(cpbVar);
                            an.h3(cpbVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = cu0.I;
                if (longSparseArray6 != null && (longSparseArray = (LongSparseArray) longSparseArray6.get(i)) != null && (cu0Var = (cu0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList4 = cu0Var.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        zob zobVar2 = (zob) arrayList4.get(i3);
                        if (zobVar2.c == i && TextUtils.equals(zobVar2.E, str)) {
                            zobVar2.I(q1cVar);
                        }
                    }
                }
            } else {
                if (z3 instanceof zob) {
                    ((zob) z3).G(urbVar.L0, this.P);
                }
                String str2 = urbVar.K0;
                TLRPC.InputMedia inputMedia = urbVar.L0;
                q1c q1cVar2 = this.P;
                LongSparseArray longSparseArray7 = cu0.J;
                if (longSparseArray7 != null && (longSparseArray4 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    zob zobVar3 = (zob) longSparseArray4.get(j);
                    int i4 = zobVar3.c;
                    ArrayList arrayList5 = zobVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(zobVar3.E, str2)) {
                            zobVar3.G(inputMedia, q1cVar2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            cpb cpbVar2 = zobVar3.q;
                            an.r(cpbVar2);
                            an.h3(cpbVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = cu0.I;
                if (longSparseArray8 != null && (longSparseArray3 = (LongSparseArray) longSparseArray8.get(i)) != null && (cu0Var2 = (cu0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList6 = cu0Var2.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        zob zobVar4 = (zob) arrayList6.get(i5);
                        if (zobVar4.c == i && TextUtils.equals(zobVar4.E, str2)) {
                            zobVar4.G(inputMedia, q1cVar2);
                        }
                    }
                }
            }
            this.P = null;
        }
        e38.f(i).k(e38.E5, new Object[0]);
        if (urbVar != null && !urbVar.h && !this.d) {
            urbVar.i(false);
            this.d = true;
        }
        e38.e().k(e38.K5, this.e);
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0164, code lost:
    
        if (r1.isEmpty() == false) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TLRPC.InputFile inputFile) {
        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto;
        boolean z;
        ajd ajdVar;
        ajd ajdVar2;
        CharSequence charSequence;
        ArrayList arrayList;
        TLRPC.MessageMedia messageMedia;
        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto2;
        int i = this.Q.a;
        if (this.w) {
            return;
        }
        urb urbVar = this.c;
        urbVar.getClass();
        ArrayList arrayList2 = urbVar.F0;
        byte b = 0;
        if (urbVar.n && !urbVar.j && (messageMedia = urbVar.t) != null) {
            if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                TLRPC.MessageMedia messageMedia2 = urbVar.t;
                TLRPC.Document document = messageMedia2.document;
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputMediaDocument.id = tL_inputDocument;
                tL_inputMediaDocument.spoiler = messageMedia2.spoiler;
                tL_inputMediaPhoto2 = tL_inputMediaDocument;
            } else if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto3 = new TLRPC.TL_inputMediaPhoto();
                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                TLRPC.Photo photo = urbVar.t.photo;
                tL_inputPhoto.id = photo.id;
                tL_inputPhoto.access_hash = photo.access_hash;
                tL_inputPhoto.file_reference = photo.file_reference;
                tL_inputMediaPhoto3.id = tL_inputPhoto;
                tL_inputMediaPhoto2 = tL_inputMediaPhoto3;
            }
            z = true;
            tL_inputMediaPhoto = tL_inputMediaPhoto2;
            TLRPC.InputMedia inputMedia = tL_inputMediaPhoto;
            inputMedia = tL_inputMediaPhoto;
            if (tL_inputMediaPhoto == null && inputFile != null) {
                if (urbVar.D()) {
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.file = inputFile;
                    MimeTypeMap singleton = MimeTypeMap.getSingleton();
                    int lastIndexOf = this.e.lastIndexOf(46);
                    tL_inputMediaUploadedPhoto.mime_type = singleton.getMimeTypeFromExtension(lastIndexOf != -1 ? this.e.substring(lastIndexOf + 1).toLowerCase() : "txt");
                    ArrayList arrayList3 = urbVar.U0;
                    inputMedia = tL_inputMediaUploadedPhoto;
                    if (arrayList3 != null) {
                        if (arrayList3.isEmpty()) {
                            ArrayList arrayList4 = urbVar.V0;
                            inputMedia = tL_inputMediaUploadedPhoto;
                            if (arrayList4 != null) {
                                inputMedia = tL_inputMediaUploadedPhoto;
                            }
                        }
                        tL_inputMediaUploadedPhoto.flags |= 1;
                        ArrayList arrayList5 = urbVar.V0;
                        if (arrayList5 != null) {
                            tL_inputMediaUploadedPhoto.stickers.addAll(arrayList5);
                        }
                        tL_inputMediaUploadedPhoto.stickers = new ArrayList<>(urbVar.U0);
                        inputMedia = tL_inputMediaUploadedPhoto;
                    }
                } else {
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_inputMediaUploadedDocument.file = inputFile;
                    TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                    if (urbVar.c0 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= urbVar.c0.attributes.size()) {
                                break;
                            }
                            if (urbVar.c0.attributes.get(i2) instanceof TLRPC.TL_documentAttributeVideo) {
                                tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) urbVar.c0.attributes.get(i2);
                                break;
                            }
                            i2++;
                        }
                    } else {
                        wpa.w(this.e, tL_documentAttributeVideo, null);
                    }
                    tL_inputMediaUploadedDocument.attributes.add(tL_documentAttributeVideo);
                    tL_documentAttributeVideo.supports_streaming = true;
                    int i3 = tL_documentAttributeVideo.flags;
                    tL_documentAttributeVideo.flags = i3 | 4;
                    tL_documentAttributeVideo.preload_prefix_size = (int) this.y;
                    if (urbVar.e0 >= 0) {
                        tL_documentAttributeVideo.flags = i3 | 20;
                        tL_documentAttributeVideo.video_start_ts = (r13 - (urbVar.Z * urbVar.h0)) / 1000.0d;
                    }
                    ArrayList arrayList6 = urbVar.U0;
                    if (arrayList6 != null && (!arrayList6.isEmpty() || ((arrayList = urbVar.V0) != null && !arrayList.isEmpty()))) {
                        tL_inputMediaUploadedDocument.flags |= 1;
                        ArrayList<TLRPC.InputDocument> arrayList7 = new ArrayList<>(urbVar.U0);
                        tL_inputMediaUploadedDocument.stickers = arrayList7;
                        ArrayList arrayList8 = urbVar.V0;
                        if (arrayList8 != null) {
                            arrayList7.addAll(arrayList8);
                        }
                        tL_inputMediaUploadedDocument.attributes.add(new TLRPC.TL_documentAttributeHasStickers());
                    }
                    tL_inputMediaUploadedDocument.nosound_video = urbVar.y == null && (urbVar.Y || !urbVar.K);
                    tL_inputMediaUploadedDocument.mime_type = "video/mp4";
                    inputMedia = tL_inputMediaUploadedDocument;
                }
            }
            int f = (!mfe.h(i).p() ? kq7.w1(i).r4.A1 : kq7.w1(i).r4.z1).f();
            long j = urbVar.J0;
            long j2 = this.N;
            if (this.b) {
                if (j != 0) {
                    zwc zwcVar = new zwc();
                    zwcVar.bot = kq7.w1(i).s1(urbVar.J0);
                    zwcVar.media = inputMedia;
                    zwcVar.lang_code = urbVar.K0;
                    ajdVar2 = zwcVar;
                } else {
                    ajd ajdVar3 = new ajd();
                    ajdVar3.media_areas = new ArrayList<>();
                    ajdVar3.entities = new ArrayList<>();
                    ajdVar3.privacy_rules = new ArrayList<>();
                    ajdVar3.random_id = this.a;
                    ajdVar3.peer = kq7.w1(i).n1(j2);
                    ajdVar3.media = inputMedia;
                    ajdVar3.privacy_rules.addAll(arrayList2);
                    ajdVar3.pinned = urbVar.G0;
                    ajdVar3.noforwards = !urbVar.H0;
                    ajdVar3.albums = urbVar.w0 != null ? new ArrayList<>(urbVar.w0) : null;
                    TLRPC.InputDocument inputDocument = urbVar.z;
                    if (inputDocument != null) {
                        ajdVar3.music = inputDocument;
                    }
                    CharSequence charSequence2 = urbVar.C0;
                    if (charSequence2 != null) {
                        ajdVar3.flags |= 2;
                        CharSequence[] charSequenceArr = {charSequence2};
                        if (charSequence2.length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        if (kq7.w1(i).s5()) {
                            ajdVar3.entities = q57.e0(i).Z(charSequenceArr, true, true);
                        } else {
                            ajdVar3.entities.clear();
                        }
                        if (charSequenceArr[0].length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        ajdVar3.caption = charSequenceArr[0].toString();
                    }
                    if (urbVar.n) {
                        ajdVar3.flags |= 64;
                        ajdVar3.fwd_from_id = kq7.w1(i).q1(urbVar.q);
                        ajdVar3.fwd_from_story = urbVar.r;
                        ajdVar3.fwd_modified = !z;
                    }
                    int i4 = urbVar.I0;
                    if (i4 == Integer.MAX_VALUE) {
                        ajdVar3.pinned = true;
                    } else {
                        ajdVar3.flags |= 8;
                        ajdVar3.period = i4;
                    }
                    ajdVar = ajdVar3;
                    if (urbVar.T0 != null) {
                        for (int i5 = 0; i5 < urbVar.T0.size(); i5++) {
                            TL_stories.MediaArea mediaArea = ((qje) urbVar.T0.get(i5)).N;
                            if (mediaArea != null) {
                                ajdVar3.media_areas.add(mediaArea);
                            }
                        }
                        boolean isEmpty = ajdVar3.media_areas.isEmpty();
                        ajdVar = ajdVar3;
                        if (!isEmpty) {
                            ajdVar3.flags |= 32;
                            ajdVar = ajdVar3;
                        }
                    }
                    ajdVar2 = ajdVar;
                }
            } else if (j != 0) {
                gxc gxcVar = new gxc();
                gxcVar.bot = kq7.w1(i).s1(urbVar.J0);
                gxcVar.media = urbVar.L0;
                gxcVar.new_media = inputMedia;
                gxcVar.lang_code = urbVar.K0;
                ajdVar2 = gxcVar;
            } else {
                gid gidVar = new gid();
                gidVar.id = urbVar.f;
                gidVar.peer = kq7.w1(i).n1(j2);
                TLRPC.InputDocument inputDocument2 = urbVar.z;
                if (inputDocument2 != null) {
                    gidVar.music = inputDocument2;
                } else {
                    gidVar.music = new TLRPC.TL_inputDocumentEmpty();
                }
                if (inputMedia != null && urbVar.j) {
                    gidVar.media = inputMedia;
                }
                if (urbVar.k && (charSequence = urbVar.C0) != null) {
                    gidVar.flags |= 2;
                    CharSequence[] charSequenceArr2 = {charSequence};
                    if (charSequence.length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    if (kq7.w1(i).s5()) {
                        gidVar.entities = q57.e0(i).Z(charSequenceArr2, true, true);
                    } else {
                        gidVar.entities.clear();
                    }
                    if (charSequenceArr2[0].length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    gidVar.caption = charSequenceArr2[0].toString();
                }
                if (urbVar.l) {
                    gidVar.flags |= 4;
                    gidVar.privacy_rules.addAll(arrayList2);
                }
                ArrayList arrayList9 = urbVar.m;
                if (arrayList9 != null) {
                    gidVar.media_areas.addAll(arrayList9);
                }
                if (urbVar.T0 != null) {
                    for (int i6 = 0; i6 < urbVar.T0.size(); i6++) {
                        TL_stories.MediaArea mediaArea2 = ((qje) urbVar.T0.get(i6)).N;
                        if (mediaArea2 != null) {
                            gidVar.media_areas.add(mediaArea2);
                        }
                    }
                }
                boolean isEmpty2 = gidVar.media_areas.isEmpty();
                ajdVar = gidVar;
                if (!isEmpty2) {
                    gidVar.flags |= 8;
                    ajdVar = gidVar;
                }
                ajdVar2 = ajdVar;
            }
            ipb ipbVar = new ipb(this, b);
            boolean z2 = a41.a;
            this.x = ConnectionsManager.getInstance(i).sendRequest(ajdVar2, ipbVar, 64);
        }
        tL_inputMediaPhoto = null;
        z = false;
        TLRPC.InputMedia inputMedia2 = tL_inputMediaPhoto;
        inputMedia2 = tL_inputMediaPhoto;
        if (tL_inputMediaPhoto == null) {
            if (urbVar.D()) {
            }
        }
        int f2 = (!mfe.h(i).p() ? kq7.w1(i).r4.A1 : kq7.w1(i).r4.z1).f();
        long j3 = urbVar.J0;
        long j22 = this.N;
        if (this.b) {
        }
        ipb ipbVar2 = new ipb(this, b);
        boolean z22 = a41.a;
        this.x = ConnectionsManager.getInstance(i).sendRequest(ajdVar2, ipbVar2, 64);
    }

    public final void d() {
        urb urbVar = this.c;
        if (urbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = kq7.A5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((urbVar.g || (urbVar.n && urbVar.t != null)) && !urbVar.j && urbVar.o0 == null) {
            c(null);
            return;
        }
        ntb ntbVar = this.c.E0;
        byte b = 0;
        byte b2 = 1;
        this.K = ntbVar != null && ntbVar.a == 1;
        e38.f(this.Q.a).a(this, e38.W1);
        e38.f(this.Q.a).a(this, e38.X1);
        e38.f(this.Q.a).a(this, e38.Y1);
        e38.f(this.Q.a).a(this, e38.e2);
        e38.f(this.Q.a).a(this, e38.c2);
        e38.f(this.Q.a).a(this, e38.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = urb.w(this.Q.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.I = new vh7(this.Q.a, tL_message, null, false, false);
            this.c.s(new kpb(this, b2));
        } else {
            File w = urb.w(this.Q.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new lpb(this, w, b));
        }
        Intent intent = new Intent(a.b, (Class<?>) StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.Q.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            mk4.g(th, true);
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        npb npbVar = this.Q;
        int i3 = npbVar.a;
        if (i == e38.c2) {
            if (objArr[0] == this.I) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = e38.d2;
        int i5 = e38.J5;
        if (i == i4) {
            if (objArr[0] == this.I) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                e38.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * this.H >= 1000.0f) {
                    this.y = longValue;
                }
                hk4.I(i3).p(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 <= 0 || this.y >= 0) {
                    return;
                }
                this.y = longValue2;
                return;
            }
            return;
        }
        if (i == e38.e2) {
            if (objArr[0] == this.I) {
                if (!this.b) {
                    urb urbVar = this.c;
                    urbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    urbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.M = true;
                    this.L = true;
                    npbVar.w.d(urbVar);
                }
                b();
                return;
            }
            return;
        }
        if (i == e38.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 == null || !str2.equals(str3)) {
                return;
            }
            c((TLRPC.InputFile) objArr[1]);
            return;
        }
        if (i == e38.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 == null || !str4.equals(str5)) {
                return;
            }
            e38.e().k(e38.Y4, 1, qo6.M0(2131743902, null));
            b();
            return;
        }
        if (i == e38.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue());
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            e38.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        urb urbVar = this.c;
        urbVar.getClass();
        hk4 I = hk4.I(this.Q.a);
        String str = this.e;
        boolean z = !urbVar.K;
        if (this.s) {
            sje sjeVar = this.J;
            r6 = Math.max(1, (int) (sjeVar != null ? sjeVar.q : 0L));
        }
        I.j0(str, false, z, r6, urbVar.K ? 33554432 : 16777216, true);
    }
}
