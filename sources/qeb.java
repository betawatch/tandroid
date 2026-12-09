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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class qeb implements zu7 {
    public long E;
    public pa7 F;
    public gnc G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final long K;
    public pa7 L;
    public TL_bots.botPreviewMedia M;
    public final /* synthetic */ reb N;
    public final boolean b;
    public final pgb c;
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

    public qeb(reb rebVar, pgb pgbVar) {
        this.N = rebVar;
        this.c = pgbVar;
        this.b = pgbVar.g;
        File file = pgbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = pgbVar.w;
        this.I = z;
        this.J = z;
        long j = pgbVar.J0;
        if (j != 0) {
            this.K = j;
            return;
        }
        if (pgbVar.g) {
            this.K = pgbVar.e;
            return;
        }
        TLRPC.InputPeer inputPeer = pgbVar.v0;
        if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
            this.K = njc.h(rebVar.a).n;
        } else {
            this.K = gi3.m(inputPeer);
        }
    }

    public final void a() {
        reb rebVar = this.N;
        int i = rebVar.a;
        boolean z = this.J;
        pgb pgbVar = this.c;
        if (z) {
            rebVar.w.b(pgbVar);
            ((ArrayList) rebVar.b.f(this.K)).remove(this);
        }
        this.w = true;
        if (pgbVar.D()) {
            MediaController.z().d(this.F);
        }
        hf4.H(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        ss0 ss0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        ss0 ss0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        reb rebVar = this.N;
        int i = rebVar.a;
        dv7.f(i).n(this, dv7.W1);
        dv7.f(i).n(this, dv7.X1);
        dv7.f(i).n(this, dv7.Y1);
        dv7.f(i).n(this, dv7.e2);
        dv7.f(i).n(this, dv7.c2);
        dv7.f(i).n(this, dv7.d2);
        boolean z = this.J;
        long j = this.K;
        if (!z && (arrayList = (ArrayList) rebVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) rebVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                rebVar.d = 0;
            } else {
                rebVar.d++;
            }
        }
        boolean z2 = this.b;
        pgb pgbVar = this.c;
        if (z2 && (hashMap = (HashMap) rebVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(pgbVar.f));
        }
        if (this.M != null) {
            keb z3 = rebVar.z(4, -1, this.K, false);
            if (pgbVar == null || !pgbVar.g) {
                if (z3 instanceof eeb) {
                    ((eeb) z3).I(this.M);
                }
                String str = pgbVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia = this.M;
                LongSparseArray longSparseArray5 = ss0.G;
                if (longSparseArray5 != null && (longSparseArray2 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    eeb eebVar = (eeb) longSparseArray2.get(j);
                    int i2 = eebVar.c;
                    ArrayList arrayList3 = eebVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(eebVar.E, str)) {
                            eebVar.I(botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            heb hebVar = eebVar.q;
                            bm.r(hebVar);
                            bm.f3(hebVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = ss0.F;
                if (longSparseArray6 != null && (longSparseArray = (LongSparseArray) longSparseArray6.get(i)) != null && (ss0Var = (ss0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList4 = ss0Var.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        eeb eebVar2 = (eeb) arrayList4.get(i3);
                        if (eebVar2.c == i && TextUtils.equals(eebVar2.E, str)) {
                            eebVar2.I(botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof eeb) {
                    ((eeb) z3).G(pgbVar.L0, this.M);
                }
                String str2 = pgbVar.K0;
                TLRPC.InputMedia inputMedia = pgbVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.M;
                LongSparseArray longSparseArray7 = ss0.G;
                if (longSparseArray7 != null && (longSparseArray4 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    eeb eebVar3 = (eeb) longSparseArray4.get(j);
                    int i4 = eebVar3.c;
                    ArrayList arrayList5 = eebVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(eebVar3.E, str2)) {
                            eebVar3.G(inputMedia, botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            heb hebVar2 = eebVar3.q;
                            bm.r(hebVar2);
                            bm.f3(hebVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = ss0.F;
                if (longSparseArray8 != null && (longSparseArray3 = (LongSparseArray) longSparseArray8.get(i)) != null && (ss0Var2 = (ss0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList6 = ss0Var2.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        eeb eebVar4 = (eeb) arrayList6.get(i5);
                        if (eebVar4.c == i && TextUtils.equals(eebVar4.E, str2)) {
                            eebVar4.G(inputMedia, botpreviewmedia2);
                        }
                    }
                }
            }
            this.M = null;
        }
        dv7.f(i).k(dv7.A5, new Object[0]);
        if (pgbVar != null && !pgbVar.h && !this.d) {
            pgbVar.i(false);
            this.d = true;
        }
        dv7.e().k(dv7.G5, this.e);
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
        pgb pgbVar = this.c;
        pgbVar.getClass();
        ArrayList arrayList2 = pgbVar.F0;
        byte b = 0;
        if (pgbVar.n && !pgbVar.j && (messageMedia = pgbVar.t) != null) {
            if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                TLRPC.MessageMedia messageMedia2 = pgbVar.t;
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
                TLRPC.Photo photo = pgbVar.t.photo;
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
                if (pgbVar.D()) {
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.file = inputFile;
                    MimeTypeMap singleton = MimeTypeMap.getSingleton();
                    int lastIndexOf = this.e.lastIndexOf(46);
                    tL_inputMediaUploadedPhoto.mime_type = singleton.getMimeTypeFromExtension(lastIndexOf != -1 ? this.e.substring(lastIndexOf + 1).toLowerCase() : "txt");
                    ArrayList arrayList3 = pgbVar.U0;
                    inputMedia = tL_inputMediaUploadedPhoto;
                    if (arrayList3 != null) {
                        if (arrayList3.isEmpty()) {
                            ArrayList arrayList4 = pgbVar.V0;
                            inputMedia = tL_inputMediaUploadedPhoto;
                            if (arrayList4 != null) {
                                inputMedia = tL_inputMediaUploadedPhoto;
                            }
                        }
                        tL_inputMediaUploadedPhoto.flags |= 1;
                        ArrayList arrayList5 = pgbVar.V0;
                        if (arrayList5 != null) {
                            tL_inputMediaUploadedPhoto.stickers.addAll(arrayList5);
                        }
                        tL_inputMediaUploadedPhoto.stickers = new ArrayList<>(pgbVar.U0);
                        inputMedia = tL_inputMediaUploadedPhoto;
                    }
                } else {
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_inputMediaUploadedDocument.file = inputFile;
                    TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                    if (pgbVar.c0 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= pgbVar.c0.attributes.size()) {
                                break;
                            }
                            if (pgbVar.c0.attributes.get(i2) instanceof TLRPC.TL_documentAttributeVideo) {
                                tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) pgbVar.c0.attributes.get(i2);
                                break;
                            }
                            i2++;
                        }
                    } else {
                        qfa.w(this.e, tL_documentAttributeVideo, null);
                    }
                    tL_inputMediaUploadedDocument.attributes.add(tL_documentAttributeVideo);
                    tL_documentAttributeVideo.supports_streaming = true;
                    int i3 = tL_documentAttributeVideo.flags;
                    tL_documentAttributeVideo.flags = i3 | 4;
                    tL_documentAttributeVideo.preload_prefix_size = (int) this.y;
                    if (pgbVar.e0 >= 0) {
                        tL_documentAttributeVideo.flags = i3 | 20;
                        tL_documentAttributeVideo.video_start_ts = (r13 - (pgbVar.Z * pgbVar.h0)) / 1000.0d;
                    }
                    ArrayList arrayList6 = pgbVar.U0;
                    if (arrayList6 != null && (!arrayList6.isEmpty() || ((arrayList = pgbVar.V0) != null && !arrayList.isEmpty()))) {
                        tL_inputMediaUploadedDocument.flags |= 1;
                        ArrayList<TLRPC.InputDocument> arrayList7 = new ArrayList<>(pgbVar.U0);
                        tL_inputMediaUploadedDocument.stickers = arrayList7;
                        ArrayList arrayList8 = pgbVar.V0;
                        if (arrayList8 != null) {
                            arrayList7.addAll(arrayList8);
                        }
                        tL_inputMediaUploadedDocument.attributes.add(new TLRPC.TL_documentAttributeHasStickers());
                    }
                    tL_inputMediaUploadedDocument.nosound_video = pgbVar.y == null && (pgbVar.Y || !pgbVar.K);
                    tL_inputMediaUploadedDocument.mime_type = "video/mp4";
                    inputMedia = tL_inputMediaUploadedDocument;
                }
            }
            int f = (!njc.h(i).p() ? xi7.s1(i).n4.u1 : xi7.s1(i).n4.t1).f();
            long j = pgbVar.J0;
            long j2 = this.K;
            if (this.b) {
                if (j != 0) {
                    TL_bots.addPreviewMedia addpreviewmedia = new TL_bots.addPreviewMedia();
                    addpreviewmedia.bot = xi7.s1(i).o1(pgbVar.J0);
                    addpreviewmedia.media = inputMedia;
                    addpreviewmedia.lang_code = pgbVar.K0;
                    tL_stories_sendStory2 = addpreviewmedia;
                } else {
                    TL_stories.TL_stories_sendStory tL_stories_sendStory3 = new TL_stories.TL_stories_sendStory();
                    tL_stories_sendStory3.random_id = this.a;
                    tL_stories_sendStory3.peer = xi7.s1(i).j1(j2);
                    tL_stories_sendStory3.media = inputMedia;
                    tL_stories_sendStory3.privacy_rules.addAll(arrayList2);
                    tL_stories_sendStory3.pinned = pgbVar.G0;
                    tL_stories_sendStory3.noforwards = !pgbVar.H0;
                    tL_stories_sendStory3.albums = pgbVar.w0 != null ? new ArrayList<>(pgbVar.w0) : null;
                    TLRPC.InputDocument inputDocument = pgbVar.z;
                    if (inputDocument != null) {
                        tL_stories_sendStory3.flags |= 512;
                        tL_stories_sendStory3.music = inputDocument;
                    }
                    CharSequence charSequence2 = pgbVar.C0;
                    if (charSequence2 != null) {
                        tL_stories_sendStory3.flags |= 3;
                        CharSequence[] charSequenceArr = {charSequence2};
                        if (charSequence2.length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        if (xi7.s1(i).m5()) {
                            tL_stories_sendStory3.entities = dy6.d0(i).Y(charSequenceArr, true, true);
                        } else {
                            tL_stories_sendStory3.entities.clear();
                        }
                        if (charSequenceArr[0].length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        tL_stories_sendStory3.caption = charSequenceArr[0].toString();
                    }
                    if (pgbVar.n) {
                        tL_stories_sendStory3.flags |= 64;
                        tL_stories_sendStory3.fwd_from_id = xi7.s1(i).m1(pgbVar.q);
                        tL_stories_sendStory3.fwd_from_story = pgbVar.r;
                        tL_stories_sendStory3.fwd_modified = !z;
                    }
                    int i4 = pgbVar.I0;
                    if (i4 == Integer.MAX_VALUE) {
                        tL_stories_sendStory3.pinned = true;
                    } else {
                        tL_stories_sendStory3.flags |= 8;
                        tL_stories_sendStory3.period = i4;
                    }
                    tL_stories_sendStory = tL_stories_sendStory3;
                    if (pgbVar.T0 != null) {
                        for (int i5 = 0; i5 < pgbVar.T0.size(); i5++) {
                            TL_stories.MediaArea mediaArea = ((enc) pgbVar.T0.get(i5)).N;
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
                editpreviewmedia.bot = xi7.s1(i).o1(pgbVar.J0);
                editpreviewmedia.media = pgbVar.L0;
                editpreviewmedia.new_media = inputMedia;
                editpreviewmedia.lang_code = pgbVar.K0;
                tL_stories_sendStory2 = editpreviewmedia;
            } else {
                TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
                tL_stories_editStory.id = pgbVar.f;
                tL_stories_editStory.peer = xi7.s1(i).j1(j2);
                tL_stories_editStory.flags |= 16;
                TLRPC.InputDocument inputDocument2 = pgbVar.z;
                if (inputDocument2 != null) {
                    tL_stories_editStory.music = inputDocument2;
                } else {
                    tL_stories_editStory.music = new TLRPC.TL_inputDocumentEmpty();
                }
                if (inputMedia != null && pgbVar.j) {
                    tL_stories_editStory.flags |= 1;
                    tL_stories_editStory.media = inputMedia;
                }
                if (pgbVar.k && (charSequence = pgbVar.C0) != null) {
                    tL_stories_editStory.flags |= 2;
                    CharSequence[] charSequenceArr2 = {charSequence};
                    if (charSequence.length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    if (xi7.s1(i).m5()) {
                        tL_stories_editStory.entities = dy6.d0(i).Y(charSequenceArr2, true, true);
                    } else {
                        tL_stories_editStory.entities.clear();
                    }
                    if (charSequenceArr2[0].length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    tL_stories_editStory.caption = charSequenceArr2[0].toString();
                }
                if (pgbVar.l) {
                    tL_stories_editStory.flags |= 4;
                    tL_stories_editStory.privacy_rules.addAll(arrayList2);
                }
                ArrayList arrayList9 = pgbVar.m;
                if (arrayList9 != null) {
                    tL_stories_editStory.media_areas.addAll(arrayList9);
                }
                if (pgbVar.T0 != null) {
                    for (int i6 = 0; i6 < pgbVar.T0.size(); i6++) {
                        TL_stories.MediaArea mediaArea2 = ((enc) pgbVar.T0.get(i6)).N;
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
            neb nebVar = new neb(this, b);
            boolean z2 = o21.a;
            this.x = ConnectionsManager.getInstance(i).sendRequest(tL_stories_sendStory2, nebVar, 64);
        }
        tL_inputMediaPhoto = null;
        z = false;
        TLRPC.InputMedia inputMedia2 = tL_inputMediaPhoto;
        inputMedia2 = tL_inputMediaPhoto;
        if (tL_inputMediaPhoto == null) {
            if (pgbVar.D()) {
            }
        }
        int f2 = (!njc.h(i).p() ? xi7.s1(i).n4.u1 : xi7.s1(i).n4.t1).f();
        long j3 = pgbVar.J0;
        long j22 = this.K;
        if (this.b) {
        }
        neb nebVar2 = new neb(this, b);
        boolean z22 = o21.a;
        this.x = ConnectionsManager.getInstance(i).sendRequest(tL_stories_sendStory2, nebVar2, 64);
    }

    public final void d() {
        pgb pgbVar = this.c;
        if (pgbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = xi7.w5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((pgbVar.g || (pgbVar.n && pgbVar.t != null)) && !pgbVar.j && pgbVar.o0 == null) {
            c(null);
            return;
        }
        iib iibVar = this.c.E0;
        byte b = 1;
        this.H = iibVar != null && iibVar.a == 1;
        dv7.f(this.N.a).a(this, dv7.W1);
        dv7.f(this.N.a).a(this, dv7.X1);
        dv7.f(this.N.a).a(this, dv7.Y1);
        dv7.f(this.N.a).a(this, dv7.e2);
        dv7.f(this.N.a).a(this, dv7.c2);
        dv7.f(this.N.a).a(this, dv7.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = pgb.w(this.N.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.F = new pa7(this.N.a, tL_message, null, false, false);
            this.c.s(new peb(this, b));
        } else {
            File w = pgb.w(this.N.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new xdb(this, w, (byte) 7));
        }
        Intent intent = new Intent(a.b, (Class<?>) StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.N.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            mf4.g(th, true);
        }
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        reb rebVar = this.N;
        int i3 = rebVar.a;
        if (i == dv7.c2) {
            if (objArr[0] == this.F) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = dv7.d2;
        int i5 = dv7.F5;
        if (i == i4) {
            if (objArr[0] == this.F) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                dv7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * this.E >= 1000.0f) {
                    this.y = longValue;
                }
                hf4.H(i3).o(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 <= 0 || this.y >= 0) {
                    return;
                }
                this.y = longValue2;
                return;
            }
            return;
        }
        if (i == dv7.e2) {
            if (objArr[0] == this.F) {
                if (!this.b) {
                    pgb pgbVar = this.c;
                    pgbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    pgbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.J = true;
                    this.I = true;
                    rebVar.w.d(pgbVar);
                }
                b();
                return;
            }
            return;
        }
        if (i == dv7.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 == null || !str2.equals(str3)) {
                return;
            }
            c((TLRPC.InputFile) objArr[1]);
            return;
        }
        if (i == dv7.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 == null || !str4.equals(str5)) {
                return;
            }
            dv7.e().k(dv7.U4, 1, kh6.M0(2131744039, null));
            b();
            return;
        }
        if (i == dv7.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue());
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            dv7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        pgb pgbVar = this.c;
        pgbVar.getClass();
        hf4 H = hf4.H(this.N.a);
        String str = this.e;
        boolean z = !pgbVar.K;
        if (this.s) {
            gnc gncVar = this.G;
            r6 = Math.max(1, (int) (gncVar != null ? gncVar.q : 0L));
        }
        H.i0(str, false, z, r6, pgbVar.K ? 33554432 : 16777216, true);
    }
}
