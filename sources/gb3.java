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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gb3 extends hf9 {
    public static final /* synthetic */ int y3 = 0;
    public boolean g3;
    public int h3;
    public final ra6 i3;
    public final eb3 j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public final float[] m3;
    public final int[] n3;
    public final ArrayList o3;
    public fb3[] p3;
    public fb3[] q3;
    public final boolean[] r3;
    public long s3;
    public long t3;
    public long u3;
    public boolean v3;
    public db3 w3;
    public final /* synthetic */ jb3 x3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb3(jb3 jb3Var, Activity activity) {
        super(activity, null);
        y35 y35Var;
        this.x3 = jb3Var;
        this.g3 = false;
        this.h3 = 0;
        this.k3 = new ArrayList();
        this.l3 = new ArrayList();
        this.m3 = new float[7];
        this.n3 = new int[7];
        this.o3 = new ArrayList();
        this.r3 = new boolean[7];
        y35Var = ((e) jb3Var).glassEngine;
        y35Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        ra6 ra6Var = new ra6();
        this.i3 = ra6Var;
        setLayoutManager(ra6Var);
        eb3 eb3Var = new eb3(this, (byte) 0);
        this.j3 = eb3Var;
        setAdapter(eb3Var);
        y1();
        setOnItemClickListener(new u(this, (byte) 19));
        je3 je3Var = new je3();
        je3Var.n(220L);
        je3Var.o(t63.h);
        je3Var.C = false;
        je3Var.m = false;
        setItemAnimator(je3Var);
        nh0.i(this, jb3Var.h, jb3Var.n, bm.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long G1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.h3;
        jb3 jb3Var = this.x3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) jb3Var).currentAccount;
            return lab.c(i2).d(this.h3 - 1, i);
        }
        i3 = ((e) jb3Var).currentAccount;
        long d = lab.c(i3).d(0, i);
        i4 = ((e) jb3Var).currentAccount;
        long d2 = lab.c(i4).d(1, i) + d;
        i5 = ((e) jb3Var).currentAccount;
        return lab.c(i5).d(2, i) + d2;
    }

    public final long H1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.h3;
        jb3 jb3Var = this.x3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) jb3Var).currentAccount;
            return lab.c(i).h[this.h3 - 1];
        }
        i2 = ((e) jb3Var).currentAccount;
        long j = lab.c(i2).h[0];
        i3 = ((e) jb3Var).currentAccount;
        long j2 = lab.c(i3).h[1];
        i4 = ((e) jb3Var).currentAccount;
        long[] jArr = {j, j2, lab.c(i4).h[2]};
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
        jb3 jb3Var = this.x3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) jb3Var).currentAccount;
            return lab.c(i2).e(this.h3 - 1, i);
        }
        i3 = ((e) jb3Var).currentAccount;
        long e = lab.c(i3).e(0, i);
        i4 = ((e) jb3Var).currentAccount;
        long e2 = lab.c(i4).e(1, i) + e;
        i5 = ((e) jb3Var).currentAccount;
        return lab.c(i5).e(2, i) + e2;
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
            this.p3 = new fb3[7];
        }
        if (this.q3 == null) {
            this.q3 = new fb3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = jb3.y;
            int length = iArr.length;
            float[] fArr = this.m3;
            if (i14 >= length) {
                Arrays.sort(this.p3, new l23((byte) 3));
                bm.d3(fArr, this.n3);
                Arrays.fill(this.r3, true);
                return;
            }
            int i15 = iArr[i14];
            long G1 = G1(i15) + I1(i15);
            fb3[] fb3VarArr = this.q3;
            fb3[] fb3VarArr2 = this.p3;
            long G12 = G1(iArr[i14]);
            long I1 = I1(iArr[i14]);
            int i16 = iArr[i14];
            int i17 = this.h3;
            jb3 jb3Var = this.x3;
            if (i17 == 1 || i17 == 2) {
                i = 2;
            } else {
                i = 2;
                if (i17 != 3) {
                    i11 = ((e) jb3Var).currentAccount;
                    int i18 = lab.c(i11).f[0][i16];
                    i12 = ((e) jb3Var).currentAccount;
                    int i19 = lab.c(i12).f[1][i16] + i18;
                    i13 = ((e) jb3Var).currentAccount;
                    i3 = lab.c(i13).f[2][i16] + i19;
                    i4 = iArr[i14];
                    i5 = this.h3;
                    if (i5 != 1 || i5 == i || i5 == 3) {
                        i6 = ((e) jb3Var).currentAccount;
                        i7 = lab.c(i6).e[this.h3 - 1][i4];
                    } else {
                        i8 = ((e) jb3Var).currentAccount;
                        int i20 = lab.c(i8).e[0][i4];
                        i9 = ((e) jb3Var).currentAccount;
                        int i21 = lab.c(i9).e[1][i4] + i20;
                        i10 = ((e) jb3Var).currentAccount;
                        i7 = lab.c(i10).e[2][i4] + i21;
                    }
                    fb3 fb3Var = new fb3();
                    fb3Var.d = i14;
                    fb3Var.c = G1;
                    fb3Var.b = true;
                    fb3Var.e = G12;
                    fb3Var.g = i3;
                    fb3Var.f = I1;
                    fb3Var.h = i7;
                    fb3VarArr2[i14] = fb3Var;
                    fb3VarArr[i14] = fb3Var;
                    fArr[i14] = G1 / this.s3;
                    i14++;
                }
            }
            i2 = ((e) jb3Var).currentAccount;
            i3 = lab.c(i2).f[this.h3 - 1][i16];
            i4 = iArr[i14];
            i5 = this.h3;
            if (i5 != 1) {
            }
            i6 = ((e) jb3Var).currentAccount;
            i7 = lab.c(i6).e[this.h3 - 1][i4];
            fb3 fb3Var2 = new fb3();
            fb3Var2.d = i14;
            fb3Var2.c = G1;
            fb3Var2.b = true;
            fb3Var2.e = G12;
            fb3Var2.g = i3;
            fb3Var2.f = I1;
            fb3Var2.h = i7;
            fb3VarArr2[i14] = fb3Var2;
            fb3VarArr[i14] = fb3Var2;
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
        arrayList2.add(new bb3(0, false));
        long j = 0;
        int i4 = 1;
        String a0 = this.s3 > 0 ? kh6.a0(null, null, 2131742299, kh6.D0().y0().format(H1())) : kh6.a0(null, null, 2131747859, kh6.D0().y0().format(H1()));
        arrayList2.add(new bb3(1, a0));
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        while (true) {
            fb3[] fb3VarArr = this.p3;
            if (i5 >= fb3VarArr.length) {
                break;
            }
            fb3 fb3Var = fb3VarArr[i5];
            long j2 = j;
            long j3 = fb3Var.c;
            int i6 = fb3Var.d;
            if (this.v3) {
                c = 2;
            } else {
                c = 2;
                if (!this.o3.contains(Integer.valueOf(i6))) {
                    z2 = false;
                    if (j3 <= j2 || z2) {
                        int i7 = this.n3[i6];
                        SpannableString spannableString3 = new SpannableString(i7 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i7)));
                        spannableString3.setSpan(new pgc(bm.o()), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new ab3(), 0, spannableString3.length(), 33);
                        int i8 = jb3.w[i6];
                        int[] iArr = jb3.r[i6];
                        int i9 = iArr[0];
                        int i10 = iArr[1];
                        if (j3 != j2) {
                            concat = kh6.M0(jb3.x[i6], null);
                        } else {
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            charSequenceArr[0] = kh6.M0(jb3.x[i6], null);
                            charSequenceArr[1] = "  ";
                            charSequenceArr[c] = spannableString3;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        arrayList3.add(new bb3(i5, i8, i9, i10, concat, bm.j0(j3, false, false)));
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
            spannableString32.setSpan(new pgc(bm.o()), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new ab3(), 0, spannableString32.length(), 33);
            int i82 = jb3.w[i6];
            int[] iArr2 = jb3.r[i6];
            int i92 = iArr2[0];
            int i102 = iArr2[1];
            if (j3 != j2) {
            }
            arrayList3.add(new bb3(i5, i82, i92, i102, concat, bm.j0(j3, false, false)));
            i5++;
            j = j2;
        }
        long j4 = j;
        if (!arrayList3.isEmpty()) {
            SpannableString spannableString4 = new SpannableString("^");
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_upload).mutate();
            int i11 = nwb.G6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            iwb iwbVar = this.o2;
            lxb.x(this, mutate, i11, iwbVar, mode);
            mutate.setBounds(0, bm.M(2.0f), bm.M(16.0f), bm.M(18.0f));
            spannableString4.setSpan(new ImageSpan(mutate, 2), 0, 1, 33);
            SpannableString spannableString5 = new SpannableString("v");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_mini_download).mutate();
            lxb.x(this, mutate2, i11, iwbVar, mode);
            mutate2.setBounds(0, bm.M(2.0f), bm.M(16.0f), bm.M(18.0f));
            spannableString5.setSpan(new ImageSpan(mutate2, 2), 0, 1, 33);
            int i12 = 0;
            while (i12 < arrayList3.size()) {
                int i13 = ((bb3) arrayList3.get(i12)).h;
                if (i13 < 0 || this.r3[i13]) {
                    spannableString = spannableString4;
                    i3 = i4;
                    spannableString2 = spannableString5;
                } else {
                    fb3 fb3Var2 = this.p3[i13];
                    int[] iArr3 = jb3.y;
                    int i14 = fb3Var2.d;
                    int i15 = fb3Var2.g;
                    int i16 = fb3Var2.h;
                    spannableString2 = spannableString5;
                    long j5 = fb3Var2.f;
                    spannableString = spannableString4;
                    long j6 = fb3Var2.e;
                    int i17 = iArr3[i14];
                    if (i17 == 0) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, bb3.b(kh6.H(',', "OutgoingCallsCount", i16), bm.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, bb3.b(kh6.H(',', "IncomingCallsCount", i15), bm.j0(j6, false, false)));
                        }
                    } else if (i17 != 1) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, bb3.b(TextUtils.concat(spannableString, " ", bm.V2(kh6.H(',', "FilesSentCount", i16))), bm.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, bb3.b(TextUtils.concat(spannableString2, " ", bm.V2(kh6.H(',', "FilesReceivedCount", i15))), bm.j0(j6, false, false)));
                        }
                    } else {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, bb3.b(TextUtils.concat(spannableString, " ", kh6.M0(2131752625, null)), bm.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            i3 = 1;
                            arrayList3.add(i12, bb3.b(TextUtils.concat(spannableString2, " ", kh6.M0(2131752626, null)), bm.j0(j6, false, false)));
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
                arrayList2.add(new bb3(3, kh6.M0(2131751633, null).concat("\n")));
            }
        }
        if (!this.v3) {
            arrayList2.add(new bb3(4, kh6.M0(2131743559, null)));
            arrayList2.add(new bb3(-1, R.drawable.msg_filled_data_sent, -11565578, -13276952, kh6.M0(2131752625, null), bm.j0(this.u3, false, false)));
            arrayList2.add(new bb3(-1, R.drawable.msg_filled_data_received, -11154873, -14175180, kh6.M0(2131752626, null), bm.j0(this.t3, false, false)));
        }
        if (arrayList3.isEmpty()) {
            i = 3;
        } else {
            i = 3;
            arrayList2.add(new bb3(3, a0));
        }
        if (this.h3 != 0) {
            if (arrayList3.isEmpty()) {
                arrayList2.add(new bb3(i, false));
            }
            arrayList2.add(new bb3(-2, R.drawable.msg_download_settings, -11565578, -13276952, kh6.M0(2131753756, null), null));
            int i18 = this.h3;
            if (i18 != 1) {
                i2 = 3;
                if (i18 != 3) {
                    str = null;
                    M0 = kh6.M0(2131753753, null);
                } else {
                    str = null;
                    M0 = kh6.M0(2131753754, null);
                }
            } else {
                str = null;
                i2 = 3;
                M0 = kh6.M0(2131753755, null);
            }
            arrayList2.add(new bb3(i2, M0));
        } else {
            str = null;
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.add(new bb3(5, kh6.M0(2131745754, str)));
        }
        arrayList2.add(new bb3(3, false));
        eb3 eb3Var = this.j3;
        if (eb3Var != null) {
            if (z) {
                eb3Var.E(arrayList, arrayList2);
            } else {
                eb3Var.f();
            }
        }
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
