// default package

import android.animation.AnimatorSet;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.View;
import android.widget.TextView;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bf3 implements u3a, m59, pz7, ks4, s9, rff, eq5, lq5, obf, a68, kc4, l59, mr6, z6a, rfa, c08, ac1, q39, f74, qh8 {
    public final /* synthetic */ byte a;
    public Object b;

    public bf3(byte b) {
        this.a = b;
        switch (b) {
            case 13:
                this.b = new z68(10);
                break;
            case 18:
                this.b = new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                this.b = new uv5();
                break;
        }
    }

    public static void t(String str, TreeMap treeMap) {
        String[] split = str.split(":", 2);
        if (split.length < 2) {
            return;
        }
        String trim = split[0].trim();
        String trim2 = split[1].trim();
        List list = (List) treeMap.get(trim);
        if (list == null) {
            list = new ArrayList();
            treeMap.put(trim, list);
        }
        list.add(trim2);
    }

    @Override // f74
    public final void A() {
        bjb bjbVar = (bjb) this.b;
        bjbVar.x0(null, true);
        if (bjbVar.q0) {
            xjb xjbVar = bjbVar.k2;
            xjbVar.g1.f.l();
            xjbVar.l0(-1, false, true);
            bjbVar.q0 = false;
        }
        bjbVar.I0(false);
    }

    @Override // ac1
    public final String B0() {
        return null;
    }

    @Override // ac1
    public final void D(String str) {
        String c = e21.c(str);
        if (TextUtils.isEmpty(c)) {
            nm.h3(new yt6((byte) 4));
        } else {
            gj7.w1(((ls7) this.b).a).e2().a(c, null, new ao0((byte) 18));
        }
    }

    @Override // u3a
    public final void F1(ArrayList arrayList) {
        i5a i5aVar = (i5a) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            i5aVar.N.add(((t3a) arrayList.get(i)).a);
        }
        dl3 dl3Var = i5aVar.Y;
        if (dl3Var != null) {
            dl3Var.e(i5aVar.H0 > 0, false);
        }
        i5aVar.f();
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        ((wd6) this.b).c(f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003b, code lost:
    
        if (r2 == 1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0040, code lost:
    
        if (r2 == 3) goto L18;
     */
    @Override // pz7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G0(Object obj) {
        Integer num = (Integer) obj;
        vm4 vm4Var = (vm4) this.b;
        Handler handler = vm4Var.E0;
        qu3 qu3Var = vm4Var.F0;
        handler.removeCallbacks(qu3Var);
        int intValue = num.intValue();
        if (vm4Var.J0 != null) {
            int i = vm4Var.G0.w;
            Context n = vm4Var.n();
            Drawable drawable = null;
            if (n == null) {
                Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
            } else {
                int i2 = R.drawable.fingerprint_dialog_fp_icon;
                if (i != 0 || intValue != 1) {
                    if (i == 1 && intValue == 2) {
                        i2 = R.drawable.fingerprint_dialog_error;
                    } else {
                        if (i == 2) {
                        }
                        if (i == 1) {
                        }
                    }
                }
                drawable = n.getDrawable(i2);
            }
            if (drawable != null) {
                vm4Var.J0.setImageDrawable(drawable);
                if ((i != 0 || intValue != 1) && ((i == 1 && intValue == 2) || (i == 2 && intValue == 1))) {
                    tm4.a(drawable);
                }
                vm4Var.G0.w = intValue;
            }
        }
        int intValue2 = num.intValue();
        TextView textView = vm4Var.K0;
        if (textView != null) {
            textView.setTextColor(intValue2 == 2 ? vm4Var.H0 : vm4Var.I0);
        }
        handler.postDelayed(qu3Var, 2000L);
    }

    @Override // a68
    public final void K0(float f) {
        rk8 rk8Var = (rk8) this.b;
        nf8.e(rk8Var.u1).k(String.valueOf(n21.a.indexOf(rk8Var.A0.getCurrentBrush())), f);
        nob nobVar = rk8Var.p1;
        nobVar.c = f;
        rk8Var.o0(nobVar, null);
    }

    @Override // u3a
    public final xo6 L0() {
        return null;
    }

    @Override // ks4
    public final Cursor O(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e) {
            Log.w("FontsProvider", "Unable to query the content provider", e);
            return null;
        }
    }

    @Override // rfa
    public final void P() {
        ((x77) this.b).Q();
    }

    @Override // rfa
    public final void Q(Location location) {
        x77 x77Var = (x77) this.b;
        qzc qzcVar = x77Var.A0;
        if (qzcVar == null || !qzcVar.bot_inline_geo) {
            return;
        }
        x77Var.D0 = location;
        x77Var.T(true, qzcVar, x77Var.v0, "");
    }

    @Override // ac1
    public final boolean U(String str, tb1 tb1Var) {
        return false;
    }

    @Override // kc4
    public final void a0(float f, int i) {
        ((wd6) this.b).c(f);
    }

    @Override // rff
    public final void b(int i, boolean z) {
        w45 w45Var = (w45) this.b;
        if (w45Var.k2 == i) {
            return;
        }
        w45Var.n2 = true;
        w45Var.k2 = i;
        w45Var.c2.g();
        w45Var.S1.O(true);
    }

    @Override // rff
    public final boolean c() {
        return true;
    }

    @Override // ks4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // qh8
    public final boolean d() {
        return true;
    }

    @Override // mr6
    public final Object e(Object obj, Object obj2) {
        return ((gx4) this.b).apply(obj2);
    }

    @Override // f74
    public final n74 f0() {
        return ((bjb) this.b).n0;
    }

    @Override // qh8
    public final void g() {
        eg8 eg8Var = (eg8) this.b;
        int size = eg8Var.b.size();
        ub ubVar = eg8Var.W;
        if (size != 0) {
            ubVar.invalidate();
            eg8Var.j0(true);
        } else {
            ubVar.setPivotX(0.0f);
            eg8Var.W.setPivotY(0.0f);
            eg8Var.j0(false);
        }
    }

    @Override // z6a
    public final int g0() {
        return 0;
    }

    @Override // m59
    public final Object get() {
        switch (this.a) {
            case 4:
                String packageName = ((Context) ((t9) this.b).a).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                i1g.h("Cannot return null from a non-@Nullable @Provides method");
                return null;
            default:
                return new vh6((Context) ((yd3) this.b).b);
        }
    }

    @Override // z6a
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        n83 n83Var = (n83) this.b;
        sb.append((Object) n83Var.a.getText());
        sb.append(" ");
        sb.append((Object) n83Var.b.getText());
        return sb.toString();
    }

    @Override // qh8
    public final void h(Editable editable) {
        eg8 eg8Var = (eg8) this.b;
        zx3 zx3Var = eg8Var.S;
        eg8Var.a = editable;
        zx3Var.setText(editable);
    }

    @Override // q39
    public final void k() {
        ((cy7) this.b).a();
    }

    @Override // rff
    public final boolean l(int i) {
        return false;
    }

    @Override // u3a
    public final boolean l1(int i) {
        return i == ((i5a) this.b).h0;
    }

    @Override // qh8
    public final void m(int i, boolean z, boolean z2) {
        eg8 eg8Var = (eg8) this.b;
        eg8Var.removeSelfFromStack();
        if (z) {
            return;
        }
        eg8Var.i0(eg8Var.b, eg8Var.c, z2, i);
    }

    public final l07 n() {
        l07 l07Var = (l07) this.b;
        if (l07Var.a == null) {
            ji6.l("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(l07Var.d) && l07Var.d < 0.0d) {
            ji6.l("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(l07Var.e)) {
            ji6.l("playbackDuration cannot be NaN.");
            return null;
        }
        if (!Double.isNaN(l07Var.f) && l07Var.f >= 0.0d) {
            return l07Var;
        }
        ji6.l("preloadTime cannot be negative or Nan.");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    @Override // z6a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(boolean z, float f) {
        int i;
        float B;
        int i2;
        int i3;
        n83 n83Var = (n83) this.b;
        if (f <= 0.25f) {
            B = h50.B(f, 0.25f, 536576.0f, 512000.0f);
        } else {
            float f2 = f - 0.25f;
            if (f2 < 0.25f) {
                B = h50.B(f2, 0.25f, 9437184.0f, 1048576.0f);
            } else {
                float f3 = f2 - 0.25f;
                if (f3 > 0.25f) {
                    i = (int) ((((f3 - 0.25f) / 0.25f) * 1.9922944E9f) + 1.048576E8f);
                    long j = i;
                    n83Var.b.setText(ki6.a0("AutodownloadSizeLimitUpTo", null, 2131753726, nm.j0(j, false, false)));
                    n83Var.d = j;
                    xfe[] xfeVarArr = n83Var.h;
                    AnimatorSet[] animatorSetArr = n83Var.n;
                    i2 = n83Var.e;
                    i3 = n83Var.r.videosRow;
                    if (i2 != i3) {
                        n83Var.f.setText(ki6.a0("AutoDownloadPreloadVideoInfo", null, 2131753764, nm.j0(j, false, false)));
                        boolean z2 = i > 2097152;
                        if (z2 != xfeVarArr[0].isEnabled()) {
                            ArrayList arrayList = new ArrayList();
                            xfeVarArr[0].e(arrayList, z2);
                            AnimatorSet animatorSet = animatorSetArr[0];
                            if (animatorSet != null) {
                                animatorSet.cancel();
                                animatorSetArr[0] = null;
                            }
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSetArr[0] = animatorSet2;
                            animatorSet2.playTogether(arrayList);
                            animatorSetArr[0].addListener(new ch2((Object) n83Var, (byte) 8));
                            animatorSetArr[0].setDuration(150L);
                            animatorSetArr[0].start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                B = h50.B(f3, 0.25f, 9.437184E7f, 1.048576E7f);
            }
        }
        i = (int) B;
        long j2 = i;
        n83Var.b.setText(ki6.a0("AutodownloadSizeLimitUpTo", null, 2131753726, nm.j0(j2, false, false)));
        n83Var.d = j2;
        xfe[] xfeVarArr2 = n83Var.h;
        AnimatorSet[] animatorSetArr2 = n83Var.n;
        i2 = n83Var.e;
        i3 = n83Var.r.videosRow;
        if (i2 != i3) {
        }
    }

    public final float p(qm4 qm4Var, qm4 qm4Var2) {
        int i = (int) qm4Var.a;
        int i2 = (int) qm4Var.b;
        int i3 = (int) qm4Var2.a;
        int i4 = (int) qm4Var2.b;
        float x = x(i, i2, i3, i4);
        float x2 = x((int) qm4Var2.a, i4, (int) qm4Var.a, i2);
        return Float.isNaN(x) ? x2 / 7.0f : Float.isNaN(x2) ? x / 7.0f : (x + x2) / 14.0f;
    }

    @Override // u3a
    public final void q(int i) {
        i5a i5aVar = (i5a) this.b;
        i5aVar.H0--;
        i5aVar.i0 = i;
        if (i5aVar.j0 != i) {
            i5aVar.s.clear();
        }
        if (i5aVar.k0 != i) {
            i5aVar.M.clear();
        }
        i5aVar.R = true;
        dl3 dl3Var = i5aVar.Y;
        if (dl3Var != null) {
            dl3Var.e(i5aVar.H0 > 0, true);
        }
        i5aVar.f();
        dl3 dl3Var2 = i5aVar.Y;
        if (dl3Var2 != null) {
            dl3Var2.c();
        }
    }

    @Override // c08
    public final g0g q1(View view, g0g g0gVar) {
        vc7 vc7Var = (vc7) this.b;
        dx5 J0 = nm.J0(g0gVar, false);
        vc7Var.d = J0;
        vc7Var.J.setPadding(J0.a, J0.b, J0.c, J0.d);
        vc7Var.I.requestLayout();
        return g0g.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x020f, code lost:
    
        r7[r19] = r7[2];
        r3 = r17;
        r2 = r19;
        r0 = r20;
        r1 = r21;
        r8 = -1;
        r11 = 3;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x020e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x020f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0209  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final sk r(float f, float f2, int i, int i2) {
        float f3;
        char c;
        int i3;
        int i4;
        int i5;
        ol0 ol0Var;
        int i6;
        int i7;
        int i8;
        int i9;
        float f4;
        ol0 ol0Var2;
        sk skVar;
        int i10 = (int) (f2 * f);
        int i11 = 0;
        int max = Math.max(0, i - i10);
        ol0 ol0Var3 = (ol0) this.b;
        int i12 = ol0Var3.a;
        int i13 = ol0Var3.b;
        boolean z = true;
        int min = Math.min(i12 - 1, i + i10) - max;
        float f5 = 3.0f;
        float f6 = f * 3.0f;
        if (min < f6) {
            throw hv7.a();
        }
        int max2 = Math.max(0, i2 - i10);
        int min2 = Math.min(i13 - 1, i2 + i10) - max2;
        if (min2 < f6) {
            throw hv7.a();
        }
        char c2 = 5;
        ArrayList arrayList = new ArrayList(5);
        int i14 = 3;
        int[] iArr = new int[3];
        int i15 = min + max;
        int i16 = (min2 / 2) + max2;
        int[] iArr2 = new int[3];
        int i17 = 0;
        while (i17 < min2) {
            int i18 = ((i17 & 1) == 0 ? (i17 + 1) / 2 : -((i17 + 1) / 2)) + i16;
            boolean z2 = z;
            int c3 = ol0Var3.c(max, i18, i11);
            if (c3 >= i15) {
                i3 = min2;
                i4 = max;
                i5 = i11;
                ol0Var = ol0Var3;
                f3 = f5;
            } else {
                f3 = f5;
                int i19 = -1;
                int c4 = ol0Var3.c(c3, i18, -1);
                if (c4 >= i15) {
                    i3 = min2;
                    i4 = max;
                    i5 = i11;
                    ol0Var = ol0Var3;
                } else {
                    c = c2;
                    int min3 = Math.min(ol0Var3.c(c4, i18, i11), i15);
                    iArr2[i11] = min3 - c4;
                    while (min3 < i15) {
                        int min4 = Math.min(ol0Var3.c(min3, i18, i19), i15);
                        iArr2[z2 ? 1 : 0] = min4 - min3;
                        if (min4 >= i15) {
                            break;
                        }
                        min3 = Math.min(ol0Var3.c(min4, i18, i11), i15);
                        iArr2[2] = min3 - min4;
                        float f7 = f / 2.0f;
                        int i20 = i11;
                        while (true) {
                            if (i20 >= i14) {
                                int i21 = iArr2[i11];
                                int i22 = iArr2[z2 ? 1 : 0];
                                int i23 = i21 + i22 + iArr2[2];
                                i6 = i11;
                                float f8 = (min3 - r18) - (i22 / 2.0f);
                                int i24 = (int) f8;
                                int i25 = i22 << 1;
                                iArr[i6] = i6;
                                iArr[z2 ? 1 : 0] = i6;
                                iArr[2] = i6;
                                i7 = min2;
                                int i26 = i18;
                                while (i26 >= 0 && ol0Var3.b(i24, i26)) {
                                    i8 = i26;
                                    int i27 = iArr[z2 ? 1 : 0];
                                    if (i27 > i25) {
                                        break;
                                    }
                                    iArr[z2 ? 1 : 0] = i27 + 1;
                                    i26 = i8 - 1;
                                }
                                i8 = i26;
                                if (i8 >= 0 && iArr[z2 ? 1 : 0] <= i25) {
                                    int i28 = i8;
                                    while (i28 >= 0 && !ol0Var3.b(i24, i28)) {
                                        int i29 = i28;
                                        int i30 = iArr[i6];
                                        if (i30 > i25) {
                                            break;
                                        }
                                        iArr[i6] = i30 + 1;
                                        i28 = i29 - 1;
                                    }
                                    if (iArr[i6] <= i25) {
                                        int i31 = i18 + 1;
                                        while (i31 < i13 && ol0Var3.b(i24, i31)) {
                                            i9 = max;
                                            int i32 = iArr[z2 ? 1 : 0];
                                            if (i32 > i25) {
                                                break;
                                            }
                                            iArr[z2 ? 1 : 0] = i32 + 1;
                                            i31++;
                                            max = i9;
                                        }
                                        i9 = max;
                                        if (i31 != i13 && iArr[z2 ? 1 : 0] <= i25) {
                                            while (i31 < i13 && !ol0Var3.b(i24, i31)) {
                                                int i33 = iArr[2];
                                                if (i33 > i25) {
                                                    break;
                                                }
                                                iArr[2] = i33 + 1;
                                                i31++;
                                            }
                                            int i34 = iArr[2];
                                            if (i34 <= i25 && Math.abs(((iArr[i6] + iArr[z2 ? 1 : 0]) + i34) - i23) * 5 < (i23 << 1)) {
                                                for (int i35 = i6; i35 < 3; i35++) {
                                                    if (Math.abs(f - iArr[i35]) < f7) {
                                                    }
                                                }
                                                f4 = (i31 - iArr[2]) - (iArr[z2 ? 1 : 0] / 2.0f);
                                                if (Float.isNaN(f4)) {
                                                    ol0Var2 = ol0Var3;
                                                } else {
                                                    float f9 = ((iArr2[i6] + iArr2[z2 ? 1 : 0]) + iArr2[2]) / f3;
                                                    int size = arrayList.size();
                                                    int i36 = i6;
                                                    while (i36 < size) {
                                                        Object obj = arrayList.get(i36);
                                                        i36++;
                                                        sk skVar2 = (sk) obj;
                                                        ol0Var2 = ol0Var3;
                                                        float f10 = skVar2.c;
                                                        float f11 = skVar2.a;
                                                        float f12 = skVar2.b;
                                                        if (Math.abs(f4 - f12) <= f9 && Math.abs(f8 - f11) <= f9) {
                                                            float abs = Math.abs(f9 - f10);
                                                            if (abs <= 1.0f || abs <= f10) {
                                                                skVar = new sk((f11 + f8) / 2.0f, (f12 + f4) / 2.0f, (skVar2.c + f9) / 2.0f);
                                                                break;
                                                            }
                                                        }
                                                        ol0Var3 = ol0Var2;
                                                    }
                                                    ol0Var2 = ol0Var3;
                                                    arrayList.add(new sk(f8, f4, f9));
                                                }
                                                skVar = null;
                                                if (skVar != null) {
                                                    return skVar;
                                                }
                                            }
                                        }
                                        f4 = Float.NaN;
                                        if (Float.isNaN(f4)) {
                                        }
                                        skVar = null;
                                        if (skVar != null) {
                                        }
                                    }
                                }
                                i9 = max;
                                f4 = Float.NaN;
                                if (Float.isNaN(f4)) {
                                }
                                skVar = null;
                                if (skVar != null) {
                                }
                            } else {
                                if (Math.abs(f - iArr2[i20]) >= f7) {
                                    i7 = min2;
                                    i9 = max;
                                    i6 = i11;
                                    ol0Var2 = ol0Var3;
                                    break;
                                }
                                i20++;
                            }
                        }
                    }
                    i3 = min2;
                    i4 = max;
                    i5 = i11;
                    ol0Var = ol0Var3;
                    i17++;
                    z = z2 ? 1 : 0;
                    f5 = f3;
                    c2 = c;
                    ol0Var3 = ol0Var;
                    i11 = i5;
                    min2 = i3;
                    max = i4;
                    i14 = 3;
                }
            }
            c = c2;
            i17++;
            z = z2 ? 1 : 0;
            f5 = f3;
            c2 = c;
            ol0Var3 = ol0Var;
            i11 = i5;
            min2 = i3;
            max = i4;
            i14 = 3;
        }
        int i37 = i11;
        if (arrayList.isEmpty()) {
            throw hv7.a();
        }
        return (sk) arrayList.get(i37);
    }

    @Override // u3a
    public final xo6 r0() {
        return null;
    }

    public final void s() {
        xp7 xp7Var = (xp7) this.b;
        xp7Var.q = true;
        if (!xp7Var.i.isEmpty()) {
            xp7Var.b();
            return;
        }
        wg3 wg3Var = xp7Var.n;
        wg3Var.getClass();
        wg3Var.k();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        r3.N(r9);
        r8 = r3.b;
        r3.O(6);
        r9 = r3.z();
        r10 = r9 + 10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        if (r1 == (-1)) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        if ((r17.l() + r9) <= r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0073, code lost:
    
        cdg.g("Id3Peeker", "Skipping ID3 tag with tagLength=" + r10 + " greater than input length=" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r6 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        r6 = new byte[r10];
        java.lang.System.arraycopy(r3.a, r8, r6, 0, 10);
        r17.i(r6, 10, r9, false);
        r6 = new js5(r18).c(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        r17.a(r9, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jm7 u(sd3 sd3Var, hs5 hs5Var, int i) {
        int i2;
        long j = sd3Var.c;
        z68 z68Var = (z68) this.b;
        int i3 = 0;
        jm7 jm7Var = null;
        loop0: while (true) {
            int i4 = 0;
            while (true) {
                int i5 = i4 % 10;
                int i6 = i5 + 10;
                if (i5 == 0 && i4 != 0) {
                    byte[] bArr = z68Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i7 = i4 == 0 ? 10 : 1;
                try {
                    sd3Var.i(z68Var.a, i6 - i7, i7, false);
                    z68Var.N(i5);
                    z68Var.M(i6);
                    if (z68Var.a() < 3) {
                        ua5.l("position=", z68Var.b, ", limit=", z68Var.c);
                        return null;
                    }
                    int D = z68Var.D();
                    z68Var.b -= 3;
                    if (D != 4801587) {
                        if (kdg.a(z68Var.i()) != -1) {
                            break loop0;
                        }
                    } else {
                        z68Var.O(3);
                        int A = z68Var.A();
                        if (A >= 2 && A <= 4) {
                            break;
                        }
                    }
                    if (i4 == 0) {
                        z68Var.c(20);
                    }
                    i4++;
                    if (i4 > i) {
                        break loop0;
                    }
                } catch (EOFException unused) {
                }
            }
            i3 += i2;
        }
        sd3Var.f = 0;
        sd3Var.a(i3, false);
        return jm7Var;
    }

    @Override // s9
    public final void v(Object obj) {
        r9 r9Var = (r9) obj;
        bv4 bv4Var = (bv4) this.b;
        xu4 xu4Var = (xu4) bv4Var.F.pollLast();
        if (xu4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = xu4Var.a;
        int i = xu4Var.b;
        zt4 n = bv4Var.c.n(str);
        if (n != null) {
            n.x(i, r9Var.a, r9Var.b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    public final float w(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        bf3 bf3Var;
        int i13;
        int i14 = 1;
        boolean z = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int abs = Math.abs(i7 - i5);
        int abs2 = Math.abs(i8 - i6);
        int i15 = 2;
        int i16 = (-abs) / 2;
        int i17 = i5 < i7 ? 1 : -1;
        int i18 = i6 < i8 ? 1 : -1;
        int i19 = i7 + i17;
        int i20 = i5;
        int i21 = i6;
        int i22 = 0;
        while (true) {
            if (i20 == i19) {
                i9 = i15;
                break;
            }
            if (z) {
                i11 = i20;
                i10 = i21;
            } else {
                i10 = i20;
                i11 = i21;
            }
            boolean z2 = z;
            if (i22 == i14) {
                i12 = i14;
                i13 = abs;
                bf3Var = this;
            } else {
                i12 = 0;
                bf3Var = this;
                i13 = abs;
            }
            if (i12 == ((ol0) bf3Var.b).b(i10, i11)) {
                if (i22 == 2) {
                    return srh.b(i20, i21, i5, i6);
                }
                i22++;
            }
            i16 += abs2;
            if (i16 > 0) {
                if (i21 == i8) {
                    i9 = 2;
                    break;
                }
                i21 += i18;
                i16 -= i13;
            }
            i20 += i17;
            abs = i13;
            z = z2;
            i14 = 1;
            i15 = 2;
        }
        if (i22 == i9) {
            return srh.b(i19, i8, i5, i6);
        }
        return Float.NaN;
    }

    public final float x(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        ol0 ol0Var = (ol0) this.b;
        float w = w(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = ol0Var.a;
            if (i5 >= i7) {
                float f3 = ((i7 - 1) - i) / (i5 - i);
                int i8 = i7 - 1;
                f = f3;
                i5 = i8;
            } else {
                f = 1.0f;
            }
        }
        float f4 = i2;
        int i9 = (int) (f4 - ((i4 - i2) * f));
        if (i9 < 0) {
            f2 = f4 / (i2 - i9);
        } else {
            int i10 = ol0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (w(i, i2, (int) (((i5 - i) * f2) + i), i6) + w) - 1.0f;
    }

    public final void z(cp5 cp5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list == null || (str = (String) list.get(0)) == null || str.length() == 0) {
            return;
        }
        synchronized (((jwf) this.b).c) {
        }
        throw new n28(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), cp5Var);
    }

    @Override // rff
    public final void f() {
    }

    @Override // qh8
    public final void j() {
    }

    @Override // ac1
    public final void onDismiss() {
    }

    @Override // rff
    public final void u0() {
    }

    @Override // z6a
    public final void y() {
    }

    @Override // ac1
    public final void N0(to7 to7Var) {
    }

    @Override // rff
    public final void W(ArrayList arrayList) {
    }

    @Override // rff
    public final void a(float f) {
    }

    @Override // q39
    public final void i(ky7 ky7Var) {
    }

    @Override // a68
    public final float get() {
        rk8 rk8Var = (rk8) this.b;
        n21 currentBrush = rk8Var.A0.getCurrentBrush();
        int i = rk8Var.u1;
        if (currentBrush == null) {
            return nf8.e(i).i;
        }
        return nf8.e(i).f(String.valueOf(n21.a.indexOf(currentBrush)), currentBrush.c());
    }

    public /* synthetic */ bf3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public bf3(MediaInfo mediaInfo) {
        this.a = (byte) 22;
        l07 l07Var = new l07(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = l07Var;
        } else {
            ji6.l("media cannot be null.");
            throw null;
        }
    }

    public bf3(JSONObject jSONObject) {
        this.a = (byte) 22;
        this.b = new l07(jSONObject);
    }

    public /* synthetic */ bf3(byte b, boolean z) {
        this.a = b;
    }

    public bf3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 8;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public bf3(TextView textView) {
        this.a = (byte) 3;
        this.b = new s24(textView);
    }

    public bf3(Context context, Uri uri) {
        this.a = (byte) 6;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public bf3(Context context, v37 v37Var) {
        this.a = (byte) 21;
        u37 u37Var = ((l37) v37Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new hv6(context, u37Var);
        } else {
            this.b = new gv6(context, u37Var);
        }
    }
}
