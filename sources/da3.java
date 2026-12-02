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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class da3 extends ub9 {
    public static final /* synthetic */ int x3 = 0;
    public boolean f3;
    public int g3;
    public final a86 h3;
    public final ba3 i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final float[] l3;
    public final int[] m3;
    public final ArrayList n3;
    public ca3[] o3;
    public ca3[] p3;
    public final boolean[] q3;
    public long r3;
    public long s3;
    public long t3;
    public boolean u3;
    public aa3 v3;
    public final /* synthetic */ ga3 w3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da3(ga3 ga3Var, Activity activity) {
        super(activity, null);
        j15 j15Var;
        this.w3 = ga3Var;
        this.f3 = false;
        this.g3 = 0;
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new float[7];
        this.m3 = new int[7];
        this.n3 = new ArrayList();
        this.q3 = new boolean[7];
        j15Var = ((e) ga3Var).glassEngine;
        j15Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        a86 a86Var = new a86();
        this.h3 = a86Var;
        setLayoutManager(a86Var);
        ba3 ba3Var = new ba3(this, (byte) 0);
        this.i3 = ba3Var;
        setAdapter(ba3Var);
        x1();
        setOnItemClickListener(new u(this, (byte) 19));
        fd3 fd3Var = new fd3();
        fd3Var.n(220L);
        fd3Var.o(q53.h);
        fd3Var.C = false;
        fd3Var.m = false;
        setItemAnimator(fd3Var);
        pg0.i(this, ga3Var.h, ga3Var.n, gl.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long F1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.g3;
        ga3 ga3Var = this.w3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) ga3Var).currentAccount;
            return a7b.c(i2).d(this.g3 - 1, i);
        }
        i3 = ((e) ga3Var).currentAccount;
        long d = a7b.c(i3).d(0, i);
        i4 = ((e) ga3Var).currentAccount;
        long d2 = a7b.c(i4).d(1, i) + d;
        i5 = ((e) ga3Var).currentAccount;
        return a7b.c(i5).d(2, i) + d2;
    }

    public final long G1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.g3;
        ga3 ga3Var = this.w3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) ga3Var).currentAccount;
            return a7b.c(i).h[this.g3 - 1];
        }
        i2 = ((e) ga3Var).currentAccount;
        long j = a7b.c(i2).h[0];
        i3 = ((e) ga3Var).currentAccount;
        long j2 = a7b.c(i3).h[1];
        i4 = ((e) ga3Var).currentAccount;
        long[] jArr = {j, j2, a7b.c(i4).h[2]};
        long j3 = Long.MAX_VALUE;
        for (int i6 = 0; i6 < 3; i6++) {
            long j4 = jArr[i6];
            if (j3 > j4) {
                j3 = j4;
            }
        }
        return j3;
    }

    public final long H1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.g3;
        ga3 ga3Var = this.w3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) ga3Var).currentAccount;
            return a7b.c(i2).e(this.g3 - 1, i);
        }
        i3 = ((e) ga3Var).currentAccount;
        long e = a7b.c(i3).e(0, i);
        i4 = ((e) ga3Var).currentAccount;
        long e2 = a7b.c(i4).e(1, i) + e;
        i5 = ((e) ga3Var).currentAccount;
        return a7b.c(i5).e(2, i) + e2;
    }

    public final void I1() {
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
        this.r3 = F1(6) + H1(6);
        this.s3 = F1(6);
        this.t3 = H1(6);
        if (this.o3 == null) {
            this.o3 = new ca3[7];
        }
        if (this.p3 == null) {
            this.p3 = new ca3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = ga3.y;
            int length = iArr.length;
            float[] fArr = this.l3;
            if (i14 >= length) {
                Arrays.sort(this.o3, new i13((byte) 3));
                gl.b3(fArr, this.m3);
                Arrays.fill(this.q3, true);
                return;
            }
            int i15 = iArr[i14];
            long F1 = F1(i15) + H1(i15);
            ca3[] ca3VarArr = this.p3;
            ca3[] ca3VarArr2 = this.o3;
            long F12 = F1(iArr[i14]);
            long H1 = H1(iArr[i14]);
            int i16 = iArr[i14];
            int i17 = this.g3;
            ga3 ga3Var = this.w3;
            if (i17 == 1 || i17 == 2) {
                i = 2;
            } else {
                i = 2;
                if (i17 != 3) {
                    i11 = ((e) ga3Var).currentAccount;
                    int i18 = a7b.c(i11).f[0][i16];
                    i12 = ((e) ga3Var).currentAccount;
                    int i19 = a7b.c(i12).f[1][i16] + i18;
                    i13 = ((e) ga3Var).currentAccount;
                    i3 = a7b.c(i13).f[2][i16] + i19;
                    i4 = iArr[i14];
                    i5 = this.g3;
                    if (i5 != 1 || i5 == i || i5 == 3) {
                        i6 = ((e) ga3Var).currentAccount;
                        i7 = a7b.c(i6).e[this.g3 - 1][i4];
                    } else {
                        i8 = ((e) ga3Var).currentAccount;
                        int i20 = a7b.c(i8).e[0][i4];
                        i9 = ((e) ga3Var).currentAccount;
                        int i21 = a7b.c(i9).e[1][i4] + i20;
                        i10 = ((e) ga3Var).currentAccount;
                        i7 = a7b.c(i10).e[2][i4] + i21;
                    }
                    ca3 ca3Var = new ca3();
                    ca3Var.d = i14;
                    ca3Var.c = F1;
                    ca3Var.b = true;
                    ca3Var.e = F12;
                    ca3Var.g = i3;
                    ca3Var.f = H1;
                    ca3Var.h = i7;
                    ca3VarArr2[i14] = ca3Var;
                    ca3VarArr[i14] = ca3Var;
                    fArr[i14] = F1 / this.r3;
                    i14++;
                }
            }
            i2 = ((e) ga3Var).currentAccount;
            i3 = a7b.c(i2).f[this.g3 - 1][i16];
            i4 = iArr[i14];
            i5 = this.g3;
            if (i5 != 1) {
            }
            i6 = ((e) ga3Var).currentAccount;
            i7 = a7b.c(i6).e[this.g3 - 1][i4];
            ca3 ca3Var2 = new ca3();
            ca3Var2.d = i14;
            ca3Var2.c = F1;
            ca3Var2.b = true;
            ca3Var2.e = F12;
            ca3Var2.g = i3;
            ca3Var2.f = H1;
            ca3Var2.h = i7;
            ca3VarArr2[i14] = ca3Var2;
            ca3VarArr[i14] = ca3Var2;
            fArr[i14] = F1 / this.r3;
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
    public final void J1(boolean z) {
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
        arrayList2.add(new y93(0, false));
        long j = 0;
        int i4 = 1;
        String a0 = this.r3 > 0 ? ue6.a0(null, null, 2131742353, ue6.D0().y0().format(G1())) : ue6.a0(null, null, 2131747907, ue6.D0().y0().format(G1()));
        arrayList2.add(new y93(1, a0));
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        while (true) {
            ca3[] ca3VarArr = this.o3;
            if (i5 >= ca3VarArr.length) {
                break;
            }
            ca3 ca3Var = ca3VarArr[i5];
            long j2 = j;
            long j3 = ca3Var.c;
            int i6 = ca3Var.d;
            if (this.u3) {
                c = 2;
            } else {
                c = 2;
                if (!this.n3.contains(Integer.valueOf(i6))) {
                    z2 = false;
                    if (j3 <= j2 || z2) {
                        int i7 = this.m3[i6];
                        SpannableString spannableString3 = new SpannableString(i7 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i7)));
                        spannableString3.setSpan(new edc(gl.o()), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new x93(), 0, spannableString3.length(), 33);
                        int i8 = ga3.w[i6];
                        int[] iArr = ga3.r[i6];
                        int i9 = iArr[0];
                        int i10 = iArr[1];
                        if (j3 != j2) {
                            concat = ue6.M0(ga3.x[i6], null);
                        } else {
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            charSequenceArr[0] = ue6.M0(ga3.x[i6], null);
                            charSequenceArr[1] = "  ";
                            charSequenceArr[c] = spannableString3;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        arrayList3.add(new y93(i5, i8, i9, i10, concat, gl.j0(j3, false, false)));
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
            spannableString32.setSpan(new edc(gl.o()), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new x93(), 0, spannableString32.length(), 33);
            int i82 = ga3.w[i6];
            int[] iArr2 = ga3.r[i6];
            int i92 = iArr2[0];
            int i102 = iArr2[1];
            if (j3 != j2) {
            }
            arrayList3.add(new y93(i5, i82, i92, i102, concat, gl.j0(j3, false, false)));
            i5++;
            j = j2;
        }
        long j4 = j;
        if (!arrayList3.isEmpty()) {
            SpannableString spannableString4 = new SpannableString("^");
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_upload).mutate();
            int i11 = etb.G6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            atb atbVar = this.o2;
            cub.x(this, mutate, i11, atbVar, mode);
            mutate.setBounds(0, gl.M(2.0f), gl.M(16.0f), gl.M(18.0f));
            spannableString4.setSpan(new ImageSpan(mutate, 2), 0, 1, 33);
            SpannableString spannableString5 = new SpannableString("v");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_mini_download).mutate();
            cub.x(this, mutate2, i11, atbVar, mode);
            mutate2.setBounds(0, gl.M(2.0f), gl.M(16.0f), gl.M(18.0f));
            spannableString5.setSpan(new ImageSpan(mutate2, 2), 0, 1, 33);
            int i12 = 0;
            while (i12 < arrayList3.size()) {
                int i13 = ((y93) arrayList3.get(i12)).h;
                if (i13 < 0 || this.q3[i13]) {
                    spannableString = spannableString4;
                    i3 = i4;
                    spannableString2 = spannableString5;
                } else {
                    ca3 ca3Var2 = this.o3[i13];
                    int[] iArr3 = ga3.y;
                    int i14 = ca3Var2.d;
                    int i15 = ca3Var2.g;
                    int i16 = ca3Var2.h;
                    spannableString2 = spannableString5;
                    long j5 = ca3Var2.f;
                    spannableString = spannableString4;
                    long j6 = ca3Var2.e;
                    int i17 = iArr3[i14];
                    if (i17 == 0) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, y93.b(ue6.H(',', "OutgoingCallsCount", i16), gl.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, y93.b(ue6.H(',', "IncomingCallsCount", i15), gl.j0(j6, false, false)));
                        }
                    } else if (i17 != 1) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, y93.b(TextUtils.concat(spannableString, " ", gl.T2(ue6.H(',', "FilesSentCount", i16))), gl.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, y93.b(TextUtils.concat(spannableString2, " ", gl.T2(ue6.H(',', "FilesReceivedCount", i15))), gl.j0(j6, false, false)));
                        }
                    } else {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, y93.b(TextUtils.concat(spannableString, " ", ue6.M0(2131752624, null)), gl.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            i3 = 1;
                            arrayList3.add(i12, y93.b(TextUtils.concat(spannableString2, " ", ue6.M0(2131752625, null)), gl.j0(j6, false, false)));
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
                arrayList2.add(new y93(3, ue6.M0(2131751632, null).concat("\n")));
            }
        }
        if (!this.u3) {
            arrayList2.add(new y93(4, ue6.M0(2131743613, null)));
            arrayList2.add(new y93(-1, R.drawable.msg_filled_data_sent, -11565578, -13276952, ue6.M0(2131752624, null), gl.j0(this.t3, false, false)));
            arrayList2.add(new y93(-1, R.drawable.msg_filled_data_received, -11154873, -14175180, ue6.M0(2131752625, null), gl.j0(this.s3, false, false)));
        }
        if (arrayList3.isEmpty()) {
            i = 3;
        } else {
            i = 3;
            arrayList2.add(new y93(3, a0));
        }
        if (this.g3 != 0) {
            if (arrayList3.isEmpty()) {
                arrayList2.add(new y93(i, false));
            }
            arrayList2.add(new y93(-2, R.drawable.msg_download_settings, -11565578, -13276952, ue6.M0(2131753756, null), null));
            int i18 = this.g3;
            if (i18 != 1) {
                i2 = 3;
                if (i18 != 3) {
                    str = null;
                    M0 = ue6.M0(2131753753, null);
                } else {
                    str = null;
                    M0 = ue6.M0(2131753754, null);
                }
            } else {
                str = null;
                i2 = 3;
                M0 = ue6.M0(2131753755, null);
            }
            arrayList2.add(new y93(i2, M0));
        } else {
            str = null;
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.add(new y93(5, ue6.M0(2131745805, str)));
        }
        arrayList2.add(new y93(3, false));
        ba3 ba3Var = this.i3;
        if (ba3Var != null) {
            if (z) {
                ba3Var.E(arrayList, arrayList2);
            } else {
                ba3Var.f();
            }
        }
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
