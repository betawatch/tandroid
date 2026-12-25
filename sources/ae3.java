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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ae3 extends un9 {
    public static final /* synthetic */ int A3 = 0;
    public boolean i3;
    public int j3;
    public final bi6 k3;
    public final yd3 l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final float[] o3;
    public final int[] p3;
    public final ArrayList q3;
    public zd3[] r3;
    public zd3[] s3;
    public final boolean[] t3;
    public long u3;
    public long v3;
    public long w3;
    public boolean x3;
    public xd3 y3;
    public final /* synthetic */ de3 z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae3(de3 de3Var, Activity activity) {
        super(activity, null);
        ia5 ia5Var;
        this.z3 = de3Var;
        this.i3 = false;
        this.j3 = 0;
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new float[7];
        this.p3 = new int[7];
        this.q3 = new ArrayList();
        this.t3 = new boolean[7];
        ia5Var = ((e) de3Var).glassEngine;
        ia5Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        bi6 bi6Var = new bi6();
        this.k3 = bi6Var;
        setLayoutManager(bi6Var);
        yd3 yd3Var = new yd3(this, (byte) 0);
        this.l3 = yd3Var;
        setAdapter(yd3Var);
        z1();
        setOnItemClickListener(new t(this, (byte) 20));
        rh3 rh3Var = new rh3();
        rh3Var.n(220L);
        rh3Var.o(k93.h);
        rh3Var.C = false;
        rh3Var.m = false;
        setItemAnimator(rh3Var);
        zi0.i(this, de3Var.h, de3Var.n, cn.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long I1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.j3;
        de3 de3Var = this.z3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) de3Var).currentAccount;
            return qkb.c(i2).d(this.j3 - 1, i);
        }
        i3 = ((e) de3Var).currentAccount;
        long d = qkb.c(i3).d(0, i);
        i4 = ((e) de3Var).currentAccount;
        long d2 = qkb.c(i4).d(1, i) + d;
        i5 = ((e) de3Var).currentAccount;
        return qkb.c(i5).d(2, i) + d2;
    }

    public final long J1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.j3;
        de3 de3Var = this.z3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) de3Var).currentAccount;
            return qkb.c(i).h[this.j3 - 1];
        }
        i2 = ((e) de3Var).currentAccount;
        long j = qkb.c(i2).h[0];
        i3 = ((e) de3Var).currentAccount;
        long j2 = qkb.c(i3).h[1];
        i4 = ((e) de3Var).currentAccount;
        long[] jArr = {j, j2, qkb.c(i4).h[2]};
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
        de3 de3Var = this.z3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) de3Var).currentAccount;
            return qkb.c(i2).e(this.j3 - 1, i);
        }
        i3 = ((e) de3Var).currentAccount;
        long e = qkb.c(i3).e(0, i);
        i4 = ((e) de3Var).currentAccount;
        long e2 = qkb.c(i4).e(1, i) + e;
        i5 = ((e) de3Var).currentAccount;
        return qkb.c(i5).e(2, i) + e2;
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
            this.r3 = new zd3[7];
        }
        if (this.s3 == null) {
            this.s3 = new zd3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = de3.y;
            int length = iArr.length;
            float[] fArr = this.o3;
            if (i14 >= length) {
                Arrays.sort(this.r3, new b53((byte) 3));
                cn.e3(fArr, this.p3);
                Arrays.fill(this.t3, true);
                return;
            }
            int i15 = iArr[i14];
            long I1 = I1(i15) + K1(i15);
            zd3[] zd3VarArr = this.s3;
            zd3[] zd3VarArr2 = this.r3;
            long I12 = I1(iArr[i14]);
            long K1 = K1(iArr[i14]);
            int i16 = iArr[i14];
            int i17 = this.j3;
            de3 de3Var = this.z3;
            if (i17 == 1 || i17 == 2) {
                i = 2;
            } else {
                i = 2;
                if (i17 != 3) {
                    i11 = ((e) de3Var).currentAccount;
                    int i18 = qkb.c(i11).f[0][i16];
                    i12 = ((e) de3Var).currentAccount;
                    int i19 = qkb.c(i12).f[1][i16] + i18;
                    i13 = ((e) de3Var).currentAccount;
                    i3 = qkb.c(i13).f[2][i16] + i19;
                    i4 = iArr[i14];
                    i5 = this.j3;
                    if (i5 != 1 || i5 == i || i5 == 3) {
                        i6 = ((e) de3Var).currentAccount;
                        i7 = qkb.c(i6).e[this.j3 - 1][i4];
                    } else {
                        i8 = ((e) de3Var).currentAccount;
                        int i20 = qkb.c(i8).e[0][i4];
                        i9 = ((e) de3Var).currentAccount;
                        int i21 = qkb.c(i9).e[1][i4] + i20;
                        i10 = ((e) de3Var).currentAccount;
                        i7 = qkb.c(i10).e[2][i4] + i21;
                    }
                    zd3 zd3Var = new zd3();
                    zd3Var.d = i14;
                    zd3Var.c = I1;
                    zd3Var.b = true;
                    zd3Var.e = I12;
                    zd3Var.g = i3;
                    zd3Var.f = K1;
                    zd3Var.h = i7;
                    zd3VarArr2[i14] = zd3Var;
                    zd3VarArr[i14] = zd3Var;
                    fArr[i14] = I1 / this.u3;
                    i14++;
                }
            }
            i2 = ((e) de3Var).currentAccount;
            i3 = qkb.c(i2).f[this.j3 - 1][i16];
            i4 = iArr[i14];
            i5 = this.j3;
            if (i5 != 1) {
            }
            i6 = ((e) de3Var).currentAccount;
            i7 = qkb.c(i6).e[this.j3 - 1][i4];
            zd3 zd3Var2 = new zd3();
            zd3Var2.d = i14;
            zd3Var2.c = I1;
            zd3Var2.b = true;
            zd3Var2.e = I12;
            zd3Var2.g = i3;
            zd3Var2.f = K1;
            zd3Var2.h = i7;
            zd3VarArr2[i14] = zd3Var2;
            zd3VarArr[i14] = zd3Var2;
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
        arrayList2.add(new vd3(0, false));
        long j = 0;
        int i4 = 1;
        String a0 = this.u3 > 0 ? uo6.a0(null, null, 2131742154, uo6.D0().y0().format(J1())) : uo6.a0(null, null, 2131747758, uo6.D0().y0().format(J1()));
        arrayList2.add(new vd3(1, a0));
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        while (true) {
            zd3[] zd3VarArr = this.r3;
            if (i5 >= zd3VarArr.length) {
                break;
            }
            zd3 zd3Var = zd3VarArr[i5];
            long j2 = j;
            long j3 = zd3Var.c;
            int i6 = zd3Var.d;
            if (this.x3) {
                c = 2;
            } else {
                c = 2;
                if (!this.q3.contains(Integer.valueOf(i6))) {
                    z2 = false;
                    if (j3 <= j2 || z2) {
                        int i7 = this.p3[i6];
                        SpannableString spannableString3 = new SpannableString(i7 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i7)));
                        spannableString3.setSpan(new vrc(cn.o()), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new ud3(), 0, spannableString3.length(), 33);
                        int i8 = de3.w[i6];
                        int[] iArr = de3.r[i6];
                        int i9 = iArr[0];
                        int i10 = iArr[1];
                        if (j3 != j2) {
                            concat = uo6.M0(de3.x[i6], null);
                        } else {
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            charSequenceArr[0] = uo6.M0(de3.x[i6], null);
                            charSequenceArr[1] = "  ";
                            charSequenceArr[c] = spannableString3;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        arrayList3.add(new vd3(i5, i8, i9, i10, concat, cn.j0(j3, false, false)));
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
            spannableString32.setSpan(new vrc(cn.o()), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new ud3(), 0, spannableString32.length(), 33);
            int i82 = de3.w[i6];
            int[] iArr2 = de3.r[i6];
            int i92 = iArr2[0];
            int i102 = iArr2[1];
            if (j3 != j2) {
            }
            arrayList3.add(new vd3(i5, i82, i92, i102, concat, cn.j0(j3, false, false)));
            i5++;
            j = j2;
        }
        long j4 = j;
        if (!arrayList3.isEmpty()) {
            SpannableString spannableString4 = new SpannableString("^");
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_upload).mutate();
            int i11 = d7c.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            z6c z6cVar = this.r2;
            f8c.x(this, mutate, i11, z6cVar, mode);
            mutate.setBounds(0, cn.M(2.0f), cn.M(16.0f), cn.M(18.0f));
            spannableString4.setSpan(new ImageSpan(mutate, 2), 0, 1, 33);
            SpannableString spannableString5 = new SpannableString("v");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_mini_download).mutate();
            f8c.x(this, mutate2, i11, z6cVar, mode);
            mutate2.setBounds(0, cn.M(2.0f), cn.M(16.0f), cn.M(18.0f));
            spannableString5.setSpan(new ImageSpan(mutate2, 2), 0, 1, 33);
            int i12 = 0;
            while (i12 < arrayList3.size()) {
                int i13 = ((vd3) arrayList3.get(i12)).h;
                if (i13 < 0 || this.t3[i13]) {
                    spannableString = spannableString4;
                    i3 = i4;
                    spannableString2 = spannableString5;
                } else {
                    zd3 zd3Var2 = this.r3[i13];
                    int[] iArr3 = de3.y;
                    int i14 = zd3Var2.d;
                    int i15 = zd3Var2.g;
                    int i16 = zd3Var2.h;
                    spannableString2 = spannableString5;
                    long j5 = zd3Var2.f;
                    spannableString = spannableString4;
                    long j6 = zd3Var2.e;
                    int i17 = iArr3[i14];
                    if (i17 == 0) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, vd3.b(uo6.H(',', "OutgoingCallsCount", i16), cn.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, vd3.b(uo6.H(',', "IncomingCallsCount", i15), cn.j0(j6, false, false)));
                        }
                    } else if (i17 != 1) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, vd3.b(TextUtils.concat(spannableString, " ", cn.W2(uo6.H(',', "FilesSentCount", i16))), cn.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, vd3.b(TextUtils.concat(spannableString2, " ", cn.W2(uo6.H(',', "FilesReceivedCount", i15))), cn.j0(j6, false, false)));
                        }
                    } else {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, vd3.b(TextUtils.concat(spannableString, " ", uo6.M0(2131752594, null)), cn.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            i3 = 1;
                            arrayList3.add(i12, vd3.b(TextUtils.concat(spannableString2, " ", uo6.M0(2131752595, null)), cn.j0(j6, false, false)));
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
                arrayList2.add(new vd3(3, uo6.M0(2131751598, null).concat("\n")));
            }
        }
        if (!this.x3) {
            arrayList2.add(new vd3(4, uo6.M0(2131743420, null)));
            arrayList2.add(new vd3(-1, R.drawable.msg_filled_data_sent, -11565578, -13276952, uo6.M0(2131752594, null), cn.j0(this.w3, false, false)));
            arrayList2.add(new vd3(-1, R.drawable.msg_filled_data_received, -11154873, -14175180, uo6.M0(2131752595, null), cn.j0(this.v3, false, false)));
        }
        if (arrayList3.isEmpty()) {
            i = 3;
        } else {
            i = 3;
            arrayList2.add(new vd3(3, a0));
        }
        if (this.j3 != 0) {
            if (arrayList3.isEmpty()) {
                arrayList2.add(new vd3(i, false));
            }
            arrayList2.add(new vd3(-2, R.drawable.msg_download_settings, -11565578, -13276952, uo6.M0(2131753725, null), null));
            int i18 = this.j3;
            if (i18 != 1) {
                i2 = 3;
                if (i18 != 3) {
                    str = null;
                    M0 = uo6.M0(2131753722, null);
                } else {
                    str = null;
                    M0 = uo6.M0(2131753723, null);
                }
            } else {
                str = null;
                i2 = 3;
                M0 = uo6.M0(2131753724, null);
            }
            arrayList2.add(new vd3(i2, M0));
        } else {
            str = null;
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.add(new vd3(5, uo6.M0(2131745652, str)));
        }
        arrayList2.add(new vd3(3, false));
        yd3 yd3Var = this.l3;
        if (yd3Var != null) {
            if (z) {
                yd3Var.E(arrayList, arrayList2);
            } else {
                yd3Var.f();
            }
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
