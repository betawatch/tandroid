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
import org.telegram.ui.Stories.recorder.StoryUploadingService;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ceb implements uv7 {
    public long H;
    public xa7 I;
    public daf J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final long N;
    public xa7 O;
    public mrb P;
    public final /* synthetic */ deb Q;
    public final boolean b;
    public final kgb c;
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

    public ceb(deb debVar, kgb kgbVar) {
        this.Q = debVar;
        this.c = kgbVar;
        this.b = kgbVar.g;
        File file = kgbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = kgbVar.w;
        this.L = z;
        this.M = z;
        long j = kgbVar.J0;
        if (j != 0) {
            this.N = j;
            return;
        }
        if (kgbVar.g) {
            this.N = kgbVar.e;
            return;
        }
        p5c p5cVar = kgbVar.v0;
        if (p5cVar == null || (p5cVar instanceof y5c)) {
            this.N = b6f.h(debVar.a).n;
        } else {
            this.N = fj3.m(p5cVar);
        }
    }

    public final void a() {
        deb debVar = this.Q;
        int i = debVar.a;
        boolean z = this.M;
        kgb kgbVar = this.c;
        if (z) {
            debVar.w.b(kgbVar);
            ((ArrayList) debVar.b.f(this.N)).remove(this);
        }
        this.w = true;
        if (kgbVar.D()) {
            MediaController.x().c(this.I);
        }
        og4.I(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        ft0 ft0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        ft0 ft0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        deb debVar = this.Q;
        int i = debVar.a;
        yv7.f(i).n(this, yv7.W1);
        yv7.f(i).n(this, yv7.X1);
        yv7.f(i).n(this, yv7.Y1);
        yv7.f(i).n(this, yv7.e2);
        yv7.f(i).n(this, yv7.c2);
        yv7.f(i).n(this, yv7.d2);
        boolean z = this.M;
        long j = this.N;
        if (!z && (arrayList = (ArrayList) debVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) debVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                debVar.d = 0;
            } else {
                debVar.d++;
            }
        }
        boolean z2 = this.b;
        kgb kgbVar = this.c;
        if (z2 && (hashMap = (HashMap) debVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(kgbVar.f));
        }
        if (this.P != null) {
            wdb z3 = debVar.z(4, -1, this.N, false);
            if (kgbVar == null || !kgbVar.g) {
                if (z3 instanceof qdb) {
                    ((qdb) z3).I(this.P);
                }
                String str = kgbVar.K0;
                mrb mrbVar = this.P;
                LongSparseArray longSparseArray5 = ft0.J;
                if (longSparseArray5 != null && (longSparseArray2 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    qdb qdbVar = (qdb) longSparseArray2.get(j);
                    int i2 = qdbVar.c;
                    ArrayList arrayList3 = qdbVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(qdbVar.E, str)) {
                            qdbVar.I(mrbVar);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            tdb tdbVar = qdbVar.q;
                            nm.r(tdbVar);
                            nm.h3(tdbVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = ft0.I;
                if (longSparseArray6 != null && (longSparseArray = (LongSparseArray) longSparseArray6.get(i)) != null && (ft0Var = (ft0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList4 = ft0Var.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        qdb qdbVar2 = (qdb) arrayList4.get(i3);
                        if (qdbVar2.c == i && TextUtils.equals(qdbVar2.E, str)) {
                            qdbVar2.I(mrbVar);
                        }
                    }
                }
            } else {
                if (z3 instanceof qdb) {
                    ((qdb) z3).G(kgbVar.L0, this.P);
                }
                String str2 = kgbVar.K0;
                TLRPC.InputMedia inputMedia = kgbVar.L0;
                mrb mrbVar2 = this.P;
                LongSparseArray longSparseArray7 = ft0.J;
                if (longSparseArray7 != null && (longSparseArray4 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    qdb qdbVar3 = (qdb) longSparseArray4.get(j);
                    int i4 = qdbVar3.c;
                    ArrayList arrayList5 = qdbVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(qdbVar3.E, str2)) {
                            qdbVar3.G(inputMedia, mrbVar2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            tdb tdbVar2 = qdbVar3.q;
                            nm.r(tdbVar2);
                            nm.h3(tdbVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = ft0.I;
                if (longSparseArray8 != null && (longSparseArray3 = (LongSparseArray) longSparseArray8.get(i)) != null && (ft0Var2 = (ft0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList6 = ft0Var2.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        qdb qdbVar4 = (qdb) arrayList6.get(i5);
                        if (qdbVar4.c == i && TextUtils.equals(qdbVar4.E, str2)) {
                            qdbVar4.G(inputMedia, mrbVar2);
                        }
                    }
                }
            }
            this.P = null;
        }
        yv7.f(i).k(yv7.E5, new Object[0]);
        if (kgbVar != null && !kgbVar.h && !this.d) {
            kgbVar.i(false);
            this.d = true;
        }
        yv7.e().k(yv7.K5, this.e);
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
    public final void c(p3c p3cVar) {
        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto;
        boolean z;
        xae xaeVar;
        xae xaeVar2;
        CharSequence charSequence;
        ArrayList arrayList;
        TLRPC.MessageMedia messageMedia;
        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto2;
        int i = this.Q.a;
        if (this.w) {
            return;
        }
        kgb kgbVar = this.c;
        kgbVar.getClass();
        ArrayList arrayList2 = kgbVar.F0;
        byte b = 0;
        if (kgbVar.n && !kgbVar.j && (messageMedia = kgbVar.t) != null) {
            if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                i3c i3cVar = new i3c((byte) 0);
                TLRPC.MessageMedia messageMedia2 = kgbVar.t;
                TLRPC.Document document = messageMedia2.document;
                i3cVar.id = document.id;
                i3cVar.access_hash = document.access_hash;
                i3cVar.file_reference = document.file_reference;
                tL_inputMediaDocument.id = i3cVar;
                tL_inputMediaDocument.spoiler = messageMedia2.spoiler;
                tL_inputMediaPhoto2 = tL_inputMediaDocument;
            } else if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto3 = new TLRPC.TL_inputMediaPhoto();
                f6c f6cVar = new f6c((byte) 0);
                TLRPC.Photo photo = kgbVar.t.photo;
                f6cVar.id = photo.id;
                f6cVar.access_hash = photo.access_hash;
                f6cVar.file_reference = photo.file_reference;
                tL_inputMediaPhoto3.id = f6cVar;
                tL_inputMediaPhoto2 = tL_inputMediaPhoto3;
            }
            z = true;
            tL_inputMediaPhoto = tL_inputMediaPhoto2;
            TLRPC.InputMedia inputMedia = tL_inputMediaPhoto;
            inputMedia = tL_inputMediaPhoto;
            if (tL_inputMediaPhoto == null && p3cVar != null) {
                if (kgbVar.D()) {
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.file = p3cVar;
                    MimeTypeMap singleton = MimeTypeMap.getSingleton();
                    int lastIndexOf = this.e.lastIndexOf(46);
                    tL_inputMediaUploadedPhoto.mime_type = singleton.getMimeTypeFromExtension(lastIndexOf != -1 ? this.e.substring(lastIndexOf + 1).toLowerCase() : "txt");
                    ArrayList arrayList3 = kgbVar.U0;
                    inputMedia = tL_inputMediaUploadedPhoto;
                    if (arrayList3 != null) {
                        if (arrayList3.isEmpty()) {
                            ArrayList arrayList4 = kgbVar.V0;
                            inputMedia = tL_inputMediaUploadedPhoto;
                            if (arrayList4 != null) {
                                inputMedia = tL_inputMediaUploadedPhoto;
                            }
                        }
                        tL_inputMediaUploadedPhoto.flags |= 1;
                        ArrayList arrayList5 = kgbVar.V0;
                        if (arrayList5 != null) {
                            tL_inputMediaUploadedPhoto.stickers.addAll(arrayList5);
                        }
                        tL_inputMediaUploadedPhoto.stickers = new ArrayList<>(kgbVar.U0);
                        inputMedia = tL_inputMediaUploadedPhoto;
                    }
                } else {
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_inputMediaUploadedDocument.file = p3cVar;
                    TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                    if (kgbVar.c0 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= kgbVar.c0.attributes.size()) {
                                break;
                            }
                            if (kgbVar.c0.attributes.get(i2) instanceof TLRPC.TL_documentAttributeVideo) {
                                tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) kgbVar.c0.attributes.get(i2);
                                break;
                            }
                            i2++;
                        }
                    } else {
                        vfa.w(this.e, tL_documentAttributeVideo, null);
                    }
                    tL_inputMediaUploadedDocument.attributes.add(tL_documentAttributeVideo);
                    tL_documentAttributeVideo.supports_streaming = true;
                    int i3 = tL_documentAttributeVideo.flags;
                    tL_documentAttributeVideo.flags = i3 | 4;
                    tL_documentAttributeVideo.preload_prefix_size = (int) this.y;
                    if (kgbVar.e0 >= 0) {
                        tL_documentAttributeVideo.flags = i3 | 20;
                        tL_documentAttributeVideo.video_start_ts = (r13 - (kgbVar.Z * kgbVar.h0)) / 1000.0d;
                    }
                    ArrayList arrayList6 = kgbVar.U0;
                    if (arrayList6 != null && (!arrayList6.isEmpty() || ((arrayList = kgbVar.V0) != null && !arrayList.isEmpty()))) {
                        tL_inputMediaUploadedDocument.flags |= 1;
                        ArrayList<h3c> arrayList7 = new ArrayList<>(kgbVar.U0);
                        tL_inputMediaUploadedDocument.stickers = arrayList7;
                        ArrayList arrayList8 = kgbVar.V0;
                        if (arrayList8 != null) {
                            arrayList7.addAll(arrayList8);
                        }
                        tL_inputMediaUploadedDocument.attributes.add(new TLRPC.TL_documentAttributeHasStickers());
                    }
                    tL_inputMediaUploadedDocument.nosound_video = kgbVar.y == null && (kgbVar.Y || !kgbVar.K);
                    tL_inputMediaUploadedDocument.mime_type = "video/mp4";
                    inputMedia = tL_inputMediaUploadedDocument;
                }
            }
            int f = (!b6f.h(i).p() ? gj7.w1(i).r4.z1 : gj7.w1(i).r4.y1).f();
            long j = kgbVar.J0;
            long j2 = this.N;
            if (this.b) {
                if (j != 0) {
                    cpd cpdVar = new cpd();
                    cpdVar.bot = gj7.w1(i).s1(kgbVar.J0);
                    cpdVar.media = inputMedia;
                    cpdVar.lang_code = kgbVar.K0;
                    xaeVar2 = cpdVar;
                } else {
                    xae xaeVar3 = new xae();
                    xaeVar3.media_areas = new ArrayList<>();
                    xaeVar3.entities = new ArrayList<>();
                    xaeVar3.privacy_rules = new ArrayList<>();
                    xaeVar3.random_id = this.a;
                    xaeVar3.peer = gj7.w1(i).n1(j2);
                    xaeVar3.media = inputMedia;
                    xaeVar3.privacy_rules.addAll(arrayList2);
                    xaeVar3.pinned = kgbVar.G0;
                    xaeVar3.noforwards = !kgbVar.H0;
                    xaeVar3.albums = kgbVar.w0 != null ? new ArrayList<>(kgbVar.w0) : null;
                    h3c h3cVar = kgbVar.z;
                    if (h3cVar != null) {
                        xaeVar3.music = h3cVar;
                    }
                    CharSequence charSequence2 = kgbVar.C0;
                    if (charSequence2 != null) {
                        xaeVar3.flags |= 2;
                        CharSequence[] charSequenceArr = {charSequence2};
                        if (charSequence2.length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        if (gj7.w1(i).s5()) {
                            xaeVar3.entities = sy6.e0(i).Z(charSequenceArr, true, true);
                        } else {
                            xaeVar3.entities.clear();
                        }
                        if (charSequenceArr[0].length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        xaeVar3.caption = charSequenceArr[0].toString();
                    }
                    if (kgbVar.n) {
                        xaeVar3.flags |= 64;
                        xaeVar3.fwd_from_id = gj7.w1(i).p1(kgbVar.q);
                        xaeVar3.fwd_from_story = kgbVar.r;
                        xaeVar3.fwd_modified = !z;
                    }
                    int i4 = kgbVar.I0;
                    if (i4 == Integer.MAX_VALUE) {
                        xaeVar3.pinned = true;
                    } else {
                        xaeVar3.flags |= 8;
                        xaeVar3.period = i4;
                    }
                    xaeVar = xaeVar3;
                    if (kgbVar.T0 != null) {
                        for (int i5 = 0; i5 < kgbVar.T0.size(); i5++) {
                            uac uacVar = ((baf) kgbVar.T0.get(i5)).N;
                            if (uacVar != null) {
                                xaeVar3.media_areas.add(uacVar);
                            }
                        }
                        boolean isEmpty = xaeVar3.media_areas.isEmpty();
                        xaeVar = xaeVar3;
                        if (!isEmpty) {
                            xaeVar3.flags |= 32;
                            xaeVar = xaeVar3;
                        }
                    }
                    xaeVar2 = xaeVar;
                }
            } else if (j != 0) {
                jpd jpdVar = new jpd();
                jpdVar.bot = gj7.w1(i).s1(kgbVar.J0);
                jpdVar.media = kgbVar.L0;
                jpdVar.new_media = inputMedia;
                jpdVar.lang_code = kgbVar.K0;
                xaeVar2 = jpdVar;
            } else {
                eae eaeVar = new eae();
                eaeVar.id = kgbVar.f;
                eaeVar.peer = gj7.w1(i).n1(j2);
                h3c h3cVar2 = kgbVar.z;
                if (h3cVar2 != null) {
                    eaeVar.music = h3cVar2;
                } else {
                    eaeVar.music = new i3c((byte) 1);
                }
                if (inputMedia != null && kgbVar.j) {
                    eaeVar.media = inputMedia;
                }
                if (kgbVar.k && (charSequence = kgbVar.C0) != null) {
                    eaeVar.flags |= 2;
                    CharSequence[] charSequenceArr2 = {charSequence};
                    if (charSequence.length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    if (gj7.w1(i).s5()) {
                        eaeVar.entities = sy6.e0(i).Z(charSequenceArr2, true, true);
                    } else {
                        eaeVar.entities.clear();
                    }
                    if (charSequenceArr2[0].length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    eaeVar.caption = charSequenceArr2[0].toString();
                }
                if (kgbVar.l) {
                    eaeVar.flags |= 4;
                    eaeVar.privacy_rules.addAll(arrayList2);
                }
                ArrayList arrayList9 = kgbVar.m;
                if (arrayList9 != null) {
                    eaeVar.media_areas.addAll(arrayList9);
                }
                if (kgbVar.T0 != null) {
                    for (int i6 = 0; i6 < kgbVar.T0.size(); i6++) {
                        uac uacVar2 = ((baf) kgbVar.T0.get(i6)).N;
                        if (uacVar2 != null) {
                            eaeVar.media_areas.add(uacVar2);
                        }
                    }
                }
                boolean isEmpty2 = eaeVar.media_areas.isEmpty();
                xaeVar = eaeVar;
                if (!isEmpty2) {
                    eaeVar.flags |= 8;
                    xaeVar = eaeVar;
                }
                xaeVar2 = xaeVar;
            }
            zdb zdbVar = new zdb(this, b);
            boolean z2 = y21.a;
            this.x = ConnectionsManager.getInstance(i).sendRequest(xaeVar2, zdbVar, 64);
        }
        tL_inputMediaPhoto = null;
        z = false;
        TLRPC.InputMedia inputMedia2 = tL_inputMediaPhoto;
        inputMedia2 = tL_inputMediaPhoto;
        if (tL_inputMediaPhoto == null) {
            if (kgbVar.D()) {
            }
        }
        int f2 = (!b6f.h(i).p() ? gj7.w1(i).r4.z1 : gj7.w1(i).r4.y1).f();
        long j3 = kgbVar.J0;
        long j22 = this.N;
        if (this.b) {
        }
        zdb zdbVar2 = new zdb(this, b);
        boolean z22 = y21.a;
        this.x = ConnectionsManager.getInstance(i).sendRequest(xaeVar2, zdbVar2, 64);
    }

    public final void d() {
        kgb kgbVar = this.c;
        boolean z = false;
        if (kgbVar.b0) {
            a4c a4cVar = new a4c();
            TLRPC.Document document = this.c.c0;
            int i = gj7.A5;
            i3c i3cVar = new i3c((byte) 0);
            i3cVar.id = document.id;
            i3cVar.access_hash = document.access_hash;
            i3cVar.file_reference = document.file_reference;
            a4cVar.doc = i3cVar;
            c(a4cVar);
        } else if ((kgbVar.g || (kgbVar.n && kgbVar.t != null)) && !kgbVar.j && kgbVar.o0 == null) {
            c(null);
            return;
        }
        aib aibVar = this.c.E0;
        byte b = 1;
        if (aibVar != null && aibVar.a == 1) {
            z = true;
        }
        this.K = z;
        yv7.f(this.Q.a).a(this, yv7.W1);
        yv7.f(this.Q.a).a(this, yv7.X1);
        yv7.f(this.Q.a).a(this, yv7.Y1);
        yv7.f(this.Q.a).a(this, yv7.e2);
        yv7.f(this.Q.a).a(this, yv7.c2);
        yv7.f(this.Q.a).a(this, yv7.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = kgb.w(this.Q.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.I = new xa7(this.Q.a, tL_message, null, false, false);
            this.c.s(new beb(this, b));
        } else {
            File w = kgb.w(this.Q.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new r0b((Object) this, (Object) w, (byte) 27));
        }
        Intent intent = new Intent(a.b, (Class<?>) StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.Q.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            tg4.g(th, true);
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        deb debVar = this.Q;
        int i3 = debVar.a;
        if (i == yv7.c2) {
            if (objArr[0] == this.I) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = yv7.d2;
        int i5 = yv7.J5;
        if (i == i4) {
            if (objArr[0] == this.I) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                yv7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * this.H >= 1000.0f) {
                    this.y = longValue;
                }
                og4.I(i3).p(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 <= 0 || this.y >= 0) {
                    return;
                }
                this.y = longValue2;
                return;
            }
            return;
        }
        if (i == yv7.e2) {
            if (objArr[0] == this.I) {
                if (!this.b) {
                    kgb kgbVar = this.c;
                    kgbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    kgbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.M = true;
                    this.L = true;
                    debVar.w.d(kgbVar);
                }
                b();
                return;
            }
            return;
        }
        if (i == yv7.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 == null || !str2.equals(str3)) {
                return;
            }
            c((p3c) objArr[1]);
            return;
        }
        if (i == yv7.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 == null || !str4.equals(str5)) {
                return;
            }
            yv7.e().k(yv7.Y4, 1, ki6.M0(2131743902, null));
            b();
            return;
        }
        if (i == yv7.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue());
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            yv7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        kgb kgbVar = this.c;
        kgbVar.getClass();
        og4 I = og4.I(this.Q.a);
        String str = this.e;
        boolean z = !kgbVar.K;
        if (this.s) {
            daf dafVar = this.J;
            r6 = Math.max(1, (int) (dafVar != null ? dafVar.q : 0L));
        }
        I.j0(str, false, z, r6, kgbVar.K ? 33554432 : 16777216, true);
    }
}
