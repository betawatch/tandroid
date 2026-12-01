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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class cbb implements jr7 {
    public long E;
    public a87 F;
    public sjc G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final long K;
    public a87 L;
    public TL_bots.botPreviewMedia M;
    public final /* synthetic */ dbb N;
    public final boolean b;
    public final cdb c;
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

    public cbb(dbb dbbVar, cdb cdbVar) {
        this.N = dbbVar;
        this.c = cdbVar;
        this.b = cdbVar.g;
        File file = cdbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = cdbVar.w;
        this.I = z;
        this.J = z;
        long j = cdbVar.J0;
        if (j != 0) {
            this.K = j;
            return;
        }
        if (cdbVar.g) {
            this.K = cdbVar.e;
            return;
        }
        TLRPC.InputPeer inputPeer = cdbVar.v0;
        if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
            this.K = bgc.h(dbbVar.a).n;
        } else {
            this.K = bh3.m(inputPeer);
        }
    }

    public final void a() {
        dbb dbbVar = this.N;
        int i = dbbVar.a;
        boolean z = this.J;
        cdb cdbVar = this.c;
        if (z) {
            dbbVar.w.b(cdbVar);
            ((ArrayList) dbbVar.b.f(this.K)).remove(this);
        }
        this.w = true;
        if (cdbVar.D()) {
            MediaController.z().d(this.F);
        }
        vd4.H(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        vr0 vr0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        vr0 vr0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        dbb dbbVar = this.N;
        int i = dbbVar.a;
        nr7.f(i).n(this, nr7.U1);
        nr7.f(i).n(this, nr7.V1);
        nr7.f(i).n(this, nr7.W1);
        nr7.f(i).n(this, nr7.c2);
        nr7.f(i).n(this, nr7.a2);
        nr7.f(i).n(this, nr7.b2);
        boolean z = this.J;
        long j = this.K;
        if (!z && (arrayList = (ArrayList) dbbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) dbbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                dbbVar.d = 0;
            } else {
                dbbVar.d++;
            }
        }
        boolean z2 = this.b;
        cdb cdbVar = this.c;
        if (z2 && (hashMap = (HashMap) dbbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(cdbVar.f));
        }
        if (this.M != null) {
            wab z3 = dbbVar.z(4, -1, this.K, false);
            if (cdbVar == null || !cdbVar.g) {
                if (z3 instanceof qab) {
                    ((qab) z3).I(this.M);
                }
                String str = cdbVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia = this.M;
                LongSparseArray longSparseArray5 = vr0.G;
                if (longSparseArray5 != null && (longSparseArray2 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    qab qabVar = (qab) longSparseArray2.get(j);
                    int i2 = qabVar.c;
                    ArrayList arrayList3 = qabVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(qabVar.E, str)) {
                            qabVar.I(botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            tab tabVar = qabVar.q;
                            gl.r(tabVar);
                            gl.d3(tabVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = vr0.F;
                if (longSparseArray6 != null && (longSparseArray = (LongSparseArray) longSparseArray6.get(i)) != null && (vr0Var = (vr0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList4 = vr0Var.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        qab qabVar2 = (qab) arrayList4.get(i3);
                        if (qabVar2.c == i && TextUtils.equals(qabVar2.E, str)) {
                            qabVar2.I(botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof qab) {
                    ((qab) z3).G(cdbVar.L0, this.M);
                }
                String str2 = cdbVar.K0;
                TLRPC.InputMedia inputMedia = cdbVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.M;
                LongSparseArray longSparseArray7 = vr0.G;
                if (longSparseArray7 != null && (longSparseArray4 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    qab qabVar3 = (qab) longSparseArray4.get(j);
                    int i4 = qabVar3.c;
                    ArrayList arrayList5 = qabVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(qabVar3.E, str2)) {
                            qabVar3.G(inputMedia, botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            tab tabVar2 = qabVar3.q;
                            gl.r(tabVar2);
                            gl.d3(tabVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = vr0.F;
                if (longSparseArray8 != null && (longSparseArray3 = (LongSparseArray) longSparseArray8.get(i)) != null && (vr0Var2 = (vr0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList6 = vr0Var2.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        qab qabVar4 = (qab) arrayList6.get(i5);
                        if (qabVar4.c == i && TextUtils.equals(qabVar4.E, str2)) {
                            qabVar4.G(inputMedia, botpreviewmedia2);
                        }
                    }
                }
            }
            this.M = null;
        }
        nr7.f(i).k(nr7.y5, new Object[0]);
        if (cdbVar != null && !cdbVar.h && !this.d) {
            cdbVar.i(false);
            this.d = true;
        }
        nr7.e().k(nr7.E5, this.e);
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
        cdb cdbVar = this.c;
        cdbVar.getClass();
        ArrayList arrayList2 = cdbVar.F0;
        byte b = 0;
        if (cdbVar.n && !cdbVar.j && (messageMedia = cdbVar.t) != null) {
            if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                TLRPC.MessageMedia messageMedia2 = cdbVar.t;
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
                TLRPC.Photo photo = cdbVar.t.photo;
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
                if (cdbVar.D()) {
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.file = inputFile;
                    MimeTypeMap singleton = MimeTypeMap.getSingleton();
                    int lastIndexOf = this.e.lastIndexOf(46);
                    tL_inputMediaUploadedPhoto.mime_type = singleton.getMimeTypeFromExtension(lastIndexOf != -1 ? this.e.substring(lastIndexOf + 1).toLowerCase() : "txt");
                    ArrayList arrayList3 = cdbVar.U0;
                    inputMedia = tL_inputMediaUploadedPhoto;
                    if (arrayList3 != null) {
                        if (arrayList3.isEmpty()) {
                            ArrayList arrayList4 = cdbVar.V0;
                            inputMedia = tL_inputMediaUploadedPhoto;
                            if (arrayList4 != null) {
                                inputMedia = tL_inputMediaUploadedPhoto;
                            }
                        }
                        tL_inputMediaUploadedPhoto.flags |= 1;
                        ArrayList arrayList5 = cdbVar.V0;
                        if (arrayList5 != null) {
                            tL_inputMediaUploadedPhoto.stickers.addAll(arrayList5);
                        }
                        tL_inputMediaUploadedPhoto.stickers = new ArrayList<>(cdbVar.U0);
                        inputMedia = tL_inputMediaUploadedPhoto;
                    }
                } else {
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_inputMediaUploadedDocument.file = inputFile;
                    TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                    if (cdbVar.c0 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= cdbVar.c0.attributes.size()) {
                                break;
                            }
                            if (cdbVar.c0.attributes.get(i2) instanceof TLRPC.TL_documentAttributeVideo) {
                                tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) cdbVar.c0.attributes.get(i2);
                                break;
                            }
                            i2++;
                        }
                    } else {
                        nca.w(this.e, tL_documentAttributeVideo, null);
                    }
                    tL_inputMediaUploadedDocument.attributes.add(tL_documentAttributeVideo);
                    tL_documentAttributeVideo.supports_streaming = true;
                    int i3 = tL_documentAttributeVideo.flags;
                    tL_documentAttributeVideo.flags = i3 | 4;
                    tL_documentAttributeVideo.preload_prefix_size = (int) this.y;
                    if (cdbVar.e0 >= 0) {
                        tL_documentAttributeVideo.flags = i3 | 20;
                        tL_documentAttributeVideo.video_start_ts = (r13 - (cdbVar.Z * cdbVar.h0)) / 1000.0d;
                    }
                    ArrayList arrayList6 = cdbVar.U0;
                    if (arrayList6 != null && (!arrayList6.isEmpty() || ((arrayList = cdbVar.V0) != null && !arrayList.isEmpty()))) {
                        tL_inputMediaUploadedDocument.flags |= 1;
                        ArrayList<TLRPC.InputDocument> arrayList7 = new ArrayList<>(cdbVar.U0);
                        tL_inputMediaUploadedDocument.stickers = arrayList7;
                        ArrayList arrayList8 = cdbVar.V0;
                        if (arrayList8 != null) {
                            arrayList7.addAll(arrayList8);
                        }
                        tL_inputMediaUploadedDocument.attributes.add(new TLRPC.TL_documentAttributeHasStickers());
                    }
                    tL_inputMediaUploadedDocument.nosound_video = cdbVar.y == null && (cdbVar.Y || !cdbVar.K);
                    tL_inputMediaUploadedDocument.mime_type = "video/mp4";
                    inputMedia = tL_inputMediaUploadedDocument;
                }
            }
            int f = (!bgc.h(i).p() ? fg7.s1(i).l4.s1 : fg7.s1(i).l4.r1).f();
            long j = cdbVar.J0;
            long j2 = this.K;
            if (this.b) {
                if (j != 0) {
                    TL_bots.addPreviewMedia addpreviewmedia = new TL_bots.addPreviewMedia();
                    addpreviewmedia.bot = fg7.s1(i).o1(cdbVar.J0);
                    addpreviewmedia.media = inputMedia;
                    addpreviewmedia.lang_code = cdbVar.K0;
                    tL_stories_sendStory2 = addpreviewmedia;
                } else {
                    TL_stories.TL_stories_sendStory tL_stories_sendStory3 = new TL_stories.TL_stories_sendStory();
                    tL_stories_sendStory3.random_id = this.a;
                    tL_stories_sendStory3.peer = fg7.s1(i).j1(j2);
                    tL_stories_sendStory3.media = inputMedia;
                    tL_stories_sendStory3.privacy_rules.addAll(arrayList2);
                    tL_stories_sendStory3.pinned = cdbVar.G0;
                    tL_stories_sendStory3.noforwards = !cdbVar.H0;
                    tL_stories_sendStory3.albums = cdbVar.w0 != null ? new ArrayList<>(cdbVar.w0) : null;
                    TLRPC.InputDocument inputDocument = cdbVar.z;
                    if (inputDocument != null) {
                        tL_stories_sendStory3.flags |= 512;
                        tL_stories_sendStory3.music = inputDocument;
                    }
                    CharSequence charSequence2 = cdbVar.C0;
                    if (charSequence2 != null) {
                        tL_stories_sendStory3.flags |= 3;
                        CharSequence[] charSequenceArr = {charSequence2};
                        if (charSequence2.length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        if (fg7.s1(i).l5()) {
                            tL_stories_sendStory3.entities = ov6.d0(i).Y(charSequenceArr, true, true);
                        } else {
                            tL_stories_sendStory3.entities.clear();
                        }
                        if (charSequenceArr[0].length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        tL_stories_sendStory3.caption = charSequenceArr[0].toString();
                    }
                    if (cdbVar.n) {
                        tL_stories_sendStory3.flags |= 64;
                        tL_stories_sendStory3.fwd_from_id = fg7.s1(i).m1(cdbVar.q);
                        tL_stories_sendStory3.fwd_from_story = cdbVar.r;
                        tL_stories_sendStory3.fwd_modified = !z;
                    }
                    int i4 = cdbVar.I0;
                    if (i4 == Integer.MAX_VALUE) {
                        tL_stories_sendStory3.pinned = true;
                    } else {
                        tL_stories_sendStory3.flags |= 8;
                        tL_stories_sendStory3.period = i4;
                    }
                    tL_stories_sendStory = tL_stories_sendStory3;
                    if (cdbVar.T0 != null) {
                        for (int i5 = 0; i5 < cdbVar.T0.size(); i5++) {
                            TL_stories.MediaArea mediaArea = ((qjc) cdbVar.T0.get(i5)).N;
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
                editpreviewmedia.bot = fg7.s1(i).o1(cdbVar.J0);
                editpreviewmedia.media = cdbVar.L0;
                editpreviewmedia.new_media = inputMedia;
                editpreviewmedia.lang_code = cdbVar.K0;
                tL_stories_sendStory2 = editpreviewmedia;
            } else {
                TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
                tL_stories_editStory.id = cdbVar.f;
                tL_stories_editStory.peer = fg7.s1(i).j1(j2);
                tL_stories_editStory.flags |= 16;
                TLRPC.InputDocument inputDocument2 = cdbVar.z;
                if (inputDocument2 != null) {
                    tL_stories_editStory.music = inputDocument2;
                } else {
                    tL_stories_editStory.music = new TLRPC.TL_inputDocumentEmpty();
                }
                if (inputMedia != null && cdbVar.j) {
                    tL_stories_editStory.flags |= 1;
                    tL_stories_editStory.media = inputMedia;
                }
                if (cdbVar.k && (charSequence = cdbVar.C0) != null) {
                    tL_stories_editStory.flags |= 2;
                    CharSequence[] charSequenceArr2 = {charSequence};
                    if (charSequence.length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    if (fg7.s1(i).l5()) {
                        tL_stories_editStory.entities = ov6.d0(i).Y(charSequenceArr2, true, true);
                    } else {
                        tL_stories_editStory.entities.clear();
                    }
                    if (charSequenceArr2[0].length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    tL_stories_editStory.caption = charSequenceArr2[0].toString();
                }
                if (cdbVar.l) {
                    tL_stories_editStory.flags |= 4;
                    tL_stories_editStory.privacy_rules.addAll(arrayList2);
                }
                ArrayList arrayList9 = cdbVar.m;
                if (arrayList9 != null) {
                    tL_stories_editStory.media_areas.addAll(arrayList9);
                }
                if (cdbVar.T0 != null) {
                    for (int i6 = 0; i6 < cdbVar.T0.size(); i6++) {
                        TL_stories.MediaArea mediaArea2 = ((qjc) cdbVar.T0.get(i6)).N;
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
            zab zabVar = new zab(this, b);
            boolean z2 = r11.a;
            this.x = ConnectionsManager.getInstance(i).sendRequest(tL_stories_sendStory2, zabVar, 64);
        }
        tL_inputMediaPhoto = null;
        z = false;
        TLRPC.InputMedia inputMedia2 = tL_inputMediaPhoto;
        inputMedia2 = tL_inputMediaPhoto;
        if (tL_inputMediaPhoto == null) {
            if (cdbVar.D()) {
            }
        }
        int f2 = (!bgc.h(i).p() ? fg7.s1(i).l4.s1 : fg7.s1(i).l4.r1).f();
        long j3 = cdbVar.J0;
        long j22 = this.K;
        if (this.b) {
        }
        zab zabVar2 = new zab(this, b);
        boolean z22 = r11.a;
        this.x = ConnectionsManager.getInstance(i).sendRequest(tL_stories_sendStory2, zabVar2, 64);
    }

    public final void d() {
        cdb cdbVar = this.c;
        if (cdbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = fg7.s5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((cdbVar.g || (cdbVar.n && cdbVar.t != null)) && !cdbVar.j && cdbVar.o0 == null) {
            c(null);
            return;
        }
        web webVar = this.c.E0;
        byte b = 1;
        this.H = webVar != null && webVar.a == 1;
        nr7.f(this.N.a).a(this, nr7.U1);
        nr7.f(this.N.a).a(this, nr7.V1);
        nr7.f(this.N.a).a(this, nr7.W1);
        nr7.f(this.N.a).a(this, nr7.c2);
        nr7.f(this.N.a).a(this, nr7.a2);
        nr7.f(this.N.a).a(this, nr7.b2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = cdb.w(this.N.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.F = new a87(this.N.a, tL_message, null, false, false);
            this.c.s(new bbb(this, b));
        } else {
            File w = cdb.w(this.N.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.c(new y1b(this, w, (byte) 15));
        }
        Intent intent = new Intent(a.b, (Class<?>) StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.N.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            ae4.g(th, true);
        }
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dbb dbbVar = this.N;
        int i3 = dbbVar.a;
        if (i == nr7.a2) {
            if (objArr[0] == this.F) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = nr7.b2;
        int i5 = nr7.D5;
        if (i == i4) {
            if (objArr[0] == this.F) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                nr7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * this.E >= 1000.0f) {
                    this.y = longValue;
                }
                vd4.H(i3).o(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 <= 0 || this.y >= 0) {
                    return;
                }
                this.y = longValue2;
                return;
            }
            return;
        }
        if (i == nr7.c2) {
            if (objArr[0] == this.F) {
                if (!this.b) {
                    cdb cdbVar = this.c;
                    cdbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    cdbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.J = true;
                    this.I = true;
                    dbbVar.w.d(cdbVar);
                }
                b();
                return;
            }
            return;
        }
        if (i == nr7.U1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 == null || !str2.equals(str3)) {
                return;
            }
            c((TLRPC.InputFile) objArr[1]);
            return;
        }
        if (i == nr7.V1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 == null || !str4.equals(str5)) {
                return;
            }
            nr7.e().k(nr7.S4, 1, ve6.M0(2131744098, null));
            b();
            return;
        }
        if (i == nr7.W1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue());
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            nr7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        cdb cdbVar = this.c;
        cdbVar.getClass();
        vd4 H = vd4.H(this.N.a);
        String str = this.e;
        boolean z = !cdbVar.K;
        if (this.s) {
            sjc sjcVar = this.G;
            r6 = Math.max(1, (int) (sjcVar != null ? sjcVar.q : 0L));
        }
        H.i0(str, false, z, r6, cdbVar.K ? 33554432 : 16777216, true);
    }
}
