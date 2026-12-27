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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class mob implements m28 {
    public long H;
    public hh7 I;
    public die J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final long N;
    public hh7 O;
    public j0c P;
    public final /* synthetic */ nob Q;
    public final boolean b;
    public final vqb c;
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

    public mob(nob nobVar, vqb vqbVar) {
        this.Q = nobVar;
        this.c = vqbVar;
        this.b = vqbVar.g;
        File file = vqbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = vqbVar.w;
        this.L = z;
        this.M = z;
        long j = vqbVar.J0;
        if (j != 0) {
            this.N = j;
            return;
        }
        if (vqbVar.g) {
            this.N = vqbVar.e;
            return;
        }
        TLRPC.InputPeer inputPeer = vqbVar.v0;
        if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
            this.N = aee.h(nobVar.a).n;
        } else {
            this.N = cm3.m(inputPeer);
        }
    }

    public final void a() {
        nob nobVar = this.Q;
        int i = nobVar.a;
        boolean z = this.M;
        vqb vqbVar = this.c;
        if (z) {
            nobVar.w.b(vqbVar);
            ((ArrayList) nobVar.b.f(this.N)).remove(this);
        }
        this.w = true;
        if (vqbVar.D()) {
            MediaController.x().c(this.I);
        }
        gk4.I(i).b(this.e, false);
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
        nob nobVar = this.Q;
        int i = nobVar.a;
        q28.f(i).n(this, q28.W1);
        q28.f(i).n(this, q28.X1);
        q28.f(i).n(this, q28.Y1);
        q28.f(i).n(this, q28.e2);
        q28.f(i).n(this, q28.c2);
        q28.f(i).n(this, q28.d2);
        boolean z = this.M;
        long j = this.N;
        if (!z && (arrayList = (ArrayList) nobVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) nobVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                nobVar.d = 0;
            } else {
                nobVar.d++;
            }
        }
        boolean z2 = this.b;
        vqb vqbVar = this.c;
        if (z2 && (hashMap = (HashMap) nobVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(vqbVar.f));
        }
        if (this.P != null) {
            gob z3 = nobVar.z(4, -1, this.N, false);
            if (vqbVar == null || !vqbVar.g) {
                if (z3 instanceof aob) {
                    ((aob) z3).I(this.P);
                }
                String str = vqbVar.K0;
                j0c j0cVar = this.P;
                LongSparseArray longSparseArray5 = cu0.J;
                if (longSparseArray5 != null && (longSparseArray2 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    aob aobVar = (aob) longSparseArray2.get(j);
                    int i2 = aobVar.c;
                    ArrayList arrayList3 = aobVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(aobVar.E, str)) {
                            aobVar.I(j0cVar);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            dob dobVar = aobVar.q;
                            an.r(dobVar);
                            an.h3(dobVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = cu0.I;
                if (longSparseArray6 != null && (longSparseArray = (LongSparseArray) longSparseArray6.get(i)) != null && (cu0Var = (cu0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList4 = cu0Var.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        aob aobVar2 = (aob) arrayList4.get(i3);
                        if (aobVar2.c == i && TextUtils.equals(aobVar2.E, str)) {
                            aobVar2.I(j0cVar);
                        }
                    }
                }
            } else {
                if (z3 instanceof aob) {
                    ((aob) z3).G(vqbVar.L0, this.P);
                }
                String str2 = vqbVar.K0;
                TLRPC.InputMedia inputMedia = vqbVar.L0;
                j0c j0cVar2 = this.P;
                LongSparseArray longSparseArray7 = cu0.J;
                if (longSparseArray7 != null && (longSparseArray4 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    aob aobVar3 = (aob) longSparseArray4.get(j);
                    int i4 = aobVar3.c;
                    ArrayList arrayList5 = aobVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(aobVar3.E, str2)) {
                            aobVar3.G(inputMedia, j0cVar2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            dob dobVar2 = aobVar3.q;
                            an.r(dobVar2);
                            an.h3(dobVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = cu0.I;
                if (longSparseArray8 != null && (longSparseArray3 = (LongSparseArray) longSparseArray8.get(i)) != null && (cu0Var2 = (cu0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList6 = cu0Var2.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        aob aobVar4 = (aob) arrayList6.get(i5);
                        if (aobVar4.c == i && TextUtils.equals(aobVar4.E, str2)) {
                            aobVar4.G(inputMedia, j0cVar2);
                        }
                    }
                }
            }
            this.P = null;
        }
        q28.f(i).k(q28.E5, new Object[0]);
        if (vqbVar != null && !vqbVar.h && !this.d) {
            vqbVar.i(false);
            this.d = true;
        }
        q28.e().k(q28.K5, this.e);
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
        qhd qhdVar;
        qhd qhdVar2;
        CharSequence charSequence;
        ArrayList arrayList;
        TLRPC.MessageMedia messageMedia;
        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto2;
        int i = this.Q.a;
        if (this.w) {
            return;
        }
        vqb vqbVar = this.c;
        vqbVar.getClass();
        ArrayList arrayList2 = vqbVar.F0;
        byte b = 0;
        if (vqbVar.n && !vqbVar.j && (messageMedia = vqbVar.t) != null) {
            if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                TLRPC.MessageMedia messageMedia2 = vqbVar.t;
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
                TLRPC.Photo photo = vqbVar.t.photo;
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
                if (vqbVar.D()) {
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.file = inputFile;
                    MimeTypeMap singleton = MimeTypeMap.getSingleton();
                    int lastIndexOf = this.e.lastIndexOf(46);
                    tL_inputMediaUploadedPhoto.mime_type = singleton.getMimeTypeFromExtension(lastIndexOf != -1 ? this.e.substring(lastIndexOf + 1).toLowerCase() : "txt");
                    ArrayList arrayList3 = vqbVar.U0;
                    inputMedia = tL_inputMediaUploadedPhoto;
                    if (arrayList3 != null) {
                        if (arrayList3.isEmpty()) {
                            ArrayList arrayList4 = vqbVar.V0;
                            inputMedia = tL_inputMediaUploadedPhoto;
                            if (arrayList4 != null) {
                                inputMedia = tL_inputMediaUploadedPhoto;
                            }
                        }
                        tL_inputMediaUploadedPhoto.flags |= 1;
                        ArrayList arrayList5 = vqbVar.V0;
                        if (arrayList5 != null) {
                            tL_inputMediaUploadedPhoto.stickers.addAll(arrayList5);
                        }
                        tL_inputMediaUploadedPhoto.stickers = new ArrayList<>(vqbVar.U0);
                        inputMedia = tL_inputMediaUploadedPhoto;
                    }
                } else {
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_inputMediaUploadedDocument.file = inputFile;
                    TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                    if (vqbVar.c0 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= vqbVar.c0.attributes.size()) {
                                break;
                            }
                            if (vqbVar.c0.attributes.get(i2) instanceof TLRPC.TL_documentAttributeVideo) {
                                tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) vqbVar.c0.attributes.get(i2);
                                break;
                            }
                            i2++;
                        }
                    } else {
                        xoa.w(this.e, tL_documentAttributeVideo, null);
                    }
                    tL_inputMediaUploadedDocument.attributes.add(tL_documentAttributeVideo);
                    tL_documentAttributeVideo.supports_streaming = true;
                    int i3 = tL_documentAttributeVideo.flags;
                    tL_documentAttributeVideo.flags = i3 | 4;
                    tL_documentAttributeVideo.preload_prefix_size = (int) this.y;
                    if (vqbVar.e0 >= 0) {
                        tL_documentAttributeVideo.flags = i3 | 20;
                        tL_documentAttributeVideo.video_start_ts = (r13 - (vqbVar.Z * vqbVar.h0)) / 1000.0d;
                    }
                    ArrayList arrayList6 = vqbVar.U0;
                    if (arrayList6 != null && (!arrayList6.isEmpty() || ((arrayList = vqbVar.V0) != null && !arrayList.isEmpty()))) {
                        tL_inputMediaUploadedDocument.flags |= 1;
                        ArrayList<TLRPC.InputDocument> arrayList7 = new ArrayList<>(vqbVar.U0);
                        tL_inputMediaUploadedDocument.stickers = arrayList7;
                        ArrayList arrayList8 = vqbVar.V0;
                        if (arrayList8 != null) {
                            arrayList7.addAll(arrayList8);
                        }
                        tL_inputMediaUploadedDocument.attributes.add(new TLRPC.TL_documentAttributeHasStickers());
                    }
                    tL_inputMediaUploadedDocument.nosound_video = vqbVar.y == null && (vqbVar.Y || !vqbVar.K);
                    tL_inputMediaUploadedDocument.mime_type = "video/mp4";
                    inputMedia = tL_inputMediaUploadedDocument;
                }
            }
            int f = (!aee.h(i).p() ? wp7.w1(i).r4.z1 : wp7.w1(i).r4.y1).f();
            long j = vqbVar.J0;
            long j2 = this.N;
            if (this.b) {
                if (j != 0) {
                    rvc rvcVar = new rvc();
                    rvcVar.bot = wp7.w1(i).s1(vqbVar.J0);
                    rvcVar.media = inputMedia;
                    rvcVar.lang_code = vqbVar.K0;
                    qhdVar2 = rvcVar;
                } else {
                    qhd qhdVar3 = new qhd();
                    qhdVar3.media_areas = new ArrayList<>();
                    qhdVar3.entities = new ArrayList<>();
                    qhdVar3.privacy_rules = new ArrayList<>();
                    qhdVar3.random_id = this.a;
                    qhdVar3.peer = wp7.w1(i).n1(j2);
                    qhdVar3.media = inputMedia;
                    qhdVar3.privacy_rules.addAll(arrayList2);
                    qhdVar3.pinned = vqbVar.G0;
                    qhdVar3.noforwards = !vqbVar.H0;
                    qhdVar3.albums = vqbVar.w0 != null ? new ArrayList<>(vqbVar.w0) : null;
                    TLRPC.InputDocument inputDocument = vqbVar.z;
                    if (inputDocument != null) {
                        qhdVar3.music = inputDocument;
                    }
                    CharSequence charSequence2 = vqbVar.C0;
                    if (charSequence2 != null) {
                        qhdVar3.flags |= 2;
                        CharSequence[] charSequenceArr = {charSequence2};
                        if (charSequence2.length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        if (wp7.w1(i).s5()) {
                            qhdVar3.entities = c57.e0(i).Z(charSequenceArr, true, true);
                        } else {
                            qhdVar3.entities.clear();
                        }
                        if (charSequenceArr[0].length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        qhdVar3.caption = charSequenceArr[0].toString();
                    }
                    if (vqbVar.n) {
                        qhdVar3.flags |= 64;
                        qhdVar3.fwd_from_id = wp7.w1(i).q1(vqbVar.q);
                        qhdVar3.fwd_from_story = vqbVar.r;
                        qhdVar3.fwd_modified = !z;
                    }
                    int i4 = vqbVar.I0;
                    if (i4 == Integer.MAX_VALUE) {
                        qhdVar3.pinned = true;
                    } else {
                        qhdVar3.flags |= 8;
                        qhdVar3.period = i4;
                    }
                    qhdVar = qhdVar3;
                    if (vqbVar.T0 != null) {
                        for (int i5 = 0; i5 < vqbVar.T0.size(); i5++) {
                            TL_stories.MediaArea mediaArea = ((bie) vqbVar.T0.get(i5)).N;
                            if (mediaArea != null) {
                                qhdVar3.media_areas.add(mediaArea);
                            }
                        }
                        boolean isEmpty = qhdVar3.media_areas.isEmpty();
                        qhdVar = qhdVar3;
                        if (!isEmpty) {
                            qhdVar3.flags |= 32;
                            qhdVar = qhdVar3;
                        }
                    }
                    qhdVar2 = qhdVar;
                }
            } else if (j != 0) {
                yvc yvcVar = new yvc();
                yvcVar.bot = wp7.w1(i).s1(vqbVar.J0);
                yvcVar.media = vqbVar.L0;
                yvcVar.new_media = inputMedia;
                yvcVar.lang_code = vqbVar.K0;
                qhdVar2 = yvcVar;
            } else {
                wgd wgdVar = new wgd();
                wgdVar.id = vqbVar.f;
                wgdVar.peer = wp7.w1(i).n1(j2);
                TLRPC.InputDocument inputDocument2 = vqbVar.z;
                if (inputDocument2 != null) {
                    wgdVar.music = inputDocument2;
                } else {
                    wgdVar.music = new TLRPC.TL_inputDocumentEmpty();
                }
                if (inputMedia != null && vqbVar.j) {
                    wgdVar.media = inputMedia;
                }
                if (vqbVar.k && (charSequence = vqbVar.C0) != null) {
                    wgdVar.flags |= 2;
                    CharSequence[] charSequenceArr2 = {charSequence};
                    if (charSequence.length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    if (wp7.w1(i).s5()) {
                        wgdVar.entities = c57.e0(i).Z(charSequenceArr2, true, true);
                    } else {
                        wgdVar.entities.clear();
                    }
                    if (charSequenceArr2[0].length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    wgdVar.caption = charSequenceArr2[0].toString();
                }
                if (vqbVar.l) {
                    wgdVar.flags |= 4;
                    wgdVar.privacy_rules.addAll(arrayList2);
                }
                ArrayList arrayList9 = vqbVar.m;
                if (arrayList9 != null) {
                    wgdVar.media_areas.addAll(arrayList9);
                }
                if (vqbVar.T0 != null) {
                    for (int i6 = 0; i6 < vqbVar.T0.size(); i6++) {
                        TL_stories.MediaArea mediaArea2 = ((bie) vqbVar.T0.get(i6)).N;
                        if (mediaArea2 != null) {
                            wgdVar.media_areas.add(mediaArea2);
                        }
                    }
                }
                boolean isEmpty2 = wgdVar.media_areas.isEmpty();
                qhdVar = wgdVar;
                if (!isEmpty2) {
                    wgdVar.flags |= 8;
                    qhdVar = wgdVar;
                }
                qhdVar2 = qhdVar;
            }
            job jobVar = new job(this, b);
            boolean z2 = z31.a;
            this.x = ConnectionsManager.getInstance(i).sendRequest(qhdVar2, jobVar, 64);
        }
        tL_inputMediaPhoto = null;
        z = false;
        TLRPC.InputMedia inputMedia2 = tL_inputMediaPhoto;
        inputMedia2 = tL_inputMediaPhoto;
        if (tL_inputMediaPhoto == null) {
            if (vqbVar.D()) {
            }
        }
        int f2 = (!aee.h(i).p() ? wp7.w1(i).r4.z1 : wp7.w1(i).r4.y1).f();
        long j3 = vqbVar.J0;
        long j22 = this.N;
        if (this.b) {
        }
        job jobVar2 = new job(this, b);
        boolean z22 = z31.a;
        this.x = ConnectionsManager.getInstance(i).sendRequest(qhdVar2, jobVar2, 64);
    }

    public final void d() {
        vqb vqbVar = this.c;
        if (vqbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = wp7.A5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((vqbVar.g || (vqbVar.n && vqbVar.t != null)) && !vqbVar.j && vqbVar.o0 == null) {
            c(null);
            return;
        }
        osb osbVar = this.c.E0;
        byte b = 1;
        this.K = osbVar != null && osbVar.a == 1;
        q28.f(this.Q.a).a(this, q28.W1);
        q28.f(this.Q.a).a(this, q28.X1);
        q28.f(this.Q.a).a(this, q28.Y1);
        q28.f(this.Q.a).a(this, q28.e2);
        q28.f(this.Q.a).a(this, q28.c2);
        q28.f(this.Q.a).a(this, q28.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = vqb.w(this.Q.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.I = new hh7(this.Q.a, tL_message, null, false, false);
            this.c.s(new lob(this, b));
        } else {
            File w = vqb.w(this.Q.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new uab((Object) this, (Object) w, (byte) 27));
        }
        Intent intent = new Intent(a.b, (Class<?>) StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.Q.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            lk4.g(th, true);
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        nob nobVar = this.Q;
        int i3 = nobVar.a;
        if (i == q28.c2) {
            if (objArr[0] == this.I) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = q28.d2;
        int i5 = q28.J5;
        if (i == i4) {
            if (objArr[0] == this.I) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                q28.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * this.H >= 1000.0f) {
                    this.y = longValue;
                }
                gk4.I(i3).p(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 <= 0 || this.y >= 0) {
                    return;
                }
                this.y = longValue2;
                return;
            }
            return;
        }
        if (i == q28.e2) {
            if (objArr[0] == this.I) {
                if (!this.b) {
                    vqb vqbVar = this.c;
                    vqbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    vqbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.M = true;
                    this.L = true;
                    nobVar.w.d(vqbVar);
                }
                b();
                return;
            }
            return;
        }
        if (i == q28.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 == null || !str2.equals(str3)) {
                return;
            }
            c((TLRPC.InputFile) objArr[1]);
            return;
        }
        if (i == q28.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 == null || !str4.equals(str5)) {
                return;
            }
            q28.e().k(q28.Y4, 1, oo6.M0(2131743902, null));
            b();
            return;
        }
        if (i == q28.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue());
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            q28.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        vqb vqbVar = this.c;
        vqbVar.getClass();
        gk4 I = gk4.I(this.Q.a);
        String str = this.e;
        boolean z = !vqbVar.K;
        if (this.s) {
            die dieVar = this.J;
            r6 = Math.max(1, (int) (dieVar != null ? dieVar.q : 0L));
        }
        I.j0(str, false, z, r6, vqbVar.K ? 33554432 : 16777216, true);
    }
}
