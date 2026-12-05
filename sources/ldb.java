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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class ldb implements nt7 {
    public long E;
    public e97 F;
    public emc G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final long K;
    public e97 L;
    public TL_bots.botPreviewMedia M;
    public final /* synthetic */ mdb N;
    public final boolean b;
    public final lfb c;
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

    public ldb(mdb mdbVar, lfb lfbVar) {
        this.N = mdbVar;
        this.c = lfbVar;
        this.b = lfbVar.g;
        File file = lfbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = lfbVar.w;
        this.I = z;
        this.J = z;
        long j = lfbVar.J0;
        if (j != 0) {
            this.K = j;
            return;
        }
        if (lfbVar.g) {
            this.K = lfbVar.e;
            return;
        }
        TLRPC.InputPeer inputPeer = lfbVar.v0;
        if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
            this.K = nic.h(mdbVar.a).n;
        } else {
            this.K = uh3.m(inputPeer);
        }
    }

    public final void a() {
        mdb mdbVar = this.N;
        int i = mdbVar.a;
        boolean z = this.J;
        lfb lfbVar = this.c;
        if (z) {
            mdbVar.w.b(lfbVar);
            ((ArrayList) mdbVar.b.f(this.K)).remove(this);
        }
        this.w = true;
        if (lfbVar.D()) {
            MediaController.z().d(this.F);
        }
        ze4.H(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        is0 is0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        is0 is0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        mdb mdbVar = this.N;
        int i = mdbVar.a;
        rt7.f(i).n(this, rt7.W1);
        rt7.f(i).n(this, rt7.X1);
        rt7.f(i).n(this, rt7.Y1);
        rt7.f(i).n(this, rt7.e2);
        rt7.f(i).n(this, rt7.c2);
        rt7.f(i).n(this, rt7.d2);
        boolean z = this.J;
        long j = this.K;
        if (!z && (arrayList = (ArrayList) mdbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) mdbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                mdbVar.d = 0;
            } else {
                mdbVar.d++;
            }
        }
        boolean z2 = this.b;
        lfb lfbVar = this.c;
        if (z2 && (hashMap = (HashMap) mdbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(lfbVar.f));
        }
        if (this.M != null) {
            fdb z3 = mdbVar.z(4, -1, this.K, false);
            if (lfbVar == null || !lfbVar.g) {
                if (z3 instanceof zcb) {
                    ((zcb) z3).I(this.M);
                }
                String str = lfbVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia = this.M;
                LongSparseArray longSparseArray5 = is0.G;
                if (longSparseArray5 != null && (longSparseArray2 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    zcb zcbVar = (zcb) longSparseArray2.get(j);
                    int i2 = zcbVar.c;
                    ArrayList arrayList3 = zcbVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(zcbVar.E, str)) {
                            zcbVar.I(botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            cdb cdbVar = zcbVar.q;
                            pl.r(cdbVar);
                            pl.e3(cdbVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = is0.F;
                if (longSparseArray6 != null && (longSparseArray = (LongSparseArray) longSparseArray6.get(i)) != null && (is0Var = (is0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList4 = is0Var.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        zcb zcbVar2 = (zcb) arrayList4.get(i3);
                        if (zcbVar2.c == i && TextUtils.equals(zcbVar2.E, str)) {
                            zcbVar2.I(botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof zcb) {
                    ((zcb) z3).G(lfbVar.L0, this.M);
                }
                String str2 = lfbVar.K0;
                TLRPC.InputMedia inputMedia = lfbVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.M;
                LongSparseArray longSparseArray7 = is0.G;
                if (longSparseArray7 != null && (longSparseArray4 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    zcb zcbVar3 = (zcb) longSparseArray4.get(j);
                    int i4 = zcbVar3.c;
                    ArrayList arrayList5 = zcbVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(zcbVar3.E, str2)) {
                            zcbVar3.G(inputMedia, botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            cdb cdbVar2 = zcbVar3.q;
                            pl.r(cdbVar2);
                            pl.e3(cdbVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = is0.F;
                if (longSparseArray8 != null && (longSparseArray3 = (LongSparseArray) longSparseArray8.get(i)) != null && (is0Var2 = (is0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList6 = is0Var2.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        zcb zcbVar4 = (zcb) arrayList6.get(i5);
                        if (zcbVar4.c == i && TextUtils.equals(zcbVar4.E, str2)) {
                            zcbVar4.G(inputMedia, botpreviewmedia2);
                        }
                    }
                }
            }
            this.M = null;
        }
        rt7.f(i).k(rt7.A5, new Object[0]);
        if (lfbVar != null && !lfbVar.h && !this.d) {
            lfbVar.i(false);
            this.d = true;
        }
        rt7.e().k(rt7.G5, this.e);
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
        lfb lfbVar = this.c;
        lfbVar.getClass();
        ArrayList arrayList2 = lfbVar.F0;
        byte b = 0;
        if (lfbVar.n && !lfbVar.j && (messageMedia = lfbVar.t) != null) {
            if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                TLRPC.MessageMedia messageMedia2 = lfbVar.t;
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
                TLRPC.Photo photo = lfbVar.t.photo;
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
                if (lfbVar.D()) {
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.file = inputFile;
                    MimeTypeMap singleton = MimeTypeMap.getSingleton();
                    int lastIndexOf = this.e.lastIndexOf(46);
                    tL_inputMediaUploadedPhoto.mime_type = singleton.getMimeTypeFromExtension(lastIndexOf != -1 ? this.e.substring(lastIndexOf + 1).toLowerCase() : "txt");
                    ArrayList arrayList3 = lfbVar.U0;
                    inputMedia = tL_inputMediaUploadedPhoto;
                    if (arrayList3 != null) {
                        if (arrayList3.isEmpty()) {
                            ArrayList arrayList4 = lfbVar.V0;
                            inputMedia = tL_inputMediaUploadedPhoto;
                            if (arrayList4 != null) {
                                inputMedia = tL_inputMediaUploadedPhoto;
                            }
                        }
                        tL_inputMediaUploadedPhoto.flags |= 1;
                        ArrayList arrayList5 = lfbVar.V0;
                        if (arrayList5 != null) {
                            tL_inputMediaUploadedPhoto.stickers.addAll(arrayList5);
                        }
                        tL_inputMediaUploadedPhoto.stickers = new ArrayList<>(lfbVar.U0);
                        inputMedia = tL_inputMediaUploadedPhoto;
                    }
                } else {
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_inputMediaUploadedDocument.file = inputFile;
                    TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                    if (lfbVar.c0 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= lfbVar.c0.attributes.size()) {
                                break;
                            }
                            if (lfbVar.c0.attributes.get(i2) instanceof TLRPC.TL_documentAttributeVideo) {
                                tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) lfbVar.c0.attributes.get(i2);
                                break;
                            }
                            i2++;
                        }
                    } else {
                        kea.w(this.e, tL_documentAttributeVideo, null);
                    }
                    tL_inputMediaUploadedDocument.attributes.add(tL_documentAttributeVideo);
                    tL_documentAttributeVideo.supports_streaming = true;
                    int i3 = tL_documentAttributeVideo.flags;
                    tL_documentAttributeVideo.flags = i3 | 4;
                    tL_documentAttributeVideo.preload_prefix_size = (int) this.y;
                    if (lfbVar.e0 >= 0) {
                        tL_documentAttributeVideo.flags = i3 | 20;
                        tL_documentAttributeVideo.video_start_ts = (r13 - (lfbVar.Z * lfbVar.h0)) / 1000.0d;
                    }
                    ArrayList arrayList6 = lfbVar.U0;
                    if (arrayList6 != null && (!arrayList6.isEmpty() || ((arrayList = lfbVar.V0) != null && !arrayList.isEmpty()))) {
                        tL_inputMediaUploadedDocument.flags |= 1;
                        ArrayList<TLRPC.InputDocument> arrayList7 = new ArrayList<>(lfbVar.U0);
                        tL_inputMediaUploadedDocument.stickers = arrayList7;
                        ArrayList arrayList8 = lfbVar.V0;
                        if (arrayList8 != null) {
                            arrayList7.addAll(arrayList8);
                        }
                        tL_inputMediaUploadedDocument.attributes.add(new TLRPC.TL_documentAttributeHasStickers());
                    }
                    tL_inputMediaUploadedDocument.nosound_video = lfbVar.y == null && (lfbVar.Y || !lfbVar.K);
                    tL_inputMediaUploadedDocument.mime_type = "video/mp4";
                    inputMedia = tL_inputMediaUploadedDocument;
                }
            }
            int f = (!nic.h(i).p() ? kh7.s1(i).n4.u1 : kh7.s1(i).n4.t1).f();
            long j = lfbVar.J0;
            long j2 = this.K;
            if (this.b) {
                if (j != 0) {
                    TL_bots.addPreviewMedia addpreviewmedia = new TL_bots.addPreviewMedia();
                    addpreviewmedia.bot = kh7.s1(i).o1(lfbVar.J0);
                    addpreviewmedia.media = inputMedia;
                    addpreviewmedia.lang_code = lfbVar.K0;
                    tL_stories_sendStory2 = addpreviewmedia;
                } else {
                    TL_stories.TL_stories_sendStory tL_stories_sendStory3 = new TL_stories.TL_stories_sendStory();
                    tL_stories_sendStory3.random_id = this.a;
                    tL_stories_sendStory3.peer = kh7.s1(i).j1(j2);
                    tL_stories_sendStory3.media = inputMedia;
                    tL_stories_sendStory3.privacy_rules.addAll(arrayList2);
                    tL_stories_sendStory3.pinned = lfbVar.G0;
                    tL_stories_sendStory3.noforwards = !lfbVar.H0;
                    tL_stories_sendStory3.albums = lfbVar.w0 != null ? new ArrayList<>(lfbVar.w0) : null;
                    TLRPC.InputDocument inputDocument = lfbVar.z;
                    if (inputDocument != null) {
                        tL_stories_sendStory3.flags |= 512;
                        tL_stories_sendStory3.music = inputDocument;
                    }
                    CharSequence charSequence2 = lfbVar.C0;
                    if (charSequence2 != null) {
                        tL_stories_sendStory3.flags |= 3;
                        CharSequence[] charSequenceArr = {charSequence2};
                        if (charSequence2.length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        if (kh7.s1(i).m5()) {
                            tL_stories_sendStory3.entities = sw6.d0(i).Y(charSequenceArr, true, true);
                        } else {
                            tL_stories_sendStory3.entities.clear();
                        }
                        if (charSequenceArr[0].length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        tL_stories_sendStory3.caption = charSequenceArr[0].toString();
                    }
                    if (lfbVar.n) {
                        tL_stories_sendStory3.flags |= 64;
                        tL_stories_sendStory3.fwd_from_id = kh7.s1(i).m1(lfbVar.q);
                        tL_stories_sendStory3.fwd_from_story = lfbVar.r;
                        tL_stories_sendStory3.fwd_modified = !z;
                    }
                    int i4 = lfbVar.I0;
                    if (i4 == Integer.MAX_VALUE) {
                        tL_stories_sendStory3.pinned = true;
                    } else {
                        tL_stories_sendStory3.flags |= 8;
                        tL_stories_sendStory3.period = i4;
                    }
                    tL_stories_sendStory = tL_stories_sendStory3;
                    if (lfbVar.T0 != null) {
                        for (int i5 = 0; i5 < lfbVar.T0.size(); i5++) {
                            TL_stories.MediaArea mediaArea = ((cmc) lfbVar.T0.get(i5)).N;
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
                editpreviewmedia.bot = kh7.s1(i).o1(lfbVar.J0);
                editpreviewmedia.media = lfbVar.L0;
                editpreviewmedia.new_media = inputMedia;
                editpreviewmedia.lang_code = lfbVar.K0;
                tL_stories_sendStory2 = editpreviewmedia;
            } else {
                TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
                tL_stories_editStory.id = lfbVar.f;
                tL_stories_editStory.peer = kh7.s1(i).j1(j2);
                tL_stories_editStory.flags |= 16;
                TLRPC.InputDocument inputDocument2 = lfbVar.z;
                if (inputDocument2 != null) {
                    tL_stories_editStory.music = inputDocument2;
                } else {
                    tL_stories_editStory.music = new TLRPC.TL_inputDocumentEmpty();
                }
                if (inputMedia != null && lfbVar.j) {
                    tL_stories_editStory.flags |= 1;
                    tL_stories_editStory.media = inputMedia;
                }
                if (lfbVar.k && (charSequence = lfbVar.C0) != null) {
                    tL_stories_editStory.flags |= 2;
                    CharSequence[] charSequenceArr2 = {charSequence};
                    if (charSequence.length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    if (kh7.s1(i).m5()) {
                        tL_stories_editStory.entities = sw6.d0(i).Y(charSequenceArr2, true, true);
                    } else {
                        tL_stories_editStory.entities.clear();
                    }
                    if (charSequenceArr2[0].length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    tL_stories_editStory.caption = charSequenceArr2[0].toString();
                }
                if (lfbVar.l) {
                    tL_stories_editStory.flags |= 4;
                    tL_stories_editStory.privacy_rules.addAll(arrayList2);
                }
                ArrayList arrayList9 = lfbVar.m;
                if (arrayList9 != null) {
                    tL_stories_editStory.media_areas.addAll(arrayList9);
                }
                if (lfbVar.T0 != null) {
                    for (int i6 = 0; i6 < lfbVar.T0.size(); i6++) {
                        TL_stories.MediaArea mediaArea2 = ((cmc) lfbVar.T0.get(i6)).N;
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
            idb idbVar = new idb(this, b);
            boolean z2 = e21.a;
            this.x = ConnectionsManager.getInstance(i).sendRequest(tL_stories_sendStory2, idbVar, 64);
        }
        tL_inputMediaPhoto = null;
        z = false;
        TLRPC.InputMedia inputMedia2 = tL_inputMediaPhoto;
        inputMedia2 = tL_inputMediaPhoto;
        if (tL_inputMediaPhoto == null) {
            if (lfbVar.D()) {
            }
        }
        int f2 = (!nic.h(i).p() ? kh7.s1(i).n4.u1 : kh7.s1(i).n4.t1).f();
        long j3 = lfbVar.J0;
        long j22 = this.K;
        if (this.b) {
        }
        idb idbVar2 = new idb(this, b);
        boolean z22 = e21.a;
        this.x = ConnectionsManager.getInstance(i).sendRequest(tL_stories_sendStory2, idbVar2, 64);
    }

    public final void d() {
        lfb lfbVar = this.c;
        if (lfbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = kh7.u5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((lfbVar.g || (lfbVar.n && lfbVar.t != null)) && !lfbVar.j && lfbVar.o0 == null) {
            c(null);
            return;
        }
        dhb dhbVar = this.c.E0;
        byte b = 1;
        this.H = dhbVar != null && dhbVar.a == 1;
        rt7.f(this.N.a).a(this, rt7.W1);
        rt7.f(this.N.a).a(this, rt7.X1);
        rt7.f(this.N.a).a(this, rt7.Y1);
        rt7.f(this.N.a).a(this, rt7.e2);
        rt7.f(this.N.a).a(this, rt7.c2);
        rt7.f(this.N.a).a(this, rt7.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = lfb.w(this.N.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.F = new e97(this.N.a, tL_message, null, false, false);
            this.c.s(new kdb(this, b));
        } else {
            File w = lfb.w(this.N.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new pza((Object) this, (Object) w, (byte) 27));
        }
        Intent intent = new Intent(a.b, (Class<?>) StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.N.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            ef4.g(th, true);
        }
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        mdb mdbVar = this.N;
        int i3 = mdbVar.a;
        if (i == rt7.c2) {
            if (objArr[0] == this.F) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = rt7.d2;
        int i5 = rt7.F5;
        if (i == i4) {
            if (objArr[0] == this.F) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                rt7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * this.E >= 1000.0f) {
                    this.y = longValue;
                }
                ze4.H(i3).o(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 <= 0 || this.y >= 0) {
                    return;
                }
                this.y = longValue2;
                return;
            }
            return;
        }
        if (i == rt7.e2) {
            if (objArr[0] == this.F) {
                if (!this.b) {
                    lfb lfbVar = this.c;
                    lfbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    lfbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.J = true;
                    this.I = true;
                    mdbVar.w.d(lfbVar);
                }
                b();
                return;
            }
            return;
        }
        if (i == rt7.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 == null || !str2.equals(str3)) {
                return;
            }
            c((TLRPC.InputFile) objArr[1]);
            return;
        }
        if (i == rt7.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 == null || !str4.equals(str5)) {
                return;
            }
            rt7.e().k(rt7.U4, 1, ag6.M0(2131744047, null));
            b();
            return;
        }
        if (i == rt7.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue());
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            rt7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        lfb lfbVar = this.c;
        lfbVar.getClass();
        ze4 H = ze4.H(this.N.a);
        String str = this.e;
        boolean z = !lfbVar.K;
        if (this.s) {
            emc emcVar = this.G;
            r6 = Math.max(1, (int) (emcVar != null ? emcVar.q : 0L));
        }
        H.i0(str, false, z, r6, lfbVar.K ? 33554432 : 16777216, true);
    }
}
