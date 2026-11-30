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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class g93 extends l99 {
    public static final /* synthetic */ int x3 = 0;
    public boolean f3;
    public int g3;
    public final a66 h3;
    public final e93 i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final float[] l3;
    public final int[] m3;
    public final ArrayList n3;
    public f93[] o3;
    public f93[] p3;
    public final boolean[] q3;
    public long r3;
    public long s3;
    public long t3;
    public boolean u3;
    public d93 v3;
    public final /* synthetic */ j93 w3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g93(j93 j93Var, Activity activity) {
        super(activity, null);
        sz4 sz4Var;
        this.w3 = j93Var;
        this.f3 = false;
        this.g3 = 0;
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new float[7];
        this.m3 = new int[7];
        this.n3 = new ArrayList();
        this.q3 = new boolean[7];
        sz4Var = ((e) j93Var).glassEngine;
        sz4Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        a66 a66Var = new a66();
        this.h3 = a66Var;
        setLayoutManager(a66Var);
        e93 e93Var = new e93(this, (byte) 0);
        this.i3 = e93Var;
        setAdapter(e93Var);
        u1();
        setOnItemClickListener(new u(this, (byte) 19));
        ic3 ic3Var = new ic3();
        ic3Var.n(220L);
        ic3Var.o(t43.h);
        ic3Var.C = false;
        ic3Var.m = false;
        setItemAnimator(ic3Var);
        eg0.g(this, j93Var.h, j93Var.n, gl.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long C1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.g3;
        j93 j93Var = this.w3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) j93Var).currentAccount;
            return o4b.c(i2).d(this.g3 - 1, i);
        }
        i3 = ((e) j93Var).currentAccount;
        long d = o4b.c(i3).d(0, i);
        i4 = ((e) j93Var).currentAccount;
        long d2 = o4b.c(i4).d(1, i) + d;
        i5 = ((e) j93Var).currentAccount;
        return o4b.c(i5).d(2, i) + d2;
    }

    public final long D1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.g3;
        j93 j93Var = this.w3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) j93Var).currentAccount;
            return o4b.c(i).h[this.g3 - 1];
        }
        i2 = ((e) j93Var).currentAccount;
        long j = o4b.c(i2).h[0];
        i3 = ((e) j93Var).currentAccount;
        long j2 = o4b.c(i3).h[1];
        i4 = ((e) j93Var).currentAccount;
        long[] jArr = {j, j2, o4b.c(i4).h[2]};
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
        j93 j93Var = this.w3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) j93Var).currentAccount;
            return o4b.c(i2).e(this.g3 - 1, i);
        }
        i3 = ((e) j93Var).currentAccount;
        long e = o4b.c(i3).e(0, i);
        i4 = ((e) j93Var).currentAccount;
        long e2 = o4b.c(i4).e(1, i) + e;
        i5 = ((e) j93Var).currentAccount;
        return o4b.c(i5).e(2, i) + e2;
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
            this.o3 = new f93[7];
        }
        if (this.p3 == null) {
            this.p3 = new f93[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = j93.y;
            int length = iArr.length;
            float[] fArr = this.l3;
            if (i14 >= length) {
                Arrays.sort(this.o3, new o03((byte) 3));
                gl.b3(fArr, this.m3);
                Arrays.fill(this.q3, true);
                return;
            }
            int i15 = iArr[i14];
            long C1 = C1(i15) + E1(i15);
            f93[] f93VarArr = this.p3;
            f93[] f93VarArr2 = this.o3;
            long C12 = C1(iArr[i14]);
            long E1 = E1(iArr[i14]);
            int i16 = iArr[i14];
            int i17 = this.g3;
            j93 j93Var = this.w3;
            if (i17 == 1 || i17 == 2) {
                i = 2;
            } else {
                i = 2;
                if (i17 != 3) {
                    i11 = ((e) j93Var).currentAccount;
                    int i18 = o4b.c(i11).f[0][i16];
                    i12 = ((e) j93Var).currentAccount;
                    int i19 = o4b.c(i12).f[1][i16] + i18;
                    i13 = ((e) j93Var).currentAccount;
                    i3 = o4b.c(i13).f[2][i16] + i19;
                    i4 = iArr[i14];
                    i5 = this.g3;
                    if (i5 != 1 || i5 == i || i5 == 3) {
                        i6 = ((e) j93Var).currentAccount;
                        i7 = o4b.c(i6).e[this.g3 - 1][i4];
                    } else {
                        i8 = ((e) j93Var).currentAccount;
                        int i20 = o4b.c(i8).e[0][i4];
                        i9 = ((e) j93Var).currentAccount;
                        int i21 = o4b.c(i9).e[1][i4] + i20;
                        i10 = ((e) j93Var).currentAccount;
                        i7 = o4b.c(i10).e[2][i4] + i21;
                    }
                    f93 f93Var = new f93();
                    f93Var.d = i14;
                    f93Var.c = C1;
                    f93Var.b = true;
                    f93Var.e = C12;
                    f93Var.g = i3;
                    f93Var.f = E1;
                    f93Var.h = i7;
                    f93VarArr2[i14] = f93Var;
                    f93VarArr[i14] = f93Var;
                    fArr[i14] = C1 / this.r3;
                    i14++;
                }
            }
            i2 = ((e) j93Var).currentAccount;
            i3 = o4b.c(i2).f[this.g3 - 1][i16];
            i4 = iArr[i14];
            i5 = this.g3;
            if (i5 != 1) {
            }
            i6 = ((e) j93Var).currentAccount;
            i7 = o4b.c(i6).e[this.g3 - 1][i4];
            f93 f93Var2 = new f93();
            f93Var2.d = i14;
            f93Var2.c = C1;
            f93Var2.b = true;
            f93Var2.e = C12;
            f93Var2.g = i3;
            f93Var2.f = E1;
            f93Var2.h = i7;
            f93VarArr2[i14] = f93Var2;
            f93VarArr[i14] = f93Var2;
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
        arrayList2.add(new b93(0, false));
        long j = 0;
        int i4 = 1;
        String a0 = this.r3 > 0 ? sc6.a0(null, null, 2131742431, sc6.D0().y0().format(D1())) : sc6.a0(null, null, 2131747912, sc6.D0().y0().format(D1()));
        arrayList2.add(new b93(1, a0));
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        while (true) {
            f93[] f93VarArr = this.o3;
            if (i5 >= f93VarArr.length) {
                break;
            }
            f93 f93Var = f93VarArr[i5];
            long j2 = j;
            long j3 = f93Var.c;
            int i6 = f93Var.d;
            if (this.u3) {
                c = 2;
            } else {
                c = 2;
                if (!this.n3.contains(Integer.valueOf(i6))) {
                    z2 = false;
                    if (j3 <= j2 || z2) {
                        int i7 = this.m3[i6];
                        SpannableString spannableString3 = new SpannableString(i7 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i7)));
                        spannableString3.setSpan(new qac(gl.o()), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new a93(), 0, spannableString3.length(), 33);
                        int i8 = j93.w[i6];
                        int[] iArr = j93.r[i6];
                        int i9 = iArr[0];
                        int i10 = iArr[1];
                        if (j3 != j2) {
                            concat = sc6.M0(j93.x[i6], null);
                        } else {
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            charSequenceArr[0] = sc6.M0(j93.x[i6], null);
                            charSequenceArr[1] = "  ";
                            charSequenceArr[c] = spannableString3;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        arrayList3.add(new b93(i5, i8, i9, i10, concat, gl.j0(j3, false, false)));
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
            spannableString32.setSpan(new qac(gl.o()), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new a93(), 0, spannableString32.length(), 33);
            int i82 = j93.w[i6];
            int[] iArr2 = j93.r[i6];
            int i92 = iArr2[0];
            int i102 = iArr2[1];
            if (j3 != j2) {
            }
            arrayList3.add(new b93(i5, i82, i92, i102, concat, gl.j0(j3, false, false)));
            i5++;
            j = j2;
        }
        long j4 = j;
        if (!arrayList3.isEmpty()) {
            SpannableString spannableString4 = new SpannableString("^");
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_upload).mutate();
            int i11 = pqb.G6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            kqb kqbVar = this.o2;
            nrb.x(this, mutate, i11, kqbVar, mode);
            mutate.setBounds(0, gl.M(2.0f), gl.M(16.0f), gl.M(18.0f));
            spannableString4.setSpan(new ImageSpan(mutate, 2), 0, 1, 33);
            SpannableString spannableString5 = new SpannableString("v");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_mini_download).mutate();
            nrb.x(this, mutate2, i11, kqbVar, mode);
            mutate2.setBounds(0, gl.M(2.0f), gl.M(16.0f), gl.M(18.0f));
            spannableString5.setSpan(new ImageSpan(mutate2, 2), 0, 1, 33);
            int i12 = 0;
            while (i12 < arrayList3.size()) {
                int i13 = ((b93) arrayList3.get(i12)).h;
                if (i13 < 0 || this.q3[i13]) {
                    spannableString = spannableString4;
                    i3 = i4;
                    spannableString2 = spannableString5;
                } else {
                    f93 f93Var2 = this.o3[i13];
                    int[] iArr3 = j93.y;
                    int i14 = f93Var2.d;
                    int i15 = f93Var2.g;
                    int i16 = f93Var2.h;
                    spannableString2 = spannableString5;
                    long j5 = f93Var2.f;
                    spannableString = spannableString4;
                    long j6 = f93Var2.e;
                    int i17 = iArr3[i14];
                    if (i17 == 0) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, b93.b(sc6.H(',', "OutgoingCallsCount", i16), gl.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, b93.b(sc6.H(',', "IncomingCallsCount", i15), gl.j0(j6, false, false)));
                        }
                    } else if (i17 != 1) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, b93.b(TextUtils.concat(spannableString, " ", gl.T2(sc6.H(',', "FilesSentCount", i16))), gl.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, b93.b(TextUtils.concat(spannableString2, " ", gl.T2(sc6.H(',', "FilesReceivedCount", i15))), gl.j0(j6, false, false)));
                        }
                    } else {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, b93.b(TextUtils.concat(spannableString, " ", sc6.M0(2131752624, null)), gl.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            i3 = 1;
                            arrayList3.add(i12, b93.b(TextUtils.concat(spannableString2, " ", sc6.M0(2131752625, null)), gl.j0(j6, false, false)));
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
                arrayList2.add(new b93(3, sc6.M0(2131751632, null).concat("\n")));
            }
        }
        if (!this.u3) {
            arrayList2.add(new b93(4, sc6.M0(2131743618, null)));
            arrayList2.add(new b93(-1, R.drawable.msg_filled_data_sent, -11565578, -13276952, sc6.M0(2131752624, null), gl.j0(this.t3, false, false)));
            arrayList2.add(new b93(-1, R.drawable.msg_filled_data_received, -11154873, -14175180, sc6.M0(2131752625, null), gl.j0(this.s3, false, false)));
        }
        if (arrayList3.isEmpty()) {
            i = 3;
        } else {
            i = 3;
            arrayList2.add(new b93(3, a0));
        }
        if (this.g3 != 0) {
            if (arrayList3.isEmpty()) {
                arrayList2.add(new b93(i, false));
            }
            arrayList2.add(new b93(-2, R.drawable.msg_download_settings, -11565578, -13276952, sc6.M0(2131753756, null), null));
            int i18 = this.g3;
            if (i18 != 1) {
                i2 = 3;
                if (i18 != 3) {
                    str = null;
                    M0 = sc6.M0(2131753753, null);
                } else {
                    str = null;
                    M0 = sc6.M0(2131753754, null);
                }
            } else {
                str = null;
                i2 = 3;
                M0 = sc6.M0(2131753755, null);
            }
            arrayList2.add(new b93(i2, M0));
        } else {
            str = null;
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.add(new b93(5, sc6.M0(2131745810, str)));
        }
        arrayList2.add(new b93(3, false));
        e93 e93Var = this.i3;
        if (e93Var != null) {
            if (z) {
                e93Var.E(arrayList, arrayList2);
            } else {
                e93Var.f();
            }
        }
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
