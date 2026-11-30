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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class j93 extends ra9 {
    public static final /* synthetic */ int x3 = 0;
    public boolean f3;
    public int g3;
    public final e76 h3;
    public final h93 i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final float[] l3;
    public final int[] m3;
    public final ArrayList n3;
    public i93[] o3;
    public i93[] p3;
    public final boolean[] q3;
    public long r3;
    public long s3;
    public long t3;
    public boolean u3;
    public g93 v3;
    public final /* synthetic */ m93 w3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j93(m93 m93Var, Activity activity) {
        super(activity, null);
        n05 n05Var;
        this.w3 = m93Var;
        this.f3 = false;
        this.g3 = 0;
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new float[7];
        this.m3 = new int[7];
        this.n3 = new ArrayList();
        this.q3 = new boolean[7];
        n05Var = ((e) m93Var).glassEngine;
        n05Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        e76 e76Var = new e76();
        this.h3 = e76Var;
        setLayoutManager(e76Var);
        h93 h93Var = new h93(this, (byte) 0);
        this.i3 = h93Var;
        setAdapter(h93Var);
        u1();
        setOnItemClickListener(new u(this, (byte) 19));
        lc3 lc3Var = new lc3();
        lc3Var.n(220L);
        lc3Var.o(v43.h);
        lc3Var.C = false;
        lc3Var.m = false;
        setItemAnimator(lc3Var);
        eg0.g(this, m93Var.h, m93Var.n, hl.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long C1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.g3;
        m93 m93Var = this.w3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) m93Var).currentAccount;
            return u5b.c(i2).d(this.g3 - 1, i);
        }
        i3 = ((e) m93Var).currentAccount;
        long d = u5b.c(i3).d(0, i);
        i4 = ((e) m93Var).currentAccount;
        long d2 = u5b.c(i4).d(1, i) + d;
        i5 = ((e) m93Var).currentAccount;
        return u5b.c(i5).d(2, i) + d2;
    }

    public final long D1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.g3;
        m93 m93Var = this.w3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) m93Var).currentAccount;
            return u5b.c(i).h[this.g3 - 1];
        }
        i2 = ((e) m93Var).currentAccount;
        long j = u5b.c(i2).h[0];
        i3 = ((e) m93Var).currentAccount;
        long j2 = u5b.c(i3).h[1];
        i4 = ((e) m93Var).currentAccount;
        long[] jArr = {j, j2, u5b.c(i4).h[2]};
        long j3 = Long.MAX_VALUE;
        for (int i6 = 0; i6 < 3; i6++) {
            long j4 = jArr[i6];
            if (j3 > j4) {
                j3 = j4;
            }
        }
        return j3;
    }

    public final long E1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.g3;
        m93 m93Var = this.w3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) m93Var).currentAccount;
            return u5b.c(i2).e(this.g3 - 1, i);
        }
        i3 = ((e) m93Var).currentAccount;
        long e = u5b.c(i3).e(0, i);
        i4 = ((e) m93Var).currentAccount;
        long e2 = u5b.c(i4).e(1, i) + e;
        i5 = ((e) m93Var).currentAccount;
        return u5b.c(i5).e(2, i) + e2;
    }

    public final void F1() {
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
        this.r3 = C1(6) + E1(6);
        this.s3 = C1(6);
        this.t3 = E1(6);
        if (this.o3 == null) {
            this.o3 = new i93[7];
        }
        if (this.p3 == null) {
            this.p3 = new i93[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = m93.y;
            int length = iArr.length;
            float[] fArr = this.l3;
            if (i14 >= length) {
                Arrays.sort(this.o3, new p03((byte) 3));
                hl.b3(fArr, this.m3);
                Arrays.fill(this.q3, true);
                return;
            }
            int i15 = iArr[i14];
            long C1 = C1(i15) + E1(i15);
            i93[] i93VarArr = this.p3;
            i93[] i93VarArr2 = this.o3;
            long C12 = C1(iArr[i14]);
            long E1 = E1(iArr[i14]);
            int i16 = iArr[i14];
            int i17 = this.g3;
            m93 m93Var = this.w3;
            if (i17 == 1 || i17 == 2) {
                i = 2;
            } else {
                i = 2;
                if (i17 != 3) {
                    i11 = ((e) m93Var).currentAccount;
                    int i18 = u5b.c(i11).f[0][i16];
                    i12 = ((e) m93Var).currentAccount;
                    int i19 = u5b.c(i12).f[1][i16] + i18;
                    i13 = ((e) m93Var).currentAccount;
                    i3 = u5b.c(i13).f[2][i16] + i19;
                    i4 = iArr[i14];
                    i5 = this.g3;
                    if (i5 != 1 || i5 == i || i5 == 3) {
                        i6 = ((e) m93Var).currentAccount;
                        i7 = u5b.c(i6).e[this.g3 - 1][i4];
                    } else {
                        i8 = ((e) m93Var).currentAccount;
                        int i20 = u5b.c(i8).e[0][i4];
                        i9 = ((e) m93Var).currentAccount;
                        int i21 = u5b.c(i9).e[1][i4] + i20;
                        i10 = ((e) m93Var).currentAccount;
                        i7 = u5b.c(i10).e[2][i4] + i21;
                    }
                    i93 i93Var = new i93();
                    i93Var.d = i14;
                    i93Var.c = C1;
                    i93Var.b = true;
                    i93Var.e = C12;
                    i93Var.g = i3;
                    i93Var.f = E1;
                    i93Var.h = i7;
                    i93VarArr2[i14] = i93Var;
                    i93VarArr[i14] = i93Var;
                    fArr[i14] = C1 / this.r3;
                    i14++;
                }
            }
            i2 = ((e) m93Var).currentAccount;
            i3 = u5b.c(i2).f[this.g3 - 1][i16];
            i4 = iArr[i14];
            i5 = this.g3;
            if (i5 != 1) {
            }
            i6 = ((e) m93Var).currentAccount;
            i7 = u5b.c(i6).e[this.g3 - 1][i4];
            i93 i93Var2 = new i93();
            i93Var2.d = i14;
            i93Var2.c = C1;
            i93Var2.b = true;
            i93Var2.e = C12;
            i93Var2.g = i3;
            i93Var2.f = E1;
            i93Var2.h = i7;
            i93VarArr2[i14] = i93Var2;
            i93VarArr[i14] = i93Var2;
            fArr[i14] = C1 / this.r3;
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
    public final void G1(boolean z) {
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
        arrayList2.add(new e93(0, false));
        long j = 0;
        int i4 = 1;
        String a0 = this.r3 > 0 ? xd6.a0(null, null, 2131742358, xd6.D0().y0().format(D1())) : xd6.a0(null, null, 2131747912, xd6.D0().y0().format(D1()));
        arrayList2.add(new e93(1, a0));
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        while (true) {
            i93[] i93VarArr = this.o3;
            if (i5 >= i93VarArr.length) {
                break;
            }
            i93 i93Var = i93VarArr[i5];
            long j2 = j;
            long j3 = i93Var.c;
            int i6 = i93Var.d;
            if (this.u3) {
                c = 2;
            } else {
                c = 2;
                if (!this.n3.contains(Integer.valueOf(i6))) {
                    z2 = false;
                    if (j3 <= j2 || z2) {
                        int i7 = this.m3[i6];
                        SpannableString spannableString3 = new SpannableString(i7 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i7)));
                        spannableString3.setSpan(new xbc(hl.o()), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new d93(), 0, spannableString3.length(), 33);
                        int i8 = m93.w[i6];
                        int[] iArr = m93.r[i6];
                        int i9 = iArr[0];
                        int i10 = iArr[1];
                        if (j3 != j2) {
                            concat = xd6.M0(m93.x[i6], null);
                        } else {
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            charSequenceArr[0] = xd6.M0(m93.x[i6], null);
                            charSequenceArr[1] = "  ";
                            charSequenceArr[c] = spannableString3;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        arrayList3.add(new e93(i5, i8, i9, i10, concat, hl.j0(j3, false, false)));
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
            spannableString32.setSpan(new xbc(hl.o()), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new d93(), 0, spannableString32.length(), 33);
            int i82 = m93.w[i6];
            int[] iArr2 = m93.r[i6];
            int i92 = iArr2[0];
            int i102 = iArr2[1];
            if (j3 != j2) {
            }
            arrayList3.add(new e93(i5, i82, i92, i102, concat, hl.j0(j3, false, false)));
            i5++;
            j = j2;
        }
        long j4 = j;
        if (!arrayList3.isEmpty()) {
            SpannableString spannableString4 = new SpannableString("^");
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_upload).mutate();
            int i11 = xrb.G6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            trb trbVar = this.o2;
            vsb.x(this, mutate, i11, trbVar, mode);
            mutate.setBounds(0, hl.M(2.0f), hl.M(16.0f), hl.M(18.0f));
            spannableString4.setSpan(new ImageSpan(mutate, 2), 0, 1, 33);
            SpannableString spannableString5 = new SpannableString("v");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_mini_download).mutate();
            vsb.x(this, mutate2, i11, trbVar, mode);
            mutate2.setBounds(0, hl.M(2.0f), hl.M(16.0f), hl.M(18.0f));
            spannableString5.setSpan(new ImageSpan(mutate2, 2), 0, 1, 33);
            int i12 = 0;
            while (i12 < arrayList3.size()) {
                int i13 = ((e93) arrayList3.get(i12)).h;
                if (i13 < 0 || this.q3[i13]) {
                    spannableString = spannableString4;
                    i3 = i4;
                    spannableString2 = spannableString5;
                } else {
                    i93 i93Var2 = this.o3[i13];
                    int[] iArr3 = m93.y;
                    int i14 = i93Var2.d;
                    int i15 = i93Var2.g;
                    int i16 = i93Var2.h;
                    spannableString2 = spannableString5;
                    long j5 = i93Var2.f;
                    spannableString = spannableString4;
                    long j6 = i93Var2.e;
                    int i17 = iArr3[i14];
                    if (i17 == 0) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, e93.b(xd6.H(',', "OutgoingCallsCount", i16), hl.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, e93.b(xd6.H(',', "IncomingCallsCount", i15), hl.j0(j6, false, false)));
                        }
                    } else if (i17 != 1) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, e93.b(TextUtils.concat(spannableString, " ", hl.T2(xd6.H(',', "FilesSentCount", i16))), hl.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, e93.b(TextUtils.concat(spannableString2, " ", hl.T2(xd6.H(',', "FilesReceivedCount", i15))), hl.j0(j6, false, false)));
                        }
                    } else {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, e93.b(TextUtils.concat(spannableString, " ", xd6.M0(2131752624, null)), hl.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            i3 = 1;
                            arrayList3.add(i12, e93.b(TextUtils.concat(spannableString2, " ", xd6.M0(2131752625, null)), hl.j0(j6, false, false)));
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
                arrayList2.add(new e93(3, xd6.M0(2131751632, null).concat("\n")));
            }
        }
        if (!this.u3) {
            arrayList2.add(new e93(4, xd6.M0(2131743618, null)));
            arrayList2.add(new e93(-1, R.drawable.msg_filled_data_sent, -11565578, -13276952, xd6.M0(2131752624, null), hl.j0(this.t3, false, false)));
            arrayList2.add(new e93(-1, R.drawable.msg_filled_data_received, -11154873, -14175180, xd6.M0(2131752625, null), hl.j0(this.s3, false, false)));
        }
        if (arrayList3.isEmpty()) {
            i = 3;
        } else {
            i = 3;
            arrayList2.add(new e93(3, a0));
        }
        if (this.g3 != 0) {
            if (arrayList3.isEmpty()) {
                arrayList2.add(new e93(i, false));
            }
            arrayList2.add(new e93(-2, R.drawable.msg_download_settings, -11565578, -13276952, xd6.M0(2131753756, null), null));
            int i18 = this.g3;
            if (i18 != 1) {
                i2 = 3;
                if (i18 != 3) {
                    str = null;
                    M0 = xd6.M0(2131753753, null);
                } else {
                    str = null;
                    M0 = xd6.M0(2131753754, null);
                }
            } else {
                str = null;
                i2 = 3;
                M0 = xd6.M0(2131753755, null);
            }
            arrayList2.add(new e93(i2, M0));
        } else {
            str = null;
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.add(new e93(5, xd6.M0(2131745810, str)));
        }
        arrayList2.add(new e93(3, false));
        h93 h93Var = this.i3;
        if (h93Var != null) {
            if (z) {
                h93Var.E(arrayList, arrayList2);
            } else {
                h93Var.f();
            }
        }
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
