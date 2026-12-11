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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class eb3 extends ye9 {
    public static final /* synthetic */ int y3 = 0;
    public boolean g3;
    public int h3;
    public final pa6 i3;
    public final cb3 j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public final float[] m3;
    public final int[] n3;
    public final ArrayList o3;
    public db3[] p3;
    public db3[] q3;
    public final boolean[] r3;
    public long s3;
    public long t3;
    public long u3;
    public boolean v3;
    public bb3 w3;
    public final /* synthetic */ hb3 x3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb3(hb3 hb3Var, Activity activity) {
        super(activity, null);
        y35 y35Var;
        this.x3 = hb3Var;
        this.g3 = false;
        this.h3 = 0;
        this.k3 = new ArrayList();
        this.l3 = new ArrayList();
        this.m3 = new float[7];
        this.n3 = new int[7];
        this.o3 = new ArrayList();
        this.r3 = new boolean[7];
        y35Var = ((e) hb3Var).glassEngine;
        y35Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        pa6 pa6Var = new pa6();
        this.i3 = pa6Var;
        setLayoutManager(pa6Var);
        cb3 cb3Var = new cb3(this, (byte) 0);
        this.j3 = cb3Var;
        setAdapter(cb3Var);
        y1();
        setOnItemClickListener(new u(this, (byte) 19));
        he3 he3Var = new he3();
        he3Var.n(220L);
        he3Var.o(r63.h);
        he3Var.C = false;
        he3Var.m = false;
        setItemAnimator(he3Var);
        oh0.i(this, hb3Var.h, hb3Var.n, am.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long G1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.h3;
        hb3 hb3Var = this.x3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) hb3Var).currentAccount;
            return gab.c(i2).d(this.h3 - 1, i);
        }
        i3 = ((e) hb3Var).currentAccount;
        long d = gab.c(i3).d(0, i);
        i4 = ((e) hb3Var).currentAccount;
        long d2 = gab.c(i4).d(1, i) + d;
        i5 = ((e) hb3Var).currentAccount;
        return gab.c(i5).d(2, i) + d2;
    }

    public final long H1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.h3;
        hb3 hb3Var = this.x3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) hb3Var).currentAccount;
            return gab.c(i).h[this.h3 - 1];
        }
        i2 = ((e) hb3Var).currentAccount;
        long j = gab.c(i2).h[0];
        i3 = ((e) hb3Var).currentAccount;
        long j2 = gab.c(i3).h[1];
        i4 = ((e) hb3Var).currentAccount;
        long[] jArr = {j, j2, gab.c(i4).h[2]};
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
        hb3 hb3Var = this.x3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) hb3Var).currentAccount;
            return gab.c(i2).e(this.h3 - 1, i);
        }
        i3 = ((e) hb3Var).currentAccount;
        long e = gab.c(i3).e(0, i);
        i4 = ((e) hb3Var).currentAccount;
        long e2 = gab.c(i4).e(1, i) + e;
        i5 = ((e) hb3Var).currentAccount;
        return gab.c(i5).e(2, i) + e2;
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
            this.p3 = new db3[7];
        }
        if (this.q3 == null) {
            this.q3 = new db3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = hb3.y;
            int length = iArr.length;
            float[] fArr = this.m3;
            if (i14 >= length) {
                Arrays.sort(this.p3, new j23((byte) 3));
                am.d3(fArr, this.n3);
                Arrays.fill(this.r3, true);
                return;
            }
            int i15 = iArr[i14];
            long G1 = G1(i15) + I1(i15);
            db3[] db3VarArr = this.q3;
            db3[] db3VarArr2 = this.p3;
            long G12 = G1(iArr[i14]);
            long I1 = I1(iArr[i14]);
            int i16 = iArr[i14];
            int i17 = this.h3;
            hb3 hb3Var = this.x3;
            if (i17 == 1 || i17 == 2) {
                i = 2;
            } else {
                i = 2;
                if (i17 != 3) {
                    i11 = ((e) hb3Var).currentAccount;
                    int i18 = gab.c(i11).f[0][i16];
                    i12 = ((e) hb3Var).currentAccount;
                    int i19 = gab.c(i12).f[1][i16] + i18;
                    i13 = ((e) hb3Var).currentAccount;
                    i3 = gab.c(i13).f[2][i16] + i19;
                    i4 = iArr[i14];
                    i5 = this.h3;
                    if (i5 != 1 || i5 == i || i5 == 3) {
                        i6 = ((e) hb3Var).currentAccount;
                        i7 = gab.c(i6).e[this.h3 - 1][i4];
                    } else {
                        i8 = ((e) hb3Var).currentAccount;
                        int i20 = gab.c(i8).e[0][i4];
                        i9 = ((e) hb3Var).currentAccount;
                        int i21 = gab.c(i9).e[1][i4] + i20;
                        i10 = ((e) hb3Var).currentAccount;
                        i7 = gab.c(i10).e[2][i4] + i21;
                    }
                    db3 db3Var = new db3();
                    db3Var.d = i14;
                    db3Var.c = G1;
                    db3Var.b = true;
                    db3Var.e = G12;
                    db3Var.g = i3;
                    db3Var.f = I1;
                    db3Var.h = i7;
                    db3VarArr2[i14] = db3Var;
                    db3VarArr[i14] = db3Var;
                    fArr[i14] = G1 / this.s3;
                    i14++;
                }
            }
            i2 = ((e) hb3Var).currentAccount;
            i3 = gab.c(i2).f[this.h3 - 1][i16];
            i4 = iArr[i14];
            i5 = this.h3;
            if (i5 != 1) {
            }
            i6 = ((e) hb3Var).currentAccount;
            i7 = gab.c(i6).e[this.h3 - 1][i4];
            db3 db3Var2 = new db3();
            db3Var2.d = i14;
            db3Var2.c = G1;
            db3Var2.b = true;
            db3Var2.e = G12;
            db3Var2.g = i3;
            db3Var2.f = I1;
            db3Var2.h = i7;
            db3VarArr2[i14] = db3Var2;
            db3VarArr[i14] = db3Var2;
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
        arrayList2.add(new za3(0, false));
        long j = 0;
        int i4 = 1;
        String a0 = this.s3 > 0 ? jh6.a0(null, null, 2131742285, jh6.D0().y0().format(H1())) : jh6.a0(null, null, 2131747851, jh6.D0().y0().format(H1()));
        arrayList2.add(new za3(1, a0));
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        while (true) {
            db3[] db3VarArr = this.p3;
            if (i5 >= db3VarArr.length) {
                break;
            }
            db3 db3Var = db3VarArr[i5];
            long j2 = j;
            long j3 = db3Var.c;
            int i6 = db3Var.d;
            if (this.v3) {
                c = 2;
            } else {
                c = 2;
                if (!this.o3.contains(Integer.valueOf(i6))) {
                    z2 = false;
                    if (j3 <= j2 || z2) {
                        int i7 = this.n3[i6];
                        SpannableString spannableString3 = new SpannableString(i7 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i7)));
                        spannableString3.setSpan(new dgc(am.o()), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new ya3(), 0, spannableString3.length(), 33);
                        int i8 = hb3.w[i6];
                        int[] iArr = hb3.r[i6];
                        int i9 = iArr[0];
                        int i10 = iArr[1];
                        if (j3 != j2) {
                            concat = jh6.M0(hb3.x[i6], null);
                        } else {
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            charSequenceArr[0] = jh6.M0(hb3.x[i6], null);
                            charSequenceArr[1] = "  ";
                            charSequenceArr[c] = spannableString3;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        arrayList3.add(new za3(i5, i8, i9, i10, concat, am.j0(j3, false, false)));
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
            spannableString32.setSpan(new dgc(am.o()), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new ya3(), 0, spannableString32.length(), 33);
            int i82 = hb3.w[i6];
            int[] iArr2 = hb3.r[i6];
            int i92 = iArr2[0];
            int i102 = iArr2[1];
            if (j3 != j2) {
            }
            arrayList3.add(new za3(i5, i82, i92, i102, concat, am.j0(j3, false, false)));
            i5++;
            j = j2;
        }
        long j4 = j;
        if (!arrayList3.isEmpty()) {
            SpannableString spannableString4 = new SpannableString("^");
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_upload).mutate();
            int i11 = jwb.G6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ewb ewbVar = this.o2;
            hxb.x(this, mutate, i11, ewbVar, mode);
            mutate.setBounds(0, am.M(2.0f), am.M(16.0f), am.M(18.0f));
            spannableString4.setSpan(new ImageSpan(mutate, 2), 0, 1, 33);
            SpannableString spannableString5 = new SpannableString("v");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_mini_download).mutate();
            hxb.x(this, mutate2, i11, ewbVar, mode);
            mutate2.setBounds(0, am.M(2.0f), am.M(16.0f), am.M(18.0f));
            spannableString5.setSpan(new ImageSpan(mutate2, 2), 0, 1, 33);
            int i12 = 0;
            while (i12 < arrayList3.size()) {
                int i13 = ((za3) arrayList3.get(i12)).h;
                if (i13 < 0 || this.r3[i13]) {
                    spannableString = spannableString4;
                    i3 = i4;
                    spannableString2 = spannableString5;
                } else {
                    db3 db3Var2 = this.p3[i13];
                    int[] iArr3 = hb3.y;
                    int i14 = db3Var2.d;
                    int i15 = db3Var2.g;
                    int i16 = db3Var2.h;
                    spannableString2 = spannableString5;
                    long j5 = db3Var2.f;
                    spannableString = spannableString4;
                    long j6 = db3Var2.e;
                    int i17 = iArr3[i14];
                    if (i17 == 0) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, za3.b(jh6.H(',', "OutgoingCallsCount", i16), am.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, za3.b(jh6.H(',', "IncomingCallsCount", i15), am.j0(j6, false, false)));
                        }
                    } else if (i17 != 1) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, za3.b(TextUtils.concat(spannableString, " ", am.V2(jh6.H(',', "FilesSentCount", i16))), am.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, za3.b(TextUtils.concat(spannableString2, " ", am.V2(jh6.H(',', "FilesReceivedCount", i15))), am.j0(j6, false, false)));
                        }
                    } else {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, za3.b(TextUtils.concat(spannableString, " ", jh6.M0(2131752626, null)), am.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            i3 = 1;
                            arrayList3.add(i12, za3.b(TextUtils.concat(spannableString2, " ", jh6.M0(2131752627, null)), am.j0(j6, false, false)));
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
                arrayList2.add(new za3(3, jh6.M0(2131751634, null).concat("\n")));
            }
        }
        if (!this.v3) {
            arrayList2.add(new za3(4, jh6.M0(2131743545, null)));
            arrayList2.add(new za3(-1, R.drawable.msg_filled_data_sent, -11565578, -13276952, jh6.M0(2131752626, null), am.j0(this.u3, false, false)));
            arrayList2.add(new za3(-1, R.drawable.msg_filled_data_received, -11154873, -14175180, jh6.M0(2131752627, null), am.j0(this.t3, false, false)));
        }
        if (arrayList3.isEmpty()) {
            i = 3;
        } else {
            i = 3;
            arrayList2.add(new za3(3, a0));
        }
        if (this.h3 != 0) {
            if (arrayList3.isEmpty()) {
                arrayList2.add(new za3(i, false));
            }
            arrayList2.add(new za3(-2, R.drawable.msg_download_settings, -11565578, -13276952, jh6.M0(2131753757, null), null));
            int i18 = this.h3;
            if (i18 != 1) {
                i2 = 3;
                if (i18 != 3) {
                    str = null;
                    M0 = jh6.M0(2131753754, null);
                } else {
                    str = null;
                    M0 = jh6.M0(2131753755, null);
                }
            } else {
                str = null;
                i2 = 3;
                M0 = jh6.M0(2131753756, null);
            }
            arrayList2.add(new za3(i2, M0));
        } else {
            str = null;
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.add(new za3(5, jh6.M0(2131745746, str)));
        }
        arrayList2.add(new za3(3, false));
        cb3 cb3Var = this.j3;
        if (cb3Var != null) {
            if (z) {
                cb3Var.E(arrayList, arrayList2);
            } else {
                cb3Var.f();
            }
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
