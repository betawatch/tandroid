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
import org.telegram.ui.Stories.recorder.StoryUploadingService;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class agb implements nv7 {
    public long E;
    public ab7 F;
    public xoc G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final long K;
    public ab7 L;
    public TL_bots.botPreviewMedia M;
    public final /* synthetic */ bgb N;
    public final boolean b;
    public final dib c;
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

    public agb(bgb bgbVar, dib dibVar) {
        this.N = bgbVar;
        this.c = dibVar;
        this.b = dibVar.g;
        File file = dibVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = dibVar.w;
        this.I = z;
        this.J = z;
        long j = dibVar.J0;
        if (j != 0) {
            this.K = j;
            return;
        }
        if (dibVar.g) {
            this.K = dibVar.e;
            return;
        }
        TLRPC.InputPeer inputPeer = dibVar.v0;
        if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
            this.K = dlc.h(bgbVar.a).n;
        } else {
            this.K = si3.m(inputPeer);
        }
    }

    public final void a() {
        bgb bgbVar = this.N;
        int i = bgbVar.a;
        boolean z = this.J;
        dib dibVar = this.c;
        if (z) {
            bgbVar.w.b(dibVar);
            ((ArrayList) bgbVar.b.f(this.K)).remove(this);
        }
        this.w = true;
        if (dibVar.D()) {
            MediaController.y().c(this.F);
        }
        wf4.H(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        ts0 ts0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        ts0 ts0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        bgb bgbVar = this.N;
        int i = bgbVar.a;
        rv7.f(i).n(this, rv7.W1);
        rv7.f(i).n(this, rv7.X1);
        rv7.f(i).n(this, rv7.Y1);
        rv7.f(i).n(this, rv7.e2);
        rv7.f(i).n(this, rv7.c2);
        rv7.f(i).n(this, rv7.d2);
        boolean z = this.J;
        long j = this.K;
        if (!z && (arrayList = (ArrayList) bgbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) bgbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                bgbVar.d = 0;
            } else {
                bgbVar.d++;
            }
        }
        boolean z2 = this.b;
        dib dibVar = this.c;
        if (z2 && (hashMap = (HashMap) bgbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(dibVar.f));
        }
        if (this.M != null) {
            ufb z3 = bgbVar.z(4, -1, this.K, false);
            if (dibVar == null || !dibVar.g) {
                if (z3 instanceof ofb) {
                    ((ofb) z3).I(this.M);
                }
                String str = dibVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia = this.M;
                LongSparseArray longSparseArray5 = ts0.G;
                if (longSparseArray5 != null && (longSparseArray2 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    ofb ofbVar = (ofb) longSparseArray2.get(j);
                    int i2 = ofbVar.c;
                    ArrayList arrayList3 = ofbVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(ofbVar.E, str)) {
                            ofbVar.I(botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            rfb rfbVar = ofbVar.q;
                            bm.r(rfbVar);
                            bm.f3(rfbVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = ts0.F;
                if (longSparseArray6 != null && (longSparseArray = (LongSparseArray) longSparseArray6.get(i)) != null && (ts0Var = (ts0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList4 = ts0Var.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        ofb ofbVar2 = (ofb) arrayList4.get(i3);
                        if (ofbVar2.c == i && TextUtils.equals(ofbVar2.E, str)) {
                            ofbVar2.I(botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof ofb) {
                    ((ofb) z3).G(dibVar.L0, this.M);
                }
                String str2 = dibVar.K0;
                TLRPC.InputMedia inputMedia = dibVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.M;
                LongSparseArray longSparseArray7 = ts0.G;
                if (longSparseArray7 != null && (longSparseArray4 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    ofb ofbVar3 = (ofb) longSparseArray4.get(j);
                    int i4 = ofbVar3.c;
                    ArrayList arrayList5 = ofbVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(ofbVar3.E, str2)) {
                            ofbVar3.G(inputMedia, botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            rfb rfbVar2 = ofbVar3.q;
                            bm.r(rfbVar2);
                            bm.f3(rfbVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = ts0.F;
                if (longSparseArray8 != null && (longSparseArray3 = (LongSparseArray) longSparseArray8.get(i)) != null && (ts0Var2 = (ts0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList6 = ts0Var2.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        ofb ofbVar4 = (ofb) arrayList6.get(i5);
                        if (ofbVar4.c == i && TextUtils.equals(ofbVar4.E, str2)) {
                            ofbVar4.G(inputMedia, botpreviewmedia2);
                        }
                    }
                }
            }
            this.M = null;
        }
        rv7.f(i).k(rv7.A5, new Object[0]);
        if (dibVar != null && !dibVar.h && !this.d) {
            dibVar.i(false);
            this.d = true;
        }
        rv7.e().k(rv7.G5, this.e);
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0164, code lost:
    
        if (r1.isEmpty() == false) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0298  */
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
        TL_stories.TL_stories_sendStory tL_stories_sendStory;
        TL_stories.TL_stories_sendStory tL_stories_sendStory2;
        CharSequence charSequence;
        ArrayList arrayList;
        TLRPC.MessageMedia messageMedia;
        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto2;
        int i = this.N.a;
        if (this.w) {
            return;
        }
        dib dibVar = this.c;
        dibVar.getClass();
        ArrayList arrayList2 = dibVar.F0;
        byte b = 0;
        if (dibVar.n && !dibVar.j && (messageMedia = dibVar.t) != null) {
            if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                TLRPC.MessageMedia messageMedia2 = dibVar.t;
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
                TLRPC.Photo photo = dibVar.t.photo;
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
                if (dibVar.D()) {
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.file = inputFile;
                    MimeTypeMap singleton = MimeTypeMap.getSingleton();
                    int lastIndexOf = this.e.lastIndexOf(46);
                    tL_inputMediaUploadedPhoto.mime_type = singleton.getMimeTypeFromExtension(lastIndexOf != -1 ? this.e.substring(lastIndexOf + 1).toLowerCase() : "txt");
                    ArrayList arrayList3 = dibVar.U0;
                    inputMedia = tL_inputMediaUploadedPhoto;
                    if (arrayList3 != null) {
                        if (arrayList3.isEmpty()) {
                            ArrayList arrayList4 = dibVar.V0;
                            inputMedia = tL_inputMediaUploadedPhoto;
                            if (arrayList4 != null) {
                                inputMedia = tL_inputMediaUploadedPhoto;
                            }
                        }
                        tL_inputMediaUploadedPhoto.flags |= 1;
                        ArrayList arrayList5 = dibVar.V0;
                        if (arrayList5 != null) {
                            tL_inputMediaUploadedPhoto.stickers.addAll(arrayList5);
                        }
                        tL_inputMediaUploadedPhoto.stickers = new ArrayList<>(dibVar.U0);
                        inputMedia = tL_inputMediaUploadedPhoto;
                    }
                } else {
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_inputMediaUploadedDocument.file = inputFile;
                    TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                    if (dibVar.c0 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= dibVar.c0.attributes.size()) {
                                break;
                            }
                            if (dibVar.c0.attributes.get(i2) instanceof TLRPC.TL_documentAttributeVideo) {
                                tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) dibVar.c0.attributes.get(i2);
                                break;
                            }
                            i2++;
                        }
                    } else {
                        qga.w(this.e, tL_documentAttributeVideo, null);
                    }
                    tL_inputMediaUploadedDocument.attributes.add(tL_documentAttributeVideo);
                    tL_documentAttributeVideo.supports_streaming = true;
                    int i3 = tL_documentAttributeVideo.flags;
                    tL_documentAttributeVideo.flags = i3 | 4;
                    tL_documentAttributeVideo.preload_prefix_size = (int) this.y;
                    if (dibVar.e0 >= 0) {
                        tL_documentAttributeVideo.flags = i3 | 20;
                        tL_documentAttributeVideo.video_start_ts = (r13 - (dibVar.Z * dibVar.h0)) / 1000.0d;
                    }
                    ArrayList arrayList6 = dibVar.U0;
                    if (arrayList6 != null && (!arrayList6.isEmpty() || ((arrayList = dibVar.V0) != null && !arrayList.isEmpty()))) {
                        tL_inputMediaUploadedDocument.flags |= 1;
                        ArrayList<TLRPC.InputDocument> arrayList7 = new ArrayList<>(dibVar.U0);
                        tL_inputMediaUploadedDocument.stickers = arrayList7;
                        ArrayList arrayList8 = dibVar.V0;
                        if (arrayList8 != null) {
                            arrayList7.addAll(arrayList8);
                        }
                        tL_inputMediaUploadedDocument.attributes.add(new TLRPC.TL_documentAttributeHasStickers());
                    }
                    tL_inputMediaUploadedDocument.nosound_video = dibVar.y == null && (dibVar.Y || !dibVar.K);
                    tL_inputMediaUploadedDocument.mime_type = "video/mp4";
                    inputMedia = tL_inputMediaUploadedDocument;
                }
            }
            int f = (!dlc.h(i).p() ? lj7.s1(i).n4.s1 : lj7.s1(i).n4.r1).f();
            long j = dibVar.J0;
            long j2 = this.K;
            if (this.b) {
                if (j != 0) {
                    TL_bots.addPreviewMedia addpreviewmedia = new TL_bots.addPreviewMedia();
                    addpreviewmedia.bot = lj7.s1(i).o1(dibVar.J0);
                    addpreviewmedia.media = inputMedia;
                    addpreviewmedia.lang_code = dibVar.K0;
                    tL_stories_sendStory2 = addpreviewmedia;
                } else {
                    TL_stories.TL_stories_sendStory tL_stories_sendStory3 = new TL_stories.TL_stories_sendStory();
                    tL_stories_sendStory3.random_id = this.a;
                    tL_stories_sendStory3.peer = lj7.s1(i).j1(j2);
                    tL_stories_sendStory3.media = inputMedia;
                    tL_stories_sendStory3.privacy_rules.addAll(arrayList2);
                    tL_stories_sendStory3.pinned = dibVar.G0;
                    tL_stories_sendStory3.noforwards = !dibVar.H0;
                    tL_stories_sendStory3.albums = dibVar.w0 != null ? new ArrayList<>(dibVar.w0) : null;
                    TLRPC.InputDocument inputDocument = dibVar.z;
                    if (inputDocument != null) {
                        tL_stories_sendStory3.flags |= 512;
                        tL_stories_sendStory3.music = inputDocument;
                    }
                    CharSequence charSequence2 = dibVar.C0;
                    if (charSequence2 != null) {
                        tL_stories_sendStory3.flags |= 3;
                        CharSequence[] charSequenceArr = {charSequence2};
                        if (charSequence2.length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        if (lj7.s1(i).m5()) {
                            tL_stories_sendStory3.entities = py6.d0(i).Y(charSequenceArr, true, true);
                        } else {
                            tL_stories_sendStory3.entities.clear();
                        }
                        if (charSequenceArr[0].length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        tL_stories_sendStory3.caption = charSequenceArr[0].toString();
                    }
                    if (dibVar.n) {
                        tL_stories_sendStory3.flags |= 64;
                        tL_stories_sendStory3.fwd_from_id = lj7.s1(i).m1(dibVar.q);
                        tL_stories_sendStory3.fwd_from_story = dibVar.r;
                        tL_stories_sendStory3.fwd_modified = !z;
                    }
                    int i4 = dibVar.I0;
                    if (i4 == Integer.MAX_VALUE) {
                        tL_stories_sendStory3.pinned = true;
                    } else {
                        tL_stories_sendStory3.flags |= 8;
                        tL_stories_sendStory3.period = i4;
                    }
                    tL_stories_sendStory = tL_stories_sendStory3;
                    if (dibVar.T0 != null) {
                        for (int i5 = 0; i5 < dibVar.T0.size(); i5++) {
                            TL_stories.MediaArea mediaArea = ((voc) dibVar.T0.get(i5)).N;
                            if (mediaArea != null) {
                                tL_stories_sendStory3.media_areas.add(mediaArea);
                            }
                        }
                        boolean isEmpty = tL_stories_sendStory3.media_areas.isEmpty();
                        tL_stories_sendStory = tL_stories_sendStory3;
                        if (!isEmpty) {
                            tL_stories_sendStory3.flags |= 32;
                            tL_stories_sendStory = tL_stories_sendStory3;
                        }
                    }
                    tL_stories_sendStory2 = tL_stories_sendStory;
                }
            } else if (j != 0) {
                TL_bots.editPreviewMedia editpreviewmedia = new TL_bots.editPreviewMedia();
                editpreviewmedia.bot = lj7.s1(i).o1(dibVar.J0);
                editpreviewmedia.media = dibVar.L0;
                editpreviewmedia.new_media = inputMedia;
                editpreviewmedia.lang_code = dibVar.K0;
                tL_stories_sendStory2 = editpreviewmedia;
            } else {
                TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
                tL_stories_editStory.id = dibVar.f;
                tL_stories_editStory.peer = lj7.s1(i).j1(j2);
                tL_stories_editStory.flags |= 16;
                TLRPC.InputDocument inputDocument2 = dibVar.z;
                if (inputDocument2 != null) {
                    tL_stories_editStory.music = inputDocument2;
                } else {
                    tL_stories_editStory.music = new TLRPC.TL_inputDocumentEmpty();
                }
                if (inputMedia != null && dibVar.j) {
                    tL_stories_editStory.flags |= 1;
                    tL_stories_editStory.media = inputMedia;
                }
                if (dibVar.k && (charSequence = dibVar.C0) != null) {
                    tL_stories_editStory.flags |= 2;
                    CharSequence[] charSequenceArr2 = {charSequence};
                    if (charSequence.length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    if (lj7.s1(i).m5()) {
                        tL_stories_editStory.entities = py6.d0(i).Y(charSequenceArr2, true, true);
                    } else {
                        tL_stories_editStory.entities.clear();
                    }
                    if (charSequenceArr2[0].length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    tL_stories_editStory.caption = charSequenceArr2[0].toString();
                }
                if (dibVar.l) {
                    tL_stories_editStory.flags |= 4;
                    tL_stories_editStory.privacy_rules.addAll(arrayList2);
                }
                ArrayList arrayList9 = dibVar.m;
                if (arrayList9 != null) {
                    tL_stories_editStory.media_areas.addAll(arrayList9);
                }
                if (dibVar.T0 != null) {
                    for (int i6 = 0; i6 < dibVar.T0.size(); i6++) {
                        TL_stories.MediaArea mediaArea2 = ((voc) dibVar.T0.get(i6)).N;
                        if (mediaArea2 != null) {
                            tL_stories_editStory.media_areas.add(mediaArea2);
                        }
                    }
                }
                boolean isEmpty2 = tL_stories_editStory.media_areas.isEmpty();
                tL_stories_sendStory = tL_stories_editStory;
                if (!isEmpty2) {
                    tL_stories_editStory.flags |= 8;
                    tL_stories_sendStory = tL_stories_editStory;
                }
                tL_stories_sendStory2 = tL_stories_sendStory;
            }
            xfb xfbVar = new xfb(this, b);
            boolean z2 = o21.a;
            this.x = ConnectionsManager.getInstance(i).sendRequest(tL_stories_sendStory2, xfbVar, 64);
        }
        tL_inputMediaPhoto = null;
        z = false;
        TLRPC.InputMedia inputMedia2 = tL_inputMediaPhoto;
        inputMedia2 = tL_inputMediaPhoto;
        if (tL_inputMediaPhoto == null) {
            if (dibVar.D()) {
            }
        }
        int f2 = (!dlc.h(i).p() ? lj7.s1(i).n4.s1 : lj7.s1(i).n4.r1).f();
        long j3 = dibVar.J0;
        long j22 = this.K;
        if (this.b) {
        }
        xfb xfbVar2 = new xfb(this, b);
        boolean z22 = o21.a;
        this.x = ConnectionsManager.getInstance(i).sendRequest(tL_stories_sendStory2, xfbVar2, 64);
    }

    public final void d() {
        dib dibVar = this.c;
        if (dibVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = lj7.w5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((dibVar.g || (dibVar.n && dibVar.t != null)) && !dibVar.j && dibVar.o0 == null) {
            c(null);
            return;
        }
        wjb wjbVar = this.c.E0;
        byte b = 1;
        this.H = wjbVar != null && wjbVar.a == 1;
        rv7.f(this.N.a).a(this, rv7.W1);
        rv7.f(this.N.a).a(this, rv7.X1);
        rv7.f(this.N.a).a(this, rv7.Y1);
        rv7.f(this.N.a).a(this, rv7.e2);
        rv7.f(this.N.a).a(this, rv7.c2);
        rv7.f(this.N.a).a(this, rv7.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = dib.w(this.N.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.F = new ab7(this.N.a, tL_message, null, false, false);
            this.c.s(new zfb(this, b));
        } else {
            File w = dib.w(this.N.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new seb((Object) this, (Object) w, (byte) 8));
        }
        Intent intent = new Intent(a.b, (Class<?>) StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.N.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            bg4.g(th, true);
        }
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bgb bgbVar = this.N;
        int i3 = bgbVar.a;
        if (i == rv7.c2) {
            if (objArr[0] == this.F) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = rv7.d2;
        int i5 = rv7.F5;
        if (i == i4) {
            if (objArr[0] == this.F) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                rv7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * this.E >= 1000.0f) {
                    this.y = longValue;
                }
                wf4.H(i3).o(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 <= 0 || this.y >= 0) {
                    return;
                }
                this.y = longValue2;
                return;
            }
            return;
        }
        if (i == rv7.e2) {
            if (objArr[0] == this.F) {
                if (!this.b) {
                    dib dibVar = this.c;
                    dibVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    dibVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.J = true;
                    this.I = true;
                    bgbVar.w.d(dibVar);
                }
                b();
                return;
            }
            return;
        }
        if (i == rv7.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 == null || !str2.equals(str3)) {
                return;
            }
            c((TLRPC.InputFile) objArr[1]);
            return;
        }
        if (i == rv7.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 == null || !str4.equals(str5)) {
                return;
            }
            rv7.e().k(rv7.U4, 1, hi6.M0(2131744009, null));
            b();
            return;
        }
        if (i == rv7.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue());
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            rv7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        dib dibVar = this.c;
        dibVar.getClass();
        wf4 H = wf4.H(this.N.a);
        String str = this.e;
        boolean z = !dibVar.K;
        if (this.s) {
            xoc xocVar = this.G;
            r6 = Math.max(1, (int) (xocVar != null ? xocVar.q : 0L));
        }
        H.i0(str, false, z, r6, dibVar.K ? 33554432 : 16777216, true);
    }
}
