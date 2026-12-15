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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sb3 extends ag9 {
    public static final /* synthetic */ int y3 = 0;
    public boolean g3;
    public int h3;
    public final lb6 i3;
    public final qb3 j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public final float[] m3;
    public final int[] n3;
    public final ArrayList o3;
    public rb3[] p3;
    public rb3[] q3;
    public final boolean[] r3;
    public long s3;
    public long t3;
    public long u3;
    public boolean v3;
    public pb3 w3;
    public final /* synthetic */ vb3 x3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb3(vb3 vb3Var, Activity activity) {
        super(activity, null);
        j45 j45Var;
        this.x3 = vb3Var;
        this.g3 = false;
        this.h3 = 0;
        this.k3 = new ArrayList();
        this.l3 = new ArrayList();
        this.m3 = new float[7];
        this.n3 = new int[7];
        this.o3 = new ArrayList();
        this.r3 = new boolean[7];
        j45Var = ((e) vb3Var).glassEngine;
        j45Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        lb6 lb6Var = new lb6();
        this.i3 = lb6Var;
        setLayoutManager(lb6Var);
        qb3 qb3Var = new qb3(this, (byte) 0);
        this.j3 = qb3Var;
        setAdapter(qb3Var);
        y1();
        setOnItemClickListener(new u(this, (byte) 19));
        ve3 ve3Var = new ve3();
        ve3Var.n(220L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        setItemAnimator(ve3Var);
        oh0.i(this, vb3Var.h, vb3Var.n, bm.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long G1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.h3;
        vb3 vb3Var = this.x3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) vb3Var).currentAccount;
            return tbb.c(i2).d(this.h3 - 1, i);
        }
        i3 = ((e) vb3Var).currentAccount;
        long d = tbb.c(i3).d(0, i);
        i4 = ((e) vb3Var).currentAccount;
        long d2 = tbb.c(i4).d(1, i) + d;
        i5 = ((e) vb3Var).currentAccount;
        return tbb.c(i5).d(2, i) + d2;
    }

    public final long H1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.h3;
        vb3 vb3Var = this.x3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) vb3Var).currentAccount;
            return tbb.c(i).h[this.h3 - 1];
        }
        i2 = ((e) vb3Var).currentAccount;
        long j = tbb.c(i2).h[0];
        i3 = ((e) vb3Var).currentAccount;
        long j2 = tbb.c(i3).h[1];
        i4 = ((e) vb3Var).currentAccount;
        long[] jArr = {j, j2, tbb.c(i4).h[2]};
        long j3 = Long.MAX_VALUE;
        for (int i6 = 0; i6 < 3; i6++) {
            long j4 = jArr[i6];
            if (j3 > j4) {
                j3 = j4;
            }
        }
        return j3;
    }

    public final long I1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.h3;
        vb3 vb3Var = this.x3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) vb3Var).currentAccount;
            return tbb.c(i2).e(this.h3 - 1, i);
        }
        i3 = ((e) vb3Var).currentAccount;
        long e = tbb.c(i3).e(0, i);
        i4 = ((e) vb3Var).currentAccount;
        long e2 = tbb.c(i4).e(1, i) + e;
        i5 = ((e) vb3Var).currentAccount;
        return tbb.c(i5).e(2, i) + e2;
    }

    public final void J1() {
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
        this.s3 = G1(6) + I1(6);
        this.t3 = G1(6);
        this.u3 = I1(6);
        if (this.p3 == null) {
            this.p3 = new rb3[7];
        }
        if (this.q3 == null) {
            this.q3 = new rb3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = vb3.y;
            int length = iArr.length;
            float[] fArr = this.m3;
            if (i14 >= length) {
                Arrays.sort(this.p3, new v23((byte) 3));
                bm.d3(fArr, this.n3);
                Arrays.fill(this.r3, true);
                return;
            }
            int i15 = iArr[i14];
            long G1 = G1(i15) + I1(i15);
            rb3[] rb3VarArr = this.q3;
            rb3[] rb3VarArr2 = this.p3;
            long G12 = G1(iArr[i14]);
            long I1 = I1(iArr[i14]);
            int i16 = iArr[i14];
            int i17 = this.h3;
            vb3 vb3Var = this.x3;
            if (i17 == 1 || i17 == 2) {
                i = 2;
            } else {
                i = 2;
                if (i17 != 3) {
                    i11 = ((e) vb3Var).currentAccount;
                    int i18 = tbb.c(i11).f[0][i16];
                    i12 = ((e) vb3Var).currentAccount;
                    int i19 = tbb.c(i12).f[1][i16] + i18;
                    i13 = ((e) vb3Var).currentAccount;
                    i3 = tbb.c(i13).f[2][i16] + i19;
                    i4 = iArr[i14];
                    i5 = this.h3;
                    if (i5 != 1 || i5 == i || i5 == 3) {
                        i6 = ((e) vb3Var).currentAccount;
                        i7 = tbb.c(i6).e[this.h3 - 1][i4];
                    } else {
                        i8 = ((e) vb3Var).currentAccount;
                        int i20 = tbb.c(i8).e[0][i4];
                        i9 = ((e) vb3Var).currentAccount;
                        int i21 = tbb.c(i9).e[1][i4] + i20;
                        i10 = ((e) vb3Var).currentAccount;
                        i7 = tbb.c(i10).e[2][i4] + i21;
                    }
                    rb3 rb3Var = new rb3();
                    rb3Var.d = i14;
                    rb3Var.c = G1;
                    rb3Var.b = true;
                    rb3Var.e = G12;
                    rb3Var.g = i3;
                    rb3Var.f = I1;
                    rb3Var.h = i7;
                    rb3VarArr2[i14] = rb3Var;
                    rb3VarArr[i14] = rb3Var;
                    fArr[i14] = G1 / this.s3;
                    i14++;
                }
            }
            i2 = ((e) vb3Var).currentAccount;
            i3 = tbb.c(i2).f[this.h3 - 1][i16];
            i4 = iArr[i14];
            i5 = this.h3;
            if (i5 != 1) {
            }
            i6 = ((e) vb3Var).currentAccount;
            i7 = tbb.c(i6).e[this.h3 - 1][i4];
            rb3 rb3Var2 = new rb3();
            rb3Var2.d = i14;
            rb3Var2.c = G1;
            rb3Var2.b = true;
            rb3Var2.e = G12;
            rb3Var2.g = i3;
            rb3Var2.f = I1;
            rb3Var2.h = i7;
            rb3VarArr2[i14] = rb3Var2;
            rb3VarArr[i14] = rb3Var2;
            fArr[i14] = G1 / this.s3;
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
    public final void K1(boolean z) {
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
        ArrayList arrayList = this.k3;
        arrayList.clear();
        ArrayList arrayList2 = this.l3;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new nb3(0, false));
        long j = 0;
        int i4 = 1;
        String a0 = this.s3 > 0 ? fi6.a0(null, null, 2131742265, fi6.D0().y0().format(H1())) : fi6.a0(null, null, 2131747835, fi6.D0().y0().format(H1()));
        arrayList2.add(new nb3(1, a0));
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        while (true) {
            rb3[] rb3VarArr = this.p3;
            if (i5 >= rb3VarArr.length) {
                break;
            }
            rb3 rb3Var = rb3VarArr[i5];
            long j2 = j;
            long j3 = rb3Var.c;
            int i6 = rb3Var.d;
            if (this.v3) {
                c = 2;
            } else {
                c = 2;
                if (!this.o3.contains(Integer.valueOf(i6))) {
                    z2 = false;
                    if (j3 <= j2 || z2) {
                        int i7 = this.n3[i6];
                        SpannableString spannableString3 = new SpannableString(i7 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i7)));
                        spannableString3.setSpan(new whc(bm.o()), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new mb3(), 0, spannableString3.length(), 33);
                        int i8 = vb3.w[i6];
                        int[] iArr = vb3.r[i6];
                        int i9 = iArr[0];
                        int i10 = iArr[1];
                        if (j3 != j2) {
                            concat = fi6.M0(vb3.x[i6], null);
                        } else {
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            charSequenceArr[0] = fi6.M0(vb3.x[i6], null);
                            charSequenceArr[1] = "  ";
                            charSequenceArr[c] = spannableString3;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        arrayList3.add(new nb3(i5, i8, i9, i10, concat, bm.j0(j3, false, false)));
                    }
                    i5++;
                    j = j2;
                }
            }
            z2 = true;
            if (j3 <= j2) {
            }
            int i72 = this.n3[i6];
            SpannableString spannableString32 = new SpannableString(i72 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i72)));
            spannableString32.setSpan(new whc(bm.o()), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new mb3(), 0, spannableString32.length(), 33);
            int i82 = vb3.w[i6];
            int[] iArr2 = vb3.r[i6];
            int i92 = iArr2[0];
            int i102 = iArr2[1];
            if (j3 != j2) {
            }
            arrayList3.add(new nb3(i5, i82, i92, i102, concat, bm.j0(j3, false, false)));
            i5++;
            j = j2;
        }
        long j4 = j;
        if (!arrayList3.isEmpty()) {
            SpannableString spannableString4 = new SpannableString("^");
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_upload).mutate();
            int i11 = vxb.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            rxb rxbVar = this.o2;
            xyb.x(this, mutate, i11, rxbVar, mode);
            mutate.setBounds(0, bm.M(2.0f), bm.M(16.0f), bm.M(18.0f));
            spannableString4.setSpan(new ImageSpan(mutate, 2), 0, 1, 33);
            SpannableString spannableString5 = new SpannableString("v");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_mini_download).mutate();
            xyb.x(this, mutate2, i11, rxbVar, mode);
            mutate2.setBounds(0, bm.M(2.0f), bm.M(16.0f), bm.M(18.0f));
            spannableString5.setSpan(new ImageSpan(mutate2, 2), 0, 1, 33);
            int i12 = 0;
            while (i12 < arrayList3.size()) {
                int i13 = ((nb3) arrayList3.get(i12)).h;
                if (i13 < 0 || this.r3[i13]) {
                    spannableString = spannableString4;
                    i3 = i4;
                    spannableString2 = spannableString5;
                } else {
                    rb3 rb3Var2 = this.p3[i13];
                    int[] iArr3 = vb3.y;
                    int i14 = rb3Var2.d;
                    int i15 = rb3Var2.g;
                    int i16 = rb3Var2.h;
                    spannableString2 = spannableString5;
                    long j5 = rb3Var2.f;
                    spannableString = spannableString4;
                    long j6 = rb3Var2.e;
                    int i17 = iArr3[i14];
                    if (i17 == 0) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, nb3.b(fi6.H(',', "OutgoingCallsCount", i16), bm.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, nb3.b(fi6.H(',', "IncomingCallsCount", i15), bm.j0(j6, false, false)));
                        }
                    } else if (i17 != 1) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, nb3.b(TextUtils.concat(spannableString, " ", bm.V2(fi6.H(',', "FilesSentCount", i16))), bm.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, nb3.b(TextUtils.concat(spannableString2, " ", bm.V2(fi6.H(',', "FilesReceivedCount", i15))), bm.j0(j6, false, false)));
                        }
                    } else {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, nb3.b(TextUtils.concat(spannableString, " ", fi6.M0(2131752626, null)), bm.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            i3 = 1;
                            arrayList3.add(i12, nb3.b(TextUtils.concat(spannableString2, " ", fi6.M0(2131752627, null)), bm.j0(j6, false, false)));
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
            if (!this.v3) {
                arrayList2.add(new nb3(3, fi6.M0(2131751634, null).concat("\n")));
            }
        }
        if (!this.v3) {
            arrayList2.add(new nb3(4, fi6.M0(2131743529, null)));
            arrayList2.add(new nb3(-1, R.drawable.msg_filled_data_sent, -11565578, -13276952, fi6.M0(2131752626, null), bm.j0(this.u3, false, false)));
            arrayList2.add(new nb3(-1, R.drawable.msg_filled_data_received, -11154873, -14175180, fi6.M0(2131752627, null), bm.j0(this.t3, false, false)));
        }
        if (arrayList3.isEmpty()) {
            i = 3;
        } else {
            i = 3;
            arrayList2.add(new nb3(3, a0));
        }
        if (this.h3 != 0) {
            if (arrayList3.isEmpty()) {
                arrayList2.add(new nb3(i, false));
            }
            arrayList2.add(new nb3(-2, R.drawable.msg_download_settings, -11565578, -13276952, fi6.M0(2131753757, null), null));
            int i18 = this.h3;
            if (i18 != 1) {
                i2 = 3;
                if (i18 != 3) {
                    str = null;
                    M0 = fi6.M0(2131753754, null);
                } else {
                    str = null;
                    M0 = fi6.M0(2131753755, null);
                }
            } else {
                str = null;
                i2 = 3;
                M0 = fi6.M0(2131753756, null);
            }
            arrayList2.add(new nb3(i2, M0));
        } else {
            str = null;
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.add(new nb3(5, fi6.M0(2131745730, str)));
        }
        arrayList2.add(new nb3(3, false));
        qb3 qb3Var = this.j3;
        if (qb3Var != null) {
            if (z) {
                qb3Var.E(arrayList, arrayList2);
            } else {
                qb3Var.f();
            }
        }
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
