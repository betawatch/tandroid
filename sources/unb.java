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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class unb implements r18 {
    public long H;
    public ug7 I;
    public byc J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final long N;
    public ug7 O;
    public TL_bots.botPreviewMedia P;
    public final /* synthetic */ vnb Q;
    public final boolean b;
    public final aqb c;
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

    public unb(vnb vnbVar, aqb aqbVar) {
        this.Q = vnbVar;
        this.c = aqbVar;
        this.b = aqbVar.g;
        File file = aqbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = aqbVar.w;
        this.L = z;
        this.M = z;
        long j = aqbVar.J0;
        if (j != 0) {
            this.N = j;
            return;
        }
        if (aqbVar.g) {
            this.N = aqbVar.e;
            return;
        }
        TLRPC.InputPeer inputPeer = aqbVar.v0;
        if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
            this.N = ztc.h(vnbVar.a).n;
        } else {
            this.N = gl3.m(inputPeer);
        }
    }

    public final void a() {
        vnb vnbVar = this.Q;
        int i = vnbVar.a;
        boolean z = this.M;
        aqb aqbVar = this.c;
        if (z) {
            vnbVar.w.b(aqbVar);
            ((ArrayList) vnbVar.b.f(this.N)).remove(this);
        }
        this.w = true;
        if (aqbVar.D()) {
            MediaController.x().c(this.I);
        }
        kj4.H(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        ht0 ht0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        ht0 ht0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        vnb vnbVar = this.Q;
        int i = vnbVar.a;
        v18.f(i).n(this, v18.W1);
        v18.f(i).n(this, v18.X1);
        v18.f(i).n(this, v18.Y1);
        v18.f(i).n(this, v18.e2);
        v18.f(i).n(this, v18.c2);
        v18.f(i).n(this, v18.d2);
        boolean z = this.M;
        long j = this.N;
        if (!z && (arrayList = (ArrayList) vnbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) vnbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                vnbVar.d = 0;
            } else {
                vnbVar.d++;
            }
        }
        boolean z2 = this.b;
        aqb aqbVar = this.c;
        if (z2 && (hashMap = (HashMap) vnbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(aqbVar.f));
        }
        if (this.P != null) {
            onb z3 = vnbVar.z(4, -1, this.N, false);
            if (aqbVar == null || !aqbVar.g) {
                if (z3 instanceof inb) {
                    ((inb) z3).I(this.P);
                }
                String str = aqbVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia = this.P;
                LongSparseArray longSparseArray5 = ht0.J;
                if (longSparseArray5 != null && (longSparseArray2 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    inb inbVar = (inb) longSparseArray2.get(j);
                    int i2 = inbVar.c;
                    ArrayList arrayList3 = inbVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(inbVar.E, str)) {
                            inbVar.I(botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            lnb lnbVar = inbVar.q;
                            cm.r(lnbVar);
                            cm.f3(lnbVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = ht0.I;
                if (longSparseArray6 != null && (longSparseArray = (LongSparseArray) longSparseArray6.get(i)) != null && (ht0Var = (ht0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList4 = ht0Var.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        inb inbVar2 = (inb) arrayList4.get(i3);
                        if (inbVar2.c == i && TextUtils.equals(inbVar2.E, str)) {
                            inbVar2.I(botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof inb) {
                    ((inb) z3).G(aqbVar.L0, this.P);
                }
                String str2 = aqbVar.K0;
                TLRPC.InputMedia inputMedia = aqbVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.P;
                LongSparseArray longSparseArray7 = ht0.J;
                if (longSparseArray7 != null && (longSparseArray4 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    inb inbVar3 = (inb) longSparseArray4.get(j);
                    int i4 = inbVar3.c;
                    ArrayList arrayList5 = inbVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(inbVar3.E, str2)) {
                            inbVar3.G(inputMedia, botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            lnb lnbVar2 = inbVar3.q;
                            cm.r(lnbVar2);
                            cm.f3(lnbVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = ht0.I;
                if (longSparseArray8 != null && (longSparseArray3 = (LongSparseArray) longSparseArray8.get(i)) != null && (ht0Var2 = (ht0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList6 = ht0Var2.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        inb inbVar4 = (inb) arrayList6.get(i5);
                        if (inbVar4.c == i && TextUtils.equals(inbVar4.E, str2)) {
                            inbVar4.G(inputMedia, botpreviewmedia2);
                        }
                    }
                }
            }
            this.P = null;
        }
        v18.f(i).k(v18.A5, new Object[0]);
        if (aqbVar != null && !aqbVar.h && !this.d) {
            aqbVar.i(false);
            this.d = true;
        }
        v18.e().k(v18.G5, this.e);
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
        int i = this.Q.a;
        if (this.w) {
            return;
        }
        aqb aqbVar = this.c;
        aqbVar.getClass();
        ArrayList arrayList2 = aqbVar.F0;
        byte b = 0;
        if (aqbVar.n && !aqbVar.j && (messageMedia = aqbVar.t) != null) {
            if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                TLRPC.MessageMedia messageMedia2 = aqbVar.t;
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
                TLRPC.Photo photo = aqbVar.t.photo;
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
                if (aqbVar.D()) {
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.file = inputFile;
                    MimeTypeMap singleton = MimeTypeMap.getSingleton();
                    int lastIndexOf = this.e.lastIndexOf(46);
                    tL_inputMediaUploadedPhoto.mime_type = singleton.getMimeTypeFromExtension(lastIndexOf != -1 ? this.e.substring(lastIndexOf + 1).toLowerCase() : "txt");
                    ArrayList arrayList3 = aqbVar.U0;
                    inputMedia = tL_inputMediaUploadedPhoto;
                    if (arrayList3 != null) {
                        if (arrayList3.isEmpty()) {
                            ArrayList arrayList4 = aqbVar.V0;
                            inputMedia = tL_inputMediaUploadedPhoto;
                            if (arrayList4 != null) {
                                inputMedia = tL_inputMediaUploadedPhoto;
                            }
                        }
                        tL_inputMediaUploadedPhoto.flags |= 1;
                        ArrayList arrayList5 = aqbVar.V0;
                        if (arrayList5 != null) {
                            tL_inputMediaUploadedPhoto.stickers.addAll(arrayList5);
                        }
                        tL_inputMediaUploadedPhoto.stickers = new ArrayList<>(aqbVar.U0);
                        inputMedia = tL_inputMediaUploadedPhoto;
                    }
                } else {
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_inputMediaUploadedDocument.file = inputFile;
                    TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                    if (aqbVar.c0 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= aqbVar.c0.attributes.size()) {
                                break;
                            }
                            if (aqbVar.c0.attributes.get(i2) instanceof TLRPC.TL_documentAttributeVideo) {
                                tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) aqbVar.c0.attributes.get(i2);
                                break;
                            }
                            i2++;
                        }
                    } else {
                        noa.w(this.e, tL_documentAttributeVideo, null);
                    }
                    tL_inputMediaUploadedDocument.attributes.add(tL_documentAttributeVideo);
                    tL_documentAttributeVideo.supports_streaming = true;
                    int i3 = tL_documentAttributeVideo.flags;
                    tL_documentAttributeVideo.flags = i3 | 4;
                    tL_documentAttributeVideo.preload_prefix_size = (int) this.y;
                    if (aqbVar.e0 >= 0) {
                        tL_documentAttributeVideo.flags = i3 | 20;
                        tL_documentAttributeVideo.video_start_ts = (r13 - (aqbVar.Z * aqbVar.h0)) / 1000.0d;
                    }
                    ArrayList arrayList6 = aqbVar.U0;
                    if (arrayList6 != null && (!arrayList6.isEmpty() || ((arrayList = aqbVar.V0) != null && !arrayList.isEmpty()))) {
                        tL_inputMediaUploadedDocument.flags |= 1;
                        ArrayList<TLRPC.InputDocument> arrayList7 = new ArrayList<>(aqbVar.U0);
                        tL_inputMediaUploadedDocument.stickers = arrayList7;
                        ArrayList arrayList8 = aqbVar.V0;
                        if (arrayList8 != null) {
                            arrayList7.addAll(arrayList8);
                        }
                        tL_inputMediaUploadedDocument.attributes.add(new TLRPC.TL_documentAttributeHasStickers());
                    }
                    tL_inputMediaUploadedDocument.nosound_video = aqbVar.y == null && (aqbVar.Y || !aqbVar.K);
                    tL_inputMediaUploadedDocument.mime_type = "video/mp4";
                    inputMedia = tL_inputMediaUploadedDocument;
                }
            }
            int f = (!ztc.h(i).p() ? ep7.s1(i).q4.t1 : ep7.s1(i).q4.s1).f();
            long j = aqbVar.J0;
            long j2 = this.N;
            if (this.b) {
                if (j != 0) {
                    TL_bots.addPreviewMedia addpreviewmedia = new TL_bots.addPreviewMedia();
                    addpreviewmedia.bot = ep7.s1(i).o1(aqbVar.J0);
                    addpreviewmedia.media = inputMedia;
                    addpreviewmedia.lang_code = aqbVar.K0;
                    tL_stories_sendStory2 = addpreviewmedia;
                } else {
                    TL_stories.TL_stories_sendStory tL_stories_sendStory3 = new TL_stories.TL_stories_sendStory();
                    tL_stories_sendStory3.random_id = this.a;
                    tL_stories_sendStory3.peer = ep7.s1(i).j1(j2);
                    tL_stories_sendStory3.media = inputMedia;
                    tL_stories_sendStory3.privacy_rules.addAll(arrayList2);
                    tL_stories_sendStory3.pinned = aqbVar.G0;
                    tL_stories_sendStory3.noforwards = !aqbVar.H0;
                    tL_stories_sendStory3.albums = aqbVar.w0 != null ? new ArrayList<>(aqbVar.w0) : null;
                    TLRPC.InputDocument inputDocument = aqbVar.z;
                    if (inputDocument != null) {
                        tL_stories_sendStory3.flags |= 512;
                        tL_stories_sendStory3.music = inputDocument;
                    }
                    CharSequence charSequence2 = aqbVar.C0;
                    if (charSequence2 != null) {
                        tL_stories_sendStory3.flags |= 3;
                        CharSequence[] charSequenceArr = {charSequence2};
                        if (charSequence2.length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        if (ep7.s1(i).m5()) {
                            tL_stories_sendStory3.entities = l47.d0(i).Y(charSequenceArr, true, true);
                        } else {
                            tL_stories_sendStory3.entities.clear();
                        }
                        if (charSequenceArr[0].length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        tL_stories_sendStory3.caption = charSequenceArr[0].toString();
                    }
                    if (aqbVar.n) {
                        tL_stories_sendStory3.flags |= 64;
                        tL_stories_sendStory3.fwd_from_id = ep7.s1(i).m1(aqbVar.q);
                        tL_stories_sendStory3.fwd_from_story = aqbVar.r;
                        tL_stories_sendStory3.fwd_modified = !z;
                    }
                    int i4 = aqbVar.I0;
                    if (i4 == Integer.MAX_VALUE) {
                        tL_stories_sendStory3.pinned = true;
                    } else {
                        tL_stories_sendStory3.flags |= 8;
                        tL_stories_sendStory3.period = i4;
                    }
                    tL_stories_sendStory = tL_stories_sendStory3;
                    if (aqbVar.T0 != null) {
                        for (int i5 = 0; i5 < aqbVar.T0.size(); i5++) {
                            TL_stories.MediaArea mediaArea = ((zxc) aqbVar.T0.get(i5)).N;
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
                editpreviewmedia.bot = ep7.s1(i).o1(aqbVar.J0);
                editpreviewmedia.media = aqbVar.L0;
                editpreviewmedia.new_media = inputMedia;
                editpreviewmedia.lang_code = aqbVar.K0;
                tL_stories_sendStory2 = editpreviewmedia;
            } else {
                TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
                tL_stories_editStory.id = aqbVar.f;
                tL_stories_editStory.peer = ep7.s1(i).j1(j2);
                tL_stories_editStory.flags |= 16;
                TLRPC.InputDocument inputDocument2 = aqbVar.z;
                if (inputDocument2 != null) {
                    tL_stories_editStory.music = inputDocument2;
                } else {
                    tL_stories_editStory.music = new TLRPC.TL_inputDocumentEmpty();
                }
                if (inputMedia != null && aqbVar.j) {
                    tL_stories_editStory.flags |= 1;
                    tL_stories_editStory.media = inputMedia;
                }
                if (aqbVar.k && (charSequence = aqbVar.C0) != null) {
                    tL_stories_editStory.flags |= 2;
                    CharSequence[] charSequenceArr2 = {charSequence};
                    if (charSequence.length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    if (ep7.s1(i).m5()) {
                        tL_stories_editStory.entities = l47.d0(i).Y(charSequenceArr2, true, true);
                    } else {
                        tL_stories_editStory.entities.clear();
                    }
                    if (charSequenceArr2[0].length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    tL_stories_editStory.caption = charSequenceArr2[0].toString();
                }
                if (aqbVar.l) {
                    tL_stories_editStory.flags |= 4;
                    tL_stories_editStory.privacy_rules.addAll(arrayList2);
                }
                ArrayList arrayList9 = aqbVar.m;
                if (arrayList9 != null) {
                    tL_stories_editStory.media_areas.addAll(arrayList9);
                }
                if (aqbVar.T0 != null) {
                    for (int i6 = 0; i6 < aqbVar.T0.size(); i6++) {
                        TL_stories.MediaArea mediaArea2 = ((zxc) aqbVar.T0.get(i6)).N;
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
            rnb rnbVar = new rnb(this, b);
            boolean z2 = g31.a;
            this.x = ConnectionsManager.getInstance(i).sendRequest(tL_stories_sendStory2, rnbVar, 64);
        }
        tL_inputMediaPhoto = null;
        z = false;
        TLRPC.InputMedia inputMedia2 = tL_inputMediaPhoto;
        inputMedia2 = tL_inputMediaPhoto;
        if (tL_inputMediaPhoto == null) {
            if (aqbVar.D()) {
            }
        }
        int f2 = (!ztc.h(i).p() ? ep7.s1(i).q4.t1 : ep7.s1(i).q4.s1).f();
        long j3 = aqbVar.J0;
        long j22 = this.N;
        if (this.b) {
        }
        rnb rnbVar2 = new rnb(this, b);
        boolean z22 = g31.a;
        this.x = ConnectionsManager.getInstance(i).sendRequest(tL_stories_sendStory2, rnbVar2, 64);
    }

    public final void d() {
        aqb aqbVar = this.c;
        if (aqbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = ep7.z5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((aqbVar.g || (aqbVar.n && aqbVar.t != null)) && !aqbVar.j && aqbVar.o0 == null) {
            c(null);
            return;
        }
        srb srbVar = this.c.E0;
        byte b = 1;
        this.K = srbVar != null && srbVar.a == 1;
        v18.f(this.Q.a).a(this, v18.W1);
        v18.f(this.Q.a).a(this, v18.X1);
        v18.f(this.Q.a).a(this, v18.Y1);
        v18.f(this.Q.a).a(this, v18.e2);
        v18.f(this.Q.a).a(this, v18.c2);
        v18.f(this.Q.a).a(this, v18.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = aqb.w(this.Q.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.I = new ug7(this.Q.a, tL_message, null, false, false);
            this.c.s(new tnb(this, b));
        } else {
            File w = aqb.w(this.Q.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new gab((Object) this, (Object) w, (byte) 23));
        }
        Intent intent = new Intent(a.b, (Class<?>) StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.Q.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            pj4.g(th, true);
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vnb vnbVar = this.Q;
        int i3 = vnbVar.a;
        if (i == v18.c2) {
            if (objArr[0] == this.I) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = v18.d2;
        int i5 = v18.F5;
        if (i == i4) {
            if (objArr[0] == this.I) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                v18.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * this.H >= 1000.0f) {
                    this.y = longValue;
                }
                kj4.H(i3).o(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 <= 0 || this.y >= 0) {
                    return;
                }
                this.y = longValue2;
                return;
            }
            return;
        }
        if (i == v18.e2) {
            if (objArr[0] == this.I) {
                if (!this.b) {
                    aqb aqbVar = this.c;
                    aqbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    aqbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.M = true;
                    this.L = true;
                    vnbVar.w.d(aqbVar);
                }
                b();
                return;
            }
            return;
        }
        if (i == v18.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 == null || !str2.equals(str3)) {
                return;
            }
            c((TLRPC.InputFile) objArr[1]);
            return;
        }
        if (i == v18.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 == null || !str4.equals(str5)) {
                return;
            }
            v18.e().k(v18.U4, 1, on6.M0(2131743973, null));
            b();
            return;
        }
        if (i == v18.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue());
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            v18.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        aqb aqbVar = this.c;
        aqbVar.getClass();
        kj4 H = kj4.H(this.Q.a);
        String str = this.e;
        boolean z = !aqbVar.K;
        if (this.s) {
            byc bycVar = this.J;
            r6 = Math.max(1, (int) (bycVar != null ? bycVar.q : 0L));
        }
        H.i0(str, false, z, r6, aqbVar.K ? 33554432 : 16777216, true);
    }
}
