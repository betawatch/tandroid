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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class l01 implements fhf {
    public final /* synthetic */ byte a;
    public boolean b;
    public int c;
    public Object d;
    public Object e;

    public l01(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.d = new Object();
                this.e = new bu(0);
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
    public static l01 e(int i, String str) {
        int i2;
        int i3;
        int i4;
        ck7 ck7Var;
        int i5;
        int i6;
        int i7;
        int i8;
        ck7 ck7Var2;
        int[] iArr;
        int indexOf;
        int i9;
        int indexOf2;
        String str2 = str;
        ck7 ck7Var3 = null;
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
        l01 l01Var = new l01(i, i2);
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
                    ck7Var = ck7Var3;
                    i3 = i10;
                    i5 = i11;
                } else {
                    try {
                        ck7Var2 = new ck7();
                        i3 = i10;
                    } catch (Exception e) {
                        e = e;
                        i3 = i10;
                    }
                    try {
                        iArr = ck7Var2.h;
                        i8 = i11;
                    } catch (Exception e2) {
                        e = e2;
                        i8 = i11;
                        boolean z2 = i8;
                        ug4.g(e, z2);
                        i4 = z2;
                        ck7Var = null;
                        i5 = i4;
                        if (ck7Var != null) {
                        }
                        i12++;
                        i11 = i5;
                        i10 = i3;
                        ck7Var3 = null;
                    }
                    try {
                        int[] iArr2 = ck7Var2.g;
                        ck7Var2.c = Utilities.A(str3.substring(i13, indexOf3)).intValue();
                        ck7Var2.d = z;
                        ck7Var2.e = i7;
                        ck7Var2.f = i6;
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
                        ck7Var = ck7Var2;
                        i5 = i8;
                    } catch (Exception e3) {
                        e = e3;
                        boolean z22 = i8;
                        ug4.g(e, z22);
                        i4 = z22;
                        ck7Var = null;
                        i5 = i4;
                        if (ck7Var != null) {
                        }
                        i12++;
                        i11 = i5;
                        i10 = i3;
                        ck7Var3 = null;
                    }
                }
                if (ck7Var != null) {
                    ck7Var.b = (ck7Var.c >= 7 || i != 0) ? i3 : i5;
                    if (!ck7Var.d) {
                        ((ArrayList) l01Var.d).add(ck7Var);
                    }
                    ((sp6) l01Var.e).k(ck7Var.c, ck7Var);
                }
                i12++;
                i11 = i5;
                i10 = i3;
                ck7Var3 = null;
            }
            ck7Var = null;
            i5 = i4;
            if (ck7Var != null) {
            }
            i12++;
            i11 = i5;
            i10 = i3;
            ck7Var3 = null;
        }
        return l01Var;
    }

    public static l01 f(int i, bcd bcdVar) {
        try {
            l01 l01Var = new l01(i, bcdVar.hash);
            for (int i2 = 0; i2 < bcdVar.colors.size(); i2++) {
                ck7 b = ck7.b(bcdVar.colors.get(i2));
                if (b != null) {
                    b.b = b.c < 7 && i == 0;
                    if (!b.d) {
                        ((ArrayList) l01Var.d).add(b);
                    }
                    ((sp6) l01Var.e).k(b.c, b);
                }
            }
            return l01Var;
        } catch (Exception e) {
            ug4.g(e, true);
            return null;
        }
    }

    public static aac h(n8a n8aVar) {
        if (n8aVar.d == null) {
            bac bacVar = new bac();
            jpc jpcVar = n8aVar.b;
            bacVar.id = jpcVar.id;
            bacVar.access_hash = jpcVar.access_hash;
            return bacVar;
        }
        cac cacVar = new cac();
        p6c p6cVar = n8aVar.d;
        cacVar.id = p6cVar.id;
        cacVar.parts = p6cVar.parts;
        cacVar.md5_checksum = p6cVar.md5_checksum;
        cacVar.file_hash = n8aVar.f;
        cacVar.secret = n8aVar.e;
        return cacVar;
    }

    public static void o(n8a n8aVar, jpc jpcVar) {
        pg4.I(t9f.w0);
        File L = pg4.L(n8aVar);
        String str = n8aVar.b.dc_id + "_" + n8aVar.b.id;
        pg4.I(t9f.w0);
        File L2 = pg4.L(jpcVar);
        String str2 = jpcVar.dc_id + "_" + jpcVar.id;
        L.renameTo(L2);
        zt5.z().P(str, str2, null);
    }

    public final int a(int i, boolean z) {
        ArrayList arrayList = (ArrayList) this.d;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ck7 ck7Var = (ck7) arrayList.get(i3);
            if (!ck7Var.d && i >= ck7Var.l(z)) {
                i2++;
            }
        }
        return i2;
    }

    public final jia b(gka gkaVar) {
        jia jiaVar;
        synchronized (this.d) {
            int l = l();
            jiaVar = new jia(l, gkaVar);
            if (this.b) {
                jiaVar.o();
            } else {
                ((bu) this.e).put(Integer.valueOf(l), jiaVar);
            }
        }
        return jiaVar;
    }

    public final void c(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Object obj = ghf.v0;
        if (i == 2) {
            Drawable[] drawableArr = PhotoViewer.m9;
            photoViewer.n();
            boolean z = true;
            if (photoViewer.g2 == 1) {
                photoViewer.l();
                photoViewer.j8 = -1L;
            }
            pm8 pm8Var = photoViewer.j0;
            if (pm8Var == null || !pm8Var.y) {
                yff yffVar = photoViewer.J2;
                if (yffVar == null || !yffVar.c0()) {
                    z = false;
                }
            } else {
                z = pm8Var.K;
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
        zh8 zh8Var = (zh8) this.d;
        if (zh8Var != null) {
            nm.r(zh8Var);
            ((zh8) this.d).run();
        }
        Drawable[] drawableArr = PhotoViewer.m9;
        photoViewer.n();
        int i2 = photoViewer.g2;
        if (i2 == 1 && photoViewer.D2 != null) {
            Object obj = ghf.v0;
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

    public final ck7 g(int i) {
        return (ck7) ((sp6) this.e).f(i);
    }

    public final int i(boolean z) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ck7 ck7Var = (ck7) arrayList.get(i2);
            if (!ck7Var.d) {
                i = Math.max(i, ck7Var.l(z));
            }
        }
        return i;
    }

    public final int j() {
        ArrayList arrayList = (ArrayList) this.d;
        int i = i(false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ck7 ck7Var = (ck7) arrayList.get(i2);
            if (!ck7Var.d) {
                i = Math.min(i, ck7Var.e);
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
            if (((ck7) arrayList.get(i)).e > 0) {
                z2 = false;
            }
            if (((ck7) arrayList.get(i)).c < 7) {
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
                if (((ck7) obj).f > 0) {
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
        yff yffVar = photoViewer.J2;
        if (yffVar == null) {
            return;
        }
        if (yffVar.c0()) {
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
    public final void p(upc upcVar, String str, String str2, upc upcVar2, String str3, ArrayList arrayList, n8a n8aVar, ArrayList arrayList2, n8a n8aVar2, n8a n8aVar3, Runnable runnable, kf4 kf4Var) {
        dac dacVar;
        spc spcVar;
        dac dacVar2;
        int i;
        boolean z = this.b;
        mb8 mb8Var = (mb8) this.e;
        if (!TextUtils.isEmpty(str2)) {
            dacVar = new dac();
            dacVar.type = upcVar.type;
            dacVar.flags |= 1;
            vn2 l1 = mb8Var.l1(nm.k1(str2));
            hpc hpcVar = new hpc();
            dacVar.data = hpcVar;
            hpcVar.data = (byte[]) l1.d;
            hpcVar.data_hash = (byte[]) l1.e;
            hpcVar.secret = (byte[]) l1.b;
        } else if (TextUtils.isEmpty(str)) {
            dacVar = null;
        } else {
            jqc jqcVar = (jqc) this.d;
            if (jqcVar == jqc.d) {
                rpc rpcVar = new rpc();
                rpcVar.email = str;
                spcVar = rpcVar;
            } else {
                if (jqcVar != jqc.s) {
                    return;
                }
                spc spcVar2 = new spc();
                spcVar2.phone = str;
                spcVar = spcVar2;
            }
            dac dacVar3 = new dac();
            dacVar3.type = upcVar.type;
            dacVar3.flags |= 32;
            dacVar3.plain_data = spcVar;
            dacVar = dacVar3;
        }
        if (!z && dacVar == null) {
            if (kf4Var != null) {
                kf4Var.Q(null, null);
                return;
            }
            return;
        }
        if (upcVar2 != null) {
            dac dacVar4 = new dac();
            dacVar4.type = upcVar2.type;
            if (!TextUtils.isEmpty(str3)) {
                dacVar4.flags |= 1;
                vn2 l12 = mb8Var.l1(nm.k1(str3));
                hpc hpcVar2 = new hpc();
                dacVar4.data = hpcVar2;
                hpcVar2.data = (byte[]) l12.d;
                hpcVar2.data_hash = (byte[]) l12.e;
                hpcVar2.secret = (byte[]) l12.b;
            }
            if (n8aVar2 != null) {
                dacVar4.front_side = h(n8aVar2);
                dacVar4.flags |= 2;
            }
            if (n8aVar3 != null) {
                dacVar4.reverse_side = h(n8aVar3);
                dacVar4.flags |= 4;
            }
            if (n8aVar != null) {
                dacVar4.selfie = h(n8aVar);
                dacVar4.flags |= 8;
            }
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                dacVar4.flags |= 64;
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    dacVar4.translation.add(h((n8a) arrayList2.get(i2)));
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                dacVar4.flags |= 16;
                int size2 = arrayList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    dacVar4.files.add(h((n8a) arrayList.get(i3)));
                }
            }
            if (!z) {
                dacVar2 = dacVar4;
                yod yodVar = new yod();
                yodVar.value = dacVar;
                yodVar.secure_secret_id = mb8Var.f1;
                i = ((e) mb8Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(yodVar, new ua8(this, kf4Var, str, yodVar, upcVar2, upcVar, arrayList, n8aVar, n8aVar2, n8aVar3, arrayList2, str2, str3, runnable, this, dacVar2));
            }
            dacVar = dacVar4;
        }
        dacVar2 = null;
        yod yodVar2 = new yod();
        yodVar2.value = dacVar;
        yodVar2.secure_secret_id = mb8Var.f1;
        i = ((e) mb8Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(yodVar2, new ua8(this, kf4Var, str, yodVar2, upcVar2, upcVar, arrayList, n8aVar, n8aVar2, n8aVar3, arrayList2, str2, str3, runnable, this, dacVar2));
    }

    public final void q(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        this.c = (int) (photoViewer.w8 * f);
        if (apa.o() != 2) {
            if (((zh8) this.d) == null) {
                zh8 zh8Var = new zh8(this, (byte) 6);
                this.d = zh8Var;
                nm.i3(zh8Var, 100L);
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
                    int max = Math.max(0, Math.min(65535, Math.round(lz9.b(i3, fArr) * 2.0f * 65535.0f)));
                    byteBuffer.put((byte) (max >> 8)).put((byte) (max & ex7.d4)).put((byte) 0).put((byte) -1);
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
                    ck7 ck7Var = (ck7) arrayList.get(i2);
                    if (i2 > 0) {
                        sb.append(";");
                    }
                    int[] iArr = ck7Var.h;
                    int[] iArr2 = ck7Var.g;
                    sb.append("#");
                    if (ck7Var.d) {
                        sb.append("H");
                    }
                    if (ck7Var.e != 0 || ck7Var.f != 0) {
                        sb.append("[");
                        sb.append(ck7Var.e);
                        sb.append(",");
                        sb.append(ck7Var.f);
                        sb.append("]");
                    }
                    sb.append(ck7Var.c);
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

    public l01(int i) {
        this.a = (byte) 0;
        this.d = new yze[i];
        this.b = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l01(int i, int i2) {
        this.a = (byte) 1;
        this.d = new ArrayList();
        this.e = new sp6();
        this.b = i;
        this.c = i2;
    }

    public l01(mb8 mb8Var, jqc jqcVar, boolean z, int i) {
        this.a = (byte) 2;
        this.e = mb8Var;
        this.d = jqcVar;
        this.b = z;
        this.c = i;
    }

    public l01(PhotoViewer photoViewer) {
        this.a = (byte) 3;
        this.e = photoViewer;
    }
}
