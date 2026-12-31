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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class k93 extends rb9 {
    public static final /* synthetic */ int A3 = 0;
    public boolean i3;
    public int j3;
    public final l86 k3;
    public final i93 l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final float[] o3;
    public final int[] p3;
    public final ArrayList q3;
    public j93[] r3;
    public j93[] s3;
    public final boolean[] t3;
    public long u3;
    public long v3;
    public long w3;
    public boolean x3;
    public h93 y3;
    public final /* synthetic */ n93 z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k93(n93 n93Var, Activity activity) {
        super(activity, null);
        j35 j35Var;
        this.z3 = n93Var;
        this.i3 = false;
        this.j3 = 0;
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new float[7];
        this.p3 = new int[7];
        this.q3 = new ArrayList();
        this.t3 = new boolean[7];
        j35Var = ((e) n93Var).glassEngine;
        j35Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        l86 l86Var = new l86();
        this.k3 = l86Var;
        setLayoutManager(l86Var);
        i93 i93Var = new i93(this, (byte) 0);
        this.l3 = i93Var;
        setAdapter(i93Var);
        z1();
        setOnItemClickListener(new t(this, (byte) 20));
        ad3 ad3Var = new ad3();
        ad3Var.n(220L);
        ad3Var.o(t43.h);
        ad3Var.C = false;
        ad3Var.m = false;
        setItemAnimator(ad3Var);
        xh0.i(this, n93Var.h, n93Var.n, pm.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long I1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.j3;
        n93 n93Var = this.z3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) n93Var).currentAccount;
            return v4b.c(i2).d(this.j3 - 1, i);
        }
        i3 = ((e) n93Var).currentAccount;
        long d = v4b.c(i3).d(0, i);
        i4 = ((e) n93Var).currentAccount;
        long d2 = v4b.c(i4).d(1, i) + d;
        i5 = ((e) n93Var).currentAccount;
        return v4b.c(i5).d(2, i) + d2;
    }

    public final long J1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.j3;
        n93 n93Var = this.z3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) n93Var).currentAccount;
            return v4b.c(i).h[this.j3 - 1];
        }
        i2 = ((e) n93Var).currentAccount;
        long j = v4b.c(i2).h[0];
        i3 = ((e) n93Var).currentAccount;
        long j2 = v4b.c(i3).h[1];
        i4 = ((e) n93Var).currentAccount;
        long[] jArr = {j, j2, v4b.c(i4).h[2]};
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
        n93 n93Var = this.z3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) n93Var).currentAccount;
            return v4b.c(i2).e(this.j3 - 1, i);
        }
        i3 = ((e) n93Var).currentAccount;
        long e = v4b.c(i3).e(0, i);
        i4 = ((e) n93Var).currentAccount;
        long e2 = v4b.c(i4).e(1, i) + e;
        i5 = ((e) n93Var).currentAccount;
        return v4b.c(i5).e(2, i) + e2;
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
            this.r3 = new j93[7];
        }
        if (this.s3 == null) {
            this.s3 = new j93[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = n93.y;
            int length = iArr.length;
            float[] fArr = this.o3;
            if (i14 >= length) {
                Arrays.sort(this.r3, new m03((byte) 3));
                pm.f3(fArr, this.p3);
                Arrays.fill(this.t3, true);
                return;
            }
            int i15 = iArr[i14];
            long I1 = I1(i15) + K1(i15);
            j93[] j93VarArr = this.s3;
            j93[] j93VarArr2 = this.r3;
            long I12 = I1(iArr[i14]);
            long K1 = K1(iArr[i14]);
            int i16 = iArr[i14];
            int i17 = this.j3;
            n93 n93Var = this.z3;
            if (i17 == 1 || i17 == 2) {
                i = 2;
            } else {
                i = 2;
                if (i17 != 3) {
                    i11 = ((e) n93Var).currentAccount;
                    int i18 = v4b.c(i11).f[0][i16];
                    i12 = ((e) n93Var).currentAccount;
                    int i19 = v4b.c(i12).f[1][i16] + i18;
                    i13 = ((e) n93Var).currentAccount;
                    i3 = v4b.c(i13).f[2][i16] + i19;
                    i4 = iArr[i14];
                    i5 = this.j3;
                    if (i5 != 1 || i5 == i || i5 == 3) {
                        i6 = ((e) n93Var).currentAccount;
                        i7 = v4b.c(i6).e[this.j3 - 1][i4];
                    } else {
                        i8 = ((e) n93Var).currentAccount;
                        int i20 = v4b.c(i8).e[0][i4];
                        i9 = ((e) n93Var).currentAccount;
                        int i21 = v4b.c(i9).e[1][i4] + i20;
                        i10 = ((e) n93Var).currentAccount;
                        i7 = v4b.c(i10).e[2][i4] + i21;
                    }
                    j93 j93Var = new j93();
                    j93Var.d = i14;
                    j93Var.c = I1;
                    j93Var.b = true;
                    j93Var.e = I12;
                    j93Var.g = i3;
                    j93Var.f = K1;
                    j93Var.h = i7;
                    j93VarArr2[i14] = j93Var;
                    j93VarArr[i14] = j93Var;
                    fArr[i14] = I1 / this.u3;
                    i14++;
                }
            }
            i2 = ((e) n93Var).currentAccount;
            i3 = v4b.c(i2).f[this.j3 - 1][i16];
            i4 = iArr[i14];
            i5 = this.j3;
            if (i5 != 1) {
            }
            i6 = ((e) n93Var).currentAccount;
            i7 = v4b.c(i6).e[this.j3 - 1][i4];
            j93 j93Var2 = new j93();
            j93Var2.d = i14;
            j93Var2.c = I1;
            j93Var2.b = true;
            j93Var2.e = I12;
            j93Var2.g = i3;
            j93Var2.f = K1;
            j93Var2.h = i7;
            j93VarArr2[i14] = j93Var2;
            j93VarArr[i14] = j93Var2;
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
        arrayList2.add(new f93(0, false));
        long j = 0;
        int i4 = 1;
        String a0 = this.u3 > 0 ? rf6.a0(null, null, 2131742117, rf6.D0().y0().format(J1())) : rf6.a0(null, null, 2131747725, rf6.D0().y0().format(J1()));
        arrayList2.add(new f93(1, a0));
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        while (true) {
            j93[] j93VarArr = this.r3;
            if (i5 >= j93VarArr.length) {
                break;
            }
            j93 j93Var = j93VarArr[i5];
            long j2 = j;
            long j3 = j93Var.c;
            int i6 = j93Var.d;
            if (this.x3) {
                c = 2;
            } else {
                c = 2;
                if (!this.q3.contains(Integer.valueOf(i6))) {
                    z2 = false;
                    if (j3 <= j2 || z2) {
                        int i7 = this.p3[i6];
                        SpannableString spannableString3 = new SpannableString(i7 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i7)));
                        spannableString3.setSpan(new xef(pm.o()), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new e93(), 0, spannableString3.length(), 33);
                        int i8 = n93.w[i6];
                        int[] iArr = n93.r[i6];
                        int i9 = iArr[0];
                        int i10 = iArr[1];
                        if (j3 != j2) {
                            concat = rf6.M0(n93.x[i6], null);
                        } else {
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            charSequenceArr[0] = rf6.M0(n93.x[i6], null);
                            charSequenceArr[1] = "  ";
                            charSequenceArr[c] = spannableString3;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        arrayList3.add(new f93(i5, i8, i9, i10, concat, pm.j0(j3, false, false)));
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
            spannableString32.setSpan(new xef(pm.o()), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new e93(), 0, spannableString32.length(), 33);
            int i82 = n93.w[i6];
            int[] iArr2 = n93.r[i6];
            int i92 = iArr2[0];
            int i102 = iArr2[1];
            if (j3 != j2) {
            }
            arrayList3.add(new f93(i5, i82, i92, i102, concat, pm.j0(j3, false, false)));
            i5++;
            j = j2;
        }
        long j4 = j;
        if (!arrayList3.isEmpty()) {
            SpannableString spannableString4 = new SpannableString("^");
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_upload).mutate();
            int i11 = ave.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            wue wueVar = this.r2;
            bwe.x(this, mutate, i11, wueVar, mode);
            mutate.setBounds(0, pm.M(2.0f), pm.M(16.0f), pm.M(18.0f));
            spannableString4.setSpan(new ImageSpan(mutate, 2), 0, 1, 33);
            SpannableString spannableString5 = new SpannableString("v");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_mini_download).mutate();
            bwe.x(this, mutate2, i11, wueVar, mode);
            mutate2.setBounds(0, pm.M(2.0f), pm.M(16.0f), pm.M(18.0f));
            spannableString5.setSpan(new ImageSpan(mutate2, 2), 0, 1, 33);
            int i12 = 0;
            while (i12 < arrayList3.size()) {
                int i13 = ((f93) arrayList3.get(i12)).h;
                if (i13 < 0 || this.t3[i13]) {
                    spannableString = spannableString4;
                    i3 = i4;
                    spannableString2 = spannableString5;
                } else {
                    j93 j93Var2 = this.r3[i13];
                    int[] iArr3 = n93.y;
                    int i14 = j93Var2.d;
                    int i15 = j93Var2.g;
                    int i16 = j93Var2.h;
                    spannableString2 = spannableString5;
                    long j5 = j93Var2.f;
                    spannableString = spannableString4;
                    long j6 = j93Var2.e;
                    int i17 = iArr3[i14];
                    if (i17 == 0) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, f93.b(rf6.H(',', "OutgoingCallsCount", i16), pm.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, f93.b(rf6.H(',', "IncomingCallsCount", i15), pm.j0(j6, false, false)));
                        }
                    } else if (i17 != 1) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, f93.b(TextUtils.concat(spannableString, " ", pm.X2(rf6.H(',', "FilesSentCount", i16))), pm.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, f93.b(TextUtils.concat(spannableString2, " ", pm.X2(rf6.H(',', "FilesReceivedCount", i15))), pm.j0(j6, false, false)));
                        }
                    } else {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, f93.b(TextUtils.concat(spannableString, " ", rf6.M0(2131752594, null)), pm.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            i3 = 1;
                            arrayList3.add(i12, f93.b(TextUtils.concat(spannableString2, " ", rf6.M0(2131752595, null)), pm.j0(j6, false, false)));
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
                arrayList2.add(new f93(3, rf6.M0(2131751598, null).concat("\n")));
            }
        }
        if (!this.x3) {
            arrayList2.add(new f93(4, rf6.M0(2131743384, null)));
            arrayList2.add(new f93(-1, R.drawable.msg_filled_data_sent, -11565578, -13276952, rf6.M0(2131752594, null), pm.j0(this.w3, false, false)));
            arrayList2.add(new f93(-1, R.drawable.msg_filled_data_received, -11154873, -14175180, rf6.M0(2131752595, null), pm.j0(this.v3, false, false)));
        }
        if (arrayList3.isEmpty()) {
            i = 3;
        } else {
            i = 3;
            arrayList2.add(new f93(3, a0));
        }
        if (this.j3 != 0) {
            if (arrayList3.isEmpty()) {
                arrayList2.add(new f93(i, false));
            }
            arrayList2.add(new f93(-2, R.drawable.msg_download_settings, -11565578, -13276952, rf6.M0(2131753725, null), null));
            int i18 = this.j3;
            if (i18 != 1) {
                i2 = 3;
                if (i18 != 3) {
                    str = null;
                    M0 = rf6.M0(2131753722, null);
                } else {
                    str = null;
                    M0 = rf6.M0(2131753723, null);
                }
            } else {
                str = null;
                i2 = 3;
                M0 = rf6.M0(2131753724, null);
            }
            arrayList2.add(new f93(i2, M0));
        } else {
            str = null;
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.add(new f93(5, rf6.M0(2131745619, str)));
        }
        arrayList2.add(new f93(3, false));
        i93 i93Var = this.l3;
        if (i93Var != null) {
            if (z) {
                i93Var.E(arrayList, arrayList2);
            } else {
                i93Var.f();
            }
        }
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
