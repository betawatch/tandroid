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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class dbb implements kr7 {
    public long E;
    public z77 F;
    public vjc G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final long K;
    public z77 L;
    public TL_bots.botPreviewMedia M;
    public final /* synthetic */ ebb N;
    public final boolean b;
    public final ddb c;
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

    public dbb(ebb ebbVar, ddb ddbVar) {
        this.N = ebbVar;
        this.c = ddbVar;
        this.b = ddbVar.g;
        File file = ddbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = ddbVar.w;
        this.I = z;
        this.J = z;
        long j = ddbVar.J0;
        if (j != 0) {
            this.K = j;
            return;
        }
        if (ddbVar.g) {
            this.K = ddbVar.e;
            return;
        }
        TLRPC.InputPeer inputPeer = ddbVar.v0;
        if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
            this.K = dgc.h(ebbVar.a).n;
        } else {
            this.K = bh3.m(inputPeer);
        }
    }

    public final void a() {
        ebb ebbVar = this.N;
        int i = ebbVar.a;
        boolean z = this.J;
        ddb ddbVar = this.c;
        if (z) {
            ebbVar.w.b(ddbVar);
            ((ArrayList) ebbVar.b.f(this.K)).remove(this);
        }
        this.w = true;
        if (ddbVar.D()) {
            MediaController.z().d(this.F);
        }
        ud4.H(i).b(this.e, false);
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
        ebb ebbVar = this.N;
        int i = ebbVar.a;
        or7.f(i).n(this, or7.U1);
        or7.f(i).n(this, or7.V1);
        or7.f(i).n(this, or7.W1);
        or7.f(i).n(this, or7.c2);
        or7.f(i).n(this, or7.a2);
        or7.f(i).n(this, or7.b2);
        boolean z = this.J;
        long j = this.K;
        if (!z && (arrayList = (ArrayList) ebbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) ebbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                ebbVar.d = 0;
            } else {
                ebbVar.d++;
            }
        }
        boolean z2 = this.b;
        ddb ddbVar = this.c;
        if (z2 && (hashMap = (HashMap) ebbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(ddbVar.f));
        }
        if (this.M != null) {
            xab z3 = ebbVar.z(4, -1, this.K, false);
            if (ddbVar == null || !ddbVar.g) {
                if (z3 instanceof rab) {
                    ((rab) z3).I(this.M);
                }
                String str = ddbVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia = this.M;
                LongSparseArray longSparseArray5 = vr0.G;
                if (longSparseArray5 != null && (longSparseArray2 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    rab rabVar = (rab) longSparseArray2.get(j);
                    int i2 = rabVar.c;
                    ArrayList arrayList3 = rabVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(rabVar.E, str)) {
                            rabVar.I(botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            uab uabVar = rabVar.q;
                            gl.r(uabVar);
                            gl.d3(uabVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = vr0.F;
                if (longSparseArray6 != null && (longSparseArray = (LongSparseArray) longSparseArray6.get(i)) != null && (vr0Var = (vr0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList4 = vr0Var.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        rab rabVar2 = (rab) arrayList4.get(i3);
                        if (rabVar2.c == i && TextUtils.equals(rabVar2.E, str)) {
                            rabVar2.I(botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof rab) {
                    ((rab) z3).G(ddbVar.L0, this.M);
                }
                String str2 = ddbVar.K0;
                TLRPC.InputMedia inputMedia = ddbVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.M;
                LongSparseArray longSparseArray7 = vr0.G;
                if (longSparseArray7 != null && (longSparseArray4 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    rab rabVar3 = (rab) longSparseArray4.get(j);
                    int i4 = rabVar3.c;
                    ArrayList arrayList5 = rabVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(rabVar3.E, str2)) {
                            rabVar3.G(inputMedia, botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            uab uabVar2 = rabVar3.q;
                            gl.r(uabVar2);
                            gl.d3(uabVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = vr0.F;
                if (longSparseArray8 != null && (longSparseArray3 = (LongSparseArray) longSparseArray8.get(i)) != null && (vr0Var2 = (vr0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList6 = vr0Var2.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        rab rabVar4 = (rab) arrayList6.get(i5);
                        if (rabVar4.c == i && TextUtils.equals(rabVar4.E, str2)) {
                            rabVar4.G(inputMedia, botpreviewmedia2);
                        }
                    }
                }
            }
            this.M = null;
        }
        or7.f(i).k(or7.y5, new Object[0]);
        if (ddbVar != null && !ddbVar.h && !this.d) {
            ddbVar.i(false);
            this.d = true;
        }
        or7.e().k(or7.E5, this.e);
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
        ddb ddbVar = this.c;
        ddbVar.getClass();
        ArrayList arrayList2 = ddbVar.F0;
        byte b = 0;
        if (ddbVar.n && !ddbVar.j && (messageMedia = ddbVar.t) != null) {
            if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                TLRPC.MessageMedia messageMedia2 = ddbVar.t;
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
                TLRPC.Photo photo = ddbVar.t.photo;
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
                if (ddbVar.D()) {
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.file = inputFile;
                    MimeTypeMap singleton = MimeTypeMap.getSingleton();
                    int lastIndexOf = this.e.lastIndexOf(46);
                    tL_inputMediaUploadedPhoto.mime_type = singleton.getMimeTypeFromExtension(lastIndexOf != -1 ? this.e.substring(lastIndexOf + 1).toLowerCase() : "txt");
                    ArrayList arrayList3 = ddbVar.U0;
                    inputMedia = tL_inputMediaUploadedPhoto;
                    if (arrayList3 != null) {
                        if (arrayList3.isEmpty()) {
                            ArrayList arrayList4 = ddbVar.V0;
                            inputMedia = tL_inputMediaUploadedPhoto;
                            if (arrayList4 != null) {
                                inputMedia = tL_inputMediaUploadedPhoto;
                            }
                        }
                        tL_inputMediaUploadedPhoto.flags |= 1;
                        ArrayList arrayList5 = ddbVar.V0;
                        if (arrayList5 != null) {
                            tL_inputMediaUploadedPhoto.stickers.addAll(arrayList5);
                        }
                        tL_inputMediaUploadedPhoto.stickers = new ArrayList<>(ddbVar.U0);
                        inputMedia = tL_inputMediaUploadedPhoto;
                    }
                } else {
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_inputMediaUploadedDocument.file = inputFile;
                    TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                    if (ddbVar.c0 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= ddbVar.c0.attributes.size()) {
                                break;
                            }
                            if (ddbVar.c0.attributes.get(i2) instanceof TLRPC.TL_documentAttributeVideo) {
                                tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) ddbVar.c0.attributes.get(i2);
                                break;
                            }
                            i2++;
                        }
                    } else {
                        oca.w(this.e, tL_documentAttributeVideo, null);
                    }
                    tL_inputMediaUploadedDocument.attributes.add(tL_documentAttributeVideo);
                    tL_documentAttributeVideo.supports_streaming = true;
                    int i3 = tL_documentAttributeVideo.flags;
                    tL_documentAttributeVideo.flags = i3 | 4;
                    tL_documentAttributeVideo.preload_prefix_size = (int) this.y;
                    if (ddbVar.e0 >= 0) {
                        tL_documentAttributeVideo.flags = i3 | 20;
                        tL_documentAttributeVideo.video_start_ts = (r13 - (ddbVar.Z * ddbVar.h0)) / 1000.0d;
                    }
                    ArrayList arrayList6 = ddbVar.U0;
                    if (arrayList6 != null && (!arrayList6.isEmpty() || ((arrayList = ddbVar.V0) != null && !arrayList.isEmpty()))) {
                        tL_inputMediaUploadedDocument.flags |= 1;
                        ArrayList<TLRPC.InputDocument> arrayList7 = new ArrayList<>(ddbVar.U0);
                        tL_inputMediaUploadedDocument.stickers = arrayList7;
                        ArrayList arrayList8 = ddbVar.V0;
                        if (arrayList8 != null) {
                            arrayList7.addAll(arrayList8);
                        }
                        tL_inputMediaUploadedDocument.attributes.add(new TLRPC.TL_documentAttributeHasStickers());
                    }
                    tL_inputMediaUploadedDocument.nosound_video = ddbVar.y == null && (ddbVar.Y || !ddbVar.K);
                    tL_inputMediaUploadedDocument.mime_type = "video/mp4";
                    inputMedia = tL_inputMediaUploadedDocument;
                }
            }
            int f = (!dgc.h(i).p() ? fg7.s1(i).l4.s1 : fg7.s1(i).l4.r1).f();
            long j = ddbVar.J0;
            long j2 = this.K;
            if (this.b) {
                if (j != 0) {
                    TL_bots.addPreviewMedia addpreviewmedia = new TL_bots.addPreviewMedia();
                    addpreviewmedia.bot = fg7.s1(i).o1(ddbVar.J0);
                    addpreviewmedia.media = inputMedia;
                    addpreviewmedia.lang_code = ddbVar.K0;
                    tL_stories_sendStory2 = addpreviewmedia;
                } else {
                    TL_stories.TL_stories_sendStory tL_stories_sendStory3 = new TL_stories.TL_stories_sendStory();
                    tL_stories_sendStory3.random_id = this.a;
                    tL_stories_sendStory3.peer = fg7.s1(i).j1(j2);
                    tL_stories_sendStory3.media = inputMedia;
                    tL_stories_sendStory3.privacy_rules.addAll(arrayList2);
                    tL_stories_sendStory3.pinned = ddbVar.G0;
                    tL_stories_sendStory3.noforwards = !ddbVar.H0;
                    tL_stories_sendStory3.albums = ddbVar.w0 != null ? new ArrayList<>(ddbVar.w0) : null;
                    TLRPC.InputDocument inputDocument = ddbVar.z;
                    if (inputDocument != null) {
                        tL_stories_sendStory3.flags |= 512;
                        tL_stories_sendStory3.music = inputDocument;
                    }
                    CharSequence charSequence2 = ddbVar.C0;
                    if (charSequence2 != null) {
                        tL_stories_sendStory3.flags |= 3;
                        CharSequence[] charSequenceArr = {charSequence2};
                        if (charSequence2.length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        if (fg7.s1(i).l5()) {
                            tL_stories_sendStory3.entities = nv6.d0(i).Y(charSequenceArr, true, true);
                        } else {
                            tL_stories_sendStory3.entities.clear();
                        }
                        if (charSequenceArr[0].length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        tL_stories_sendStory3.caption = charSequenceArr[0].toString();
                    }
                    if (ddbVar.n) {
                        tL_stories_sendStory3.flags |= 64;
                        tL_stories_sendStory3.fwd_from_id = fg7.s1(i).m1(ddbVar.q);
                        tL_stories_sendStory3.fwd_from_story = ddbVar.r;
                        tL_stories_sendStory3.fwd_modified = !z;
                    }
                    int i4 = ddbVar.I0;
                    if (i4 == Integer.MAX_VALUE) {
                        tL_stories_sendStory3.pinned = true;
                    } else {
                        tL_stories_sendStory3.flags |= 8;
                        tL_stories_sendStory3.period = i4;
                    }
                    tL_stories_sendStory = tL_stories_sendStory3;
                    if (ddbVar.T0 != null) {
                        for (int i5 = 0; i5 < ddbVar.T0.size(); i5++) {
                            TL_stories.MediaArea mediaArea = ((tjc) ddbVar.T0.get(i5)).N;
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
                editpreviewmedia.bot = fg7.s1(i).o1(ddbVar.J0);
                editpreviewmedia.media = ddbVar.L0;
                editpreviewmedia.new_media = inputMedia;
                editpreviewmedia.lang_code = ddbVar.K0;
                tL_stories_sendStory2 = editpreviewmedia;
            } else {
                TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
                tL_stories_editStory.id = ddbVar.f;
                tL_stories_editStory.peer = fg7.s1(i).j1(j2);
                tL_stories_editStory.flags |= 16;
                TLRPC.InputDocument inputDocument2 = ddbVar.z;
                if (inputDocument2 != null) {
                    tL_stories_editStory.music = inputDocument2;
                } else {
                    tL_stories_editStory.music = new TLRPC.TL_inputDocumentEmpty();
                }
                if (inputMedia != null && ddbVar.j) {
                    tL_stories_editStory.flags |= 1;
                    tL_stories_editStory.media = inputMedia;
                }
                if (ddbVar.k && (charSequence = ddbVar.C0) != null) {
                    tL_stories_editStory.flags |= 2;
                    CharSequence[] charSequenceArr2 = {charSequence};
                    if (charSequence.length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    if (fg7.s1(i).l5()) {
                        tL_stories_editStory.entities = nv6.d0(i).Y(charSequenceArr2, true, true);
                    } else {
                        tL_stories_editStory.entities.clear();
                    }
                    if (charSequenceArr2[0].length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    tL_stories_editStory.caption = charSequenceArr2[0].toString();
                }
                if (ddbVar.l) {
                    tL_stories_editStory.flags |= 4;
                    tL_stories_editStory.privacy_rules.addAll(arrayList2);
                }
                ArrayList arrayList9 = ddbVar.m;
                if (arrayList9 != null) {
                    tL_stories_editStory.media_areas.addAll(arrayList9);
                }
                if (ddbVar.T0 != null) {
                    for (int i6 = 0; i6 < ddbVar.T0.size(); i6++) {
                        TL_stories.MediaArea mediaArea2 = ((tjc) ddbVar.T0.get(i6)).N;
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
            abb abbVar = new abb(this, b);
            boolean z2 = r11.a;
            this.x = ConnectionsManager.getInstance(i).sendRequest(tL_stories_sendStory2, abbVar, 64);
        }
        tL_inputMediaPhoto = null;
        z = false;
        TLRPC.InputMedia inputMedia2 = tL_inputMediaPhoto;
        inputMedia2 = tL_inputMediaPhoto;
        if (tL_inputMediaPhoto == null) {
            if (ddbVar.D()) {
            }
        }
        int f2 = (!dgc.h(i).p() ? fg7.s1(i).l4.s1 : fg7.s1(i).l4.r1).f();
        long j3 = ddbVar.J0;
        long j22 = this.K;
        if (this.b) {
        }
        abb abbVar2 = new abb(this, b);
        boolean z22 = r11.a;
        this.x = ConnectionsManager.getInstance(i).sendRequest(tL_stories_sendStory2, abbVar2, 64);
    }

    public final void d() {
        ddb ddbVar = this.c;
        if (ddbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = fg7.s5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((ddbVar.g || (ddbVar.n && ddbVar.t != null)) && !ddbVar.j && ddbVar.o0 == null) {
            c(null);
            return;
        }
        xeb xebVar = this.c.E0;
        byte b = 1;
        this.H = xebVar != null && xebVar.a == 1;
        or7.f(this.N.a).a(this, or7.U1);
        or7.f(this.N.a).a(this, or7.V1);
        or7.f(this.N.a).a(this, or7.W1);
        or7.f(this.N.a).a(this, or7.c2);
        or7.f(this.N.a).a(this, or7.a2);
        or7.f(this.N.a).a(this, or7.b2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = ddb.w(this.N.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.F = new z77(this.N.a, tL_message, null, false, false);
            this.c.s(new cbb(this, b));
        } else {
            File w = ddb.w(this.N.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.c(new w1b((Object) this, (Object) w, (byte) 16));
        }
        Intent intent = new Intent(a.b, (Class<?>) StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.N.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            zd4.g(th, true);
        }
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ebb ebbVar = this.N;
        int i3 = ebbVar.a;
        if (i == or7.a2) {
            if (objArr[0] == this.F) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = or7.b2;
        int i5 = or7.D5;
        if (i == i4) {
            if (objArr[0] == this.F) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                or7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * this.E >= 1000.0f) {
                    this.y = longValue;
                }
                ud4.H(i3).o(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 <= 0 || this.y >= 0) {
                    return;
                }
                this.y = longValue2;
                return;
            }
            return;
        }
        if (i == or7.c2) {
            if (objArr[0] == this.F) {
                if (!this.b) {
                    ddb ddbVar = this.c;
                    ddbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    ddbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.J = true;
                    this.I = true;
                    ebbVar.w.d(ddbVar);
                }
                b();
                return;
            }
            return;
        }
        if (i == or7.U1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 == null || !str2.equals(str3)) {
                return;
            }
            c((TLRPC.InputFile) objArr[1]);
            return;
        }
        if (i == or7.V1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 == null || !str4.equals(str5)) {
                return;
            }
            or7.e().k(or7.S4, 1, ue6.M0(2131744096, null));
            b();
            return;
        }
        if (i == or7.W1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue());
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            or7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        ddb ddbVar = this.c;
        ddbVar.getClass();
        ud4 H = ud4.H(this.N.a);
        String str = this.e;
        boolean z = !ddbVar.K;
        if (this.s) {
            vjc vjcVar = this.G;
            r6 = Math.max(1, (int) (vjcVar != null ? vjcVar.q : 0L));
        }
        H.i0(str, false, z, r6, ddbVar.K ? 33554432 : 16777216, true);
    }
}
