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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class cf3 implements p5a, e79, v08, ls4, s9, ojf, gq5, nq5, kff, s78, lc4, d79, ts6, v8a, kha, t18, bc1, i59, g74, ij8 {
    public final /* synthetic */ byte a;
    public Object b;

    public cf3(byte b) {
        this.a = b;
        switch (b) {
            case 13:
                this.b = new r88(10);
                break;
            case 18:
                this.b = new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                this.b = new wv5();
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

    @Override // g74
    public final void A() {
        wkb wkbVar = (wkb) this.b;
        wkbVar.x0(null, true);
        if (wkbVar.q0) {
            rlb rlbVar = wkbVar.k2;
            rlbVar.g1.f.l();
            rlbVar.l0(-1, false, true);
            wkbVar.q0 = false;
        }
        wkbVar.I0(false);
    }

    @Override // bc1
    public final void D(String str) {
        String c = f21.c(str);
        if (TextUtils.isEmpty(c)) {
            nm.h3(new ln6((byte) 8));
        } else {
            mk7.w1(((qt7) this.b).a).e2().a(c, null, new ao0((byte) 19));
        }
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        ((ae6) this.b).c(f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003b, code lost:
    
        if (r2 == 1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0040, code lost:
    
        if (r2 == 3) goto L18;
     */
    @Override // v08
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G0(Object obj) {
        Integer num = (Integer) obj;
        wm4 wm4Var = (wm4) this.b;
        Handler handler = wm4Var.E0;
        ru3 ru3Var = wm4Var.F0;
        handler.removeCallbacks(ru3Var);
        int intValue = num.intValue();
        if (wm4Var.J0 != null) {
            int i = wm4Var.G0.w;
            Context n = wm4Var.n();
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
                wm4Var.J0.setImageDrawable(drawable);
                if ((i != 0 || intValue != 1) && ((i == 1 && intValue == 2) || (i == 2 && intValue == 1))) {
                    um4.a(drawable);
                }
                wm4Var.G0.w = intValue;
            }
        }
        int intValue2 = num.intValue();
        TextView textView = wm4Var.K0;
        if (textView != null) {
            textView.setTextColor(intValue2 == 2 ? wm4Var.H0 : wm4Var.I0);
        }
        handler.postDelayed(ru3Var, 2000L);
    }

    @Override // p5a
    public final void H1(ArrayList arrayList) {
        e7a e7aVar = (e7a) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            e7aVar.N.add(((o5a) arrayList.get(i)).a);
        }
        el3 el3Var = e7aVar.Y;
        if (el3Var != null) {
            el3Var.e(e7aVar.H0 > 0, false);
        }
        e7aVar.f();
    }

    @Override // s78
    public final void I0(float f) {
        jm8 jm8Var = (jm8) this.b;
        fh8.e(jm8Var.u1).k(String.valueOf(o21.a.indexOf(jm8Var.A0.getCurrentBrush())), f);
        vqb vqbVar = jm8Var.p1;
        vqbVar.c = f;
        jm8Var.o0(vqbVar, null);
    }

    @Override // ls4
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

    @Override // kha
    public final void P() {
        ((d97) this.b).Q();
    }

    @Override // kha
    public final void Q(Location location) {
        d97 d97Var = (d97) this.b;
        k2d k2dVar = d97Var.A0;
        if (k2dVar == null || !k2dVar.bot_inline_geo) {
            return;
        }
        d97Var.D0 = location;
        d97Var.T(true, k2dVar, d97Var.v0, "");
    }

    @Override // bc1
    public final boolean T(String str, ub1 ub1Var) {
        return false;
    }

    @Override // lc4
    public final void V(float f, int i) {
        ((ae6) this.b).c(f);
    }

    @Override // p5a
    public final sp6 X0() {
        return null;
    }

    @Override // ojf
    public final void b(int i, boolean z) {
        x45 x45Var = (x45) this.b;
        if (x45Var.k2 == i) {
            return;
        }
        x45Var.n2 = true;
        x45Var.k2 = i;
        x45Var.c2.g();
        x45Var.S1.O(true);
    }

    @Override // ojf
    public final boolean c() {
        return true;
    }

    @Override // ls4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // ij8
    public final boolean d() {
        return true;
    }

    public final s17 e() {
        s17 s17Var = (s17) this.b;
        if (s17Var.a == null) {
            ej6.j("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(s17Var.d) && s17Var.d < 0.0d) {
            ej6.j("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(s17Var.e)) {
            ej6.j("playbackDuration cannot be NaN.");
            return null;
        }
        if (!Double.isNaN(s17Var.f) && s17Var.f >= 0.0d) {
            return s17Var;
        }
        ej6.j("preloadTime cannot be negative or Nan.");
        return null;
    }

    @Override // v8a
    public final int f0() {
        return 0;
    }

    @Override // ij8
    public final void g() {
        wh8 wh8Var = (wh8) this.b;
        int size = wh8Var.b.size();
        ub ubVar = wh8Var.W;
        if (size != 0) {
            ubVar.invalidate();
            wh8Var.j0(true);
        } else {
            ubVar.setPivotX(0.0f);
            wh8Var.W.setPivotY(0.0f);
            wh8Var.j0(false);
        }
    }

    @Override // e79
    public final Object get() {
        switch (this.a) {
            case 4:
                String packageName = ((Context) ((t9) this.b).a).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                i3g.j("Cannot return null from a non-@Nullable @Provides method");
                return null;
            default:
                return new zh6((Context) ((zd3) this.b).b);
        }
    }

    @Override // v8a
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        o83 o83Var = (o83) this.b;
        sb.append((Object) o83Var.a.getText());
        sb.append(" ");
        sb.append((Object) o83Var.b.getText());
        return sb.toString();
    }

    @Override // ij8
    public final void h(Editable editable) {
        wh8 wh8Var = (wh8) this.b;
        ay3 ay3Var = wh8Var.S;
        wh8Var.a = editable;
        ay3Var.setText(editable);
    }

    @Override // g74
    public final o74 h0() {
        return ((wkb) this.b).n0;
    }

    @Override // i59
    public final void k() {
        ((iz7) this.b).a();
    }

    @Override // ojf
    public final boolean l(int i) {
        return false;
    }

    @Override // ts6
    public final Object m(Object obj, Object obj2) {
        return ((hx4) this.b).apply(obj2);
    }

    @Override // ij8
    public final void n(int i, boolean z, boolean z2) {
        wh8 wh8Var = (wh8) this.b;
        wh8Var.removeSelfFromStack();
        if (z) {
            return;
        }
        wh8Var.i0(wh8Var.b, wh8Var.c, z2, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    @Override // v8a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(boolean z, float f) {
        int i;
        float B;
        int i2;
        int i3;
        o83 o83Var = (o83) this.b;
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
                    o83Var.b.setText(fj6.a0("AutodownloadSizeLimitUpTo", null, 2131753726, nm.j0(j, false, false)));
                    o83Var.d = j;
                    tie[] tieVarArr = o83Var.h;
                    AnimatorSet[] animatorSetArr = o83Var.n;
                    i2 = o83Var.e;
                    i3 = o83Var.r.videosRow;
                    if (i2 != i3) {
                        o83Var.f.setText(fj6.a0("AutoDownloadPreloadVideoInfo", null, 2131753764, nm.j0(j, false, false)));
                        boolean z2 = i > 2097152;
                        if (z2 != tieVarArr[0].isEnabled()) {
                            ArrayList arrayList = new ArrayList();
                            tieVarArr[0].e(arrayList, z2);
                            AnimatorSet animatorSet = animatorSetArr[0];
                            if (animatorSet != null) {
                                animatorSet.cancel();
                                animatorSetArr[0] = null;
                            }
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSetArr[0] = animatorSet2;
                            animatorSet2.playTogether(arrayList);
                            animatorSetArr[0].addListener(new dh2((Object) o83Var, (byte) 8));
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
        o83Var.b.setText(fj6.a0("AutodownloadSizeLimitUpTo", null, 2131753726, nm.j0(j2, false, false)));
        o83Var.d = j2;
        tie[] tieVarArr2 = o83Var.h;
        AnimatorSet[] animatorSetArr2 = o83Var.n;
        i2 = o83Var.e;
        i3 = o83Var.r.videosRow;
        if (i2 != i3) {
        }
    }

    public final float p(rm4 rm4Var, rm4 rm4Var2) {
        int i = (int) rm4Var.a;
        int i2 = (int) rm4Var.b;
        int i3 = (int) rm4Var2.a;
        int i4 = (int) rm4Var2.b;
        float x = x(i, i2, i3, i4);
        float x2 = x((int) rm4Var2.a, i4, (int) rm4Var.a, i2);
        return Float.isNaN(x) ? x2 / 7.0f : Float.isNaN(x2) ? x / 7.0f : (x + x2) / 14.0f;
    }

    @Override // p5a
    public final void q(int i) {
        e7a e7aVar = (e7a) this.b;
        e7aVar.H0--;
        e7aVar.i0 = i;
        if (e7aVar.j0 != i) {
            e7aVar.s.clear();
        }
        if (e7aVar.k0 != i) {
            e7aVar.M.clear();
        }
        e7aVar.R = true;
        el3 el3Var = e7aVar.Y;
        if (el3Var != null) {
            el3Var.e(e7aVar.H0 > 0, true);
        }
        e7aVar.f();
        el3 el3Var2 = e7aVar.Y;
        if (el3Var2 != null) {
            el3Var2.c();
        }
    }

    @Override // bc1
    public final String q0() {
        return null;
    }

    @Override // p5a
    public final boolean q1(int i) {
        return i == ((e7a) this.b).h0;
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
            throw nw7.a();
        }
        int max2 = Math.max(0, i2 - i10);
        int min2 = Math.min(i13 - 1, i2 + i10) - max2;
        if (min2 < f6) {
            throw nw7.a();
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
            throw nw7.a();
        }
        return (sk) arrayList.get(i37);
    }

    public final void s() {
        cr7 cr7Var = (cr7) this.b;
        cr7Var.q = true;
        if (!cr7Var.i.isEmpty()) {
            cr7Var.b();
            return;
        }
        xg3 xg3Var = cr7Var.n;
        xg3Var.getClass();
        xg3Var.k();
    }

    @Override // p5a
    public final sp6 t0() {
        return null;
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
    
        tgg.g("Id3Peeker", "Skipping ID3 tag with tagLength=" + r10 + " greater than input length=" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r6 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        r6 = new byte[r10];
        java.lang.System.arraycopy(r3.a, r8, r6, 0, 10);
        r17.i(r6, 10, r9, false);
        r6 = new ls5(r18).c(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        r17.a(r9, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final on7 u(td3 td3Var, js5 js5Var, int i) {
        int i2;
        long j = td3Var.c;
        r88 r88Var = (r88) this.b;
        int i3 = 0;
        on7 on7Var = null;
        loop0: while (true) {
            int i4 = 0;
            while (true) {
                int i5 = i4 % 10;
                int i6 = i5 + 10;
                if (i5 == 0 && i4 != 0) {
                    byte[] bArr = r88Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i7 = i4 == 0 ? 10 : 1;
                try {
                    td3Var.i(r88Var.a, i6 - i7, i7, false);
                    r88Var.N(i5);
                    r88Var.M(i6);
                    if (r88Var.a() < 3) {
                        wa5.l("position=", r88Var.b, ", limit=", r88Var.c);
                        return null;
                    }
                    int D = r88Var.D();
                    r88Var.b -= 3;
                    if (D != 4801587) {
                        if (chg.a(r88Var.i()) != -1) {
                            break loop0;
                        }
                    } else {
                        r88Var.O(3);
                        int A = r88Var.A();
                        if (A >= 2 && A <= 4) {
                            break;
                        }
                    }
                    if (i4 == 0) {
                        r88Var.c(20);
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
        td3Var.f = 0;
        td3Var.a(i3, false);
        return on7Var;
    }

    @Override // s9
    public final void v(Object obj) {
        r9 r9Var = (r9) obj;
        cv4 cv4Var = (cv4) this.b;
        yu4 yu4Var = (yu4) cv4Var.F.pollLast();
        if (yu4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = yu4Var.a;
        int i = yu4Var.b;
        au4 n = cv4Var.c.n(str);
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
        cf3 cf3Var;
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
                cf3Var = this;
            } else {
                i12 = 0;
                cf3Var = this;
                i13 = abs;
            }
            if (i12 == ((ol0) cf3Var.b).b(i10, i11)) {
                if (i22 == 2) {
                    return lvh.b(i20, i21, i5, i6);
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
            return lvh.b(i19, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        be7 be7Var = (be7) this.b;
        ex5 J0 = nm.J0(b4gVar, false);
        be7Var.d = J0;
        be7Var.J.setPadding(J0.a, J0.b, J0.c, J0.d);
        be7Var.I.requestLayout();
        return b4g.b;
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

    public final void z(ep5 ep5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list == null || (str = (String) list.get(0)) == null || str.length() == 0) {
            return;
        }
        synchronized (((e0g) this.b).c) {
        }
        throw new f48(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), ep5Var);
    }

    @Override // ojf
    public final void f() {
    }

    @Override // ij8
    public final void j() {
    }

    @Override // bc1
    public final void onDismiss() {
    }

    @Override // v8a
    public final void y() {
    }

    @Override // ojf
    public final void z0() {
    }

    @Override // bc1
    public final void N0(yp7 yp7Var) {
    }

    @Override // ojf
    public final void Z(ArrayList arrayList) {
    }

    @Override // ojf
    public final void a(float f) {
    }

    @Override // i59
    public final void i(qz7 qz7Var) {
    }

    @Override // s78
    public final float get() {
        jm8 jm8Var = (jm8) this.b;
        o21 currentBrush = jm8Var.A0.getCurrentBrush();
        int i = jm8Var.u1;
        if (currentBrush == null) {
            return fh8.e(i).i;
        }
        return fh8.e(i).f(String.valueOf(o21.a.indexOf(currentBrush)), currentBrush.c());
    }

    public /* synthetic */ cf3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public cf3(MediaInfo mediaInfo) {
        this.a = (byte) 22;
        s17 s17Var = new s17(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = s17Var;
        } else {
            ej6.j("media cannot be null.");
            throw null;
        }
    }

    public cf3(JSONObject jSONObject) {
        this.a = (byte) 22;
        this.b = new s17(jSONObject);
    }

    public /* synthetic */ cf3(byte b, boolean z) {
        this.a = b;
    }

    public cf3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 8;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public cf3(TextView textView) {
        this.a = (byte) 3;
        this.b = new t24(textView);
    }

    public cf3(Context context, Uri uri) {
        this.a = (byte) 6;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public cf3(Context context, c57 c57Var) {
        this.a = (byte) 21;
        b57 b57Var = ((s47) c57Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new nw6(context, b57Var);
        } else {
            this.b = new mw6(context, b57Var);
        }
    }
}
