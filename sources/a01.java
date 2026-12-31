// default package

import android.graphics.drawable.Drawable;
import android.opengl.GLES20;
import android.text.TextUtils;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a01 implements jpf {
    public final /* synthetic */ byte a;
    public boolean b;
    public int c;
    public Object d;
    public Object e;

    public a01(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.d = new Object();
                this.e = new cu(0);
                break;
            default:
                this.d = ByteBuffer.allocateDirect(2048).order(ByteOrder.nativeOrder());
                this.e = new float[4];
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0180 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a01 e(int i, String str) {
        int i2;
        int i3;
        int i4;
        wf7 wf7Var;
        int i5;
        int i6;
        int i7;
        int i8;
        wf7 wf7Var2;
        int[] iArr;
        int indexOf;
        int i9;
        int indexOf2;
        String str2 = str;
        wf7 wf7Var3 = null;
        if (str2 == null) {
            return null;
        }
        int i10 = 0;
        int i11 = 1;
        if (!str2.startsWith("@") || (indexOf2 = str2.indexOf("^")) < 0) {
            i2 = 0;
        } else {
            i2 = Utilities.A(str2.substring(1, indexOf2)).intValue();
            str2 = str2.substring(indexOf2 + 1);
        }
        a01 a01Var = new a01(i, i2);
        String[] split = str2.split(";");
        int i12 = 0;
        while (i12 < split.length) {
            String str3 = split[i12];
            if (str3 == null || str3.isEmpty() || str3.charAt(i10) != '#') {
                i3 = i10;
                i4 = i11;
            } else {
                boolean z = (str3.length() <= i11 || str3.charAt(i11) != 'H') ? i10 : i11;
                int i13 = z != 0 ? 2 : i11;
                if (str3.length() <= i13 || str3.charAt(i13) != '[' || (indexOf = str3.indexOf(93)) <= i13) {
                    i6 = i10;
                    i7 = i6;
                } else {
                    String substring = str3.substring(i13 + 1, indexOf);
                    if (substring.contains(",")) {
                        String[] split2 = substring.split(",");
                        i7 = Utilities.A(split2[i10]).intValue();
                        i9 = Utilities.A(split2[i11]).intValue();
                    } else {
                        i7 = Utilities.A(substring).intValue();
                        i9 = i10;
                    }
                    int i14 = indexOf + 1;
                    i6 = i9;
                    i13 = i14;
                }
                int indexOf3 = str3.indexOf(123);
                if (indexOf3 < 0) {
                    wf7Var = wf7Var3;
                    i3 = i10;
                    i5 = i11;
                } else {
                    try {
                        wf7Var2 = new wf7();
                        i3 = i10;
                    } catch (Exception e) {
                        e = e;
                        i3 = i10;
                    }
                    try {
                        iArr = wf7Var2.h;
                        i8 = i11;
                    } catch (Exception e2) {
                        e = e2;
                        i8 = i11;
                        boolean z2 = i8;
                        qe4.g(e, z2);
                        i4 = z2;
                        wf7Var = null;
                        i5 = i4;
                        if (wf7Var != null) {
                        }
                        i12++;
                        i11 = i5;
                        i10 = i3;
                        wf7Var3 = null;
                    }
                    try {
                        int[] iArr2 = wf7Var2.g;
                        wf7Var2.c = Utilities.A(str3.substring(i13, indexOf3)).intValue();
                        wf7Var2.d = z;
                        wf7Var2.e = i7;
                        wf7Var2.f = i6;
                        String[] split3 = str3.substring(indexOf3 + 1, str3.length() - 1).split("@");
                        String[] split4 = split3[i3].split(",");
                        int i15 = i3;
                        while (i15 < 6) {
                            int i16 = i15 + 1;
                            iArr2[i15] = split4.length >= i16 ? Utilities.A(split4[i15]).intValue() : iArr2[i3];
                            i15 = i16;
                        }
                        if (split3.length >= 2) {
                            String[] split5 = split3[i8].split(",");
                            int i17 = i3;
                            while (i17 < 6) {
                                int i18 = i17 + 1;
                                iArr[i17] = split5.length >= i18 ? Utilities.A(split5[i17]).intValue() : iArr[i3];
                                i17 = i18;
                            }
                        } else {
                            for (int i19 = i3; i19 < 6; i19++) {
                                iArr[i19] = iArr2[i19];
                            }
                        }
                        wf7Var = wf7Var2;
                        i5 = i8;
                    } catch (Exception e3) {
                        e = e3;
                        boolean z22 = i8;
                        qe4.g(e, z22);
                        i4 = z22;
                        wf7Var = null;
                        i5 = i4;
                        if (wf7Var != null) {
                        }
                        i12++;
                        i11 = i5;
                        i10 = i3;
                        wf7Var3 = null;
                    }
                }
                if (wf7Var != null) {
                    wf7Var.b = (wf7Var.c >= 7 || i != 0) ? i3 : i5;
                    if (!wf7Var.d) {
                        ((ArrayList) a01Var.d).add(wf7Var);
                    }
                    ((bm6) a01Var.e).k(wf7Var.c, wf7Var);
                }
                i12++;
                i11 = i5;
                i10 = i3;
                wf7Var3 = null;
            }
            wf7Var = null;
            i5 = i4;
            if (wf7Var != null) {
            }
            i12++;
            i11 = i5;
            i10 = i3;
            wf7Var3 = null;
        }
        return a01Var;
    }

    public static a01 f(int i, ekd ekdVar) {
        try {
            a01 a01Var = new a01(i, ekdVar.hash);
            for (int i2 = 0; i2 < ekdVar.colors.size(); i2++) {
                wf7 b = wf7.b(ekdVar.colors.get(i2));
                if (b != null) {
                    b.b = b.c < 7 && i == 0;
                    if (!b.d) {
                        ((ArrayList) a01Var.d).add(b);
                    }
                    ((bm6) a01Var.e).k(b.c, b);
                }
            }
            return a01Var;
        } catch (Exception e) {
            qe4.g(e, true);
            return null;
        }
    }

    public static c6c h(m2a m2aVar) {
        if (m2aVar.d == null) {
            d6c d6cVar = new d6c();
            stc stcVar = m2aVar.b;
            d6cVar.id = stcVar.id;
            d6cVar.access_hash = stcVar.access_hash;
            return d6cVar;
        }
        e6c e6cVar = new e6c();
        t1c t1cVar = m2aVar.d;
        e6cVar.id = t1cVar.id;
        e6cVar.parts = t1cVar.parts;
        e6cVar.md5_checksum = t1cVar.md5_checksum;
        e6cVar.file_hash = m2aVar.f;
        e6cVar.secret = m2aVar.e;
        return e6cVar;
    }

    public static void o(m2a m2aVar, stc stcVar) {
        le4.I(zhf.w0);
        File L = le4.L(m2aVar);
        String str = m2aVar.b.dc_id + "_" + m2aVar.b.id;
        le4.I(zhf.w0);
        File L2 = le4.L(stcVar);
        String str2 = stcVar.dc_id + "_" + stcVar.id;
        L.renameTo(L2);
        sq5.z().P(str, str2, null);
    }

    public final int a(int i, boolean z) {
        ArrayList arrayList = (ArrayList) this.d;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            wf7 wf7Var = (wf7) arrayList.get(i3);
            if (!wf7Var.d && i >= wf7Var.l(z)) {
                i2++;
            }
        }
        return i2;
    }

    public final cca b(yda ydaVar) {
        cca ccaVar;
        synchronized (this.d) {
            int l = l();
            ccaVar = new cca(l, ydaVar);
            if (this.b) {
                ccaVar.p();
            } else {
                ((cu) this.e).put(Integer.valueOf(l), ccaVar);
            }
        }
        return ccaVar;
    }

    public final void c(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Object obj = kpf.v0;
        if (i == 2) {
            Drawable[] drawableArr = PhotoViewer.m9;
            photoViewer.n();
            boolean z = true;
            if (photoViewer.g2 == 1) {
                photoViewer.l();
                photoViewer.j8 = -1L;
            }
            uh8 uh8Var = photoViewer.j0;
            if (uh8Var == null || !uh8Var.y) {
                bof bofVar = photoViewer.J2;
                if (bofVar == null || !bofVar.c0()) {
                    z = false;
                }
            } else {
                z = uh8Var.K;
            }
            this.b = z;
            if (z) {
                photoViewer.K2 = false;
                photoViewer.q1();
                photoViewer.i0.invalidate();
            }
        }
    }

    public final void d(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        ke8 ke8Var = (ke8) this.d;
        if (ke8Var != null) {
            pm.r(ke8Var);
            ((ke8) this.d).run();
        }
        Drawable[] drawableArr = PhotoViewer.m9;
        photoViewer.n();
        int i2 = photoViewer.g2;
        if (i2 == 1 && photoViewer.D2 != null) {
            Object obj = kpf.v0;
            if (i == 2) {
                photoViewer.l();
                photoViewer.j8 = photoViewer.J8;
                if (photoViewer.k8 == this.c) {
                    photoViewer.o();
                    return;
                }
                return;
            }
        }
        if (i2 == 1 || this.b) {
            photoViewer.K2 = false;
            photoViewer.s1();
        }
    }

    public final wf7 g(int i) {
        return (wf7) ((bm6) this.e).f(i);
    }

    public final int i(boolean z) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            wf7 wf7Var = (wf7) arrayList.get(i2);
            if (!wf7Var.d) {
                i = Math.max(i, wf7Var.l(z));
            }
        }
        return i;
    }

    public final int j() {
        ArrayList arrayList = (ArrayList) this.d;
        int i = i(false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            wf7 wf7Var = (wf7) arrayList.get(i2);
            if (!wf7Var.d) {
                i = Math.min(i, wf7Var.e);
            }
        }
        return i;
    }

    public final boolean k() {
        boolean z = this.b;
        ArrayList arrayList = (ArrayList) this.d;
        boolean z2 = true;
        boolean z3 = false;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((wf7) arrayList.get(i)).e > 0) {
                z2 = false;
            }
            if (((wf7) arrayList.get(i)).c < 7) {
                z3 = true;
            }
        }
        if (z && !z2) {
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    z2 = true;
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                if (((wf7) obj).f > 0) {
                    z2 = false;
                    break;
                }
            }
        }
        return z2 || !(z || z3);
    }

    public final int l() {
        int i;
        synchronized (this.d) {
            i = this.c;
            this.c = i + 1;
        }
        return i;
    }

    public final void m(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        if (photoViewer.J2 == null) {
            return;
        }
        if (photoViewer.g2 == 1) {
            s(0);
        }
        q(f);
    }

    public final void n(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        bof bofVar = photoViewer.J2;
        if (bofVar == null) {
            return;
        }
        if (bofVar.c0()) {
            photoViewer.K2 = false;
            photoViewer.J2.f0();
            photoViewer.i0.invalidate();
        }
        s(2);
        q(f);
        photoViewer.t3.h(false, 1.0f);
        photoViewer.g8.setProgress(f);
        photoViewer.R2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p(duc ducVar, String str, String str2, duc ducVar2, String str3, ArrayList arrayList, m2a m2aVar, ArrayList arrayList2, m2a m2aVar2, m2a m2aVar3, Runnable runnable, nw3 nw3Var) {
        f6c f6cVar;
        buc bucVar;
        f6c f6cVar2;
        int i;
        boolean z = this.b;
        x68 x68Var = (x68) this.e;
        if (!TextUtils.isEmpty(str2)) {
            f6cVar = new f6c();
            f6cVar.type = ducVar.type;
            f6cVar.flags |= 1;
            hm2 l1 = x68Var.l1(pm.k1(str2));
            qtc qtcVar = new qtc();
            f6cVar.data = qtcVar;
            qtcVar.data = (byte[]) l1.d;
            qtcVar.data_hash = (byte[]) l1.e;
            qtcVar.secret = (byte[]) l1.b;
        } else if (TextUtils.isEmpty(str)) {
            f6cVar = null;
        } else {
            suc sucVar = (suc) this.d;
            if (sucVar == suc.d) {
                auc aucVar = new auc();
                aucVar.email = str;
                bucVar = aucVar;
            } else {
                if (sucVar != suc.s) {
                    return;
                }
                buc bucVar2 = new buc();
                bucVar2.phone = str;
                bucVar = bucVar2;
            }
            f6c f6cVar3 = new f6c();
            f6cVar3.type = ducVar.type;
            f6cVar3.flags |= 32;
            f6cVar3.plain_data = bucVar;
            f6cVar = f6cVar3;
        }
        if (!z && f6cVar == null) {
            if (nw3Var != null) {
                nw3Var.W(null, null);
                return;
            }
            return;
        }
        if (ducVar2 != null) {
            f6c f6cVar4 = new f6c();
            f6cVar4.type = ducVar2.type;
            if (!TextUtils.isEmpty(str3)) {
                f6cVar4.flags |= 1;
                hm2 l12 = x68Var.l1(pm.k1(str3));
                qtc qtcVar2 = new qtc();
                f6cVar4.data = qtcVar2;
                qtcVar2.data = (byte[]) l12.d;
                qtcVar2.data_hash = (byte[]) l12.e;
                qtcVar2.secret = (byte[]) l12.b;
            }
            if (m2aVar2 != null) {
                f6cVar4.front_side = h(m2aVar2);
                f6cVar4.flags |= 2;
            }
            if (m2aVar3 != null) {
                f6cVar4.reverse_side = h(m2aVar3);
                f6cVar4.flags |= 4;
            }
            if (m2aVar != null) {
                f6cVar4.selfie = h(m2aVar);
                f6cVar4.flags |= 8;
            }
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                f6cVar4.flags |= 64;
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    f6cVar4.translation.add(h((m2a) arrayList2.get(i2)));
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                f6cVar4.flags |= 16;
                int size2 = arrayList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    f6cVar4.files.add(h((m2a) arrayList.get(i3)));
                }
            }
            if (!z) {
                f6cVar2 = f6cVar4;
                ayd aydVar = new ayd();
                aydVar.value = f6cVar;
                aydVar.secure_secret_id = x68Var.f1;
                i = ((e) x68Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(aydVar, new h68(this, nw3Var, str, aydVar, ducVar2, ducVar, arrayList, m2aVar, m2aVar2, m2aVar3, arrayList2, str2, str3, runnable, this, f6cVar2));
            }
            f6cVar = f6cVar4;
        }
        f6cVar2 = null;
        ayd aydVar2 = new ayd();
        aydVar2.value = f6cVar;
        aydVar2.secure_secret_id = x68Var.f1;
        i = ((e) x68Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(aydVar2, new h68(this, nw3Var, str, aydVar2, ducVar2, ducVar, arrayList, m2aVar, m2aVar2, m2aVar3, arrayList2, str2, str3, runnable, this, f6cVar2));
    }

    public final void q(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        this.c = (int) (photoViewer.w8 * f);
        if (oia.o() != 2) {
            if (((ke8) this.d) == null) {
                ke8 ke8Var = new ke8(this, (byte) 3);
                this.d = ke8Var;
                pm.i3(ke8Var, 100L);
                return;
            }
            return;
        }
        photoViewer.D1(this.c);
        if (photoViewer.g2 == 1) {
            long j = this.c;
            photoViewer.l8 = j;
            if (photoViewer.k8 != j) {
                photoViewer.k8 = -1L;
            }
        }
        this.d = null;
    }

    public final int r(float[] fArr) {
        float[] fArr2 = (float[]) this.e;
        ByteBuffer byteBuffer = (ByteBuffer) this.d;
        if (this.c == 0) {
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            int i = iArr[0];
            this.c = i;
            GLES20.glBindTexture(3553, i);
            GLES20.glTexParameteri(3553, 10241, 9728);
            GLES20.glTexParameteri(3553, 10240, 9728);
            GLES20.glTexParameteri(3553, 10242, 10497);
            GLES20.glTexParameteri(3553, 10243, 33071);
        }
        boolean z = this.b;
        int i2 = 0;
        while (true) {
            if (!z) {
                System.arraycopy(fArr, 0, fArr2, 0, 4);
                byteBuffer.position(0);
                for (int i3 = 0; i3 < 512; i3++) {
                    int max = Math.max(0, Math.min(65535, Math.round(nt9.b(i3, fArr) * 2.0f * 65535.0f)));
                    byteBuffer.put((byte) (max >> 8)).put((byte) (max & ws7.d4)).put((byte) 0).put((byte) -1);
                }
                byteBuffer.position(0);
                GLES20.glBindTexture(3553, this.c);
                GLES20.glTexImage2D(3553, 0, 6408, 512, 1, 0, 6408, 5121, (ByteBuffer) this.d);
                this.b = true;
            } else {
                if (i2 >= 4) {
                    break;
                }
                z = fArr2[i2] == fArr[i2];
                i2++;
            }
        }
        return this.c;
    }

    public final void s(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        if (photoViewer.g2 == 1) {
            if (i == 0) {
                float progress = photoViewer.g8.getProgress();
                photoViewer.K8 = progress;
                photoViewer.J8 = (long) (photoViewer.w8 * 1000.0f * progress);
            } else if (photoViewer.G1 != null) {
                if (photoViewer.g8.getLeftProgress() > photoViewer.K8 || photoViewer.g8.getRightProgress() < photoViewer.K8) {
                    photoViewer.G1.setVideoThumbVisible(false);
                    float f = photoViewer.w8 * 1000.0f;
                    if (i == 1) {
                        photoViewer.J8 = (long) (photoViewer.g8.getLeftProgress() * f);
                    } else {
                        photoViewer.J8 = (long) (photoViewer.g8.getRightProgress() * f);
                    }
                    photoViewer.j8 = -1L;
                }
            }
        }
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                ArrayList arrayList = (ArrayList) this.d;
                StringBuilder sb = new StringBuilder();
                int i = this.c;
                if (i != 0) {
                    sb.append("@");
                    sb.append(i);
                    sb.append("^");
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    wf7 wf7Var = (wf7) arrayList.get(i2);
                    if (i2 > 0) {
                        sb.append(";");
                    }
                    int[] iArr = wf7Var.h;
                    int[] iArr2 = wf7Var.g;
                    sb.append("#");
                    if (wf7Var.d) {
                        sb.append("H");
                    }
                    if (wf7Var.e != 0 || wf7Var.f != 0) {
                        sb.append("[");
                        sb.append(wf7Var.e);
                        sb.append(",");
                        sb.append(wf7Var.f);
                        sb.append("]");
                    }
                    sb.append(wf7Var.c);
                    sb.append("{");
                    sb.append(iArr2[0]);
                    if (iArr2[1] != iArr2[0]) {
                        sb.append(",");
                        sb.append(iArr2[1]);
                        int i3 = iArr2[2];
                        int i4 = iArr2[0];
                        if (i3 != i4 || iArr2[3] != i4) {
                            sb.append(",");
                            sb.append(iArr2[2]);
                            sb.append(",");
                            sb.append(iArr2[3]);
                            int i5 = iArr2[4];
                            int i6 = iArr2[0];
                            if (i5 != i6 || iArr2[5] != i6) {
                                sb.append(",");
                                sb.append(iArr2[4]);
                                sb.append(",");
                                sb.append(iArr2[5]);
                            }
                        }
                    }
                    if (iArr[0] != iArr2[0] || iArr[1] != iArr2[1] || iArr[2] != iArr2[2]) {
                        sb.append("@");
                        sb.append(iArr[0]);
                        if (iArr[1] != iArr[0]) {
                            sb.append(",");
                            sb.append(iArr[1]);
                            int i7 = iArr[2];
                            int i8 = iArr[0];
                            if (i7 != i8 || iArr[3] != i8) {
                                sb.append(",");
                                sb.append(iArr[2]);
                                sb.append(",");
                                sb.append(iArr[3]);
                                int i9 = iArr[4];
                                int i10 = iArr[0];
                                if (i9 != i10 || iArr[5] != i10) {
                                    sb.append(",");
                                    sb.append(iArr[4]);
                                    sb.append(",");
                                    sb.append(iArr[5]);
                                }
                            }
                        }
                    }
                    sb.append("}");
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public a01(int i) {
        this.a = (byte) 0;
        this.d = new g8f[i];
        this.b = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a01(int i, int i2) {
        this.a = (byte) 1;
        this.d = new ArrayList();
        this.e = new bm6();
        this.b = i;
        this.c = i2;
    }

    public a01(x68 x68Var, suc sucVar, boolean z, int i) {
        this.a = (byte) 2;
        this.e = x68Var;
        this.d = sucVar;
        this.b = z;
        this.c = i;
    }

    public a01(PhotoViewer photoViewer) {
        this.a = (byte) 3;
        this.e = photoViewer;
    }
}
