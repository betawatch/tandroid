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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class nb3 extends bi9 {
    public static final /* synthetic */ int x3 = 0;
    public boolean f3;
    public int g3;
    public final cc6 h3;
    public final lb3 i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final float[] l3;
    public final int[] m3;
    public final ArrayList n3;
    public mb3[] o3;
    public mb3[] p3;
    public final boolean[] q3;
    public long r3;
    public long s3;
    public long t3;
    public boolean u3;
    public kb3 v3;
    public final /* synthetic */ qb3 w3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb3(qb3 qb3Var, Activity activity) {
        super(activity, null);
        x45 x45Var;
        this.w3 = qb3Var;
        this.f3 = false;
        this.g3 = 0;
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new float[7];
        this.m3 = new int[7];
        this.n3 = new ArrayList();
        this.q3 = new boolean[7];
        x45Var = ((e) qb3Var).glassEngine;
        x45Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        cc6 cc6Var = new cc6();
        this.h3 = cc6Var;
        setLayoutManager(cc6Var);
        lb3 lb3Var = new lb3(this, (byte) 0);
        this.i3 = lb3Var;
        setAdapter(lb3Var);
        z1();
        setOnItemClickListener(new u(this, (byte) 19));
        qe3 qe3Var = new qe3();
        qe3Var.n(220L);
        qe3Var.o(a73.h);
        qe3Var.C = false;
        qe3Var.m = false;
        setItemAnimator(qe3Var);
        oh0.i(this, qb3Var.h, qb3Var.n, bm.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long H1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.g3;
        qb3 qb3Var = this.w3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) qb3Var).currentAccount;
            return tdb.c(i2).d(this.g3 - 1, i);
        }
        i3 = ((e) qb3Var).currentAccount;
        long d = tdb.c(i3).d(0, i);
        i4 = ((e) qb3Var).currentAccount;
        long d2 = tdb.c(i4).d(1, i) + d;
        i5 = ((e) qb3Var).currentAccount;
        return tdb.c(i5).d(2, i) + d2;
    }

    public final long I1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.g3;
        qb3 qb3Var = this.w3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) qb3Var).currentAccount;
            return tdb.c(i).h[this.g3 - 1];
        }
        i2 = ((e) qb3Var).currentAccount;
        long j = tdb.c(i2).h[0];
        i3 = ((e) qb3Var).currentAccount;
        long j2 = tdb.c(i3).h[1];
        i4 = ((e) qb3Var).currentAccount;
        long[] jArr = {j, j2, tdb.c(i4).h[2]};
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
        int i6 = this.g3;
        qb3 qb3Var = this.w3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) qb3Var).currentAccount;
            return tdb.c(i2).e(this.g3 - 1, i);
        }
        i3 = ((e) qb3Var).currentAccount;
        long e = tdb.c(i3).e(0, i);
        i4 = ((e) qb3Var).currentAccount;
        long e2 = tdb.c(i4).e(1, i) + e;
        i5 = ((e) qb3Var).currentAccount;
        return tdb.c(i5).e(2, i) + e2;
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
        this.r3 = H1(6) + J1(6);
        this.s3 = H1(6);
        this.t3 = J1(6);
        if (this.o3 == null) {
            this.o3 = new mb3[7];
        }
        if (this.p3 == null) {
            this.p3 = new mb3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = qb3.y;
            int length = iArr.length;
            float[] fArr = this.l3;
            if (i14 >= length) {
                Arrays.sort(this.o3, new t23((byte) 3));
                bm.e3(fArr, this.m3);
                Arrays.fill(this.q3, true);
                return;
            }
            int i15 = iArr[i14];
            long H1 = H1(i15) + J1(i15);
            mb3[] mb3VarArr = this.p3;
            mb3[] mb3VarArr2 = this.o3;
            long H12 = H1(iArr[i14]);
            long J1 = J1(iArr[i14]);
            int i16 = iArr[i14];
            int i17 = this.g3;
            qb3 qb3Var = this.w3;
            if (i17 == 1 || i17 == 2) {
                i = 2;
            } else {
                i = 2;
                if (i17 != 3) {
                    i11 = ((e) qb3Var).currentAccount;
                    int i18 = tdb.c(i11).f[0][i16];
                    i12 = ((e) qb3Var).currentAccount;
                    int i19 = tdb.c(i12).f[1][i16] + i18;
                    i13 = ((e) qb3Var).currentAccount;
                    i3 = tdb.c(i13).f[2][i16] + i19;
                    i4 = iArr[i14];
                    i5 = this.g3;
                    if (i5 != 1 || i5 == i || i5 == 3) {
                        i6 = ((e) qb3Var).currentAccount;
                        i7 = tdb.c(i6).e[this.g3 - 1][i4];
                    } else {
                        i8 = ((e) qb3Var).currentAccount;
                        int i20 = tdb.c(i8).e[0][i4];
                        i9 = ((e) qb3Var).currentAccount;
                        int i21 = tdb.c(i9).e[1][i4] + i20;
                        i10 = ((e) qb3Var).currentAccount;
                        i7 = tdb.c(i10).e[2][i4] + i21;
                    }
                    mb3 mb3Var = new mb3();
                    mb3Var.d = i14;
                    mb3Var.c = H1;
                    mb3Var.b = true;
                    mb3Var.e = H12;
                    mb3Var.g = i3;
                    mb3Var.f = J1;
                    mb3Var.h = i7;
                    mb3VarArr2[i14] = mb3Var;
                    mb3VarArr[i14] = mb3Var;
                    fArr[i14] = H1 / this.r3;
                    i14++;
                }
            }
            i2 = ((e) qb3Var).currentAccount;
            i3 = tdb.c(i2).f[this.g3 - 1][i16];
            i4 = iArr[i14];
            i5 = this.g3;
            if (i5 != 1) {
            }
            i6 = ((e) qb3Var).currentAccount;
            i7 = tdb.c(i6).e[this.g3 - 1][i4];
            mb3 mb3Var2 = new mb3();
            mb3Var2.d = i14;
            mb3Var2.c = H1;
            mb3Var2.b = true;
            mb3Var2.e = H12;
            mb3Var2.g = i3;
            mb3Var2.f = J1;
            mb3Var2.h = i7;
            mb3VarArr2[i14] = mb3Var2;
            mb3VarArr[i14] = mb3Var2;
            fArr[i14] = H1 / this.r3;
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
        ArrayList arrayList = this.j3;
        arrayList.clear();
        ArrayList arrayList2 = this.k3;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new ib3(0, false));
        long j = 0;
        int i4 = 1;
        String a0 = this.r3 > 0 ? wi6.a0(null, null, 2131742182, wi6.D0().y0().format(I1())) : wi6.a0(null, null, 2131747786, wi6.D0().y0().format(I1()));
        arrayList2.add(new ib3(1, a0));
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        while (true) {
            mb3[] mb3VarArr = this.o3;
            if (i5 >= mb3VarArr.length) {
                break;
            }
            mb3 mb3Var = mb3VarArr[i5];
            long j2 = j;
            long j3 = mb3Var.c;
            int i6 = mb3Var.d;
            if (this.u3) {
                c = 2;
            } else {
                c = 2;
                if (!this.n3.contains(Integer.valueOf(i6))) {
                    z2 = false;
                    if (j3 <= j2 || z2) {
                        int i7 = this.m3[i6];
                        SpannableString spannableString3 = new SpannableString(i7 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i7)));
                        spannableString3.setSpan(new vkc(bm.o()), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new hb3(), 0, spannableString3.length(), 33);
                        int i8 = qb3.w[i6];
                        int[] iArr = qb3.r[i6];
                        int i9 = iArr[0];
                        int i10 = iArr[1];
                        if (j3 != j2) {
                            concat = wi6.M0(qb3.x[i6], null);
                        } else {
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            charSequenceArr[0] = wi6.M0(qb3.x[i6], null);
                            charSequenceArr[1] = "  ";
                            charSequenceArr[c] = spannableString3;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        arrayList3.add(new ib3(i5, i8, i9, i10, concat, bm.j0(j3, false, false)));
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
            spannableString32.setSpan(new vkc(bm.o()), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new hb3(), 0, spannableString32.length(), 33);
            int i82 = qb3.w[i6];
            int[] iArr2 = qb3.r[i6];
            int i92 = iArr2[0];
            int i102 = iArr2[1];
            if (j3 != j2) {
            }
            arrayList3.add(new ib3(i5, i82, i92, i102, concat, bm.j0(j3, false, false)));
            i5++;
            j = j2;
        }
        long j4 = j;
        if (!arrayList3.isEmpty()) {
            SpannableString spannableString4 = new SpannableString("^");
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_upload).mutate();
            int i11 = p0c.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            k0c k0cVar = this.o2;
            r1c.x(this, mutate, i11, k0cVar, mode);
            mutate.setBounds(0, bm.M(2.0f), bm.M(16.0f), bm.M(18.0f));
            spannableString4.setSpan(new ImageSpan(mutate, 2), 0, 1, 33);
            SpannableString spannableString5 = new SpannableString("v");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_mini_download).mutate();
            r1c.x(this, mutate2, i11, k0cVar, mode);
            mutate2.setBounds(0, bm.M(2.0f), bm.M(16.0f), bm.M(18.0f));
            spannableString5.setSpan(new ImageSpan(mutate2, 2), 0, 1, 33);
            int i12 = 0;
            while (i12 < arrayList3.size()) {
                int i13 = ((ib3) arrayList3.get(i12)).h;
                if (i13 < 0 || this.q3[i13]) {
                    spannableString = spannableString4;
                    i3 = i4;
                    spannableString2 = spannableString5;
                } else {
                    mb3 mb3Var2 = this.o3[i13];
                    int[] iArr3 = qb3.y;
                    int i14 = mb3Var2.d;
                    int i15 = mb3Var2.g;
                    int i16 = mb3Var2.h;
                    spannableString2 = spannableString5;
                    long j5 = mb3Var2.f;
                    spannableString = spannableString4;
                    long j6 = mb3Var2.e;
                    int i17 = iArr3[i14];
                    if (i17 == 0) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, ib3.b(wi6.H(',', "OutgoingCallsCount", i16), bm.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, ib3.b(wi6.H(',', "IncomingCallsCount", i15), bm.j0(j6, false, false)));
                        }
                    } else if (i17 != 1) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, ib3.b(TextUtils.concat(spannableString, " ", bm.W2(wi6.H(',', "FilesSentCount", i16))), bm.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, ib3.b(TextUtils.concat(spannableString2, " ", bm.W2(wi6.H(',', "FilesReceivedCount", i15))), bm.j0(j6, false, false)));
                        }
                    } else {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, ib3.b(TextUtils.concat(spannableString, " ", wi6.M0(2131752626, null)), bm.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            i3 = 1;
                            arrayList3.add(i12, ib3.b(TextUtils.concat(spannableString2, " ", wi6.M0(2131752627, null)), bm.j0(j6, false, false)));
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
                arrayList2.add(new ib3(3, wi6.M0(2131751631, null).concat("\n")));
            }
        }
        if (!this.u3) {
            arrayList2.add(new ib3(4, wi6.M0(2131743448, null)));
            arrayList2.add(new ib3(-1, R.drawable.msg_filled_data_sent, -11565578, -13276952, wi6.M0(2131752626, null), bm.j0(this.t3, false, false)));
            arrayList2.add(new ib3(-1, R.drawable.msg_filled_data_received, -11154873, -14175180, wi6.M0(2131752627, null), bm.j0(this.s3, false, false)));
        }
        if (arrayList3.isEmpty()) {
            i = 3;
        } else {
            i = 3;
            arrayList2.add(new ib3(3, a0));
        }
        if (this.g3 != 0) {
            if (arrayList3.isEmpty()) {
                arrayList2.add(new ib3(i, false));
            }
            arrayList2.add(new ib3(-2, R.drawable.msg_download_settings, -11565578, -13276952, wi6.M0(2131753757, null), null));
            int i18 = this.g3;
            if (i18 != 1) {
                i2 = 3;
                if (i18 != 3) {
                    str = null;
                    M0 = wi6.M0(2131753754, null);
                } else {
                    str = null;
                    M0 = wi6.M0(2131753755, null);
                }
            } else {
                str = null;
                i2 = 3;
                M0 = wi6.M0(2131753756, null);
            }
            arrayList2.add(new ib3(i2, M0));
        } else {
            str = null;
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.add(new ib3(5, wi6.M0(2131745680, str)));
        }
        arrayList2.add(new ib3(3, false));
        lb3 lb3Var = this.i3;
        if (lb3Var != null) {
            if (z) {
                lb3Var.E(arrayList, arrayList2);
            } else {
                lb3Var.f();
            }
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
