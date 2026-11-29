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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fa3 extends u99 {
    public static final /* synthetic */ int x3 = 0;
    public boolean f3;
    public int g3;
    public final v66 h3;
    public final da3 i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final float[] l3;
    public final int[] m3;
    public final ArrayList n3;
    public ea3[] o3;
    public ea3[] p3;
    public final boolean[] q3;
    public long r3;
    public long s3;
    public long t3;
    public boolean u3;
    public ca3 v3;
    public final /* synthetic */ ia3 w3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa3(ia3 ia3Var, Activity activity) {
        super(activity, null);
        o05 o05Var;
        this.w3 = ia3Var;
        this.f3 = false;
        this.g3 = 0;
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new float[7];
        this.m3 = new int[7];
        this.n3 = new ArrayList();
        this.q3 = new boolean[7];
        o05Var = ((e) ia3Var).glassEngine;
        o05Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        v66 v66Var = new v66();
        this.h3 = v66Var;
        setLayoutManager(v66Var);
        da3 da3Var = new da3(this, (byte) 0);
        this.i3 = da3Var;
        setAdapter(da3Var);
        t1();
        setOnItemClickListener(new u(this, (byte) 20));
        hd3 hd3Var = new hd3();
        hd3Var.n(220L);
        hd3Var.o(r53.h);
        hd3Var.C = false;
        hd3Var.m = false;
        setItemAnimator(hd3Var);
        fh0.g(this, ia3Var.h, ia3Var.n, hm.L(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long B1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.g3;
        ia3 ia3Var = this.w3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) ia3Var).currentAccount;
            return u4b.c(i2).d(this.g3 - 1, i);
        }
        i3 = ((e) ia3Var).currentAccount;
        long d = u4b.c(i3).d(0, i);
        i4 = ((e) ia3Var).currentAccount;
        long d2 = u4b.c(i4).d(1, i) + d;
        i5 = ((e) ia3Var).currentAccount;
        return u4b.c(i5).d(2, i) + d2;
    }

    public final long C1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.g3;
        ia3 ia3Var = this.w3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) ia3Var).currentAccount;
            return u4b.c(i).h[this.g3 - 1];
        }
        i2 = ((e) ia3Var).currentAccount;
        long j = u4b.c(i2).h[0];
        i3 = ((e) ia3Var).currentAccount;
        long j2 = u4b.c(i3).h[1];
        i4 = ((e) ia3Var).currentAccount;
        long[] jArr = {j, j2, u4b.c(i4).h[2]};
        long j3 = Long.MAX_VALUE;
        for (int i6 = 0; i6 < 3; i6++) {
            long j4 = jArr[i6];
            if (j3 > j4) {
                j3 = j4;
            }
        }
        return j3;
    }

    public final long D1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.g3;
        ia3 ia3Var = this.w3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) ia3Var).currentAccount;
            return u4b.c(i2).e(this.g3 - 1, i);
        }
        i3 = ((e) ia3Var).currentAccount;
        long e = u4b.c(i3).e(0, i);
        i4 = ((e) ia3Var).currentAccount;
        long e2 = u4b.c(i4).e(1, i) + e;
        i5 = ((e) ia3Var).currentAccount;
        return u4b.c(i5).e(2, i) + e2;
    }

    public final void E1() {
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
        this.r3 = B1(6) + D1(6);
        this.s3 = B1(6);
        this.t3 = D1(6);
        if (this.o3 == null) {
            this.o3 = new ea3[7];
        }
        if (this.p3 == null) {
            this.p3 = new ea3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = ia3.y;
            int length = iArr.length;
            float[] fArr = this.l3;
            if (i14 >= length) {
                Arrays.sort(this.o3, new k13((byte) 3));
                hm.a3(fArr, this.m3);
                Arrays.fill(this.q3, true);
                return;
            }
            int i15 = iArr[i14];
            long B1 = B1(i15) + D1(i15);
            ea3[] ea3VarArr = this.p3;
            ea3[] ea3VarArr2 = this.o3;
            long B12 = B1(iArr[i14]);
            long D1 = D1(iArr[i14]);
            int i16 = iArr[i14];
            int i17 = this.g3;
            ia3 ia3Var = this.w3;
            if (i17 == 1 || i17 == 2) {
                i = 2;
            } else {
                i = 2;
                if (i17 != 3) {
                    i11 = ((e) ia3Var).currentAccount;
                    int i18 = u4b.c(i11).f[0][i16];
                    i12 = ((e) ia3Var).currentAccount;
                    int i19 = u4b.c(i12).f[1][i16] + i18;
                    i13 = ((e) ia3Var).currentAccount;
                    i3 = u4b.c(i13).f[2][i16] + i19;
                    i4 = iArr[i14];
                    i5 = this.g3;
                    if (i5 != 1 || i5 == i || i5 == 3) {
                        i6 = ((e) ia3Var).currentAccount;
                        i7 = u4b.c(i6).e[this.g3 - 1][i4];
                    } else {
                        i8 = ((e) ia3Var).currentAccount;
                        int i20 = u4b.c(i8).e[0][i4];
                        i9 = ((e) ia3Var).currentAccount;
                        int i21 = u4b.c(i9).e[1][i4] + i20;
                        i10 = ((e) ia3Var).currentAccount;
                        i7 = u4b.c(i10).e[2][i4] + i21;
                    }
                    ea3 ea3Var = new ea3();
                    ea3Var.d = i14;
                    ea3Var.c = B1;
                    ea3Var.b = true;
                    ea3Var.e = B12;
                    ea3Var.g = i3;
                    ea3Var.f = D1;
                    ea3Var.h = i7;
                    ea3VarArr2[i14] = ea3Var;
                    ea3VarArr[i14] = ea3Var;
                    fArr[i14] = B1 / this.r3;
                    i14++;
                }
            }
            i2 = ((e) ia3Var).currentAccount;
            i3 = u4b.c(i2).f[this.g3 - 1][i16];
            i4 = iArr[i14];
            i5 = this.g3;
            if (i5 != 1) {
            }
            i6 = ((e) ia3Var).currentAccount;
            i7 = u4b.c(i6).e[this.g3 - 1][i4];
            ea3 ea3Var2 = new ea3();
            ea3Var2.d = i14;
            ea3Var2.c = B1;
            ea3Var2.b = true;
            ea3Var2.e = B12;
            ea3Var2.g = i3;
            ea3Var2.f = D1;
            ea3Var2.h = i7;
            ea3VarArr2[i14] = ea3Var2;
            ea3VarArr[i14] = ea3Var2;
            fArr[i14] = B1 / this.r3;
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
    public final void F1(boolean z) {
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
        ArrayList arrayList = this.j3;
        arrayList.clear();
        ArrayList arrayList2 = this.k3;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new aa3(0, false));
        long j = 0;
        int i4 = 1;
        String a0 = this.r3 > 0 ? nd6.a0(null, null, 2131742407, nd6.D0().y0().format(C1())) : nd6.a0(null, null, 2131747888, nd6.D0().y0().format(C1()));
        arrayList2.add(new aa3(1, a0));
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        while (true) {
            ea3[] ea3VarArr = this.o3;
            if (i5 >= ea3VarArr.length) {
                break;
            }
            ea3 ea3Var = ea3VarArr[i5];
            long j2 = j;
            long j3 = ea3Var.c;
            int i6 = ea3Var.d;
            if (this.u3) {
                c = 2;
            } else {
                c = 2;
                if (!this.n3.contains(Integer.valueOf(i6))) {
                    z2 = false;
                    if (j3 <= j2 || z2) {
                        int i7 = this.m3[i6];
                        SpannableString spannableString3 = new SpannableString(i7 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i7)));
                        spannableString3.setSpan(new bbc(hm.o()), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new z93(), 0, spannableString3.length(), 33);
                        int i8 = ia3.w[i6];
                        int[] iArr = ia3.r[i6];
                        int i9 = iArr[0];
                        int i10 = iArr[1];
                        if (j3 != j2) {
                            concat = nd6.M0(ia3.x[i6], null);
                        } else {
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            charSequenceArr[0] = nd6.M0(ia3.x[i6], null);
                            charSequenceArr[1] = "  ";
                            charSequenceArr[c] = spannableString3;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        arrayList3.add(new aa3(i5, i8, i9, i10, concat, hm.i0(j3, false, false)));
                    }
                    i5++;
                    j = j2;
                }
            }
            z2 = true;
            if (j3 <= j2) {
            }
            int i72 = this.m3[i6];
            SpannableString spannableString32 = new SpannableString(i72 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i72)));
            spannableString32.setSpan(new bbc(hm.o()), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new z93(), 0, spannableString32.length(), 33);
            int i82 = ia3.w[i6];
            int[] iArr2 = ia3.r[i6];
            int i92 = iArr2[0];
            int i102 = iArr2[1];
            if (j3 != j2) {
            }
            arrayList3.add(new aa3(i5, i82, i92, i102, concat, hm.i0(j3, false, false)));
            i5++;
            j = j2;
        }
        long j4 = j;
        if (!arrayList3.isEmpty()) {
            SpannableString spannableString4 = new SpannableString("^");
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_upload).mutate();
            int i11 = brb.G6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            wqb wqbVar = this.o2;
            asb.x(this, mutate, i11, wqbVar, mode);
            mutate.setBounds(0, hm.L(2.0f), hm.L(16.0f), hm.L(18.0f));
            spannableString4.setSpan(new ImageSpan(mutate, 2), 0, 1, 33);
            SpannableString spannableString5 = new SpannableString("v");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_mini_download).mutate();
            asb.x(this, mutate2, i11, wqbVar, mode);
            mutate2.setBounds(0, hm.L(2.0f), hm.L(16.0f), hm.L(18.0f));
            spannableString5.setSpan(new ImageSpan(mutate2, 2), 0, 1, 33);
            int i12 = 0;
            while (i12 < arrayList3.size()) {
                int i13 = ((aa3) arrayList3.get(i12)).h;
                if (i13 < 0 || this.q3[i13]) {
                    spannableString = spannableString4;
                    i3 = i4;
                    spannableString2 = spannableString5;
                } else {
                    ea3 ea3Var2 = this.o3[i13];
                    int[] iArr3 = ia3.y;
                    int i14 = ea3Var2.d;
                    int i15 = ea3Var2.g;
                    int i16 = ea3Var2.h;
                    spannableString2 = spannableString5;
                    long j5 = ea3Var2.f;
                    spannableString = spannableString4;
                    long j6 = ea3Var2.e;
                    int i17 = iArr3[i14];
                    if (i17 == 0) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, aa3.b(nd6.H(',', "OutgoingCallsCount", i16), hm.i0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, aa3.b(nd6.H(',', "IncomingCallsCount", i15), hm.i0(j6, false, false)));
                        }
                    } else if (i17 != 1) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, aa3.b(TextUtils.concat(spannableString, " ", hm.S2(nd6.H(',', "FilesSentCount", i16))), hm.i0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, aa3.b(TextUtils.concat(spannableString2, " ", hm.S2(nd6.H(',', "FilesReceivedCount", i15))), hm.i0(j6, false, false)));
                        }
                    } else {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, aa3.b(TextUtils.concat(spannableString, " ", nd6.M0(2131752600, null)), hm.i0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            i3 = 1;
                            arrayList3.add(i12, aa3.b(TextUtils.concat(spannableString2, " ", nd6.M0(2131752601, null)), hm.i0(j6, false, false)));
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
            if (!this.u3) {
                arrayList2.add(new aa3(3, nd6.M0(2131751608, null).concat("\n")));
            }
        }
        if (!this.u3) {
            arrayList2.add(new aa3(4, nd6.M0(2131743594, null)));
            arrayList2.add(new aa3(-1, R.drawable.msg_filled_data_sent, -11565578, -13276952, nd6.M0(2131752600, null), hm.i0(this.t3, false, false)));
            arrayList2.add(new aa3(-1, R.drawable.msg_filled_data_received, -11154873, -14175180, nd6.M0(2131752601, null), hm.i0(this.s3, false, false)));
        }
        if (arrayList3.isEmpty()) {
            i = 3;
        } else {
            i = 3;
            arrayList2.add(new aa3(3, a0));
        }
        if (this.g3 != 0) {
            if (arrayList3.isEmpty()) {
                arrayList2.add(new aa3(i, false));
            }
            arrayList2.add(new aa3(-2, R.drawable.msg_download_settings, -11565578, -13276952, nd6.M0(2131753732, null), null));
            int i18 = this.g3;
            if (i18 != 1) {
                i2 = 3;
                if (i18 != 3) {
                    str = null;
                    M0 = nd6.M0(2131753729, null);
                } else {
                    str = null;
                    M0 = nd6.M0(2131753730, null);
                }
            } else {
                str = null;
                i2 = 3;
                M0 = nd6.M0(2131753731, null);
            }
            arrayList2.add(new aa3(i2, M0));
        } else {
            str = null;
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.add(new aa3(5, nd6.M0(2131745786, str)));
        }
        arrayList2.add(new aa3(3, false));
        da3 da3Var = this.i3;
        if (da3Var != null) {
            if (z) {
                da3Var.E(arrayList, arrayList2);
            } else {
                da3Var.f();
            }
        }
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
