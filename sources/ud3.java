// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ud3 extends oo9 {
    public static final /* synthetic */ int A3 = 0;
    public boolean i3;
    public int j3;
    public final xh6 k3;
    public final sd3 l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final float[] o3;
    public final int[] p3;
    public final ArrayList q3;
    public td3[] r3;
    public td3[] s3;
    public final boolean[] t3;
    public long u3;
    public long v3;
    public long w3;
    public boolean x3;
    public rd3 y3;
    public final /* synthetic */ xd3 z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud3(xd3 xd3Var, Activity activity) {
        super(activity, null);
        ea5 ea5Var;
        this.z3 = xd3Var;
        this.i3 = false;
        this.j3 = 0;
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new float[7];
        this.p3 = new int[7];
        this.q3 = new ArrayList();
        this.t3 = new boolean[7];
        ea5Var = ((e) xd3Var).glassEngine;
        ea5Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        xh6 xh6Var = new xh6();
        this.k3 = xh6Var;
        setLayoutManager(xh6Var);
        sd3 sd3Var = new sd3(this, (byte) 0);
        this.l3 = sd3Var;
        setAdapter(sd3Var);
        z1();
        setOnItemClickListener(new t(this, (byte) 20));
        lh3 lh3Var = new lh3();
        lh3Var.n(220L);
        lh3Var.o(d93.h);
        lh3Var.C = false;
        lh3Var.m = false;
        setItemAnimator(lh3Var);
        wi0.i(this, xd3Var.h, xd3Var.n, an.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long I1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.j3;
        xd3 xd3Var = this.z3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) xd3Var).currentAccount;
            return ilb.c(i2).d(this.j3 - 1, i);
        }
        i3 = ((e) xd3Var).currentAccount;
        long d = ilb.c(i3).d(0, i);
        i4 = ((e) xd3Var).currentAccount;
        long d2 = ilb.c(i4).d(1, i) + d;
        i5 = ((e) xd3Var).currentAccount;
        return ilb.c(i5).d(2, i) + d2;
    }

    public final long J1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.j3;
        xd3 xd3Var = this.z3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) xd3Var).currentAccount;
            return ilb.c(i).h[this.j3 - 1];
        }
        i2 = ((e) xd3Var).currentAccount;
        long j = ilb.c(i2).h[0];
        i3 = ((e) xd3Var).currentAccount;
        long j2 = ilb.c(i3).h[1];
        i4 = ((e) xd3Var).currentAccount;
        long[] jArr = {j, j2, ilb.c(i4).h[2]};
        long j3 = Long.MAX_VALUE;
        for (int i6 = 0; i6 < 3; i6++) {
            long j4 = jArr[i6];
            if (j3 > j4) {
                j3 = j4;
            }
        }
        return j3;
    }

    public final long K1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.j3;
        xd3 xd3Var = this.z3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) xd3Var).currentAccount;
            return ilb.c(i2).e(this.j3 - 1, i);
        }
        i3 = ((e) xd3Var).currentAccount;
        long e = ilb.c(i3).e(0, i);
        i4 = ((e) xd3Var).currentAccount;
        long e2 = ilb.c(i4).e(1, i) + e;
        i5 = ((e) xd3Var).currentAccount;
        return ilb.c(i5).e(2, i) + e2;
    }

    public final void L1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        this.u3 = I1(6) + K1(6);
        this.v3 = I1(6);
        this.w3 = K1(6);
        if (this.r3 == null) {
            this.r3 = new td3[7];
        }
        if (this.s3 == null) {
            this.s3 = new td3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = xd3.y;
            int length = iArr.length;
            float[] fArr = this.o3;
            if (i14 >= length) {
                Arrays.sort(this.r3, new v43((byte) 3));
                an.f3(fArr, this.p3);
                Arrays.fill(this.t3, true);
                return;
            }
            int i15 = iArr[i14];
            long I1 = I1(i15) + K1(i15);
            td3[] td3VarArr = this.s3;
            td3[] td3VarArr2 = this.r3;
            long I12 = I1(iArr[i14]);
            long K1 = K1(iArr[i14]);
            int i16 = iArr[i14];
            int i17 = this.j3;
            xd3 xd3Var = this.z3;
            if (i17 == 1 || i17 == 2) {
                i = 2;
            } else {
                i = 2;
                if (i17 != 3) {
                    i11 = ((e) xd3Var).currentAccount;
                    int i18 = ilb.c(i11).f[0][i16];
                    i12 = ((e) xd3Var).currentAccount;
                    int i19 = ilb.c(i12).f[1][i16] + i18;
                    i13 = ((e) xd3Var).currentAccount;
                    i3 = ilb.c(i13).f[2][i16] + i19;
                    i4 = iArr[i14];
                    i5 = this.j3;
                    if (i5 != 1 || i5 == i || i5 == 3) {
                        i6 = ((e) xd3Var).currentAccount;
                        i7 = ilb.c(i6).e[this.j3 - 1][i4];
                    } else {
                        i8 = ((e) xd3Var).currentAccount;
                        int i20 = ilb.c(i8).e[0][i4];
                        i9 = ((e) xd3Var).currentAccount;
                        int i21 = ilb.c(i9).e[1][i4] + i20;
                        i10 = ((e) xd3Var).currentAccount;
                        i7 = ilb.c(i10).e[2][i4] + i21;
                    }
                    td3 td3Var = new td3();
                    td3Var.d = i14;
                    td3Var.c = I1;
                    td3Var.b = true;
                    td3Var.e = I12;
                    td3Var.g = i3;
                    td3Var.f = K1;
                    td3Var.h = i7;
                    td3VarArr2[i14] = td3Var;
                    td3VarArr[i14] = td3Var;
                    fArr[i14] = I1 / this.u3;
                    i14++;
                }
            }
            i2 = ((e) xd3Var).currentAccount;
            i3 = ilb.c(i2).f[this.j3 - 1][i16];
            i4 = iArr[i14];
            i5 = this.j3;
            if (i5 != 1) {
            }
            i6 = ((e) xd3Var).currentAccount;
            i7 = ilb.c(i6).e[this.j3 - 1][i4];
            td3 td3Var2 = new td3();
            td3Var2.d = i14;
            td3Var2.c = I1;
            td3Var2.b = true;
            td3Var2.e = I12;
            td3Var2.g = i3;
            td3Var2.f = K1;
            td3Var2.h = i7;
            td3VarArr2[i14] = td3Var2;
            td3VarArr[i14] = td3Var2;
            fArr[i14] = I1 / this.u3;
            i14++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M1(boolean z) {
        int i;
        String str;
        int i2;
        String M0;
        SpannableString spannableString;
        int i3;
        SpannableString spannableString2;
        char c;
        boolean z2;
        CharSequence concat;
        ArrayList arrayList = this.m3;
        arrayList.clear();
        ArrayList arrayList2 = this.n3;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new pd3(0, false));
        long j = 0;
        int i4 = 1;
        String a0 = this.u3 > 0 ? qo6.a0(null, null, 2131742154, qo6.D0().y0().format(J1())) : qo6.a0(null, null, 2131747758, qo6.D0().y0().format(J1()));
        arrayList2.add(new pd3(1, a0));
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        while (true) {
            td3[] td3VarArr = this.r3;
            if (i5 >= td3VarArr.length) {
                break;
            }
            td3 td3Var = td3VarArr[i5];
            long j2 = j;
            long j3 = td3Var.c;
            int i6 = td3Var.d;
            if (this.x3) {
                c = 2;
            } else {
                c = 2;
                if (!this.q3.contains(Integer.valueOf(i6))) {
                    z2 = false;
                    if (j3 <= j2 || z2) {
                        int i7 = this.p3[i6];
                        SpannableString spannableString3 = new SpannableString(i7 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i7)));
                        spannableString3.setSpan(new ice(an.o()), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new od3(), 0, spannableString3.length(), 33);
                        int i8 = xd3.w[i6];
                        int[] iArr = xd3.r[i6];
                        int i9 = iArr[0];
                        int i10 = iArr[1];
                        if (j3 != j2) {
                            concat = qo6.M0(xd3.x[i6], null);
                        } else {
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            charSequenceArr[0] = qo6.M0(xd3.x[i6], null);
                            charSequenceArr[1] = "  ";
                            charSequenceArr[c] = spannableString3;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        arrayList3.add(new pd3(i5, i8, i9, i10, concat, an.j0(j3, false, false)));
                    }
                    i5++;
                    j = j2;
                }
            }
            z2 = true;
            if (j3 <= j2) {
            }
            int i72 = this.p3[i6];
            SpannableString spannableString32 = new SpannableString(i72 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i72)));
            spannableString32.setSpan(new ice(an.o()), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new od3(), 0, spannableString32.length(), 33);
            int i82 = xd3.w[i6];
            int[] iArr2 = xd3.r[i6];
            int i92 = iArr2[0];
            int i102 = iArr2[1];
            if (j3 != j2) {
            }
            arrayList3.add(new pd3(i5, i82, i92, i102, concat, an.j0(j3, false, false)));
            i5++;
            j = j2;
        }
        long j4 = j;
        if (!arrayList3.isEmpty()) {
            SpannableString spannableString4 = new SpannableString("^");
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_upload).mutate();
            int i11 = ord.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            krd krdVar = this.r2;
            qsd.x(this, mutate, i11, krdVar, mode);
            mutate.setBounds(0, an.M(2.0f), an.M(16.0f), an.M(18.0f));
            spannableString4.setSpan(new ImageSpan(mutate, 2), 0, 1, 33);
            SpannableString spannableString5 = new SpannableString("v");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_mini_download).mutate();
            qsd.x(this, mutate2, i11, krdVar, mode);
            mutate2.setBounds(0, an.M(2.0f), an.M(16.0f), an.M(18.0f));
            spannableString5.setSpan(new ImageSpan(mutate2, 2), 0, 1, 33);
            int i12 = 0;
            while (i12 < arrayList3.size()) {
                int i13 = ((pd3) arrayList3.get(i12)).h;
                if (i13 < 0 || this.t3[i13]) {
                    spannableString = spannableString4;
                    i3 = i4;
                    spannableString2 = spannableString5;
                } else {
                    td3 td3Var2 = this.r3[i13];
                    int[] iArr3 = xd3.y;
                    int i14 = td3Var2.d;
                    int i15 = td3Var2.g;
                    int i16 = td3Var2.h;
                    spannableString2 = spannableString5;
                    long j5 = td3Var2.f;
                    spannableString = spannableString4;
                    long j6 = td3Var2.e;
                    int i17 = iArr3[i14];
                    if (i17 == 0) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, pd3.b(qo6.H(',', "OutgoingCallsCount", i16), an.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, pd3.b(qo6.H(',', "IncomingCallsCount", i15), an.j0(j6, false, false)));
                        }
                    } else if (i17 != 1) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, pd3.b(TextUtils.concat(spannableString, " ", an.X2(qo6.H(',', "FilesSentCount", i16))), an.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, pd3.b(TextUtils.concat(spannableString2, " ", an.X2(qo6.H(',', "FilesReceivedCount", i15))), an.j0(j6, false, false)));
                        }
                    } else {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, pd3.b(TextUtils.concat(spannableString, " ", qo6.M0(2131752594, null)), an.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            i3 = 1;
                            arrayList3.add(i12, pd3.b(TextUtils.concat(spannableString2, " ", qo6.M0(2131752595, null)), an.j0(j6, false, false)));
                        }
                    }
                    i3 = 1;
                }
                i12 += i3;
                spannableString5 = spannableString2;
                spannableString4 = spannableString;
                i4 = 1;
            }
            arrayList2.addAll(arrayList3);
            if (!this.x3) {
                arrayList2.add(new pd3(3, qo6.M0(2131751598, null).concat("\n")));
            }
        }
        if (!this.x3) {
            arrayList2.add(new pd3(4, qo6.M0(2131743420, null)));
            arrayList2.add(new pd3(-1, R.drawable.msg_filled_data_sent, -11565578, -13276952, qo6.M0(2131752594, null), an.j0(this.w3, false, false)));
            arrayList2.add(new pd3(-1, R.drawable.msg_filled_data_received, -11154873, -14175180, qo6.M0(2131752595, null), an.j0(this.v3, false, false)));
        }
        if (arrayList3.isEmpty()) {
            i = 3;
        } else {
            i = 3;
            arrayList2.add(new pd3(3, a0));
        }
        if (this.j3 != 0) {
            if (arrayList3.isEmpty()) {
                arrayList2.add(new pd3(i, false));
            }
            arrayList2.add(new pd3(-2, R.drawable.msg_download_settings, -11565578, -13276952, qo6.M0(2131753725, null), null));
            int i18 = this.j3;
            if (i18 != 1) {
                i2 = 3;
                if (i18 != 3) {
                    str = null;
                    M0 = qo6.M0(2131753722, null);
                } else {
                    str = null;
                    M0 = qo6.M0(2131753723, null);
                }
            } else {
                str = null;
                i2 = 3;
                M0 = qo6.M0(2131753724, null);
            }
            arrayList2.add(new pd3(i2, M0));
        } else {
            str = null;
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.add(new pd3(5, qo6.M0(2131745652, str)));
        }
        arrayList2.add(new pd3(3, false));
        sd3 sd3Var = this.l3;
        if (sd3Var != null) {
            if (z) {
                sd3Var.E(arrayList, arrayList2);
            } else {
                sd3Var.f();
            }
        }
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
