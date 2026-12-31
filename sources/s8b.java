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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class s8b implements ss7 {
    public long H;
    public z77 I;
    public bmf J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final long N;
    public z77 O;
    public wmb P;
    public final /* synthetic */ t8b Q;
    public final boolean b;
    public final bbb c;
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

    public s8b(t8b t8bVar, bbb bbbVar) {
        this.Q = t8bVar;
        this.c = bbbVar;
        this.b = bbbVar.g;
        File file = bbbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = bbbVar.w;
        this.L = z;
        this.M = z;
        long j = bbbVar.J0;
        if (j != 0) {
            this.N = j;
            return;
        }
        if (bbbVar.g) {
            this.N = bbbVar.e;
            return;
        }
        h4c h4cVar = bbbVar.v0;
        if (h4cVar == null || (h4cVar instanceof q4c)) {
            this.N = zhf.h(t8bVar.a).n;
        } else {
            this.N = nth.m(h4cVar);
        }
    }

    public final void a() {
        t8b t8bVar = this.Q;
        int i = t8bVar.a;
        boolean z = this.M;
        bbb bbbVar = this.c;
        if (z) {
            t8bVar.w.b(bbbVar);
            ((ArrayList) t8bVar.b.f(this.N)).remove(this);
        }
        this.w = true;
        if (bbbVar.D()) {
            MediaController.x().c(this.I);
        }
        le4.I(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        us0 us0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        us0 us0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        t8b t8bVar = this.Q;
        int i = t8bVar.a;
        ws7.f(i).n(this, ws7.W1);
        ws7.f(i).n(this, ws7.X1);
        ws7.f(i).n(this, ws7.Y1);
        ws7.f(i).n(this, ws7.e2);
        ws7.f(i).n(this, ws7.c2);
        ws7.f(i).n(this, ws7.d2);
        boolean z = this.M;
        long j = this.N;
        if (!z && (arrayList = (ArrayList) t8bVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) t8bVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                t8bVar.d = 0;
            } else {
                t8bVar.d++;
            }
        }
        boolean z2 = this.b;
        bbb bbbVar = this.c;
        if (z2 && (hashMap = (HashMap) t8bVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(bbbVar.f));
        }
        if (this.P != null) {
            l8b z3 = t8bVar.z(4, -1, this.N, false);
            if (bbbVar == null || !bbbVar.g) {
                if (z3 instanceof f8b) {
                    ((f8b) z3).I(this.P);
                }
                String str = bbbVar.K0;
                wmb wmbVar = this.P;
                LongSparseArray longSparseArray5 = us0.J;
                if (longSparseArray5 != null && (longSparseArray2 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    f8b f8bVar = (f8b) longSparseArray2.get(j);
                    int i2 = f8bVar.c;
                    ArrayList arrayList3 = f8bVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(f8bVar.E, str)) {
                            f8bVar.I(wmbVar);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            i8b i8bVar = f8bVar.q;
                            pm.r(i8bVar);
                            pm.h3(i8bVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = us0.I;
                if (longSparseArray6 != null && (longSparseArray = (LongSparseArray) longSparseArray6.get(i)) != null && (us0Var = (us0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList4 = us0Var.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        f8b f8bVar2 = (f8b) arrayList4.get(i3);
                        if (f8bVar2.c == i && TextUtils.equals(f8bVar2.E, str)) {
                            f8bVar2.I(wmbVar);
                        }
                    }
                }
            } else {
                if (z3 instanceof f8b) {
                    ((f8b) z3).G(bbbVar.L0, this.P);
                }
                String str2 = bbbVar.K0;
                v2c v2cVar = bbbVar.L0;
                wmb wmbVar2 = this.P;
                LongSparseArray longSparseArray7 = us0.J;
                if (longSparseArray7 != null && (longSparseArray4 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    f8b f8bVar3 = (f8b) longSparseArray4.get(j);
                    int i4 = f8bVar3.c;
                    ArrayList arrayList5 = f8bVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(f8bVar3.E, str2)) {
                            f8bVar3.G(v2cVar, wmbVar2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            i8b i8bVar2 = f8bVar3.q;
                            pm.r(i8bVar2);
                            pm.h3(i8bVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = us0.I;
                if (longSparseArray8 != null && (longSparseArray3 = (LongSparseArray) longSparseArray8.get(i)) != null && (us0Var2 = (us0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList6 = us0Var2.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        f8b f8bVar4 = (f8b) arrayList6.get(i5);
                        if (f8bVar4.c == i && TextUtils.equals(f8bVar4.E, str2)) {
                            f8bVar4.G(v2cVar, wmbVar2);
                        }
                    }
                }
            }
            this.P = null;
        }
        ws7.f(i).k(ws7.E5, new Object[0]);
        if (bbbVar != null && !bbbVar.h && !this.d) {
            bbbVar.i(false);
            this.d = true;
        }
        ws7.e().k(ws7.K5, this.e);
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
    public final void c(k1c k1cVar) {
        f3c f3cVar;
        boolean z;
        vme vmeVar;
        vme vmeVar2;
        CharSequence charSequence;
        ArrayList arrayList;
        mfc mfcVar;
        f3c f3cVar2;
        int i = this.Q.a;
        if (this.w) {
            return;
        }
        bbb bbbVar = this.c;
        bbbVar.getClass();
        ArrayList arrayList2 = bbbVar.F0;
        byte b = 0;
        if (bbbVar.n && !bbbVar.j && (mfcVar = bbbVar.t) != null) {
            if (mfcVar instanceof rfc) {
                y2c y2cVar = new y2c();
                d1c d1cVar = new d1c((byte) 0);
                mfc mfcVar2 = bbbVar.t;
                TLRPC.Document document = mfcVar2.document;
                d1cVar.id = document.id;
                d1cVar.access_hash = document.access_hash;
                d1cVar.file_reference = document.file_reference;
                y2cVar.id = d1cVar;
                y2cVar.spoiler = mfcVar2.spoiler;
                f3cVar2 = y2cVar;
            } else if (mfcVar instanceof fgc) {
                f3c f3cVar3 = new f3c();
                x4c x4cVar = new x4c((byte) 0);
                TLRPC.Photo photo = bbbVar.t.photo;
                x4cVar.id = photo.id;
                x4cVar.access_hash = photo.access_hash;
                x4cVar.file_reference = photo.file_reference;
                f3cVar3.id = x4cVar;
                f3cVar2 = f3cVar3;
            }
            z = true;
            f3cVar = f3cVar2;
            v2c v2cVar = f3cVar;
            v2cVar = f3cVar;
            if (f3cVar == null && k1cVar != null) {
                if (bbbVar.D()) {
                    o3c o3cVar = new o3c();
                    o3cVar.file = k1cVar;
                    MimeTypeMap singleton = MimeTypeMap.getSingleton();
                    int lastIndexOf = this.e.lastIndexOf(46);
                    o3cVar.mime_type = singleton.getMimeTypeFromExtension(lastIndexOf != -1 ? this.e.substring(lastIndexOf + 1).toLowerCase() : "txt");
                    ArrayList arrayList3 = bbbVar.U0;
                    v2cVar = o3cVar;
                    if (arrayList3 != null) {
                        if (arrayList3.isEmpty()) {
                            ArrayList arrayList4 = bbbVar.V0;
                            v2cVar = o3cVar;
                            if (arrayList4 != null) {
                                v2cVar = o3cVar;
                            }
                        }
                        o3cVar.flags |= 1;
                        ArrayList arrayList5 = bbbVar.V0;
                        if (arrayList5 != null) {
                            o3cVar.stickers.addAll(arrayList5);
                        }
                        o3cVar.stickers = new ArrayList<>(bbbVar.U0);
                        v2cVar = o3cVar;
                    }
                } else {
                    n3c n3cVar = new n3c();
                    n3cVar.file = k1cVar;
                    qvb qvbVar = new qvb();
                    if (bbbVar.c0 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= bbbVar.c0.attributes.size()) {
                                break;
                            }
                            if (bbbVar.c0.attributes.get(i2) instanceof qvb) {
                                qvbVar = (qvb) bbbVar.c0.attributes.get(i2);
                                break;
                            }
                            i2++;
                        }
                    } else {
                        hba.w(this.e, qvbVar, null);
                    }
                    n3cVar.attributes.add(qvbVar);
                    qvbVar.supports_streaming = true;
                    int i3 = qvbVar.flags;
                    qvbVar.flags = i3 | 4;
                    qvbVar.preload_prefix_size = (int) this.y;
                    if (bbbVar.e0 >= 0) {
                        qvbVar.flags = i3 | 20;
                        qvbVar.video_start_ts = (r13 - (bbbVar.Z * bbbVar.h0)) / 1000.0d;
                    }
                    ArrayList arrayList6 = bbbVar.U0;
                    if (arrayList6 != null && (!arrayList6.isEmpty() || ((arrayList = bbbVar.V0) != null && !arrayList.isEmpty()))) {
                        n3cVar.flags |= 1;
                        ArrayList<c1c> arrayList7 = new ArrayList<>(bbbVar.U0);
                        n3cVar.stickers = arrayList7;
                        ArrayList arrayList8 = bbbVar.V0;
                        if (arrayList8 != null) {
                            arrayList7.addAll(arrayList8);
                        }
                        n3cVar.attributes.add(new nvb());
                    }
                    n3cVar.nosound_video = bbbVar.y == null && (bbbVar.Y || !bbbVar.K);
                    n3cVar.mime_type = "video/mp4";
                    v2cVar = n3cVar;
                }
            }
            int f = (!zhf.h(i).p() ? gg7.w1(i).r4.B1 : gg7.w1(i).r4.A1).f();
            long j = bbbVar.J0;
            long j2 = this.N;
            if (this.b) {
                if (j != 0) {
                    z0e z0eVar = new z0e();
                    z0eVar.bot = gg7.w1(i).s1(bbbVar.J0);
                    z0eVar.media = v2cVar;
                    z0eVar.lang_code = bbbVar.K0;
                    vmeVar2 = z0eVar;
                } else {
                    vme vmeVar3 = new vme();
                    vmeVar3.media_areas = new ArrayList<>();
                    vmeVar3.entities = new ArrayList<>();
                    vmeVar3.privacy_rules = new ArrayList<>();
                    vmeVar3.random_id = this.a;
                    vmeVar3.peer = gg7.w1(i).n1(j2);
                    vmeVar3.media = v2cVar;
                    vmeVar3.privacy_rules.addAll(arrayList2);
                    vmeVar3.pinned = bbbVar.G0;
                    vmeVar3.noforwards = !bbbVar.H0;
                    vmeVar3.albums = bbbVar.w0 != null ? new ArrayList<>(bbbVar.w0) : null;
                    c1c c1cVar = bbbVar.z;
                    if (c1cVar != null) {
                        vmeVar3.music = c1cVar;
                    }
                    CharSequence charSequence2 = bbbVar.C0;
                    if (charSequence2 != null) {
                        vmeVar3.flags |= 2;
                        CharSequence[] charSequenceArr = {charSequence2};
                        if (charSequence2.length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        if (gg7.w1(i).q5()) {
                            vmeVar3.entities = cw6.e0(i).Z(charSequenceArr, true, true);
                        } else {
                            vmeVar3.entities.clear();
                        }
                        if (charSequenceArr[0].length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        vmeVar3.caption = charSequenceArr[0].toString();
                    }
                    if (bbbVar.n) {
                        vmeVar3.flags |= 64;
                        vmeVar3.fwd_from_id = gg7.w1(i).p1(bbbVar.q);
                        vmeVar3.fwd_from_story = bbbVar.r;
                        vmeVar3.fwd_modified = !z;
                    }
                    int i4 = bbbVar.I0;
                    if (i4 == Integer.MAX_VALUE) {
                        vmeVar3.pinned = true;
                    } else {
                        vmeVar3.flags |= 8;
                        vmeVar3.period = i4;
                    }
                    vmeVar = vmeVar3;
                    if (bbbVar.T0 != null) {
                        for (int i5 = 0; i5 < bbbVar.T0.size(); i5++) {
                            r9c r9cVar = ((zlf) bbbVar.T0.get(i5)).N;
                            if (r9cVar != null) {
                                vmeVar3.media_areas.add(r9cVar);
                            }
                        }
                        boolean isEmpty = vmeVar3.media_areas.isEmpty();
                        vmeVar = vmeVar3;
                        if (!isEmpty) {
                            vmeVar3.flags |= 32;
                            vmeVar = vmeVar3;
                        }
                    }
                    vmeVar2 = vmeVar;
                }
            } else if (j != 0) {
                g1e g1eVar = new g1e();
                g1eVar.bot = gg7.w1(i).s1(bbbVar.J0);
                g1eVar.media = bbbVar.L0;
                g1eVar.new_media = v2cVar;
                g1eVar.lang_code = bbbVar.K0;
                vmeVar2 = g1eVar;
            } else {
                cme cmeVar = new cme();
                cmeVar.id = bbbVar.f;
                cmeVar.peer = gg7.w1(i).n1(j2);
                c1c c1cVar2 = bbbVar.z;
                if (c1cVar2 != null) {
                    cmeVar.music = c1cVar2;
                } else {
                    cmeVar.music = new d1c((byte) 1);
                }
                if (v2cVar != null && bbbVar.j) {
                    cmeVar.media = v2cVar;
                }
                if (bbbVar.k && (charSequence = bbbVar.C0) != null) {
                    cmeVar.flags |= 2;
                    CharSequence[] charSequenceArr2 = {charSequence};
                    if (charSequence.length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    if (gg7.w1(i).q5()) {
                        cmeVar.entities = cw6.e0(i).Z(charSequenceArr2, true, true);
                    } else {
                        cmeVar.entities.clear();
                    }
                    if (charSequenceArr2[0].length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    cmeVar.caption = charSequenceArr2[0].toString();
                }
                if (bbbVar.l) {
                    cmeVar.flags |= 4;
                    cmeVar.privacy_rules.addAll(arrayList2);
                }
                ArrayList arrayList9 = bbbVar.m;
                if (arrayList9 != null) {
                    cmeVar.media_areas.addAll(arrayList9);
                }
                if (bbbVar.T0 != null) {
                    for (int i6 = 0; i6 < bbbVar.T0.size(); i6++) {
                        r9c r9cVar2 = ((zlf) bbbVar.T0.get(i6)).N;
                        if (r9cVar2 != null) {
                            cmeVar.media_areas.add(r9cVar2);
                        }
                    }
                }
                boolean isEmpty2 = cmeVar.media_areas.isEmpty();
                vmeVar = cmeVar;
                if (!isEmpty2) {
                    cmeVar.flags |= 8;
                    vmeVar = cmeVar;
                }
                vmeVar2 = vmeVar;
            }
            o8b o8bVar = new o8b(this, b);
            boolean z2 = n21.a;
            this.x = ConnectionsManager.getInstance(i).sendRequest(vmeVar2, o8bVar, 64);
        }
        f3cVar = null;
        z = false;
        v2c v2cVar2 = f3cVar;
        v2cVar2 = f3cVar;
        if (f3cVar == null) {
            if (bbbVar.D()) {
            }
        }
        int f2 = (!zhf.h(i).p() ? gg7.w1(i).r4.B1 : gg7.w1(i).r4.A1).f();
        long j3 = bbbVar.J0;
        long j22 = this.N;
        if (this.b) {
        }
        o8b o8bVar2 = new o8b(this, b);
        boolean z22 = n21.a;
        this.x = ConnectionsManager.getInstance(i).sendRequest(vmeVar2, o8bVar2, 64);
    }

    public final void d() {
        bbb bbbVar = this.c;
        boolean z = false;
        if (bbbVar.b0) {
            v1c v1cVar = new v1c();
            TLRPC.Document document = this.c.c0;
            int i = gg7.A5;
            d1c d1cVar = new d1c((byte) 0);
            d1cVar.id = document.id;
            d1cVar.access_hash = document.access_hash;
            d1cVar.file_reference = document.file_reference;
            v1cVar.doc = d1cVar;
            c(v1cVar);
        } else if ((bbbVar.g || (bbbVar.n && bbbVar.t != null)) && !bbbVar.j && bbbVar.o0 == null) {
            c(null);
            return;
        }
        rcb rcbVar = this.c.E0;
        byte b = 1;
        if (rcbVar != null && rcbVar.a == 1) {
            z = true;
        }
        this.K = z;
        ws7.f(this.Q.a).a(this, ws7.W1);
        ws7.f(this.Q.a).a(this, ws7.X1);
        ws7.f(this.Q.a).a(this, ws7.Y1);
        ws7.f(this.Q.a).a(this, ws7.e2);
        ws7.f(this.Q.a).a(this, ws7.c2);
        ws7.f(this.Q.a).a(this, ws7.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            thc thcVar = new thc();
            thcVar.id = 1;
            String absolutePath = bbb.w(this.Q.a, "mp4").getAbsolutePath();
            thcVar.attachPath = absolutePath;
            this.e = absolutePath;
            this.I = new z77(this.Q.a, thcVar, null, false, false);
            this.c.s(new r8b(this, b));
        } else {
            File w = bbb.w(this.Q.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new q8b(this, w, (byte) 2));
        }
        Intent intent = new Intent(a.b, (Class<?>) StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.Q.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            qe4.g(th, true);
        }
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        t8b t8bVar = this.Q;
        int i3 = t8bVar.a;
        if (i == ws7.c2) {
            if (objArr[0] == this.I) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = ws7.d2;
        int i5 = ws7.J5;
        if (i == i4) {
            if (objArr[0] == this.I) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                ws7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * this.H >= 1000.0f) {
                    this.y = longValue;
                }
                le4.I(i3).p(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 <= 0 || this.y >= 0) {
                    return;
                }
                this.y = longValue2;
                return;
            }
            return;
        }
        if (i == ws7.e2) {
            if (objArr[0] == this.I) {
                if (!this.b) {
                    bbb bbbVar = this.c;
                    bbbVar.w = true;
                    jxb jxbVar = new jxb();
                    bbbVar.x = jxbVar;
                    jxbVar.code = 400;
                    jxbVar.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.M = true;
                    this.L = true;
                    t8bVar.w.d(bbbVar);
                }
                b();
                return;
            }
            return;
        }
        if (i == ws7.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 == null || !str2.equals(str3)) {
                return;
            }
            c((k1c) objArr[1]);
            return;
        }
        if (i == ws7.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 == null || !str4.equals(str5)) {
                return;
            }
            ws7.e().k(ws7.Y4, 1, rf6.M0(2131743866, null));
            b();
            return;
        }
        if (i == ws7.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue());
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            ws7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        bbb bbbVar = this.c;
        bbbVar.getClass();
        le4 I = le4.I(this.Q.a);
        String str = this.e;
        boolean z = !bbbVar.K;
        if (this.s) {
            bmf bmfVar = this.J;
            r6 = Math.max(1, (int) (bmfVar != null ? bmfVar.q : 0L));
        }
        I.j0(str, false, z, r6, bbbVar.K ? 33554432 : 16777216, true);
    }
}
