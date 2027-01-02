// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.firebase.messaging.FirebaseMessaging;
import j$.util.Objects;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mi4 implements wv0, ub8, n63, zo5, g84 {
    public static final li4 f = new li4();
    public static mi4 h;
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;

    public mi4(View view) {
        this.a = (byte) 8;
        am[] amVarArr = {new am(), new am(), new am()};
        this.c = amVarArr;
        this.d = new ArrayList();
        AnimatorSet animatorSet = new AnimatorSet();
        this.e = animatorSet;
        animatorSet.playTogether(s(amVarArr[0], 0, jq7.d4, 0, jq7.W4), s(amVarArr[1], 0, jq7.d4, jq7.f2, jq7.W4), s(amVarArr[2], 0, jq7.d4, jq7.W4, jq7.W4), s(amVarArr[0], jq7.d4, 0, 1000, 400), s(amVarArr[1], jq7.d4, 0, 1000, 400), s(amVarArr[2], jq7.d4, 0, 1000, 400));
        animatorSet.addListener(new k8(this, view));
    }

    public static boolean D(int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = i + i2 + i3 + i4 + i5;
        if (i6 >= 7) {
            int i7 = i6 * 3;
            if (M(i3, i7, i6 * 9) && M(i, i6, i7) && M(i2, i6, i7) && M(i4, i6, i7) && M(i5, i6, i7)) {
                return true;
            }
        }
        return false;
    }

    public static mi4 G() {
        mi4 mi4Var = h;
        if (mi4Var != null) {
            return mi4Var;
        }
        mi4 mi4Var2 = new mi4((byte) 2, false);
        h = mi4Var2;
        return mi4Var2;
    }

    public static hlf J(int i) {
        int F = qm8.F(i);
        return F != 0 ? F != 1 ? hlf.c(40) : hlf.c(26) : hlf.c(9);
    }

    public static boolean M(int i, int i2, int i3) {
        int i4 = i * 14;
        return i4 > i2 && i4 < i3;
    }

    public static void a(eh7[][][] eh7VarArr, int i, eh7 eh7Var) {
        eh7[] eh7VarArr2 = eh7VarArr[i + eh7Var.d][eh7Var.c];
        oh7 oh7Var = eh7Var.a;
        int ordinal = oh7Var.ordinal();
        char c = 2;
        if (ordinal != 1) {
            if (ordinal == 2) {
                c = 1;
            } else if (ordinal == 4) {
                c = 3;
            } else {
                if (ordinal != 6) {
                    zi4.g(oh7Var, "Illegal mode ");
                    return;
                }
                c = 0;
            }
        }
        eh7 eh7Var2 = eh7VarArr2[c];
        if (eh7Var2 == null || eh7Var2.f > eh7Var.f) {
            eh7VarArr2[c] = eh7Var;
        }
    }

    public static boolean n(oh7 oh7Var, char c) {
        int ordinal = oh7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                if ((c < '`' ? b34.a[c] : -1) == -1) {
                    return false;
                }
            } else if (ordinal != 4) {
                if (ordinal == 6) {
                    return b34.c(String.valueOf(c));
                }
                return false;
            }
        } else if (c < '0' || c > '9') {
            return false;
        }
        return true;
    }

    public static boolean p(td0 td0Var) {
        return (td0Var.a == null && td0Var.b == null) ? false : true;
    }

    public static float q(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static double q0(ki4 ki4Var, ki4 ki4Var2) {
        double d = ki4Var.a - ki4Var2.a;
        double d2 = ki4Var.b - ki4Var2.b;
        return (d2 * d2) + (d * d);
    }

    public static void y(oic oicVar) {
        if (oicVar != null) {
            rkc rkcVar = oicVar.caption;
            if (rkcVar == null) {
                rkcVar = new rkc();
                oicVar.caption = rkcVar;
            }
            if (rkcVar.text == null) {
                rkcVar.text = new fsc();
            }
            rkc rkcVar2 = oicVar.caption;
            if (rkcVar2.credit == null) {
                rkcVar2.credit = new fsc();
            }
        }
    }

    public final yt6 A(t54 t54Var) {
        Charset charset = StandardCharsets.UTF_8;
        byte[][] bArr = {"{\"signedRequest\":\"".getBytes(charset), t54Var.a, "\"}".getBytes(charset)};
        long j = 0;
        for (int i = 0; i < 3; i++) {
            j += bArr[i].length;
        }
        int i2 = (int) j;
        d7i.d(j, "the total number of elements (%s) in the arrays must fit in an int", j == ((long) i2));
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            byte[] bArr3 = bArr[i4];
            System.arraycopy(bArr3, 0, bArr2, i3, bArr3.length);
            i3 += bArr3.length;
        }
        p63 createDataSource = ((mi4) this.c).createDataSource();
        String str = t54Var.b;
        String w17Var = w17.i.toString();
        String valueOf = String.valueOf(i2);
        inh.a("Content-Length", valueOf);
        return lvh.a(createDataSource, str, bArr2, ia9.j(2, new Object[]{"Content-Type", w17Var, "Content-Length", valueOf}, null));
    }

    public final void B(ArrayList arrayList) {
        kg9 kg9Var = (kg9) this.c;
        Layout layout = kg9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new rf9(this, layout, kg9Var.getPaddingLeft() + kg9Var.getLeft(), kg9Var.getPaddingTop() + kg9Var.getTop(), (byte) 0));
    }

    @Override // wv0
    public final void C(ArrayList arrayList) {
        xx0 xx0Var = (xx0) this.e;
        new d41(xx0Var.u0, xx0Var.J).Q(R.raw.forward, 36, pm.X2(arrayList.size() == 1 ? md6.a0(null, null, 2131752916, rd7.w1(xx0Var.L).E1(((Long) arrayList.get(0)).longValue(), false)) : md6.G(arrayList.size(), "BotSharedToMany", new Object[0]))).k(true);
    }

    @Override // g84
    public final p8f D1(int i, int i2) {
        SparseArray sparseArray = (SparseArray) this.e;
        g84 g84Var = (g84) this.c;
        if (i2 != 3 && i2 != 5) {
            this.b = true;
        }
        if (i2 != 3) {
            return g84Var.D1(i, i2);
        }
        ncb ncbVar = (ncb) sparseArray.get(i);
        if (ncbVar != null) {
            return ncbVar;
        }
        ncb ncbVar2 = new ncb(g84Var.D1(i, i2), (kcb) this.d);
        sparseArray.put(i, ncbVar2);
        return ncbVar2;
    }

    @Override // wv0
    public final void E(w8d w8dVar, String str, ArrayList arrayList) {
        xx0 xx0Var = (xx0) this.e;
        if (arrayList.isEmpty()) {
            Activity activity = xx0Var.p0;
            if (activity instanceof LaunchActivity) {
                e lastFragment = ((LaunchActivity) activity).O().getLastFragment();
                if (lastFragment instanceof ku1) {
                    ((ku1) lastFragment).e0.setFieldText("@" + hif.p(w8dVar) + " " + str);
                    xx0Var.m(false);
                    return;
                }
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("dialogsType", 14);
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("allowGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowMegagroups", arrayList.contains("groups"));
        bundle.putBoolean("allowLegacyGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowUsers", arrayList.contains("users"));
        bundle.putBoolean("allowChannels", arrayList.contains("channels"));
        bundle.putBoolean("allowBots", arrayList.contains("bots"));
        dk3 dk3Var = new dk3(bundle);
        pm.x1(xx0Var.f);
        xx7 xx7Var = new xx7((Context) this.c);
        dk3Var.H2 = new zu((Object) this, (Object) w8dVar, str, (Object) xx7Var, (byte) 2);
        xx7Var.show();
        xx7Var.c(dk3Var);
    }

    @Override // wv0
    public final String F(boolean z, boolean z2) {
        xx0 xx0Var = (xx0) this.e;
        boolean z3 = xx0Var.i0;
        if (z3 != z) {
            xx0Var.C(z, true, z2);
            return null;
        }
        if (z3) {
            return "ALREADY_FULLSCREEN";
        }
        return null;
    }

    @Override // wv0
    public final boolean H() {
        xx0 xx0Var = (xx0) this.e;
        if (xx0Var.o()) {
            return false;
        }
        return ut6.e0(xx0Var.L).m(xx0Var.M) || rd7.w1(xx0Var.L).Y3.contains(Long.valueOf(xx0Var.M));
    }

    public final List I() {
        synchronized (((ArrayList) this.d)) {
            if (!this.b) {
                return (ArrayList) this.e;
            }
            ArrayList arrayList = new ArrayList(((ArrayList) this.d).size());
            ArrayList arrayList2 = (ArrayList) this.d;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                arrayList.add((y65) obj);
            }
            this.e = arrayList;
            this.b = false;
            return arrayList;
        }
    }

    @Override // g84
    public final void I1(qy9 qy9Var) {
        ((g84) this.c).I1(qy9Var);
    }

    @Override // g84
    public final void J0() {
        SparseArray sparseArray = (SparseArray) this.e;
        ((g84) this.c).J0();
        if (this.b) {
            for (int i = 0; i < sparseArray.size(); i++) {
                ((ncb) sparseArray.valueAt(i)).i = true;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v5 */
    public final boolean K(int i, int i2, int[] iArr) {
        float f2;
        char c;
        float f3;
        ?? r16;
        char c2;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList = (ArrayList) this.d;
        boolean z = false;
        char c3 = 2;
        char c4 = 3;
        int i6 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int q = (int) q(iArr, i2);
        int i7 = iArr[2];
        gl0 gl0Var = (gl0) this.c;
        int i8 = gl0Var.b;
        int i9 = gl0Var.a;
        int[] iArr2 = (int[]) this.e;
        Arrays.fill(iArr2, 0);
        int i10 = i;
        while (true) {
            f2 = Float.NaN;
            if (i10 < 0) {
                c = 2;
                break;
            }
            if (gl0Var.b(q, i10)) {
                iArr2[2] = iArr2[2] + 1;
                i10--;
            } else {
                while (i10 >= 0 && !gl0Var.b(q, i10)) {
                    c = c3;
                    int i11 = iArr2[1];
                    if (i11 > i7) {
                        break;
                    }
                    iArr2[1] = i11 + 1;
                    i10--;
                    c3 = c;
                }
                c = c3;
                if (i10 >= 0 && iArr2[1] <= i7) {
                    while (i10 >= 0 && gl0Var.b(q, i10)) {
                        int i12 = iArr2[0];
                        if (i12 > i7) {
                            break;
                        }
                        iArr2[0] = i12 + 1;
                        i10--;
                    }
                    if (iArr2[0] <= i7) {
                        int i13 = i + 1;
                        while (i13 < i8 && gl0Var.b(q, i13)) {
                            iArr2[c] = iArr2[c] + 1;
                            i13++;
                        }
                        if (i13 != i8) {
                            while (i13 < i8 && !gl0Var.b(q, i13)) {
                                int i14 = iArr2[3];
                                if (i14 >= i7) {
                                    break;
                                }
                                iArr2[3] = i14 + 1;
                                i13++;
                            }
                            if (i13 != i8 && iArr2[3] < i7) {
                                while (i13 < i8 && gl0Var.b(q, i13)) {
                                    int i15 = iArr2[4];
                                    if (i15 >= i7) {
                                        break;
                                    }
                                    iArr2[4] = i15 + 1;
                                    i13++;
                                }
                                int i16 = iArr2[4];
                                if (i16 < i7 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i16) - i6) * 5 < (i6 << 1) && D(iArr2)) {
                                    f3 = q(iArr2, i13);
                                }
                            }
                        }
                    }
                }
            }
        }
        f3 = Float.NaN;
        if (!Float.isNaN(f3)) {
            int i17 = (int) f3;
            int i18 = iArr[c];
            Arrays.fill(iArr2, 0);
            int i19 = q;
            while (true) {
                if (i19 < 0) {
                    break;
                }
                if (gl0Var.b(i19, i17)) {
                    iArr2[c] = iArr2[c] + 1;
                    i19--;
                } else {
                    while (i19 >= 0 && !gl0Var.b(i19, i17)) {
                        int i20 = iArr2[1];
                        if (i20 > i18) {
                            break;
                        }
                        iArr2[1] = i20 + 1;
                        i19--;
                    }
                    if (i19 >= 0 && iArr2[1] <= i18) {
                        while (i19 >= 0 && gl0Var.b(i19, i17)) {
                            int i21 = iArr2[0];
                            if (i21 > i18) {
                                break;
                            }
                            iArr2[0] = i21 + 1;
                            i19--;
                        }
                        if (iArr2[0] <= i18) {
                            int i22 = q + 1;
                            while (i22 < i9 && gl0Var.b(i22, i17)) {
                                iArr2[c] = iArr2[c] + 1;
                                i22++;
                            }
                            if (i22 != i9) {
                                while (i22 < i9 && !gl0Var.b(i22, i17)) {
                                    int i23 = iArr2[3];
                                    if (i23 >= i18) {
                                        break;
                                    }
                                    iArr2[3] = i23 + 1;
                                    i22++;
                                }
                                if (i22 != i9 && iArr2[3] < i18) {
                                    while (i22 < i9 && gl0Var.b(i22, i17)) {
                                        int i24 = iArr2[4];
                                        if (i24 >= i18) {
                                            break;
                                        }
                                        iArr2[4] = i24 + 1;
                                        i22++;
                                    }
                                    int i25 = iArr2[4];
                                    if (i25 < i18 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i25) - i6) * 5 < i6 && D(iArr2)) {
                                        f2 = q(iArr2, i22);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            float f4 = f2;
            if (!Float.isNaN(f4)) {
                int i26 = (int) f4;
                Arrays.fill(iArr2, 0);
                int i27 = 0;
                while (i17 >= i27 && i26 >= i27) {
                    r16 = z;
                    if (!gl0Var.b(i26 - i27, i17 - i27)) {
                        break;
                    }
                    iArr2[c] = iArr2[c] + 1;
                    i27++;
                    z = r16 == true ? 1 : 0;
                }
                r16 = z;
                if (iArr2[c] == 0) {
                    return r16;
                }
                while (i17 >= i27 && i26 >= i27 && !gl0Var.b(i26 - i27, i17 - i27)) {
                    iArr2[1] = iArr2[1] + 1;
                    i27++;
                }
                if (iArr2[1] == 0) {
                    return r16;
                }
                while (i17 >= i27 && i26 >= i27 && gl0Var.b(i26 - i27, i17 - i27)) {
                    iArr2[r16] = iArr2[r16] + 1;
                    i27++;
                }
                if (iArr2[r16] == 0) {
                    return r16;
                }
                int i28 = gl0Var.b;
                int i29 = 1;
                while (true) {
                    int i30 = i17 + i29;
                    c2 = c4;
                    if (i30 >= i28 || (i5 = i26 + i29) >= i9 || !gl0Var.b(i5, i30)) {
                        break;
                    }
                    iArr2[c] = iArr2[c] + 1;
                    i29++;
                    c4 = c2;
                }
                while (true) {
                    int i31 = i17 + i29;
                    if (i31 >= i28 || (i4 = i26 + i29) >= i9 || gl0Var.b(i4, i31)) {
                        break;
                    }
                    iArr2[c2] = iArr2[c2] + 1;
                    i29++;
                }
                if (iArr2[c2] == 0) {
                    return r16;
                }
                while (true) {
                    int i32 = i17 + i29;
                    if (i32 >= i28 || (i3 = i26 + i29) >= i9 || !gl0Var.b(i3, i32)) {
                        break;
                    }
                    iArr2[4] = iArr2[4] + 1;
                    i29++;
                }
                if (iArr2[4] == 0) {
                    return r16;
                }
                int i33 = r16;
                int i34 = i33;
                while (i33 < 5) {
                    int i35 = iArr2[i33];
                    if (i35 == 0) {
                        return r16;
                    }
                    i34 += i35;
                    i33++;
                }
                if (i34 < 7) {
                    return r16;
                }
                float f5 = i34 / 7.0f;
                float f6 = f5 / 1.333f;
                if (Math.abs(f5 - iArr2[r16]) >= f6 || Math.abs(f5 - iArr2[1]) >= f6 || Math.abs((f5 * 3.0f) - iArr2[c]) >= 3.0f * f6 || Math.abs(f5 - iArr2[c2]) >= f6 || Math.abs(f5 - iArr2[4]) >= f6) {
                    return r16;
                }
                float f7 = i6 / 7.0f;
                for (int i36 = r16; i36 < arrayList.size(); i36++) {
                    ki4 ki4Var = (ki4) arrayList.get(i36);
                    float f8 = ki4Var.c;
                    float f9 = ki4Var.a;
                    float f10 = ki4Var.b;
                    if (Math.abs(f3 - f10) <= f7 && Math.abs(f4 - f9) <= f7) {
                        float abs = Math.abs(f7 - f8);
                        if (abs <= 1.0f || abs <= f8) {
                            int i37 = ki4Var.d;
                            int i38 = i37 + 1;
                            float f11 = i37;
                            float f12 = (f9 * f11) + f4;
                            float f13 = i38;
                            arrayList.set(i36, new ki4(f12 / f13, b50.A(f11, f10, f3, f13), b50.A(f11, ki4Var.c, f7, f13), i38));
                            return true;
                        }
                    }
                }
                arrayList.add(new ki4(f4, f3, f7, 1));
                return true;
            }
        }
        return false;
    }

    public final boolean L() {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        ki4[] ki4VarArr = new ki4[3];
        int size2 = arrayList.size();
        float f2 = 0.0f;
        int i = 0;
        int i2 = 0;
        float f3 = 0.0f;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ki4 ki4Var = (ki4) obj;
            if (ki4Var.d >= 2) {
                if (i < 3) {
                    ki4VarArr[i] = ki4Var;
                }
                i++;
                f3 += ki4Var.c;
            }
        }
        if (i >= 3) {
            float f4 = f3 / size;
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList.get(i3);
                i3++;
                f2 += Math.abs(((ki4) obj2).c - f4);
            }
            if (f2 <= f3 * 0.05f) {
                if (i <= 3) {
                    ki4 ki4Var2 = ki4VarArr[0];
                    ki4 ki4Var3 = ki4VarArr[1];
                    ki4 ki4Var4 = ki4VarArr[2];
                    double[] dArr = {q0(ki4Var2, ki4Var3), q0(ki4Var3, ki4Var4), q0(ki4Var2, ki4Var4)};
                    Arrays.sort(dArr);
                    if (Math.abs(dArr[2] - (dArr[0] * 2.0d)) + Math.abs(dArr[2] - (dArr[1] * 2.0d)) > dArr[2] / 2.0d) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // wv0
    public final void N(boolean z) {
        xx0 xx0Var = (xx0) this.e;
        ImageView backButton = xx0Var.b0.getBackButton();
        xx0Var.B0 = z;
        pm.Q3(backButton, z ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
        jr0 jr0Var = xx0Var.r0;
        if (jr0Var != null) {
            jr0Var.O = z;
            jr0Var.invalidate();
        }
    }

    @Override // wv0
    public final void N0(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        xx0 xx0Var = (xx0) this.e;
        tx0 tx0Var = xx0Var.q0;
        jq0 jq0Var = new jq0();
        jq0Var.a = z;
        jq0Var.b = z2;
        jq0Var.c = z3;
        jq0Var.d = z4;
        jq0Var.e = str;
        jq0Var.f = j;
        jq0Var.g = i;
        jq0Var.h = i2;
        jq0Var.i = null;
        int totalHeight = tx0Var.getTotalHeight();
        tx0Var.e.c = jq0Var;
        iq0[] iq0VarArr = tx0Var.f;
        iq0VarArr[0].l.a();
        if (jq0Var.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) jq0Var.e);
            spannableStringBuilder.setSpan(new pn(jq0Var.f, 1.4f, iq0VarArr[0].l.a.getFontMetricsInt()), 0, 1, 33);
            iq0VarArr[0].l.t(spannableStringBuilder, true, true);
        } else {
            iq0VarArr[0].l.t(jq0Var.e, true, true);
        }
        tx0Var.invalidate();
        if (totalHeight != tx0Var.getTotalHeight() && tx0Var.r != null) {
            int totalHeight2 = tx0Var.getTotalHeight();
            Runnable runnable = tx0Var.r;
            if (totalHeight < totalHeight2) {
                pm.i3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (xx0Var.i0) {
            xx0Var.I();
            xx0Var.L();
        }
    }

    public final synchronized void O() {
        if (this.b) {
            return;
        }
        Boolean d0 = d0();
        this.d = d0;
        if (d0 == null) {
            ((l44) ((acb) this.c)).a(new zi4((byte) 6));
        }
        this.b = true;
    }

    @Override // wv0
    public final void O0(int i) {
        ((xx0) this.e).D(i, true);
    }

    public final synchronized boolean P() {
        Boolean bool;
        O();
        bool = (Boolean) this.d;
        return bool != null ? bool.booleanValue() : ((FirebaseMessaging) this.e).a.h();
    }

    public final boolean Q(int i, int i2) {
        int lineForVertical;
        kg9 kg9Var = (kg9) this.c;
        Layout layout = kg9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (kg9Var.getPaddingLeft() + kg9Var.getLeft());
        int paddingTop = i2 - (kg9Var.getPaddingTop() + kg9Var.getTop());
        if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
            float f2 = paddingLeft;
            if (f2 >= layout.getLineLeft(lineForVertical) && f2 <= layout.getLineRight(lineForVertical)) {
                return true;
            }
        }
        return false;
    }

    @Override // wv0
    public final void Q0() {
        px0 px0Var = ((xx0) this.e).x;
        if (px0Var.c) {
            return;
        }
        px0Var.d(px0Var.getTopActionBarOffsetY() + (-px0Var.getOffsetY()));
    }

    public final void R(int i, int i2, int i3, int i4) {
        int M = pm.M(16.0f) + i;
        int M2 = (i3 - i2) - pm.M(16.0f);
        kg9 kg9Var = (kg9) this.c;
        kg9Var.layout(M, i4, Math.max(M, M2), kg9Var.getMeasuredHeight() + i4);
    }

    @Override // wv0
    public final void S() {
        m1();
    }

    public final int T(int i, int i2, int i3) {
        int max = Math.max(0, ((i3 - i) - i2) - (pm.M(16.0f) << 1));
        kg9 kg9Var = (kg9) this.c;
        kg9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), 0);
        return kg9Var.getMeasuredHeight();
    }

    @Override // wv0
    public final void U(dsb dsbVar) {
        xx0 xx0Var = (xx0) this.e;
        new d41(xx0Var.u0, xx0Var.J).q(dsbVar, md6.M0(2131753030, null)).k(true);
    }

    @Override // wv0
    public final void W(boolean z) {
        ((xx0) this.e).w0 = z;
    }

    @Override // wv0
    public final void Y(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
        xx0 xx0Var = (xx0) this.e;
        tx0 tx0Var = xx0Var.q0;
        jq0 jq0Var = new jq0();
        jq0Var.a = z;
        jq0Var.b = z2;
        jq0Var.c = z3;
        jq0Var.d = z4;
        jq0Var.e = str;
        jq0Var.f = j;
        jq0Var.g = i;
        jq0Var.h = i2;
        jq0Var.i = str2;
        int totalHeight = tx0Var.getTotalHeight();
        tx0Var.e.d = jq0Var;
        kq0.b(tx0Var.f[1].l, jq0Var, true);
        tx0Var.invalidate();
        if (totalHeight != tx0Var.getTotalHeight() && tx0Var.r != null) {
            int totalHeight2 = tx0Var.getTotalHeight();
            Runnable runnable = tx0Var.r;
            if (totalHeight < totalHeight2) {
                pm.i3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (xx0Var.i0) {
            xx0Var.I();
            xx0Var.L();
        }
    }

    @Override // wv0
    public final void a1(boolean z) {
        ((xx0) this.e).g0 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(hlf hlfVar, eh7[][][] eh7VarArr, int i, eh7 eh7Var) {
        int i2;
        int i3;
        char charAt;
        oh7 oh7Var;
        char charAt2;
        oh7 oh7Var2;
        char charAt3;
        oh7 oh7Var3;
        int i4;
        nt3 nt3Var = (nt3) this.d;
        int i5 = nt3Var.b;
        CharsetEncoder[] charsetEncoderArr = nt3Var.a;
        String str = (String) this.c;
        int length = str.length();
        int i6 = i + 1;
        oh7 oh7Var4 = oh7.h;
        if (i6 < length && Character.isHighSurrogate(str.charAt(i)) && Character.isLowSurrogate(str.charAt(i6))) {
            String substring = str.substring(i, i + 2);
            int length2 = charsetEncoderArr.length;
            if (i5 < 0 || !nt3Var.a(i5, substring)) {
                i5 = 0;
            } else {
                length2 = i5 + 1;
            }
            int i7 = length2;
            for (int i8 = i5; i8 < i7; i8++) {
                if (nt3Var.a(i8, substring)) {
                    a(eh7VarArr, i, new eh7(this, oh7Var4, i, i8, 2, eh7Var, hlfVar));
                }
            }
            return;
        }
        int length3 = charsetEncoderArr.length;
        if (i5 >= 0) {
            if (nt3.b(charsetEncoderArr[i5], str.charAt(i))) {
                length3 = i5 + 1;
                i2 = length3;
                for (i3 = i5; i3 < i2; i3++) {
                    if (nt3.b(charsetEncoderArr[i3], str.charAt(i))) {
                        a(eh7VarArr, i, new eh7(this, oh7Var4, i, i3, 1, eh7Var, hlfVar));
                    }
                }
                charAt = str.charAt(i);
                oh7Var = oh7.r;
                if (n(oh7Var, charAt)) {
                    a(eh7VarArr, i, new eh7(this, oh7Var, i, 0, 1, eh7Var, hlfVar));
                }
                charAt2 = str.charAt(i);
                oh7Var2 = oh7.e;
                int i9 = 2;
                if (n(oh7Var2, charAt2)) {
                    a(eh7VarArr, i, new eh7(this, oh7Var2, i, 0, (i6 >= length || !n(oh7Var2, str.charAt(i6))) ? 1 : 2, eh7Var, hlfVar));
                }
                charAt3 = str.charAt(i);
                oh7Var3 = oh7.d;
                if (n(oh7Var3, charAt3)) {
                    return;
                }
                if (i6 >= length || !n(oh7Var3, str.charAt(i6))) {
                    i4 = 1;
                } else {
                    int i10 = i + 2;
                    if (i10 < length && n(oh7Var3, str.charAt(i10))) {
                        i9 = 3;
                    }
                    i4 = i9;
                }
                a(eh7VarArr, i, new eh7(this, oh7Var3, i, 0, i4, eh7Var, hlfVar));
                return;
            }
        }
        i5 = 0;
        i2 = length3;
        while (i3 < i2) {
        }
        charAt = str.charAt(i);
        oh7Var = oh7.r;
        if (n(oh7Var, charAt)) {
        }
        charAt2 = str.charAt(i);
        oh7Var2 = oh7.e;
        int i92 = 2;
        if (n(oh7Var2, charAt2)) {
        }
        charAt3 = str.charAt(i);
        oh7Var3 = oh7.d;
        if (n(oh7Var3, charAt3)) {
        }
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
        n57 n57Var;
        if (this.b && (n57Var = (n57) this.d) != null && n57Var.R2() && imageReceiver.x() != null && imageReceiver.x().y == null) {
            try {
                ((pw3) this.e).K.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override // wv0
    public final void b1(int i, int i2, boolean z) {
        xx0 xx0Var = (xx0) this.e;
        xx0Var.z0 = i;
        xx0Var.y(i2, z, true);
    }

    public final void c(View view) {
        ArrayList arrayList = (ArrayList) this.d;
        if (arrayList.isEmpty()) {
            ((AnimatorSet) this.e).start();
        }
        if (arrayList.contains(view)) {
            return;
        }
        arrayList.add(view);
    }

    public final void c0() {
        oic oicVar;
        em0 U0 = ((sf9) this.e).U0();
        if (U0 == null || (oicVar = U0.b) == null) {
            return;
        }
        y(oicVar);
        U0.b.caption.text = gqg.f(((kg9) this.c).getText());
    }

    @Override // n63
    public final p63 createDataSource() {
        mb3 mb3Var = new mb3((String) this.e, 8000, 8000, this.b, (nf3) this.c);
        m9f m9fVar = (m9f) this.d;
        if (m9fVar != null) {
            mb3Var.addTransferListener(m9fVar);
        }
        return mb3Var;
    }

    public final void d() {
        kg9 kg9Var = (kg9) this.c;
        kg9Var.updateColors();
        int i = eve.A6;
        ave aveVar = (ave) this.d;
        eve.u0(i, aveVar);
        fwe.Y(kg9Var, fwe.K(0.5f, i), aveVar);
        bwe K = fwe.K(0.35f, i);
        fwe.n(kg9Var, 1, K.a, -1, 2, K.d, aveVar);
    }

    public final Boolean d0() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        xi4 xi4Var = ((FirebaseMessaging) this.e).a;
        xi4Var.a();
        Context context = xi4Var.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final void e() {
        oic oicVar;
        kg9 kg9Var = (kg9) this.c;
        em0 U0 = ((sf9) this.e).U0();
        if (U0 == null || (oicVar = U0.b) == null) {
            return;
        }
        y(oicVar);
        qrc qrcVar = U0.b.caption.text;
        if (String.valueOf(kg9Var.getText()).equals(gqg.l(qrcVar))) {
            return;
        }
        kg9Var.setTextSilently(gqg.r(qrcVar, null, true));
        kg9Var.f();
    }

    public final yo4 e0() {
        yo4 yo4Var = (yo4) this.e;
        if (yo4Var != null) {
            return yo4Var;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            i2 = r(i3, 8, i2);
        }
        int r = r(8, 7, r(8, 8, r(7, 8, i2)));
        for (int i4 = 5; i4 >= 0; i4--) {
            r = r(8, i4, r);
        }
        int i5 = ((gl0) this.c).b;
        int i6 = i5 - 7;
        for (int i7 = i5 - 1; i7 >= i6; i7--) {
            i = r(8, i7, i);
        }
        for (int i8 = i5 - 8; i8 < i5; i8++) {
            i = r(i8, 8, i);
        }
        yo4 a = yo4.a(r, i);
        if (a == null) {
            a = yo4.a(r ^ 21522, i ^ 21522);
        }
        this.e = a;
        if (a != null) {
            return a;
        }
        throw xo4.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wv0
    public final void f() {
        xx0 xx0Var = (xx0) this.e;
        w8d b2 = rd7.w1(xx0Var.L).b2(Long.valueOf(xx0Var.M));
        xy6 xy6Var = new xy6((byte) 10, false);
        xy6Var.b = new rx0(this, 0 == true ? 1 : 0);
        w31 V = new d41(xx0Var.u0, xx0Var.J).V(Arrays.asList(b2), pm.X2(md6.a0(null, null, 2131753042, hif.r(b2))), null, xy6Var);
        V.j = 5000;
        V.k(true);
    }

    public final hlf f0() {
        hlf hlfVar = (hlf) this.d;
        if (hlfVar != null) {
            return hlfVar;
        }
        int i = ((gl0) this.c).b;
        int i2 = (i - 17) / 4;
        if (i2 <= 6) {
            hlf c = hlf.c(i2);
            this.d = c;
            return c;
        }
        int i3 = i - 11;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = i - 9; i7 >= i3; i7--) {
                i5 = r(i7, i6, i5);
            }
        }
        hlf b = hlf.b(i5);
        if (b != null && (b.a << 2) + 17 == i) {
            this.d = b;
            return b;
        }
        for (int i8 = 5; i8 >= 0; i8--) {
            for (int i9 = i - 9; i9 >= i3; i9--) {
                i4 = r(i8, i9, i4);
            }
        }
        hlf b2 = hlf.b(i4);
        if (b2 == null || (b2.a << 2) + 17 != i) {
            throw xo4.a();
        }
        this.d = b2;
        return b2;
    }

    @Override // ub8
    public final boolean g() {
        switch (this.a) {
            case 6:
                return true;
            default:
                return ((jp5) this.e).b.g();
        }
    }

    public final void g0() {
        if (((yo4) this.e) != null) {
            int i = qm8.G(8)[((yo4) this.e).b];
            gl0 gl0Var = (gl0) this.c;
            int i2 = gl0Var.b;
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < i2; i4++) {
                    if (sr2.a(i, i3, i4)) {
                        gl0Var.a(i4, i3);
                    }
                }
            }
        }
    }

    @Override // wv0
    public final void g1(boolean z) {
        xx0 xx0Var = (xx0) this.e;
        ave aveVar = xx0Var.J;
        FrameLayout frameLayout = xx0Var.u0;
        w8d b2 = rd7.w1(xx0Var.L).b2(Long.valueOf(xx0Var.M));
        boolean z2 = false;
        byte b = 1;
        if (z) {
            xy6 xy6Var = new xy6((byte) 10, z2);
            md6.M0(2131743236, null);
            xy6Var.b = new rx0(this, b);
            w31 V = new d41(frameLayout, aveVar).V(Arrays.asList(b2), pm.X2(md6.a0(null, null, 2131753000, hif.r(b2))), null, xy6Var);
            V.j = 5000;
            V.k(true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        tm6.w(null, null, 2131753002, new Object[]{hif.r(b2)}, spannableStringBuilder);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) pm.I2(pm.m2(md6.M0(2131753001, null), new rx0(this, (byte) 2)), true));
        w31 P = new d41(frameLayout, aveVar).P(R.raw.error, spannableStringBuilder);
        P.j = 5000;
        P.k(true);
    }

    @Override // wv0
    public final void h() {
        ((xx0) this.e).m(true);
    }

    public final void h0(View view) {
        ArrayList arrayList = (ArrayList) this.d;
        arrayList.remove(view);
        if (arrayList.isEmpty()) {
            ((AnimatorSet) this.e).cancel();
        }
    }

    public final void i(s7g s7gVar) {
        ArrayList arrayList = (ArrayList) I();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            y65 y65Var = (y65) obj;
            try {
                try {
                    pm.h3(new er6((Object) y65Var.c, this.c, y65Var.a, (Object) "websocket error: ".concat(z65.b(s7gVar)), (byte) 25));
                } catch (Throwable unused) {
                    y65Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void j() {
        ArrayList arrayList = (ArrayList) I();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            y65 y65Var = (y65) obj;
            try {
                try {
                    y65Var.getClass();
                } catch (Throwable unused) {
                    y65Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    @Override // ub8
    public final void k() {
        byte b = this.a;
    }

    public final void k0() {
        if (this.b) {
            ((reb) this.e).f(new lz(this, (byte) 4));
            this.b = false;
        }
    }

    @Override // wv0
    public final void k1(int i) {
        O0(i);
    }

    @Override // ub8
    public final void l(Editable editable) {
        byte b = this.a;
    }

    @Override // wv0
    public final void l0(int i) {
        ((xx0) this.e).A(i, true);
    }

    @Override // wv0
    public final void l1(boolean z) {
        px0 px0Var = ((xx0) this.e).x;
        if (px0Var != null) {
            px0Var.setAllowSwipes(z);
        }
    }

    @Override // wv0
    public final void m(n0c n0cVar, String str, TLObject tLObject) {
        ave aveVar = (ave) this.d;
        xx0 xx0Var = (xx0) this.e;
        px0 px0Var = xx0Var.x;
        wx0 wx0Var = xx0Var.f;
        e lastFragment = ((LaunchActivity) xx0Var.p0).O().getLastFragment();
        m mVar = null;
        if (tLObject instanceof pqd) {
            pm.x1(wx0Var);
            bf bfVar = new bf(3, null, xx0Var.getContext());
            bfVar.r(150L);
            nva.v(xx0Var.L, false).X(null, n0cVar, (pqd) tLObject, new ee(bfVar, (byte) 4), new x0(this, str, (byte) 9));
            return;
        }
        if (tLObject instanceof mqd) {
            mqd mqdVar = (mqd) tLObject;
            rd7.w1(xx0Var.L).o4(mqdVar.users, false);
            mVar = new m(mqdVar, null, str, lastFragment);
        } else if (tLObject instanceof qqd) {
            mVar = new m((qqd) tLObject);
        }
        if (mVar != null) {
            px0Var.d(px0Var.getTopActionBarOffsetY() + (-px0Var.getOffsetY()));
            pm.x1(wx0Var);
            xx7 xx7Var = new xx7((Context) this.c);
            xx7Var.show();
            mVar.d1 = new eg((Object) this, (Object) xx7Var, (Object) str, (byte) 7);
            mVar.c1 = aveVar;
            xx7Var.c(mVar);
        }
    }

    public final boolean m0(String str, String str2) {
        synchronized (this) {
            if (!((fz5) ((AtomicMarkableReference) this.c).getReference()).c(str, str2)) {
                return false;
            }
            AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) this.c;
            atomicMarkableReference.set((fz5) atomicMarkableReference.getReference(), true);
            t9f t9fVar = new t9f(this, (byte) 15);
            AtomicReference atomicReference = (AtomicReference) this.d;
            while (!atomicReference.compareAndSet(null, t9fVar)) {
                if (atomicReference.get() != null) {
                    return true;
                }
            }
            ((pz2) ((yy6) ((ee4) this.e).c).c).a(t9fVar);
            return true;
        }
    }

    @Override // wv0
    public final void m1() {
        ((xx0) this.e).m(false);
    }

    public final void n0(boolean z) {
        if (((boolean[]) this.d)[0]) {
            return;
        }
        jwf jwfVar = (jwf) ((xy) this.e).d;
        jwfVar.N3 = z;
        jwfVar.invalidate();
    }

    @Override // wv0
    public final ct0 n1() {
        xx0 xx0Var = (xx0) this.e;
        if (xx0Var.G0 == null) {
            ct0 ct0Var = new ct0((Context) this.c);
            xx0Var.G0 = ct0Var;
            ct0Var.k = xx0Var.H.getWebView();
        }
        return xx0Var.G0;
    }

    @Override // wv0
    public final void o() {
        xx0 xx0Var = (xx0) this.e;
        if (xx0Var.I0 != null) {
            yy0 P = LaunchActivity.N1.P();
            if (P != null) {
                P.e(xx0Var.I0);
            }
            xx0Var.I0 = null;
        }
    }

    public final void p0(ViewGroup viewGroup, ave aveVar, td0 td0Var, rd0 rd0Var) {
        Objects.requireNonNull(viewGroup);
        Context context = viewGroup.getContext();
        if (((ViewGroup) this.c) != viewGroup) {
            if (this.b) {
                od0 od0Var = (od0) this.e;
                int i = xd0.J;
                od0Var.b(false);
            }
            this.c = viewGroup;
            this.d = (WindowManager) context.getSystemService(WindowManager.class);
            od0 od0Var2 = new od0(this, context, aveVar, rd0Var);
            this.e = od0Var2;
            l0 l0Var = new l0(this, (byte) 29);
            WeakHashMap weakHashMap = eqf.a;
            wpf.i(od0Var2, l0Var);
        }
        ((od0) this.e).a(td0Var);
        if (this.b) {
            return;
        }
        if (((od0) this.e).getParent() != null) {
            ((WindowManager) this.d).removeView((od0) this.e);
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 1000, 0, -3);
        layoutParams.softInputMode = 16;
        layoutParams.flags |= -1945959040;
        pm.m(layoutParams);
        pm.x3((WindowManager) this.d, (od0) this.e, layoutParams);
        ((WindowManager) this.d).addView((od0) this.e, layoutParams);
        viewGroup.requestDisallowInterceptTouchEvent(true);
        this.b = true;
    }

    public final int r(int i, int i2, int i3) {
        boolean z = this.b;
        gl0 gl0Var = (gl0) this.c;
        int i4 = i3 << 1;
        return z ? gl0Var.b(i2, i) : gl0Var.b(i, i2) ? i4 | 1 : i4;
    }

    public final void r0(Runnable runnable, Executor executor) {
        synchronized (this.c) {
            if (this.b) {
                ((ArrayDeque) this.d).add(new eti(runnable, executor));
            } else {
                this.b = true;
                v0(runnable, executor);
            }
        }
    }

    public final ValueAnimator s(am amVar, int i, int i2, int i3, int i4) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        ofInt.addUpdateListener(new tl(this, amVar, (byte) 15));
        ofInt.setDuration(i4);
        ofInt.setStartDelay(i3);
        ofInt.setInterpolator(q33.f);
        return ofInt;
    }

    public final void s0(SpannableString spannableString, int i) {
        am[] amVarArr = (am[]) this.c;
        int i2 = i + 1;
        spannableString.setSpan(amVarArr[0], i, i2, 0);
        int i3 = i + 2;
        spannableString.setSpan(amVarArr[1], i2, i3, 0);
        spannableString.setSpan(amVarArr[2], i3, i + 3, 0);
    }

    @Override // ub8
    public final void t() {
        byte b = this.a;
    }

    @Override // wv0
    public final void t0(boolean z) {
        ((xx0) this.e).t(z);
    }

    @Override // wv0
    public final void u(String str) {
        xx0 xx0Var = (xx0) this.e;
        if (xx0Var.o() || xx0Var.O != 0 || this.b) {
            return;
        }
        this.b = true;
        lfe lfeVar = new lfe();
        lfeVar.bot = rd7.w1(xx0Var.L).s1(xx0Var.M);
        lfeVar.random_id = Utilities.b.nextLong();
        lfeVar.button_text = xx0Var.R;
        lfeVar.data = str;
        ConnectionsManager.getInstance(xx0Var.L).sendRequest(lfeVar, new sx0(this, (byte) 0));
    }

    public final void u0() {
        synchronized (this.c) {
            if (((ArrayDeque) this.d).isEmpty()) {
                this.b = false;
                return;
            }
            eti etiVar = (eti) ((ArrayDeque) this.d).remove();
            v0(etiVar.b, etiVar.a);
        }
    }

    @Override // ub8
    public final void v(int i, boolean z, boolean z2) {
        switch (this.a) {
            case 6:
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.c;
                if (!z && !hashMap.isEmpty() && !this.b) {
                    this.b = true;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        Object obj = hashMap.get(arrayList.get(i2));
                        t6a t6aVar = new t6a();
                        arrayList2.add(t6aVar);
                        zp6 zp6Var = (zp6) obj;
                        String str = zp6Var.h;
                        if (str != null) {
                            t6aVar.c = str;
                        } else {
                            t6aVar.l = zp6Var;
                        }
                        t6aVar.e = zp6Var.c;
                        t6aVar.k = zp6Var.s;
                        CharSequence charSequence = zp6Var.I;
                        t6aVar.d = charSequence != null ? charSequence.toString() : null;
                        t6aVar.i = zp6Var.n;
                        t6aVar.j = zp6Var.r;
                        t6aVar.h = zp6Var.x;
                        ghb ghbVar = zp6Var.N;
                        if (ghbVar != null && zp6Var.H) {
                            t6aVar.m = ghbVar;
                            t6aVar.n = zp6Var.O;
                        }
                        System.currentTimeMillis();
                    }
                    ((ku1) ((f12) this.e).n1).C6(i, arrayList2, z2);
                    break;
                }
                break;
            default:
                ArrayList arrayList3 = (ArrayList) this.d;
                jp5 jp5Var = (jp5) this.e;
                HashMap hashMap2 = (HashMap) this.c;
                if (!hashMap2.isEmpty() && jp5Var.b != null && !this.b && !z) {
                    this.b = true;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        Object obj2 = hashMap2.get(arrayList3.get(i3));
                        t6a t6aVar2 = new t6a();
                        arrayList4.add(t6aVar2);
                        if (obj2 instanceof zp6) {
                            zp6 zp6Var2 = (zp6) obj2;
                            String str2 = zp6Var2.h;
                            if (str2 != null) {
                                t6aVar2.c = str2;
                            } else {
                                t6aVar2.l = zp6Var2;
                            }
                            t6aVar2.k = zp6Var2.s;
                            t6aVar2.e = zp6Var2.c;
                            CharSequence charSequence2 = zp6Var2.I;
                            t6aVar2.d = charSequence2 != null ? charSequence2.toString() : null;
                            t6aVar2.i = zp6Var2.n;
                            t6aVar2.j = zp6Var2.r;
                            t6aVar2.h = zp6Var2.x;
                        }
                    }
                    jp5Var.e(arrayList4, false);
                    break;
                }
                break;
        }
    }

    public final void v0(Runnable runnable, Executor executor) {
        try {
            executor.execute(new azg((Object) this, (Object) runnable, (byte) 22));
        } catch (RejectedExecutionException unused) {
            u0();
        }
    }

    public final void w(Canvas canvas) {
        kg9 kg9Var = (kg9) this.c;
        sf9 sf9Var = (sf9) this.e;
        fte u0 = sf9Var.u0();
        if (u0 == null || kg9Var.getLayout() == null) {
            return;
        }
        canvas.save();
        canvas.translate(kg9Var.getPaddingLeft() + kg9Var.getLeft(), kg9Var.getPaddingTop() + kg9Var.getTop());
        u0.Y(canvas, sf9Var.K0(), 0);
        canvas.restore();
    }

    public final lu6 x(hlf hlfVar, boolean z) {
        int i;
        CharsetEncoder[] charsetEncoderArr = ((nt3) this.d).a;
        String str = (String) this.c;
        int length = str.length();
        if (length == 0) {
            return new lu6(this, hlfVar, new eh7(this, oh7.h, 0, 0, 0, null, hlfVar), z);
        }
        eh7[][][] eh7VarArr = (eh7[][][]) Array.newInstance((Class<?>) eh7.class, length + 1, charsetEncoderArr.length, 4);
        b(hlfVar, eh7VarArr, 0, null);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < charsetEncoderArr.length; i3++) {
                for (int i4 = 0; i4 < 4; i4++) {
                    eh7 eh7Var = eh7VarArr[i2][i3][i4];
                    if (eh7Var != null && i2 < length) {
                        b(hlfVar, eh7VarArr, i2, eh7Var);
                    }
                }
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            for (int i9 = 0; i9 < 4; i9++) {
                eh7 eh7Var2 = eh7VarArr[length][i8][i9];
                if (eh7Var2 != null && (i = eh7Var2.f) < i6) {
                    i5 = i8;
                    i7 = i9;
                    i6 = i;
                }
            }
        }
        if (i5 >= 0) {
            return new lu6(this, hlfVar, eh7VarArr[length][i5][i7], z);
        }
        throw new s50(tm6.p("Internal error: failed to encode \"", str, "\""));
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = ((ow3) this.c).r;
        if (imageReceiver2.x() != null) {
            imageReceiver2.x().J(0, false, true);
        }
    }

    public final yt6 z(UUID uuid, s54 s54Var) {
        String str = s54Var.b;
        if (this.b || TextUtils.isEmpty(str)) {
            str = (String) this.d;
        }
        if (TextUtils.isEmpty(str)) {
            Map map = Collections.EMPTY_MAP;
            Uri uri = Uri.EMPTY;
            d7i.l(uri, "The uri must be set.");
            throw new zt6(new v63(uri, 1, null, map, 0L, -1L, null, 0), uri, ia9.h, 0L, new IllegalStateException("No license URL"));
        }
        HashMap hashMap = new HashMap();
        UUID uuid2 = q61.f;
        hashMap.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : q61.d.equals(uuid) ? "application/json" : "application/octet-stream");
        if (uuid2.equals(uuid)) {
            hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (((HashMap) this.e)) {
            hashMap.putAll((HashMap) this.e);
        }
        return lvh.a(((mi4) this.c).createDataSource(), str, s54Var.a, hashMap);
    }

    private final void Z() {
    }

    private final void a0() {
    }

    private final void i0() {
    }

    private final void j0() {
    }

    private final void V(Editable editable) {
    }

    private final void X(Editable editable) {
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
    }

    @Override // wv0
    public final void o0(int i, boolean z) {
    }

    public /* synthetic */ mi4(fq7 fq7Var, Object obj, Object obj2, byte b) {
        this.a = b;
        this.e = fq7Var;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ mi4(byte b, boolean z) {
        this.a = b;
    }

    public mi4(r7g r7gVar) {
        this.a = (byte) 13;
        this.d = new ArrayList();
        this.b = true;
        this.c = r7gVar;
    }

    public mi4(Context context, ave aveVar, sf9 sf9Var) {
        this.a = (byte) 16;
        this.d = aveVar;
        this.e = sf9Var;
        kg9 kg9Var = new kg9(context, aveVar);
        this.c = kg9Var;
        kg9Var.setPadding(pm.M(2.0f), pm.M(4.0f), pm.M(2.0f), pm.M(2.0f));
        kg9Var.setAllowNewlines(false);
        kg9Var.setInputType(147457);
        kg9Var.setGravity(8388659);
        kg9Var.setTextSize(1, Math.max(8, yda.S0 - 2));
        kg9Var.setHint(md6.M0(2131754447, null));
        kg9Var.setListener(new lq8(this, sf9Var, false, (byte) 5));
        kg9Var.setDelegate(new n78((Object) this, (Object) sf9Var, (byte) 26));
        d();
    }

    public mi4(g84 g84Var, kcb kcbVar) {
        this.a = (byte) 17;
        this.c = g84Var;
        this.d = kcbVar;
        this.e = new SparseArray();
    }

    public mi4(gl0 gl0Var, byte b) {
        this.a = b;
        switch (b) {
            case 3:
                int i = gl0Var.b;
                if (i >= 21 && i <= 177 && (i & 3) == 1 && gl0Var.a == i) {
                    this.c = gl0Var;
                    return;
                }
                throw xo4.a();
            default:
                this.c = gl0Var;
                this.d = new ArrayList();
                this.e = new int[5];
                return;
        }
    }

    public mi4(Context context, Looper looper, Looper looper2, g64 g64Var, peb pebVar) {
        this.a = (byte) 1;
        this.c = context.getApplicationContext();
        this.e = pebVar.a(looper, null);
        this.d = new i10(this, pebVar.a(looper2, null), g64Var);
    }

    public mi4(String str, boolean z, mi4 mi4Var) {
        this.a = (byte) 11;
        d7i.f((z && TextUtils.isEmpty(str)) ? false : true);
        this.c = mi4Var;
        this.d = str;
        this.b = z;
        this.e = new HashMap();
    }

    public mi4(byte b) {
        this.a = b;
        switch (b) {
            case 18:
                this.c = new Object();
                this.d = new ArrayDeque();
                this.e = new AtomicReference();
                break;
            default:
                this.c = new nf3((byte) 15);
                break;
        }
    }

    public mi4(String str, Charset charset, boolean z, g44 g44Var) {
        this.a = (byte) 15;
        this.c = str;
        this.b = z;
        this.d = new nt3(str, charset);
        this.e = g44Var;
    }

    public mi4(ee4 ee4Var, boolean z) {
        this.a = (byte) 19;
        this.e = ee4Var;
        this.d = new AtomicReference(null);
        this.b = z;
        this.c = new AtomicMarkableReference(new fz5(z ? TLObject.FLAG_13 : 1024), false);
    }

    public mi4(pw3 pw3Var, ow3 ow3Var, boolean z, n57 n57Var) {
        this.a = (byte) 9;
        this.e = pw3Var;
        this.c = ow3Var;
        this.b = z;
        this.d = n57Var;
    }

    public mi4(FirebaseMessaging firebaseMessaging, acb acbVar) {
        this.a = (byte) 10;
        this.e = firebaseMessaging;
        this.c = acbVar;
    }

    public mi4(boolean[] zArr, xy xyVar) {
        this.a = (byte) 5;
        this.d = zArr;
        this.e = xyVar;
        this.c = new float[4];
    }
}
