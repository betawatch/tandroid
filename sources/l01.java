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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class l01 implements jdf {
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
        xi7 xi7Var;
        int i5;
        int i6;
        int i7;
        int i8;
        xi7 xi7Var2;
        int[] iArr;
        int indexOf;
        int i9;
        int indexOf2;
        String str2 = str;
        xi7 xi7Var3 = null;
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
                    xi7Var = xi7Var3;
                    i3 = i10;
                    i5 = i11;
                } else {
                    try {
                        xi7Var2 = new xi7();
                        i3 = i10;
                    } catch (Exception e) {
                        e = e;
                        i3 = i10;
                    }
                    try {
                        iArr = xi7Var2.h;
                        i8 = i11;
                    } catch (Exception e2) {
                        e = e2;
                        i8 = i11;
                        boolean z2 = i8;
                        tg4.g(e, z2);
                        i4 = z2;
                        xi7Var = null;
                        i5 = i4;
                        if (xi7Var != null) {
                        }
                        i12++;
                        i11 = i5;
                        i10 = i3;
                        xi7Var3 = null;
                    }
                    try {
                        int[] iArr2 = xi7Var2.g;
                        xi7Var2.c = Utilities.A(str3.substring(i13, indexOf3)).intValue();
                        xi7Var2.d = z;
                        xi7Var2.e = i7;
                        xi7Var2.f = i6;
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
                        xi7Var = xi7Var2;
                        i5 = i8;
                    } catch (Exception e3) {
                        e = e3;
                        boolean z22 = i8;
                        tg4.g(e, z22);
                        i4 = z22;
                        xi7Var = null;
                        i5 = i4;
                        if (xi7Var != null) {
                        }
                        i12++;
                        i11 = i5;
                        i10 = i3;
                        xi7Var3 = null;
                    }
                }
                if (xi7Var != null) {
                    xi7Var.b = (xi7Var.c >= 7 || i != 0) ? i3 : i5;
                    if (!xi7Var.d) {
                        ((ArrayList) l01Var.d).add(xi7Var);
                    }
                    ((xo6) l01Var.e).k(xi7Var.c, xi7Var);
                }
                i12++;
                i11 = i5;
                i10 = i3;
                xi7Var3 = null;
            }
            xi7Var = null;
            i5 = i4;
            if (xi7Var != null) {
            }
            i12++;
            i11 = i5;
            i10 = i3;
            xi7Var3 = null;
        }
        return l01Var;
    }

    public static l01 f(int i, h9d h9dVar) {
        try {
            l01 l01Var = new l01(i, h9dVar.hash);
            for (int i2 = 0; i2 < h9dVar.colors.size(); i2++) {
                xi7 b = xi7.b(h9dVar.colors.get(i2));
                if (b != null) {
                    b.b = b.c < 7 && i == 0;
                    if (!b.d) {
                        ((ArrayList) l01Var.d).add(b);
                    }
                    ((xo6) l01Var.e).k(b.c, b);
                }
            }
            return l01Var;
        } catch (Exception e) {
            tg4.g(e, true);
            return null;
        }
    }

    public static j7c h(r6a r6aVar) {
        if (r6aVar.d == null) {
            k7c k7cVar = new k7c();
            rmc rmcVar = r6aVar.b;
            k7cVar.id = rmcVar.id;
            k7cVar.access_hash = rmcVar.access_hash;
            return k7cVar;
        }
        l7c l7cVar = new l7c();
        y3c y3cVar = r6aVar.d;
        l7cVar.id = y3cVar.id;
        l7cVar.parts = y3cVar.parts;
        l7cVar.md5_checksum = y3cVar.md5_checksum;
        l7cVar.file_hash = r6aVar.f;
        l7cVar.secret = r6aVar.e;
        return l7cVar;
    }

    public static void o(r6a r6aVar, rmc rmcVar) {
        og4.I(b6f.w0);
        File L = og4.L(r6aVar);
        String str = r6aVar.b.dc_id + "_" + r6aVar.b.id;
        og4.I(b6f.w0);
        File L2 = og4.L(rmcVar);
        String str2 = rmcVar.dc_id + "_" + rmcVar.id;
        L.renameTo(L2);
        xt5.z().P(str, str2, null);
    }

    public final int a(int i, boolean z) {
        ArrayList arrayList = (ArrayList) this.d;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            xi7 xi7Var = (xi7) arrayList.get(i3);
            if (!xi7Var.d && i >= xi7Var.l(z)) {
                i2++;
            }
        }
        return i2;
    }

    public final pga b(mia miaVar) {
        pga pgaVar;
        synchronized (this.d) {
            int l = l();
            pgaVar = new pga(l, miaVar);
            if (this.b) {
                pgaVar.o();
            } else {
                ((bu) this.e).put(Integer.valueOf(l), pgaVar);
            }
        }
        return pgaVar;
    }

    public final void c(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Object obj = kdf.v0;
        if (i == 2) {
            Drawable[] drawableArr = PhotoViewer.i9;
            photoViewer.n();
            boolean z = true;
            if (photoViewer.g2 == 1) {
                photoViewer.l();
                photoViewer.f8 = -1L;
            }
            xk8 xk8Var = photoViewer.j0;
            if (xk8Var == null || !xk8Var.y) {
                ccf ccfVar = photoViewer.J2;
                if (ccfVar == null || !ccfVar.c0()) {
                    z = false;
                }
            } else {
                z = xk8Var.K;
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
        hh8 hh8Var = (hh8) this.d;
        if (hh8Var != null) {
            nm.r(hh8Var);
            ((hh8) this.d).run();
        }
        Drawable[] drawableArr = PhotoViewer.i9;
        photoViewer.n();
        int i2 = photoViewer.g2;
        if (i2 == 1 && photoViewer.D2 != null) {
            Object obj = kdf.v0;
            if (i == 2) {
                photoViewer.l();
                photoViewer.f8 = photoViewer.F8;
                if (photoViewer.g8 == this.c) {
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

    public final xi7 g(int i) {
        return (xi7) ((xo6) this.e).f(i);
    }

    public final int i(boolean z) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            xi7 xi7Var = (xi7) arrayList.get(i2);
            if (!xi7Var.d) {
                i = Math.max(i, xi7Var.l(z));
            }
        }
        return i;
    }

    public final int j() {
        ArrayList arrayList = (ArrayList) this.d;
        int i = i(false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            xi7 xi7Var = (xi7) arrayList.get(i2);
            if (!xi7Var.d) {
                i = Math.min(i, xi7Var.e);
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
            if (((xi7) arrayList.get(i)).e > 0) {
                z2 = false;
            }
            if (((xi7) arrayList.get(i)).c < 7) {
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
                if (((xi7) obj).f > 0) {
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
        ccf ccfVar = photoViewer.J2;
        if (ccfVar == null) {
            return;
        }
        if (ccfVar.c0()) {
            photoViewer.K2 = false;
            photoViewer.J2.f0();
            photoViewer.i0.invalidate();
        }
        s(2);
        q(f);
        photoViewer.t3.h(false, 1.0f);
        photoViewer.c8.setProgress(f);
        photoViewer.Q2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p(cnc cncVar, String str, String str2, cnc cncVar2, String str3, ArrayList arrayList, r6a r6aVar, ArrayList arrayList2, r6a r6aVar2, r6a r6aVar3, Runnable runnable, jf4 jf4Var) {
        m7c m7cVar;
        anc ancVar;
        m7c m7cVar2;
        int i;
        boolean z = this.b;
        u98 u98Var = (u98) this.e;
        if (!TextUtils.isEmpty(str2)) {
            m7cVar = new m7c();
            m7cVar.type = cncVar.type;
            m7cVar.flags |= 1;
            un2 l1 = u98Var.l1(nm.k1(str2));
            pmc pmcVar = new pmc();
            m7cVar.data = pmcVar;
            pmcVar.data = (byte[]) l1.d;
            pmcVar.data_hash = (byte[]) l1.e;
            pmcVar.secret = (byte[]) l1.b;
        } else if (TextUtils.isEmpty(str)) {
            m7cVar = null;
        } else {
            rnc rncVar = (rnc) this.d;
            if (rncVar == rnc.d) {
                zmc zmcVar = new zmc();
                zmcVar.email = str;
                ancVar = zmcVar;
            } else {
                if (rncVar != rnc.s) {
                    return;
                }
                anc ancVar2 = new anc();
                ancVar2.phone = str;
                ancVar = ancVar2;
            }
            m7c m7cVar3 = new m7c();
            m7cVar3.type = cncVar.type;
            m7cVar3.flags |= 32;
            m7cVar3.plain_data = ancVar;
            m7cVar = m7cVar3;
        }
        if (!z && m7cVar == null) {
            if (jf4Var != null) {
                jf4Var.Q(null, null);
                return;
            }
            return;
        }
        if (cncVar2 != null) {
            m7c m7cVar4 = new m7c();
            m7cVar4.type = cncVar2.type;
            if (!TextUtils.isEmpty(str3)) {
                m7cVar4.flags |= 1;
                un2 l12 = u98Var.l1(nm.k1(str3));
                pmc pmcVar2 = new pmc();
                m7cVar4.data = pmcVar2;
                pmcVar2.data = (byte[]) l12.d;
                pmcVar2.data_hash = (byte[]) l12.e;
                pmcVar2.secret = (byte[]) l12.b;
            }
            if (r6aVar2 != null) {
                m7cVar4.front_side = h(r6aVar2);
                m7cVar4.flags |= 2;
            }
            if (r6aVar3 != null) {
                m7cVar4.reverse_side = h(r6aVar3);
                m7cVar4.flags |= 4;
            }
            if (r6aVar != null) {
                m7cVar4.selfie = h(r6aVar);
                m7cVar4.flags |= 8;
            }
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                m7cVar4.flags |= 64;
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    m7cVar4.translation.add(h((r6a) arrayList2.get(i2)));
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                m7cVar4.flags |= 16;
                int size2 = arrayList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    m7cVar4.files.add(h((r6a) arrayList.get(i3)));
                }
            }
            if (!z) {
                m7cVar2 = m7cVar4;
                dmd dmdVar = new dmd();
                dmdVar.value = m7cVar;
                dmdVar.secure_secret_id = u98Var.f1;
                i = ((e) u98Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(dmdVar, new c98(this, jf4Var, str, dmdVar, cncVar2, cncVar, arrayList, r6aVar, r6aVar2, r6aVar3, arrayList2, str2, str3, runnable, this, m7cVar2));
            }
            m7cVar = m7cVar4;
        }
        m7cVar2 = null;
        dmd dmdVar2 = new dmd();
        dmdVar2.value = m7cVar;
        dmdVar2.secure_secret_id = u98Var.f1;
        i = ((e) u98Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(dmdVar2, new c98(this, jf4Var, str, dmdVar2, cncVar2, cncVar, arrayList, r6aVar, r6aVar2, r6aVar3, arrayList2, str2, str3, runnable, this, m7cVar2));
    }

    public final void q(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        this.c = (int) (photoViewer.s8 * f);
        if (fna.o() != 2) {
            if (((hh8) this.d) == null) {
                hh8 hh8Var = new hh8(this, (byte) 4);
                this.d = hh8Var;
                nm.i3(hh8Var, 100L);
                return;
            }
            return;
        }
        photoViewer.D1(this.c);
        if (photoViewer.g2 == 1) {
            long j = this.c;
            photoViewer.h8 = j;
            if (photoViewer.g8 != j) {
                photoViewer.g8 = -1L;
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
                    int max = Math.max(0, Math.min(65535, Math.round(rx9.b(i3, fArr) * 2.0f * 65535.0f)));
                    byteBuffer.put((byte) (max >> 8)).put((byte) (max & yv7.d4)).put((byte) 0).put((byte) -1);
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
                float progress = photoViewer.c8.getProgress();
                photoViewer.G8 = progress;
                photoViewer.F8 = (long) (photoViewer.s8 * 1000.0f * progress);
            } else if (photoViewer.G1 != null) {
                if (photoViewer.c8.getLeftProgress() > photoViewer.G8 || photoViewer.c8.getRightProgress() < photoViewer.G8) {
                    photoViewer.G1.setVideoThumbVisible(false);
                    float f = photoViewer.s8 * 1000.0f;
                    if (i == 1) {
                        photoViewer.F8 = (long) (photoViewer.c8.getLeftProgress() * f);
                    } else {
                        photoViewer.F8 = (long) (photoViewer.c8.getRightProgress() * f);
                    }
                    photoViewer.f8 = -1L;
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
                    xi7 xi7Var = (xi7) arrayList.get(i2);
                    if (i2 > 0) {
                        sb.append(";");
                    }
                    int[] iArr = xi7Var.h;
                    int[] iArr2 = xi7Var.g;
                    sb.append("#");
                    if (xi7Var.d) {
                        sb.append("H");
                    }
                    if (xi7Var.e != 0 || xi7Var.f != 0) {
                        sb.append("[");
                        sb.append(xi7Var.e);
                        sb.append(",");
                        sb.append(xi7Var.f);
                        sb.append("]");
                    }
                    sb.append(xi7Var.c);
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
        this.d = new uwe[i];
        this.b = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l01(int i, int i2) {
        this.a = (byte) 1;
        this.d = new ArrayList();
        this.e = new xo6();
        this.b = i;
        this.c = i2;
    }

    public l01(u98 u98Var, rnc rncVar, boolean z, int i) {
        this.a = (byte) 2;
        this.e = u98Var;
        this.d = rncVar;
        this.b = z;
        this.c = i;
    }

    public l01(PhotoViewer photoViewer) {
        this.a = (byte) 3;
        this.e = photoViewer;
    }
}
