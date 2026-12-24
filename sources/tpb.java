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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_bots_addPreviewMedia;
import org.telegram.tlgen.TLMethod_bots_editPreviewMedia;
import org.telegram.tlgen.TLMethod_stories_editStory;
import org.telegram.tlgen.TLMethod_stories_sendStory;
import org.telegram.ui.Stories.recorder.StoryUploadingService;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class tpb implements f38 {
    public long H;
    public fi7 I;
    public n0d J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final long N;
    public fi7 O;
    public TL_bots.botPreviewMedia P;
    public final /* synthetic */ upb Q;
    public final boolean b;
    public final bsb c;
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

    public tpb(upb upbVar, bsb bsbVar) {
        this.Q = upbVar;
        this.c = bsbVar;
        this.b = bsbVar.g;
        File file = bsbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = bsbVar.w;
        this.L = z;
        this.M = z;
        long j = bsbVar.J0;
        if (j != 0) {
            this.N = j;
            return;
        }
        if (bsbVar.g) {
            this.N = bsbVar.e;
            return;
        }
        TLRPC.InputPeer inputPeer = bsbVar.v0;
        if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
            this.N = hwc.h(upbVar.a).n;
        } else {
            this.N = km3.m(inputPeer);
        }
    }

    public final void a() {
        upb upbVar = this.Q;
        int i = upbVar.a;
        boolean z = this.M;
        bsb bsbVar = this.c;
        if (z) {
            upbVar.w.b(bsbVar);
            ((ArrayList) upbVar.b.f(this.N)).remove(this);
        }
        this.w = true;
        if (bsbVar.D()) {
            MediaController.x().c(this.I);
        }
        ok4.I(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        hu0 hu0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        hu0 hu0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        upb upbVar = this.Q;
        int i = upbVar.a;
        j38.f(i).n(this, j38.W1);
        j38.f(i).n(this, j38.X1);
        j38.f(i).n(this, j38.Y1);
        j38.f(i).n(this, j38.e2);
        j38.f(i).n(this, j38.c2);
        j38.f(i).n(this, j38.d2);
        boolean z = this.M;
        long j = this.N;
        if (!z && (arrayList = (ArrayList) upbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) upbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                upbVar.d = 0;
            } else {
                upbVar.d++;
            }
        }
        boolean z2 = this.b;
        bsb bsbVar = this.c;
        if (z2 && (hashMap = (HashMap) upbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(bsbVar.f));
        }
        if (this.P != null) {
            mpb z3 = upbVar.z(4, -1, this.N, false);
            if (bsbVar == null || !bsbVar.g) {
                if (z3 instanceof gpb) {
                    ((gpb) z3).I(this.P);
                }
                String str = bsbVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia = this.P;
                LongSparseArray longSparseArray5 = hu0.J;
                if (longSparseArray5 != null && (longSparseArray2 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    gpb gpbVar = (gpb) longSparseArray2.get(j);
                    int i2 = gpbVar.c;
                    ArrayList arrayList3 = gpbVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(gpbVar.E, str)) {
                            gpbVar.I(botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            jpb jpbVar = gpbVar.q;
                            cn.r(jpbVar);
                            cn.g3(jpbVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = hu0.I;
                if (longSparseArray6 != null && (longSparseArray = (LongSparseArray) longSparseArray6.get(i)) != null && (hu0Var = (hu0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList4 = hu0Var.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        gpb gpbVar2 = (gpb) arrayList4.get(i3);
                        if (gpbVar2.c == i && TextUtils.equals(gpbVar2.E, str)) {
                            gpbVar2.I(botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof gpb) {
                    ((gpb) z3).G(bsbVar.L0, this.P);
                }
                String str2 = bsbVar.K0;
                TLRPC.InputMedia inputMedia = bsbVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.P;
                LongSparseArray longSparseArray7 = hu0.J;
                if (longSparseArray7 != null && (longSparseArray4 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    gpb gpbVar3 = (gpb) longSparseArray4.get(j);
                    int i4 = gpbVar3.c;
                    ArrayList arrayList5 = gpbVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(gpbVar3.E, str2)) {
                            gpbVar3.G(inputMedia, botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            jpb jpbVar2 = gpbVar3.q;
                            cn.r(jpbVar2);
                            cn.g3(jpbVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = hu0.I;
                if (longSparseArray8 != null && (longSparseArray3 = (LongSparseArray) longSparseArray8.get(i)) != null && (hu0Var2 = (hu0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList6 = hu0Var2.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        gpb gpbVar4 = (gpb) arrayList6.get(i5);
                        if (gpbVar4.c == i && TextUtils.equals(gpbVar4.E, str2)) {
                            gpbVar4.G(inputMedia, botpreviewmedia2);
                        }
                    }
                }
            }
            this.P = null;
        }
        j38.f(i).k(j38.E5, new Object[0]);
        if (bsbVar != null && !bsbVar.h && !this.d) {
            bsbVar.i(false);
            this.d = true;
        }
        j38.e().k(j38.K5, this.e);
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
        TLMethod_stories_sendStory tLMethod_stories_sendStory;
        TLMethod_stories_sendStory tLMethod_stories_sendStory2;
        CharSequence charSequence;
        ArrayList arrayList;
        TLRPC.MessageMedia messageMedia;
        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto2;
        int i = this.Q.a;
        if (this.w) {
            return;
        }
        bsb bsbVar = this.c;
        bsbVar.getClass();
        ArrayList arrayList2 = bsbVar.F0;
        byte b = 0;
        if (bsbVar.n && !bsbVar.j && (messageMedia = bsbVar.t) != null) {
            if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                TLRPC.MessageMedia messageMedia2 = bsbVar.t;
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
                TLRPC.Photo photo = bsbVar.t.photo;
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
                if (bsbVar.D()) {
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.file = inputFile;
                    MimeTypeMap singleton = MimeTypeMap.getSingleton();
                    int lastIndexOf = this.e.lastIndexOf(46);
                    tL_inputMediaUploadedPhoto.mime_type = singleton.getMimeTypeFromExtension(lastIndexOf != -1 ? this.e.substring(lastIndexOf + 1).toLowerCase() : "txt");
                    ArrayList arrayList3 = bsbVar.U0;
                    inputMedia = tL_inputMediaUploadedPhoto;
                    if (arrayList3 != null) {
                        if (arrayList3.isEmpty()) {
                            ArrayList arrayList4 = bsbVar.V0;
                            inputMedia = tL_inputMediaUploadedPhoto;
                            if (arrayList4 != null) {
                                inputMedia = tL_inputMediaUploadedPhoto;
                            }
                        }
                        tL_inputMediaUploadedPhoto.flags |= 1;
                        ArrayList arrayList5 = bsbVar.V0;
                        if (arrayList5 != null) {
                            tL_inputMediaUploadedPhoto.stickers.addAll(arrayList5);
                        }
                        tL_inputMediaUploadedPhoto.stickers = new ArrayList<>(bsbVar.U0);
                        inputMedia = tL_inputMediaUploadedPhoto;
                    }
                } else {
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_inputMediaUploadedDocument.file = inputFile;
                    TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                    if (bsbVar.c0 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= bsbVar.c0.attributes.size()) {
                                break;
                            }
                            if (bsbVar.c0.attributes.get(i2) instanceof TLRPC.TL_documentAttributeVideo) {
                                tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) bsbVar.c0.attributes.get(i2);
                                break;
                            }
                            i2++;
                        }
                    } else {
                        eqa.w(this.e, tL_documentAttributeVideo, null);
                    }
                    tL_inputMediaUploadedDocument.attributes.add(tL_documentAttributeVideo);
                    tL_documentAttributeVideo.supports_streaming = true;
                    int i3 = tL_documentAttributeVideo.flags;
                    tL_documentAttributeVideo.flags = i3 | 4;
                    tL_documentAttributeVideo.preload_prefix_size = (int) this.y;
                    if (bsbVar.e0 >= 0) {
                        tL_documentAttributeVideo.flags = i3 | 20;
                        tL_documentAttributeVideo.video_start_ts = (r13 - (bsbVar.Z * bsbVar.h0)) / 1000.0d;
                    }
                    ArrayList arrayList6 = bsbVar.U0;
                    if (arrayList6 != null && (!arrayList6.isEmpty() || ((arrayList = bsbVar.V0) != null && !arrayList.isEmpty()))) {
                        tL_inputMediaUploadedDocument.flags |= 1;
                        ArrayList<TLRPC.InputDocument> arrayList7 = new ArrayList<>(bsbVar.U0);
                        tL_inputMediaUploadedDocument.stickers = arrayList7;
                        ArrayList arrayList8 = bsbVar.V0;
                        if (arrayList8 != null) {
                            arrayList7.addAll(arrayList8);
                        }
                        tL_inputMediaUploadedDocument.attributes.add(new TLRPC.TL_documentAttributeHasStickers());
                    }
                    tL_inputMediaUploadedDocument.nosound_video = bsbVar.y == null && (bsbVar.Y || !bsbVar.K);
                    tL_inputMediaUploadedDocument.mime_type = "video/mp4";
                    inputMedia = tL_inputMediaUploadedDocument;
                }
            }
            int f = (!hwc.h(i).p() ? pq7.v1(i).r4.y1 : pq7.v1(i).r4.x1).f();
            long j = bsbVar.J0;
            long j2 = this.N;
            if (this.b) {
                if (j != 0) {
                    TLMethod_bots_addPreviewMedia tLMethod_bots_addPreviewMedia = new TLMethod_bots_addPreviewMedia();
                    tLMethod_bots_addPreviewMedia.bot = pq7.v1(i).r1(bsbVar.J0);
                    tLMethod_bots_addPreviewMedia.media = inputMedia;
                    tLMethod_bots_addPreviewMedia.lang_code = bsbVar.K0;
                    tLMethod_stories_sendStory2 = tLMethod_bots_addPreviewMedia;
                } else {
                    TLMethod_stories_sendStory tLMethod_stories_sendStory3 = new TLMethod_stories_sendStory();
                    tLMethod_stories_sendStory3.random_id = this.a;
                    tLMethod_stories_sendStory3.peer = pq7.v1(i).m1(j2);
                    tLMethod_stories_sendStory3.media = inputMedia;
                    tLMethod_stories_sendStory3.privacy_rules.addAll(arrayList2);
                    tLMethod_stories_sendStory3.pinned = bsbVar.G0;
                    tLMethod_stories_sendStory3.noforwards = !bsbVar.H0;
                    tLMethod_stories_sendStory3.albums = bsbVar.w0 != null ? new ArrayList<>(bsbVar.w0) : null;
                    TLRPC.InputDocument inputDocument = bsbVar.z;
                    if (inputDocument != null) {
                        tLMethod_stories_sendStory3.music = inputDocument;
                    }
                    CharSequence charSequence2 = bsbVar.C0;
                    if (charSequence2 != null) {
                        tLMethod_stories_sendStory3.flags |= 2;
                        CharSequence[] charSequenceArr = {charSequence2};
                        if (charSequence2.length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        if (pq7.v1(i).q5()) {
                            tLMethod_stories_sendStory3.entities = x57.e0(i).Z(charSequenceArr, true, true);
                        } else {
                            tLMethod_stories_sendStory3.entities.clear();
                        }
                        if (charSequenceArr[0].length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        tLMethod_stories_sendStory3.caption = charSequenceArr[0].toString();
                    }
                    if (bsbVar.n) {
                        tLMethod_stories_sendStory3.flags |= 64;
                        tLMethod_stories_sendStory3.fwd_from_id = pq7.v1(i).p1(bsbVar.q);
                        tLMethod_stories_sendStory3.fwd_from_story = bsbVar.r;
                        tLMethod_stories_sendStory3.fwd_modified = !z;
                    }
                    int i4 = bsbVar.I0;
                    if (i4 == Integer.MAX_VALUE) {
                        tLMethod_stories_sendStory3.pinned = true;
                    } else {
                        tLMethod_stories_sendStory3.flags |= 8;
                        tLMethod_stories_sendStory3.period = i4;
                    }
                    tLMethod_stories_sendStory = tLMethod_stories_sendStory3;
                    if (bsbVar.T0 != null) {
                        for (int i5 = 0; i5 < bsbVar.T0.size(); i5++) {
                            TL_stories.MediaArea mediaArea = ((l0d) bsbVar.T0.get(i5)).N;
                            if (mediaArea != null) {
                                tLMethod_stories_sendStory3.media_areas.add(mediaArea);
                            }
                        }
                        boolean isEmpty = tLMethod_stories_sendStory3.media_areas.isEmpty();
                        tLMethod_stories_sendStory = tLMethod_stories_sendStory3;
                        if (!isEmpty) {
                            tLMethod_stories_sendStory3.flags |= 32;
                            tLMethod_stories_sendStory = tLMethod_stories_sendStory3;
                        }
                    }
                    tLMethod_stories_sendStory2 = tLMethod_stories_sendStory;
                }
            } else if (j != 0) {
                TLMethod_bots_editPreviewMedia tLMethod_bots_editPreviewMedia = new TLMethod_bots_editPreviewMedia();
                tLMethod_bots_editPreviewMedia.bot = pq7.v1(i).r1(bsbVar.J0);
                tLMethod_bots_editPreviewMedia.media = bsbVar.L0;
                tLMethod_bots_editPreviewMedia.new_media = inputMedia;
                tLMethod_bots_editPreviewMedia.lang_code = bsbVar.K0;
                tLMethod_stories_sendStory2 = tLMethod_bots_editPreviewMedia;
            } else {
                TLMethod_stories_editStory tLMethod_stories_editStory = new TLMethod_stories_editStory();
                tLMethod_stories_editStory.id = bsbVar.f;
                tLMethod_stories_editStory.peer = pq7.v1(i).m1(j2);
                TLRPC.InputDocument inputDocument2 = bsbVar.z;
                if (inputDocument2 != null) {
                    tLMethod_stories_editStory.music = inputDocument2;
                } else {
                    tLMethod_stories_editStory.music = new TLRPC.TL_inputDocumentEmpty();
                }
                if (inputMedia != null && bsbVar.j) {
                    tLMethod_stories_editStory.media = inputMedia;
                }
                if (bsbVar.k && (charSequence = bsbVar.C0) != null) {
                    tLMethod_stories_editStory.flags |= 2;
                    CharSequence[] charSequenceArr2 = {charSequence};
                    if (charSequence.length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    if (pq7.v1(i).q5()) {
                        tLMethod_stories_editStory.entities = x57.e0(i).Z(charSequenceArr2, true, true);
                    } else {
                        tLMethod_stories_editStory.entities.clear();
                    }
                    if (charSequenceArr2[0].length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    tLMethod_stories_editStory.caption = charSequenceArr2[0].toString();
                }
                if (bsbVar.l) {
                    tLMethod_stories_editStory.flags |= 4;
                    tLMethod_stories_editStory.privacy_rules.addAll(arrayList2);
                }
                ArrayList arrayList9 = bsbVar.m;
                if (arrayList9 != null) {
                    tLMethod_stories_editStory.media_areas.addAll(arrayList9);
                }
                if (bsbVar.T0 != null) {
                    for (int i6 = 0; i6 < bsbVar.T0.size(); i6++) {
                        TL_stories.MediaArea mediaArea2 = ((l0d) bsbVar.T0.get(i6)).N;
                        if (mediaArea2 != null) {
                            tLMethod_stories_editStory.media_areas.add(mediaArea2);
                        }
                    }
                }
                boolean isEmpty2 = tLMethod_stories_editStory.media_areas.isEmpty();
                tLMethod_stories_sendStory = tLMethod_stories_editStory;
                if (!isEmpty2) {
                    tLMethod_stories_editStory.flags |= 8;
                    tLMethod_stories_sendStory = tLMethod_stories_editStory;
                }
                tLMethod_stories_sendStory2 = tLMethod_stories_sendStory;
            }
            ppb ppbVar = new ppb(this, b);
            boolean z2 = g41.a;
            this.x = ConnectionsManager.getInstance(i).sendRequest(tLMethod_stories_sendStory2, ppbVar, 64);
        }
        tL_inputMediaPhoto = null;
        z = false;
        TLRPC.InputMedia inputMedia2 = tL_inputMediaPhoto;
        inputMedia2 = tL_inputMediaPhoto;
        if (tL_inputMediaPhoto == null) {
            if (bsbVar.D()) {
            }
        }
        int f2 = (!hwc.h(i).p() ? pq7.v1(i).r4.y1 : pq7.v1(i).r4.x1).f();
        long j3 = bsbVar.J0;
        long j22 = this.N;
        if (this.b) {
        }
        ppb ppbVar2 = new ppb(this, b);
        boolean z22 = g41.a;
        this.x = ConnectionsManager.getInstance(i).sendRequest(tLMethod_stories_sendStory2, ppbVar2, 64);
    }

    public final void d() {
        bsb bsbVar = this.c;
        if (bsbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = pq7.A5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((bsbVar.g || (bsbVar.n && bsbVar.t != null)) && !bsbVar.j && bsbVar.o0 == null) {
            c(null);
            return;
        }
        utb utbVar = this.c.E0;
        byte b = 1;
        this.K = utbVar != null && utbVar.a == 1;
        j38.f(this.Q.a).a(this, j38.W1);
        j38.f(this.Q.a).a(this, j38.X1);
        j38.f(this.Q.a).a(this, j38.Y1);
        j38.f(this.Q.a).a(this, j38.e2);
        j38.f(this.Q.a).a(this, j38.c2);
        j38.f(this.Q.a).a(this, j38.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = bsb.w(this.Q.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.I = new fi7(this.Q.a, tL_message, null, false, false);
            this.c.s(new spb(this, b));
        } else {
            File w = bsb.w(this.Q.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new rpb(this, w, (byte) 2));
        }
        Intent intent = new Intent(a.b, (Class<?>) StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.Q.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            tk4.g(th, true);
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        upb upbVar = this.Q;
        int i3 = upbVar.a;
        if (i == j38.c2) {
            if (objArr[0] == this.I) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = j38.d2;
        int i5 = j38.J5;
        if (i == i4) {
            if (objArr[0] == this.I) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                j38.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * this.H >= 1000.0f) {
                    this.y = longValue;
                }
                ok4.I(i3).p(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 <= 0 || this.y >= 0) {
                    return;
                }
                this.y = longValue2;
                return;
            }
            return;
        }
        if (i == j38.e2) {
            if (objArr[0] == this.I) {
                if (!this.b) {
                    bsb bsbVar = this.c;
                    bsbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    bsbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.M = true;
                    this.L = true;
                    upbVar.w.d(bsbVar);
                }
                b();
                return;
            }
            return;
        }
        if (i == j38.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 == null || !str2.equals(str3)) {
                return;
            }
            c((TLRPC.InputFile) objArr[1]);
            return;
        }
        if (i == j38.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 == null || !str4.equals(str5)) {
                return;
            }
            j38.e().k(j38.Y4, 1, xo6.M0(2131743899, null));
            b();
            return;
        }
        if (i == j38.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue());
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            j38.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        bsb bsbVar = this.c;
        bsbVar.getClass();
        ok4 I = ok4.I(this.Q.a);
        String str = this.e;
        boolean z = !bsbVar.K;
        if (this.s) {
            n0d n0dVar = this.J;
            r6 = Math.max(1, (int) (n0dVar != null ? n0dVar.q : 0L));
        }
        I.j0(str, false, z, r6, bsbVar.K ? 33554432 : 16777216, true);
    }
}
