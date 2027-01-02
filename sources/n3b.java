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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class n3b implements fq7 {
    public long H;
    public n57 I;
    public bmf J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final long N;
    public n57 O;
    public nhb P;
    public final /* synthetic */ o3b Q;
    public final boolean b;
    public final s5b c;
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

    public n3b(o3b o3bVar, s5b s5bVar) {
        this.Q = o3bVar;
        this.c = s5bVar;
        this.b = s5bVar.g;
        File file = s5bVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = s5bVar.w;
        this.L = z;
        this.M = z;
        long j = s5bVar.J0;
        if (j != 0) {
            this.N = j;
            return;
        }
        if (s5bVar.g) {
            this.N = s5bVar.e;
            return;
        }
        r2c r2cVar = s5bVar.v0;
        if (r2cVar == null || (r2cVar instanceof a3c)) {
            this.N = yhf.h(o3bVar.a).n;
        } else {
            this.N = pth.m(r2cVar);
        }
    }

    public final void a() {
        o3b o3bVar = this.Q;
        int i = o3bVar.a;
        boolean z = this.M;
        s5b s5bVar = this.c;
        if (z) {
            o3bVar.w.b(s5bVar);
            ((ArrayList) o3bVar.b.f(this.N)).remove(this);
        }
        this.w = true;
        if (s5bVar.D()) {
            MediaController.x().c(this.I);
        }
        sc4.I(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        rs0 rs0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        rs0 rs0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        o3b o3bVar = this.Q;
        int i = o3bVar.a;
        jq7.f(i).n(this, jq7.W1);
        jq7.f(i).n(this, jq7.X1);
        jq7.f(i).n(this, jq7.Y1);
        jq7.f(i).n(this, jq7.e2);
        jq7.f(i).n(this, jq7.c2);
        jq7.f(i).n(this, jq7.d2);
        boolean z = this.M;
        long j = this.N;
        if (!z && (arrayList = (ArrayList) o3bVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) o3bVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                o3bVar.d = 0;
            } else {
                o3bVar.d++;
            }
        }
        boolean z2 = this.b;
        s5b s5bVar = this.c;
        if (z2 && (hashMap = (HashMap) o3bVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(s5bVar.f));
        }
        if (this.P != null) {
            g3b z3 = o3bVar.z(4, -1, this.N, false);
            if (s5bVar == null || !s5bVar.g) {
                if (z3 instanceof a3b) {
                    ((a3b) z3).I(this.P);
                }
                String str = s5bVar.K0;
                nhb nhbVar = this.P;
                LongSparseArray longSparseArray5 = rs0.J;
                if (longSparseArray5 != null && (longSparseArray2 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    a3b a3bVar = (a3b) longSparseArray2.get(j);
                    int i2 = a3bVar.c;
                    ArrayList arrayList3 = a3bVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(a3bVar.E, str)) {
                            a3bVar.I(nhbVar);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            d3b d3bVar = a3bVar.q;
                            pm.r(d3bVar);
                            pm.h3(d3bVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = rs0.I;
                if (longSparseArray6 != null && (longSparseArray = (LongSparseArray) longSparseArray6.get(i)) != null && (rs0Var = (rs0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList4 = rs0Var.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        a3b a3bVar2 = (a3b) arrayList4.get(i3);
                        if (a3bVar2.c == i && TextUtils.equals(a3bVar2.E, str)) {
                            a3bVar2.I(nhbVar);
                        }
                    }
                }
            } else {
                if (z3 instanceof a3b) {
                    ((a3b) z3).G(s5bVar.L0, this.P);
                }
                String str2 = s5bVar.K0;
                c1c c1cVar = s5bVar.L0;
                nhb nhbVar2 = this.P;
                LongSparseArray longSparseArray7 = rs0.J;
                if (longSparseArray7 != null && (longSparseArray4 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    a3b a3bVar3 = (a3b) longSparseArray4.get(j);
                    int i4 = a3bVar3.c;
                    ArrayList arrayList5 = a3bVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(a3bVar3.E, str2)) {
                            a3bVar3.G(c1cVar, nhbVar2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            d3b d3bVar2 = a3bVar3.q;
                            pm.r(d3bVar2);
                            pm.h3(d3bVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = rs0.I;
                if (longSparseArray8 != null && (longSparseArray3 = (LongSparseArray) longSparseArray8.get(i)) != null && (rs0Var2 = (rs0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList6 = rs0Var2.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        a3b a3bVar4 = (a3b) arrayList6.get(i5);
                        if (a3bVar4.c == i && TextUtils.equals(a3bVar4.E, str2)) {
                            a3bVar4.G(c1cVar, nhbVar2);
                        }
                    }
                }
            }
            this.P = null;
        }
        jq7.f(i).k(jq7.E5, new Object[0]);
        if (s5bVar != null && !s5bVar.h && !this.d) {
            s5bVar.i(false);
            this.d = true;
        }
        jq7.e().k(jq7.K5, this.e);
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
    public final void c(qzb qzbVar) {
        x1c x1cVar;
        boolean z;
        dne dneVar;
        dne dneVar2;
        CharSequence charSequence;
        ArrayList arrayList;
        fec fecVar;
        x1c x1cVar2;
        int i = this.Q.a;
        if (this.w) {
            return;
        }
        s5b s5bVar = this.c;
        s5bVar.getClass();
        ArrayList arrayList2 = s5bVar.F0;
        byte b = 0;
        if (s5bVar.n && !s5bVar.j && (fecVar = s5bVar.t) != null) {
            if (fecVar instanceof kec) {
                f1c f1cVar = new f1c();
                izb izbVar = new izb((byte) 0);
                fec fecVar2 = s5bVar.t;
                dsb dsbVar = fecVar2.document;
                izbVar.id = dsbVar.id;
                izbVar.access_hash = dsbVar.access_hash;
                izbVar.file_reference = dsbVar.file_reference;
                f1cVar.id = izbVar;
                f1cVar.spoiler = fecVar2.spoiler;
                x1cVar2 = f1cVar;
            } else if (fecVar instanceof zec) {
                o1c o1cVar = new o1c();
                h3c h3cVar = new h3c((byte) 0);
                TLRPC.Photo photo = s5bVar.t.photo;
                h3cVar.id = photo.id;
                h3cVar.access_hash = photo.access_hash;
                h3cVar.file_reference = photo.file_reference;
                o1cVar.id = h3cVar;
                x1cVar2 = o1cVar;
            }
            z = true;
            x1cVar = x1cVar2;
            x1c x1cVar3 = x1cVar;
            x1cVar3 = x1cVar;
            if (x1cVar == null && qzbVar != null) {
                if (s5bVar.D()) {
                    x1c x1cVar4 = new x1c();
                    x1cVar4.file = qzbVar;
                    MimeTypeMap singleton = MimeTypeMap.getSingleton();
                    int lastIndexOf = this.e.lastIndexOf(46);
                    x1cVar4.mime_type = singleton.getMimeTypeFromExtension(lastIndexOf != -1 ? this.e.substring(lastIndexOf + 1).toLowerCase() : "txt");
                    ArrayList arrayList3 = s5bVar.U0;
                    x1cVar3 = x1cVar4;
                    if (arrayList3 != null) {
                        if (arrayList3.isEmpty()) {
                            ArrayList arrayList4 = s5bVar.V0;
                            x1cVar3 = x1cVar4;
                            if (arrayList4 != null) {
                                x1cVar3 = x1cVar4;
                            }
                        }
                        x1cVar4.flags |= 1;
                        ArrayList arrayList5 = s5bVar.V0;
                        if (arrayList5 != null) {
                            x1cVar4.stickers.addAll(arrayList5);
                        }
                        x1cVar4.stickers = new ArrayList<>(s5bVar.U0);
                        x1cVar3 = x1cVar4;
                    }
                } else {
                    w1c w1cVar = new w1c();
                    w1cVar.file = qzbVar;
                    psb psbVar = new psb();
                    if (s5bVar.c0 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= s5bVar.c0.attributes.size()) {
                                break;
                            }
                            if (s5bVar.c0.attributes.get(i2) instanceof psb) {
                                psbVar = (psb) s5bVar.c0.attributes.get(i2);
                                break;
                            }
                            i2++;
                        }
                    } else {
                        u6a.w(this.e, psbVar, null);
                    }
                    w1cVar.attributes.add(psbVar);
                    psbVar.supports_streaming = true;
                    int i3 = psbVar.flags;
                    psbVar.flags = i3 | 4;
                    psbVar.preload_prefix_size = (int) this.y;
                    if (s5bVar.e0 >= 0) {
                        psbVar.flags = i3 | 20;
                        psbVar.video_start_ts = (r13 - (s5bVar.Z * s5bVar.h0)) / 1000.0d;
                    }
                    ArrayList arrayList6 = s5bVar.U0;
                    if (arrayList6 != null && (!arrayList6.isEmpty() || ((arrayList = s5bVar.V0) != null && !arrayList.isEmpty()))) {
                        w1cVar.flags |= 1;
                        ArrayList<hzb> arrayList7 = new ArrayList<>(s5bVar.U0);
                        w1cVar.stickers = arrayList7;
                        ArrayList arrayList8 = s5bVar.V0;
                        if (arrayList8 != null) {
                            arrayList7.addAll(arrayList8);
                        }
                        w1cVar.attributes.add(new ksb());
                    }
                    w1cVar.nosound_video = s5bVar.y == null && (s5bVar.Y || !s5bVar.K);
                    w1cVar.mime_type = "video/mp4";
                    x1cVar3 = w1cVar;
                }
            }
            int f = (!yhf.h(i).p() ? rd7.w1(i).r4.B1 : rd7.w1(i).r4.A1).f();
            long j = s5bVar.J0;
            long j2 = this.N;
            if (this.b) {
                if (j != 0) {
                    e1e e1eVar = new e1e();
                    e1eVar.bot = rd7.w1(i).s1(s5bVar.J0);
                    e1eVar.media = x1cVar3;
                    e1eVar.lang_code = s5bVar.K0;
                    dneVar2 = e1eVar;
                } else {
                    dne dneVar3 = new dne();
                    dneVar3.media_areas = new ArrayList<>();
                    dneVar3.entities = new ArrayList<>();
                    dneVar3.privacy_rules = new ArrayList<>();
                    dneVar3.random_id = this.a;
                    dneVar3.peer = rd7.w1(i).n1(j2);
                    dneVar3.media = x1cVar3;
                    dneVar3.privacy_rules.addAll(arrayList2);
                    dneVar3.pinned = s5bVar.G0;
                    dneVar3.noforwards = !s5bVar.H0;
                    dneVar3.albums = s5bVar.w0 != null ? new ArrayList<>(s5bVar.w0) : null;
                    hzb hzbVar = s5bVar.z;
                    if (hzbVar != null) {
                        dneVar3.music = hzbVar;
                    }
                    CharSequence charSequence2 = s5bVar.C0;
                    if (charSequence2 != null) {
                        dneVar3.flags |= 2;
                        CharSequence[] charSequenceArr = {charSequence2};
                        if (charSequence2.length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        if (rd7.w1(i).q5()) {
                            dneVar3.entities = ut6.e0(i).Z(charSequenceArr, true, true);
                        } else {
                            dneVar3.entities.clear();
                        }
                        if (charSequenceArr[0].length() > f) {
                            charSequenceArr[0] = charSequenceArr[0].subSequence(0, f);
                        }
                        dneVar3.caption = charSequenceArr[0].toString();
                    }
                    if (s5bVar.n) {
                        dneVar3.flags |= 64;
                        dneVar3.fwd_from_id = rd7.w1(i).p1(s5bVar.q);
                        dneVar3.fwd_from_story = s5bVar.r;
                        dneVar3.fwd_modified = !z;
                    }
                    int i4 = s5bVar.I0;
                    if (i4 == Integer.MAX_VALUE) {
                        dneVar3.pinned = true;
                    } else {
                        dneVar3.flags |= 8;
                        dneVar3.period = i4;
                    }
                    dneVar = dneVar3;
                    if (s5bVar.T0 != null) {
                        for (int i5 = 0; i5 < s5bVar.T0.size(); i5++) {
                            m8c m8cVar = ((zlf) s5bVar.T0.get(i5)).N;
                            if (m8cVar != null) {
                                dneVar3.media_areas.add(m8cVar);
                            }
                        }
                        boolean isEmpty = dneVar3.media_areas.isEmpty();
                        dneVar = dneVar3;
                        if (!isEmpty) {
                            dneVar3.flags |= 32;
                            dneVar = dneVar3;
                        }
                    }
                    dneVar2 = dneVar;
                }
            } else if (j != 0) {
                l1e l1eVar = new l1e();
                l1eVar.bot = rd7.w1(i).s1(s5bVar.J0);
                l1eVar.media = s5bVar.L0;
                l1eVar.new_media = x1cVar3;
                l1eVar.lang_code = s5bVar.K0;
                dneVar2 = l1eVar;
            } else {
                kme kmeVar = new kme();
                kmeVar.id = s5bVar.f;
                kmeVar.peer = rd7.w1(i).n1(j2);
                hzb hzbVar2 = s5bVar.z;
                if (hzbVar2 != null) {
                    kmeVar.music = hzbVar2;
                } else {
                    kmeVar.music = new izb((byte) 1);
                }
                if (x1cVar3 != null && s5bVar.j) {
                    kmeVar.media = x1cVar3;
                }
                if (s5bVar.k && (charSequence = s5bVar.C0) != null) {
                    kmeVar.flags |= 2;
                    CharSequence[] charSequenceArr2 = {charSequence};
                    if (charSequence.length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    if (rd7.w1(i).q5()) {
                        kmeVar.entities = ut6.e0(i).Z(charSequenceArr2, true, true);
                    } else {
                        kmeVar.entities.clear();
                    }
                    if (charSequenceArr2[0].length() > f) {
                        charSequenceArr2[0] = charSequenceArr2[0].subSequence(0, f);
                    }
                    kmeVar.caption = charSequenceArr2[0].toString();
                }
                if (s5bVar.l) {
                    kmeVar.flags |= 4;
                    kmeVar.privacy_rules.addAll(arrayList2);
                }
                ArrayList arrayList9 = s5bVar.m;
                if (arrayList9 != null) {
                    kmeVar.media_areas.addAll(arrayList9);
                }
                if (s5bVar.T0 != null) {
                    for (int i6 = 0; i6 < s5bVar.T0.size(); i6++) {
                        m8c m8cVar2 = ((zlf) s5bVar.T0.get(i6)).N;
                        if (m8cVar2 != null) {
                            kmeVar.media_areas.add(m8cVar2);
                        }
                    }
                }
                boolean isEmpty2 = kmeVar.media_areas.isEmpty();
                dneVar = kmeVar;
                if (!isEmpty2) {
                    kmeVar.flags |= 8;
                    dneVar = kmeVar;
                }
                dneVar2 = dneVar;
            }
            j3b j3bVar = new j3b(this, b);
            boolean z2 = i21.a;
            this.x = ConnectionsManager.getInstance(i).sendRequest(dneVar2, j3bVar, 64);
        }
        x1cVar = null;
        z = false;
        x1c x1cVar32 = x1cVar;
        x1cVar32 = x1cVar;
        if (x1cVar == null) {
            if (s5bVar.D()) {
            }
        }
        int f2 = (!yhf.h(i).p() ? rd7.w1(i).r4.B1 : rd7.w1(i).r4.A1).f();
        long j3 = s5bVar.J0;
        long j22 = this.N;
        if (this.b) {
        }
        j3b j3bVar2 = new j3b(this, b);
        boolean z22 = i21.a;
        this.x = ConnectionsManager.getInstance(i).sendRequest(dneVar2, j3bVar2, 64);
    }

    public final void d() {
        s5b s5bVar = this.c;
        boolean z = false;
        if (s5bVar.b0) {
            b0c b0cVar = new b0c();
            dsb dsbVar = this.c.c0;
            int i = rd7.A5;
            izb izbVar = new izb((byte) 0);
            izbVar.id = dsbVar.id;
            izbVar.access_hash = dsbVar.access_hash;
            izbVar.file_reference = dsbVar.file_reference;
            b0cVar.doc = izbVar;
            c(b0cVar);
        } else if ((s5bVar.g || (s5bVar.n && s5bVar.t != null)) && !s5bVar.j && s5bVar.o0 == null) {
            c(null);
            return;
        }
        h7b h7bVar = this.c.E0;
        byte b = 1;
        if (h7bVar != null && h7bVar.a == 1) {
            z = true;
        }
        this.K = z;
        jq7.f(this.Q.a).a(this, jq7.W1);
        jq7.f(this.Q.a).a(this, jq7.X1);
        jq7.f(this.Q.a).a(this, jq7.Y1);
        jq7.f(this.Q.a).a(this, jq7.e2);
        jq7.f(this.Q.a).a(this, jq7.c2);
        jq7.f(this.Q.a).a(this, jq7.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            lgc lgcVar = new lgc();
            lgcVar.id = 1;
            String absolutePath = s5b.w(this.Q.a, "mp4").getAbsolutePath();
            lgcVar.attachPath = absolutePath;
            this.e = absolutePath;
            this.I = new n57(this.Q.a, lgcVar, null, false, false);
            this.c.s(new m3b(this, b));
        } else {
            File w = s5b.w(this.Q.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new l3b(this, w, (byte) 2));
        }
        Intent intent = new Intent(a.b, (Class<?>) StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.Q.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            xc4.g(th, true);
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        o3b o3bVar = this.Q;
        int i3 = o3bVar.a;
        if (i == jq7.c2) {
            if (objArr[0] == this.I) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = jq7.d2;
        int i5 = jq7.J5;
        if (i == i4) {
            if (objArr[0] == this.I) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                jq7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * this.H >= 1000.0f) {
                    this.y = longValue;
                }
                sc4.I(i3).p(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 <= 0 || this.y >= 0) {
                    return;
                }
                this.y = longValue2;
                return;
            }
            return;
        }
        if (i == jq7.e2) {
            if (objArr[0] == this.I) {
                if (!this.b) {
                    s5b s5bVar = this.c;
                    s5bVar.w = true;
                    bvb bvbVar = new bvb();
                    s5bVar.x = bvbVar;
                    bvbVar.code = 400;
                    bvbVar.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.M = true;
                    this.L = true;
                    o3bVar.w.d(s5bVar);
                }
                b();
                return;
            }
            return;
        }
        if (i == jq7.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 == null || !str2.equals(str3)) {
                return;
            }
            c((qzb) objArr[1]);
            return;
        }
        if (i == jq7.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 == null || !str4.equals(str5)) {
                return;
            }
            jq7.e().k(jq7.Y4, 1, md6.M0(2131743804, null));
            b();
            return;
        }
        if (i == jq7.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue());
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            jq7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        s5b s5bVar = this.c;
        s5bVar.getClass();
        sc4 I = sc4.I(this.Q.a);
        String str = this.e;
        boolean z = !s5bVar.K;
        if (this.s) {
            bmf bmfVar = this.J;
            r6 = Math.max(1, (int) (bmfVar != null ? bmfVar.q : 0L));
        }
        I.j0(str, false, z, r6, s5bVar.K ? 33554432 : 16777216, true);
    }
}
