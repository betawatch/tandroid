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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ce3 extends uo9 {
    public static final /* synthetic */ int A3 = 0;
    public boolean i3;
    public int j3;
    public final di6 k3;
    public final ae3 l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final float[] o3;
    public final int[] p3;
    public final ArrayList q3;
    public be3[] r3;
    public be3[] s3;
    public final boolean[] t3;
    public long u3;
    public long v3;
    public long w3;
    public boolean x3;
    public zd3 y3;
    public final /* synthetic */ fe3 z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce3(fe3 fe3Var, Activity activity) {
        super(activity, null);
        ka5 ka5Var;
        this.z3 = fe3Var;
        this.i3 = false;
        this.j3 = 0;
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new float[7];
        this.p3 = new int[7];
        this.q3 = new ArrayList();
        this.t3 = new boolean[7];
        ka5Var = ((e) fe3Var).glassEngine;
        ka5Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        di6 di6Var = new di6();
        this.k3 = di6Var;
        setLayoutManager(di6Var);
        ae3 ae3Var = new ae3(this, (byte) 0);
        this.l3 = ae3Var;
        setAdapter(ae3Var);
        z1();
        setOnItemClickListener(new t(this, (byte) 20));
        th3 th3Var = new th3();
        th3Var.n(220L);
        th3Var.o(m93.h);
        th3Var.C = false;
        th3Var.m = false;
        setItemAnimator(th3Var);
        zi0.i(this, fe3Var.h, fe3Var.n, cn.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long H1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.j3;
        fe3 fe3Var = this.z3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) fe3Var).currentAccount;
            return plb.c(i2).d(this.j3 - 1, i);
        }
        i3 = ((e) fe3Var).currentAccount;
        long d = plb.c(i3).d(0, i);
        i4 = ((e) fe3Var).currentAccount;
        long d2 = plb.c(i4).d(1, i) + d;
        i5 = ((e) fe3Var).currentAccount;
        return plb.c(i5).d(2, i) + d2;
    }

    public final long I1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.j3;
        fe3 fe3Var = this.z3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) fe3Var).currentAccount;
            return plb.c(i).h[this.j3 - 1];
        }
        i2 = ((e) fe3Var).currentAccount;
        long j = plb.c(i2).h[0];
        i3 = ((e) fe3Var).currentAccount;
        long j2 = plb.c(i3).h[1];
        i4 = ((e) fe3Var).currentAccount;
        long[] jArr = {j, j2, plb.c(i4).h[2]};
        long j3 = Long.MAX_VALUE;
        for (int i6 = 0; i6 < 3; i6++) {
            long j4 = jArr[i6];
            if (j3 > j4) {
                j3 = j4;
            }
        }
        return j3;
    }

    public final long J1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.j3;
        fe3 fe3Var = this.z3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) fe3Var).currentAccount;
            return plb.c(i2).e(this.j3 - 1, i);
        }
        i3 = ((e) fe3Var).currentAccount;
        long e = plb.c(i3).e(0, i);
        i4 = ((e) fe3Var).currentAccount;
        long e2 = plb.c(i4).e(1, i) + e;
        i5 = ((e) fe3Var).currentAccount;
        return plb.c(i5).e(2, i) + e2;
    }

    public final void K1() {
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
        this.u3 = H1(6) + J1(6);
        this.v3 = H1(6);
        this.w3 = J1(6);
        if (this.r3 == null) {
            this.r3 = new be3[7];
        }
        if (this.s3 == null) {
            this.s3 = new be3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = fe3.y;
            int length = iArr.length;
            float[] fArr = this.o3;
            if (i14 >= length) {
                Arrays.sort(this.r3, new d53((byte) 3));
                cn.e3(fArr, this.p3);
                Arrays.fill(this.t3, true);
                return;
            }
            int i15 = iArr[i14];
            long H1 = H1(i15) + J1(i15);
            be3[] be3VarArr = this.s3;
            be3[] be3VarArr2 = this.r3;
            long H12 = H1(iArr[i14]);
            long J1 = J1(iArr[i14]);
            int i16 = iArr[i14];
            int i17 = this.j3;
            fe3 fe3Var = this.z3;
            if (i17 == 1 || i17 == 2) {
                i = 2;
            } else {
                i = 2;
                if (i17 != 3) {
                    i11 = ((e) fe3Var).currentAccount;
                    int i18 = plb.c(i11).f[0][i16];
                    i12 = ((e) fe3Var).currentAccount;
                    int i19 = plb.c(i12).f[1][i16] + i18;
                    i13 = ((e) fe3Var).currentAccount;
                    i3 = plb.c(i13).f[2][i16] + i19;
                    i4 = iArr[i14];
                    i5 = this.j3;
                    if (i5 != 1 || i5 == i || i5 == 3) {
                        i6 = ((e) fe3Var).currentAccount;
                        i7 = plb.c(i6).e[this.j3 - 1][i4];
                    } else {
                        i8 = ((e) fe3Var).currentAccount;
                        int i20 = plb.c(i8).e[0][i4];
                        i9 = ((e) fe3Var).currentAccount;
                        int i21 = plb.c(i9).e[1][i4] + i20;
                        i10 = ((e) fe3Var).currentAccount;
                        i7 = plb.c(i10).e[2][i4] + i21;
                    }
                    be3 be3Var = new be3();
                    be3Var.d = i14;
                    be3Var.c = H1;
                    be3Var.b = true;
                    be3Var.e = H12;
                    be3Var.g = i3;
                    be3Var.f = J1;
                    be3Var.h = i7;
                    be3VarArr2[i14] = be3Var;
                    be3VarArr[i14] = be3Var;
                    fArr[i14] = H1 / this.u3;
                    i14++;
                }
            }
            i2 = ((e) fe3Var).currentAccount;
            i3 = plb.c(i2).f[this.j3 - 1][i16];
            i4 = iArr[i14];
            i5 = this.j3;
            if (i5 != 1) {
            }
            i6 = ((e) fe3Var).currentAccount;
            i7 = plb.c(i6).e[this.j3 - 1][i4];
            be3 be3Var2 = new be3();
            be3Var2.d = i14;
            be3Var2.c = H1;
            be3Var2.b = true;
            be3Var2.e = H12;
            be3Var2.g = i3;
            be3Var2.f = J1;
            be3Var2.h = i7;
            be3VarArr2[i14] = be3Var2;
            be3VarArr[i14] = be3Var2;
            fArr[i14] = H1 / this.u3;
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
    public final void L1(boolean z) {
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
        arrayList2.add(new xd3(0, false));
        long j = 0;
        int i4 = 1;
        String a0 = this.u3 > 0 ? xo6.a0(null, null, 2131742151, xo6.D0().y0().format(I1())) : xo6.a0(null, null, 2131747755, xo6.D0().y0().format(I1()));
        arrayList2.add(new xd3(1, a0));
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        while (true) {
            be3[] be3VarArr = this.r3;
            if (i5 >= be3VarArr.length) {
                break;
            }
            be3 be3Var = be3VarArr[i5];
            long j2 = j;
            long j3 = be3Var.c;
            int i6 = be3Var.d;
            if (this.x3) {
                c = 2;
            } else {
                c = 2;
                if (!this.q3.contains(Integer.valueOf(i6))) {
                    z2 = false;
                    if (j3 <= j2 || z2) {
                        int i7 = this.p3[i6];
                        SpannableString spannableString3 = new SpannableString(i7 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i7)));
                        spannableString3.setSpan(new etc(cn.o()), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new wd3(), 0, spannableString3.length(), 33);
                        int i8 = fe3.w[i6];
                        int[] iArr = fe3.r[i6];
                        int i9 = iArr[0];
                        int i10 = iArr[1];
                        if (j3 != j2) {
                            concat = xo6.M0(fe3.x[i6], null);
                        } else {
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            charSequenceArr[0] = xo6.M0(fe3.x[i6], null);
                            charSequenceArr[1] = "  ";
                            charSequenceArr[c] = spannableString3;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        arrayList3.add(new xd3(i5, i8, i9, i10, concat, cn.j0(j3, false, false)));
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
            spannableString32.setSpan(new etc(cn.o()), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new wd3(), 0, spannableString32.length(), 33);
            int i82 = fe3.w[i6];
            int[] iArr2 = fe3.r[i6];
            int i92 = iArr2[0];
            int i102 = iArr2[1];
            if (j3 != j2) {
            }
            arrayList3.add(new xd3(i5, i82, i92, i102, concat, cn.j0(j3, false, false)));
            i5++;
            j = j2;
        }
        long j4 = j;
        if (!arrayList3.isEmpty()) {
            SpannableString spannableString4 = new SpannableString("^");
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_upload).mutate();
            int i11 = l8c.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            h8c h8cVar = this.r2;
            n9c.x(this, mutate, i11, h8cVar, mode);
            mutate.setBounds(0, cn.M(2.0f), cn.M(16.0f), cn.M(18.0f));
            spannableString4.setSpan(new ImageSpan(mutate, 2), 0, 1, 33);
            SpannableString spannableString5 = new SpannableString("v");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_mini_download).mutate();
            n9c.x(this, mutate2, i11, h8cVar, mode);
            mutate2.setBounds(0, cn.M(2.0f), cn.M(16.0f), cn.M(18.0f));
            spannableString5.setSpan(new ImageSpan(mutate2, 2), 0, 1, 33);
            int i12 = 0;
            while (i12 < arrayList3.size()) {
                int i13 = ((xd3) arrayList3.get(i12)).h;
                if (i13 < 0 || this.t3[i13]) {
                    spannableString = spannableString4;
                    i3 = i4;
                    spannableString2 = spannableString5;
                } else {
                    be3 be3Var2 = this.r3[i13];
                    int[] iArr3 = fe3.y;
                    int i14 = be3Var2.d;
                    int i15 = be3Var2.g;
                    int i16 = be3Var2.h;
                    spannableString2 = spannableString5;
                    long j5 = be3Var2.f;
                    spannableString = spannableString4;
                    long j6 = be3Var2.e;
                    int i17 = iArr3[i14];
                    if (i17 == 0) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, xd3.b(xo6.H(',', "OutgoingCallsCount", i16), cn.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, xd3.b(xo6.H(',', "IncomingCallsCount", i15), cn.j0(j6, false, false)));
                        }
                    } else if (i17 != 1) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, xd3.b(TextUtils.concat(spannableString, " ", cn.W2(xo6.H(',', "FilesSentCount", i16))), cn.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, xd3.b(TextUtils.concat(spannableString2, " ", cn.W2(xo6.H(',', "FilesReceivedCount", i15))), cn.j0(j6, false, false)));
                        }
                    } else {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, xd3.b(TextUtils.concat(spannableString, " ", xo6.M0(2131752594, null)), cn.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            i3 = 1;
                            arrayList3.add(i12, xd3.b(TextUtils.concat(spannableString2, " ", xo6.M0(2131752595, null)), cn.j0(j6, false, false)));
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
                arrayList2.add(new xd3(3, xo6.M0(2131751598, null).concat("\n")));
            }
        }
        if (!this.x3) {
            arrayList2.add(new xd3(4, xo6.M0(2131743417, null)));
            arrayList2.add(new xd3(-1, R.drawable.msg_filled_data_sent, -11565578, -13276952, xo6.M0(2131752594, null), cn.j0(this.w3, false, false)));
            arrayList2.add(new xd3(-1, R.drawable.msg_filled_data_received, -11154873, -14175180, xo6.M0(2131752595, null), cn.j0(this.v3, false, false)));
        }
        if (arrayList3.isEmpty()) {
            i = 3;
        } else {
            i = 3;
            arrayList2.add(new xd3(3, a0));
        }
        if (this.j3 != 0) {
            if (arrayList3.isEmpty()) {
                arrayList2.add(new xd3(i, false));
            }
            arrayList2.add(new xd3(-2, R.drawable.msg_download_settings, -11565578, -13276952, xo6.M0(2131753725, null), null));
            int i18 = this.j3;
            if (i18 != 1) {
                i2 = 3;
                if (i18 != 3) {
                    str = null;
                    M0 = xo6.M0(2131753722, null);
                } else {
                    str = null;
                    M0 = xo6.M0(2131753723, null);
                }
            } else {
                str = null;
                i2 = 3;
                M0 = xo6.M0(2131753724, null);
            }
            arrayList2.add(new xd3(i2, M0));
        } else {
            str = null;
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.add(new xd3(5, xo6.M0(2131745649, str)));
        }
        arrayList2.add(new xd3(3, false));
        ae3 ae3Var = this.l3;
        if (ae3Var != null) {
            if (z) {
                ae3Var.E(arrayList, arrayList2);
            } else {
                ae3Var.f();
            }
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
