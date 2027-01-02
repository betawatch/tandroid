// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class br3 {
    public final int[] a;
    public final long[] b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public int h;

    public br3(String str, String str2) {
        String[] split;
        int[] iArr = new int[4];
        this.a = iArr;
        long[] jArr = new long[4];
        this.b = jArr;
        String[] split2 = str.split("_");
        if (split2.length >= 11) {
            iArr[0] = Utilities.A(split2[0]).intValue();
            iArr[1] = Utilities.A(split2[1]).intValue();
            iArr[2] = Utilities.A(split2[2]).intValue();
            iArr[3] = Utilities.A(split2[3]).intValue();
            jArr[0] = Utilities.A(split2[4]).intValue();
            jArr[1] = Utilities.A(split2[5]).intValue();
            jArr[2] = Utilities.A(split2[6]).intValue();
            jArr[3] = Utilities.A(split2[7]).intValue();
            this.c = Utilities.A(split2[8]).intValue() == 1;
            this.d = Utilities.A(split2[9]).intValue() == 1;
            this.g = Utilities.A(split2[10]).intValue() == 1;
            if (split2.length >= 12) {
                this.f = Utilities.A(split2[11]).intValue() == 1;
                split = null;
            } else {
                split = str2.split("_");
                this.f = Utilities.A(split[11]).intValue() == 1;
            }
            if (split2.length >= 13) {
                this.h = Utilities.A(split2[12]).intValue();
            } else {
                split = split == null ? str2.split("_") : split;
                this.h = Utilities.A(split[12]).intValue();
            }
            if (split2.length >= 14) {
                this.e = Utilities.A(split2[13]).intValue() == 1;
            } else {
                this.e = Utilities.A((split == null ? str2.split("_") : split)[13]).intValue() == 1;
            }
        }
    }

    public final boolean a(br3 br3Var) {
        int[] iArr = this.a;
        int i = iArr[0];
        int[] iArr2 = br3Var.a;
        if (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) {
            long[] jArr = this.b;
            long j = jArr[0];
            long[] jArr2 = br3Var.b;
            if (j == jArr2[0] && jArr[1] == jArr2[1] && jArr[2] == jArr2[2] && jArr[3] == jArr2[3] && this.c == br3Var.c && this.d == br3Var.d && this.h == br3Var.h && this.e == br3Var.e) {
                return true;
            }
        }
        return false;
    }

    public final boolean b() {
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                return false;
            }
            if (iArr[i] != 0) {
                return true;
            }
            i++;
        }
    }

    public final void c(br3 br3Var) {
        int[] iArr = br3Var.a;
        int[] iArr2 = this.a;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
        long[] jArr = br3Var.b;
        long[] jArr2 = this.b;
        System.arraycopy(jArr, 0, jArr2, 0, jArr2.length);
        this.c = br3Var.c;
        this.d = br3Var.d;
        this.f = br3Var.f;
        this.h = br3Var.h;
        this.e = br3Var.e;
    }

    public final void d(rfb rfbVar) {
        this.d = rfbVar.audio_preload_next;
        this.c = rfbVar.video_preload_large;
        this.f = rfbVar.phonecalls_less_data;
        this.h = rfbVar.video_upload_maxbitrate;
        long max = Math.max(512000, rfbVar.photo_size_max);
        long[] jArr = this.b;
        int i = 0;
        jArr[0] = max;
        jArr[1] = Math.max(512000L, rfbVar.video_size_max);
        jArr[2] = Math.max(512000L, rfbVar.file_size_max);
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                this.e = true;
                return;
            }
            if (rfbVar.photo_size_max == 0 || rfbVar.disabled) {
                iArr[i] = iArr[i] & (-2);
            } else {
                iArr[i] = iArr[i] | 1;
            }
            if (rfbVar.video_size_max == 0 || rfbVar.disabled) {
                iArr[i] = iArr[i] & (-5);
            } else {
                iArr[i] = iArr[i] | 4;
            }
            if (rfbVar.file_size_max == 0 || rfbVar.disabled) {
                iArr[i] = iArr[i] & (-9);
            } else {
                iArr[i] = iArr[i] | 8;
            }
            i++;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int[] iArr = this.a;
        sb.append(iArr[0]);
        sb.append("_");
        sb.append(iArr[1]);
        sb.append("_");
        sb.append(iArr[2]);
        sb.append("_");
        sb.append(iArr[3]);
        sb.append("_");
        long[] jArr = this.b;
        sb.append(jArr[0]);
        sb.append("_");
        sb.append(jArr[1]);
        sb.append("_");
        sb.append(jArr[2]);
        sb.append("_");
        sb.append(jArr[3]);
        sb.append("_");
        sb.append(this.c ? 1 : 0);
        sb.append("_");
        sb.append(this.d ? 1 : 0);
        sb.append("_");
        sb.append(this.g ? 1 : 0);
        sb.append("_");
        sb.append(this.f ? 1 : 0);
        sb.append("_");
        sb.append(this.h);
        sb.append("_");
        sb.append(this.e ? 1 : 0);
        return sb.toString();
    }

    public br3(int[] iArr, long j, long j2, long j3, boolean z, boolean z2, boolean z3, boolean z4, int i, boolean z5) {
        int[] iArr2 = new int[4];
        this.a = iArr2;
        this.b = new long[]{j, j2, j3, 524288};
        System.arraycopy(iArr, 0, iArr2, 0, Math.max(iArr.length, 4));
        this.c = z;
        this.d = z2;
        this.f = z4;
        this.h = i;
        this.g = z3;
        this.e = z5;
    }
}
