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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bb3 extends ce9 {
    public static final /* synthetic */ int y3 = 0;
    public boolean g3;
    public int h3;
    public final l96 i3;
    public final za3 j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public final float[] m3;
    public final int[] n3;
    public final ArrayList o3;
    public ab3[] p3;
    public ab3[] q3;
    public final boolean[] r3;
    public long s3;
    public long t3;
    public long u3;
    public boolean v3;
    public ya3 w3;
    public final /* synthetic */ eb3 x3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb3(eb3 eb3Var, Activity activity) {
        super(activity, null);
        t25 t25Var;
        this.x3 = eb3Var;
        this.g3 = false;
        this.h3 = 0;
        this.k3 = new ArrayList();
        this.l3 = new ArrayList();
        this.m3 = new float[7];
        this.n3 = new int[7];
        this.o3 = new ArrayList();
        this.r3 = new boolean[7];
        t25Var = ((e) eb3Var).glassEngine;
        t25Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        l96 l96Var = new l96();
        this.i3 = l96Var;
        setLayoutManager(l96Var);
        za3 za3Var = new za3(this, (byte) 0);
        this.j3 = za3Var;
        setAdapter(za3Var);
        y1();
        setOnItemClickListener(new u(this, (byte) 19));
        ee3 ee3Var = new ee3();
        ee3Var.n(220L);
        ee3Var.o(n63.h);
        ee3Var.C = false;
        ee3Var.m = false;
        setItemAnimator(ee3Var);
        hh0.i(this, eb3Var.h, eb3Var.n, ul.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long G1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.h3;
        eb3 eb3Var = this.x3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) eb3Var).currentAccount;
            return p9b.c(i2).d(this.h3 - 1, i);
        }
        i3 = ((e) eb3Var).currentAccount;
        long d = p9b.c(i3).d(0, i);
        i4 = ((e) eb3Var).currentAccount;
        long d2 = p9b.c(i4).d(1, i) + d;
        i5 = ((e) eb3Var).currentAccount;
        return p9b.c(i5).d(2, i) + d2;
    }

    public final long H1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.h3;
        eb3 eb3Var = this.x3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) eb3Var).currentAccount;
            return p9b.c(i).h[this.h3 - 1];
        }
        i2 = ((e) eb3Var).currentAccount;
        long j = p9b.c(i2).h[0];
        i3 = ((e) eb3Var).currentAccount;
        long j2 = p9b.c(i3).h[1];
        i4 = ((e) eb3Var).currentAccount;
        long[] jArr = {j, j2, p9b.c(i4).h[2]};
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
        eb3 eb3Var = this.x3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) eb3Var).currentAccount;
            return p9b.c(i2).e(this.h3 - 1, i);
        }
        i3 = ((e) eb3Var).currentAccount;
        long e = p9b.c(i3).e(0, i);
        i4 = ((e) eb3Var).currentAccount;
        long e2 = p9b.c(i4).e(1, i) + e;
        i5 = ((e) eb3Var).currentAccount;
        return p9b.c(i5).e(2, i) + e2;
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
            this.p3 = new ab3[7];
        }
        if (this.q3 == null) {
            this.q3 = new ab3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = eb3.y;
            int length = iArr.length;
            float[] fArr = this.m3;
            if (i14 >= length) {
                Arrays.sort(this.p3, new g23((byte) 3));
                ul.c3(fArr, this.n3);
                Arrays.fill(this.r3, true);
                return;
            }
            int i15 = iArr[i14];
            long G1 = G1(i15) + I1(i15);
            ab3[] ab3VarArr = this.q3;
            ab3[] ab3VarArr2 = this.p3;
            long G12 = G1(iArr[i14]);
            long I1 = I1(iArr[i14]);
            int i16 = iArr[i14];
            int i17 = this.h3;
            eb3 eb3Var = this.x3;
            if (i17 == 1 || i17 == 2) {
                i = 2;
            } else {
                i = 2;
                if (i17 != 3) {
                    i11 = ((e) eb3Var).currentAccount;
                    int i18 = p9b.c(i11).f[0][i16];
                    i12 = ((e) eb3Var).currentAccount;
                    int i19 = p9b.c(i12).f[1][i16] + i18;
                    i13 = ((e) eb3Var).currentAccount;
                    i3 = p9b.c(i13).f[2][i16] + i19;
                    i4 = iArr[i14];
                    i5 = this.h3;
                    if (i5 != 1 || i5 == i || i5 == 3) {
                        i6 = ((e) eb3Var).currentAccount;
                        i7 = p9b.c(i6).e[this.h3 - 1][i4];
                    } else {
                        i8 = ((e) eb3Var).currentAccount;
                        int i20 = p9b.c(i8).e[0][i4];
                        i9 = ((e) eb3Var).currentAccount;
                        int i21 = p9b.c(i9).e[1][i4] + i20;
                        i10 = ((e) eb3Var).currentAccount;
                        i7 = p9b.c(i10).e[2][i4] + i21;
                    }
                    ab3 ab3Var = new ab3();
                    ab3Var.d = i14;
                    ab3Var.c = G1;
                    ab3Var.b = true;
                    ab3Var.e = G12;
                    ab3Var.g = i3;
                    ab3Var.f = I1;
                    ab3Var.h = i7;
                    ab3VarArr2[i14] = ab3Var;
                    ab3VarArr[i14] = ab3Var;
                    fArr[i14] = G1 / this.s3;
                    i14++;
                }
            }
            i2 = ((e) eb3Var).currentAccount;
            i3 = p9b.c(i2).f[this.h3 - 1][i16];
            i4 = iArr[i14];
            i5 = this.h3;
            if (i5 != 1) {
            }
            i6 = ((e) eb3Var).currentAccount;
            i7 = p9b.c(i6).e[this.h3 - 1][i4];
            ab3 ab3Var2 = new ab3();
            ab3Var2.d = i14;
            ab3Var2.c = G1;
            ab3Var2.b = true;
            ab3Var2.e = G12;
            ab3Var2.g = i3;
            ab3Var2.f = I1;
            ab3Var2.h = i7;
            ab3VarArr2[i14] = ab3Var2;
            ab3VarArr[i14] = ab3Var2;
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
        arrayList2.add(new wa3(0, false));
        long j = 0;
        int i4 = 1;
        String a0 = this.s3 > 0 ? fg6.a0(null, null, 2131742308, fg6.D0().y0().format(H1())) : fg6.a0(null, null, 2131747868, fg6.D0().y0().format(H1()));
        arrayList2.add(new wa3(1, a0));
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        while (true) {
            ab3[] ab3VarArr = this.p3;
            if (i5 >= ab3VarArr.length) {
                break;
            }
            ab3 ab3Var = ab3VarArr[i5];
            long j2 = j;
            long j3 = ab3Var.c;
            int i6 = ab3Var.d;
            if (this.v3) {
                c = 2;
            } else {
                c = 2;
                if (!this.o3.contains(Integer.valueOf(i6))) {
                    z2 = false;
                    if (j3 <= j2 || z2) {
                        int i7 = this.n3[i6];
                        SpannableString spannableString3 = new SpannableString(i7 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i7)));
                        spannableString3.setSpan(new vfc(ul.o()), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new va3(), 0, spannableString3.length(), 33);
                        int i8 = eb3.w[i6];
                        int[] iArr = eb3.r[i6];
                        int i9 = iArr[0];
                        int i10 = iArr[1];
                        if (j3 != j2) {
                            concat = fg6.M0(eb3.x[i6], null);
                        } else {
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            charSequenceArr[0] = fg6.M0(eb3.x[i6], null);
                            charSequenceArr[1] = "  ";
                            charSequenceArr[c] = spannableString3;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        arrayList3.add(new wa3(i5, i8, i9, i10, concat, ul.j0(j3, false, false)));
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
            spannableString32.setSpan(new vfc(ul.o()), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new va3(), 0, spannableString32.length(), 33);
            int i82 = eb3.w[i6];
            int[] iArr2 = eb3.r[i6];
            int i92 = iArr2[0];
            int i102 = iArr2[1];
            if (j3 != j2) {
            }
            arrayList3.add(new wa3(i5, i82, i92, i102, concat, ul.j0(j3, false, false)));
            i5++;
            j = j2;
        }
        long j4 = j;
        if (!arrayList3.isEmpty()) {
            SpannableString spannableString4 = new SpannableString("^");
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_upload).mutate();
            int i11 = svb.G6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            nvb nvbVar = this.o2;
            qwb.x(this, mutate, i11, nvbVar, mode);
            mutate.setBounds(0, ul.M(2.0f), ul.M(16.0f), ul.M(18.0f));
            spannableString4.setSpan(new ImageSpan(mutate, 2), 0, 1, 33);
            SpannableString spannableString5 = new SpannableString("v");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_mini_download).mutate();
            qwb.x(this, mutate2, i11, nvbVar, mode);
            mutate2.setBounds(0, ul.M(2.0f), ul.M(16.0f), ul.M(18.0f));
            spannableString5.setSpan(new ImageSpan(mutate2, 2), 0, 1, 33);
            int i12 = 0;
            while (i12 < arrayList3.size()) {
                int i13 = ((wa3) arrayList3.get(i12)).h;
                if (i13 < 0 || this.r3[i13]) {
                    spannableString = spannableString4;
                    i3 = i4;
                    spannableString2 = spannableString5;
                } else {
                    ab3 ab3Var2 = this.p3[i13];
                    int[] iArr3 = eb3.y;
                    int i14 = ab3Var2.d;
                    int i15 = ab3Var2.g;
                    int i16 = ab3Var2.h;
                    spannableString2 = spannableString5;
                    long j5 = ab3Var2.f;
                    spannableString = spannableString4;
                    long j6 = ab3Var2.e;
                    int i17 = iArr3[i14];
                    if (i17 == 0) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, wa3.b(fg6.H(',', "OutgoingCallsCount", i16), ul.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, wa3.b(fg6.H(',', "IncomingCallsCount", i15), ul.j0(j6, false, false)));
                        }
                    } else if (i17 != 1) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, wa3.b(TextUtils.concat(spannableString, " ", ul.U2(fg6.H(',', "FilesSentCount", i16))), ul.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, wa3.b(TextUtils.concat(spannableString2, " ", ul.U2(fg6.H(',', "FilesReceivedCount", i15))), ul.j0(j6, false, false)));
                        }
                    } else {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, wa3.b(TextUtils.concat(spannableString, " ", fg6.M0(2131752625, null)), ul.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            i3 = 1;
                            arrayList3.add(i12, wa3.b(TextUtils.concat(spannableString2, " ", fg6.M0(2131752626, null)), ul.j0(j6, false, false)));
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
                arrayList2.add(new wa3(3, fg6.M0(2131751633, null).concat("\n")));
            }
        }
        if (!this.v3) {
            arrayList2.add(new wa3(4, fg6.M0(2131743568, null)));
            arrayList2.add(new wa3(-1, R.drawable.msg_filled_data_sent, -11565578, -13276952, fg6.M0(2131752625, null), ul.j0(this.u3, false, false)));
            arrayList2.add(new wa3(-1, R.drawable.msg_filled_data_received, -11154873, -14175180, fg6.M0(2131752626, null), ul.j0(this.t3, false, false)));
        }
        if (arrayList3.isEmpty()) {
            i = 3;
        } else {
            i = 3;
            arrayList2.add(new wa3(3, a0));
        }
        if (this.h3 != 0) {
            if (arrayList3.isEmpty()) {
                arrayList2.add(new wa3(i, false));
            }
            arrayList2.add(new wa3(-2, R.drawable.msg_download_settings, -11565578, -13276952, fg6.M0(2131753756, null), null));
            int i18 = this.h3;
            if (i18 != 1) {
                i2 = 3;
                if (i18 != 3) {
                    str = null;
                    M0 = fg6.M0(2131753753, null);
                } else {
                    str = null;
                    M0 = fg6.M0(2131753754, null);
                }
            } else {
                str = null;
                i2 = 3;
                M0 = fg6.M0(2131753755, null);
            }
            arrayList2.add(new wa3(i2, M0));
        } else {
            str = null;
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.add(new wa3(5, fg6.M0(2131745763, str)));
        }
        arrayList2.add(new wa3(3, false));
        za3 za3Var = this.j3;
        if (za3Var != null) {
            if (z) {
                za3Var.E(arrayList, arrayList2);
            } else {
                za3Var.f();
            }
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
