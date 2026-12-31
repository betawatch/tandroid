// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.view.TextureView;
import android.view.View;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class dig implements mb1, gb6, dw2, jj8, ia6, lna, t81, khb, ac2, jj1, ab5, ka4, b99, mp2, p23, j43, s50 {
    public static dig b;
    public static final jx4 c;
    public static final yri d;
    public final Object a;

    static {
        byte b2 = 1;
        c = new jx4(b2);
        d = new yri(b2);
    }

    public dig(byte b2) {
        iti itiVar;
        n77 n77Var;
        switch (b2) {
            case 2:
                try {
                    itiVar = (iti) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    itiVar = d;
                }
                fti ftiVar = new fti(yri.b, itiVar);
                Charset charset = jsi.a;
                this.a = ftiVar;
                break;
            case 28:
                this.a = new ms5();
                break;
            default:
                q19 q19Var = q19.c;
                try {
                    n77Var = (n77) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    n77Var = c;
                }
                n77[] n77VarArr = {jx4.b, n77Var};
                ao6 ao6Var = new ao6();
                ao6Var.a = n77VarArr;
                Charset charset2 = gv5.a;
                this.a = ao6Var;
                break;
        }
    }

    public static synchronized dig r2(Context context) {
        dig t2;
        synchronized (dig.class) {
            t2 = t2(context.getApplicationContext());
        }
        return t2;
    }

    public static synchronized dig t2(Context context) {
        dig digVar;
        synchronized (dig.class) {
            digVar = b;
            if (digVar == null) {
                digVar = new dig(context);
                b = digVar;
            }
        }
        return digVar;
    }

    @Override // s50
    public final void A0(ojh ojhVar) {
        e17 e17Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new j50(e17Var, ojhVar, (byte) 1));
        }
    }

    @Override // ac2
    public final boolean B0(long j) {
        return false;
    }

    @Override // t81
    public final void B1() {
        h81 h81Var = (h81) this.a;
        l81 l81Var = h81Var.h0;
        if (l81Var == null || l81Var.j.size() <= 0) {
            return;
        }
        h81Var.h0.d();
        s71 s71Var = h81Var.Q;
        if (s71Var != null) {
            s71Var.f(false);
            h81Var.Q.e();
        }
    }

    @Override // mb1
    public final void C(String str) {
        x8 x8Var = (x8) this.a;
        x8Var.finishFragment(false);
        sv3 sv3Var = x8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) sv3Var.b;
        x8 x8Var2 = (x8) sv3Var.c;
        String str2 = LaunchActivity.I1;
        bf bfVar = new bf(3, null, launchActivity);
        bfVar.m0 = false;
        bfVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        g0e g0eVar = new g0e();
        g0eVar.token = decode;
        ConnectionsManager.getInstance(launchActivity.S).sendRequest(g0eVar, new sy3(bfVar, x8Var2, (byte) 14));
    }

    @Override // b99
    public final boolean C0() {
        return false;
    }

    @Override // gb6
    public final void C1(int i, int i2) {
        ((vb9) this.a).n(i, i2, null);
    }

    @Override // mp2
    public final void D0() {
        ro2 ro2Var = (ro2) this.a;
        zn0 zn0Var = ro2Var.a;
        np2 np2Var = ro2Var.w;
        zn0Var.a(np2Var.n && np2Var.l == 0, true);
        ro2Var.d.j3.O(true);
    }

    @Override // s50
    public final void E() {
        ((FfmpegAudioRenderer) this.a).k0 = true;
    }

    @Override // khb
    public final long F(int i) {
        a7i.f(i == 0);
        return 0L;
    }

    @Override // ac2
    public final boolean F1(pn pnVar) {
        return false;
    }

    @Override // ka4
    public final void G0(float f, int i) {
        f92 f92Var = (f92) this.a;
        f92Var.c.setLayerType(0, null);
        if (f == 0.0f && !f92Var.S) {
            f92Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                f92Var.I.setFocusableInTouchMode(false);
            }
        }
        ws7.e().k(ws7.m1, 512);
    }

    @Override // ab5
    public final void G1(db5 db5Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        o12 o12Var = chatAttachAlertPhotoLayout.f1;
        c62 c62Var = chatAttachAlertPhotoLayout.V;
        c62Var.b();
        boolean z = c62Var.e;
        boolean z2 = false;
        int M = (z && chatAttachAlertPhotoLayout.j1) ? pm.M(56.0f) : 0;
        boolean z3 = chatAttachAlertPhotoLayout.E1;
        int max = Math.max(0, c62Var.s - c62Var.r);
        if (z && !chatAttachAlertPhotoLayout.j1) {
            z2 = true;
        }
        int paddingBottom = chatAttachAlertPhotoLayout.T.getPaddingBottom();
        db5Var.j = z2;
        db5Var.k = z3;
        db5Var.l = max;
        db5Var.m = M;
        db5Var.n = paddingBottom;
        int i = db5Var.a;
        while (i <= db5Var.b) {
            o12Var.b(chatAttachAlertPhotoLayout.g1, pm.M(2.0f), i, chatAttachAlertPhotoLayout.s0(i));
            int i2 = o12Var.c;
            int i3 = o12Var.b;
            int i4 = o12Var.d;
            int i5 = o12Var.a;
            int i6 = i;
            db5Var.p(i6, i2, i2, i3, i4, vp1.i(i5, 1, i3, i2 * i5), chatAttachAlertPhotoLayout.x0(i, i2, chatAttachAlertPhotoLayout.h1));
            i = i6 + 1;
        }
    }

    @Override // ac2
    public final boolean H() {
        return false;
    }

    @Override // s50
    public final void H0() {
        ((FfmpegAudioRenderer) this.a).u();
    }

    @Override // ac2
    public final boolean H1(hc2 hc2Var, s8d s8dVar) {
        return false;
    }

    @Override // lna
    public final float I0() {
        ut5 ut5Var;
        ut5Var = ((e) ((gu0) this.a)).mSystemInsets;
        return c50.d(9.66f, xh0.h(ut5Var.b), 0);
    }

    @Override // gb6
    public final void J0(int i, int i2) {
        ((vb9) this.a).q(i, i2);
    }

    @Override // ac2
    public final boolean K() {
        return false;
    }

    @Override // jj1
    public final void K0(boolean z) {
        ((ywf) this.a).setLanguagePillHidden(z);
    }

    @Override // mp2
    public final void L(long j) {
        ((ro2) this.a).presentFragment(wu1.ra(j));
    }

    @Override // ac2
    public final mj8 L1() {
        return null;
    }

    @Override // ac2
    public final int M() {
        return 0;
    }

    @Override // ac2
    public final boolean N1(long j) {
        return false;
    }

    @Override // ac2
    public final int O(hc2 hc2Var) {
        return 0;
    }

    @Override // mb1
    public final String O0() {
        return null;
    }

    @Override // b99
    public final boolean O1() {
        return false;
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        ((f92) this.a).q0(f);
    }

    @Override // ac2
    public final boolean Q0(hc2 hc2Var, p1d p1dVar) {
        return false;
    }

    @Override // ac2
    public final fv1 R() {
        return null;
    }

    @Override // ac2
    public final boolean R1(z77 z77Var) {
        return true;
    }

    @Override // ac2
    public final String S0(hc2 hc2Var) {
        return null;
    }

    @Override // ab5
    public final void T() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        chatAttachAlertPhotoLayout.T0();
    }

    @Override // ac2
    public final boolean U(hc2 hc2Var, toc tocVar) {
        return false;
    }

    @Override // ac2
    public final boolean U1(hc2 hc2Var) {
        return false;
    }

    @Override // jj8
    public final TextureView V() {
        return null;
    }

    @Override // s50
    public final void V0(Exception exc) {
        log.e("DecoderAudioRenderer", "Audio sink error", exc);
        e17 e17Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new g50(e17Var, exc, (byte) 1));
        }
    }

    @Override // ab5
    public final float W1() {
        int topScrollOffset;
        topScrollOffset = ((ChatAttachAlertPhotoLayout) this.a).getTopScrollOffset();
        return topScrollOffset + r1.d1.c.m;
    }

    @Override // ac2
    public final boolean X() {
        return false;
    }

    @Override // ac2
    public final CharacterStyle Y(hc2 hc2Var) {
        return null;
    }

    @Override // khb
    public final List Z(long j) {
        return j >= 0 ? (List) this.a : Collections.EMPTY_LIST;
    }

    @Override // mb1
    public final boolean a0(String str, fb1 fb1Var) {
        return false;
    }

    @Override // ab5, eb5
    public final int b(View view) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return chatAttachAlertPhotoLayout.b1(view);
    }

    @Override // ac2
    public final boolean b0() {
        return false;
    }

    @Override // lna
    public final int b1() {
        ut5 ut5Var;
        ut5Var = ((e) ((gu0) this.a)).mSystemInsets;
        return ut5Var.d;
    }

    @Override // jj1
    public final View b2() {
        return (ywf) this.a;
    }

    @Override // ac2
    public final boolean c() {
        return false;
    }

    @Override // ab5
    public final void c1() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        n52 n52Var = chatAttachAlertPhotoLayout.T;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        s12 s12Var = chatAttachAlertPhotoLayout.d;
        chatAttachAlertPhotoLayout.c1 = (s12Var.m() || s12Var.o()) ? 4 : 3;
        ya9 fastScroll = n52Var.getFastScroll();
        if (fastScroll.getAlpha() > 0.0f) {
            chatAttachAlertPhotoLayout.f0(0.0f);
            chatAttachAlertPhotoLayout.J1.addListener(new w5((Object) this, (Object) fastScroll, (byte) 16));
        } else {
            fastScroll.setIsVisible(false);
        }
        chatAttachAlertPhotoLayout.g0();
        int childCount = n52Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = n52Var.getChildAt(i);
            if (childAt instanceof id8) {
                childAt.setClipToOutline(false);
            }
        }
        n52Var.invalidate();
        chatAttachAlertPhotoLayout.o();
    }

    @Override // t81
    public final void clear() {
        ((h81) this.a).p0();
    }

    @Override // mp2
    public final void close() {
        ((ro2) this.a).finishFragment();
    }

    @Override // s50
    public final void d(int i) {
        e17 e17Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new ze((Object) e17Var, i, (byte) 5));
        }
    }

    @Override // ac2
    public final boolean d2(int i) {
        return false;
    }

    @Override // khb
    public final int e(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // ab5
    public final int e2() {
        return ((ChatAttachAlertPhotoLayout) this.a).a1;
    }

    @Override // p23
    public final void f(Object obj) {
        e13 e13Var = (e13) obj;
        e13Var.getClass();
        xb1 xb1Var = (xb1) this.a;
        if (xb1Var.r() instanceof es7) {
            xb1Var.resumeWith(new oi9(e13Var));
        }
    }

    @Override // ab5
    public final void f1() {
        ((ChatAttachAlertPhotoLayout) this.a).T.P0(true);
    }

    @Override // s50
    public final void f2(long j, int i, long j2) {
        e17 e17Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new i50((Object) e17Var, i, j, j2, (byte) 0));
        }
    }

    @Override // ab5
    public final boolean g() {
        int topScrollOffset;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        rc9 N = chatAttachAlertPhotoLayout.T.N(0);
        if (N != null) {
            int top = N.a.getTop();
            topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
            if (top > topScrollOffset) {
                return true;
            }
        }
        return false;
    }

    @Override // gb6
    public final void g0(int i, int i2) {
        ((vb9) this.a).p(i, i2);
    }

    @Override // ac2
    public final boolean g1(hc2 hc2Var, p1d p1dVar, boolean z) {
        return false;
    }

    @Override // ac2
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        return false;
    }

    @Override // s50
    public final void h(boolean z) {
        e17 e17Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new yhf(e17Var, z, (byte) 3));
        }
    }

    @Override // ac2
    public final boolean h1() {
        return false;
    }

    @Override // ab5
    public final void h2(int i, boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        s12 s12Var = chatAttachAlertPhotoLayout.d;
        c62 c62Var = chatAttachAlertPhotoLayout.V;
        n52 n52Var = chatAttachAlertPhotoLayout.T;
        if (z) {
            int i2 = i - chatAttachAlertPhotoLayout.c1;
            SharedPreferences.Editor edit = gg7.g1().edit();
            if (i2 == 0) {
                edit.remove("attachGridColumnsChange");
            } else {
                edit.putInt("attachGridColumnsChange", i2);
            }
            edit.apply();
        }
        int childCount = n52Var.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = n52Var.getChildAt(i3);
            if ((childAt instanceof id8) && (childAt.getTag() instanceof Integer)) {
                c62Var.L((id8) childAt, ((Integer) childAt.getTag()).intValue());
            }
        }
        if (c62Var.b() > 30 && s12Var.V0) {
            chatAttachAlertPhotoLayout.f0(1.0f);
        }
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.l0();
        s12Var.q1(chatAttachAlertPhotoLayout, 0);
        chatAttachAlertPhotoLayout.h0();
        n52Var.invalidate();
        chatAttachAlertPhotoLayout.o();
        chatAttachAlertPhotoLayout.T0();
    }

    @Override // ac2, tl1
    public final boolean i() {
        return true;
    }

    @Override // ac2
    public final /* synthetic */ boolean i1(z77 z77Var) {
        return vp1.a(z77Var);
    }

    @Override // s50
    public final void j(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.a;
        ffmpegAudioRenderer.l0 = true;
        e17 e17Var = ffmpegAudioRenderer.N;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new uu((Object) e17Var, j, (byte) 2));
        }
    }

    @Override // ac2
    public final boolean j0(hc2 hc2Var, boolean z) {
        return false;
    }

    @Override // ac2
    public final boolean j1(hc2 hc2Var, int i) {
        return false;
    }

    @Override // ac2
    public final bte j2() {
        return null;
    }

    @Override // ia6
    public final void k1() {
        ((fe0) this.a).a.invalidate();
    }

    @Override // t81
    public final void l(a81 a81Var, k81 k81Var, boolean z) {
        HashSet hashSet;
        int i;
        h81 h81Var = (h81) this.a;
        if (a81Var == null) {
            if (k81Var != null) {
                h81Var.h0.i(k81Var);
                h81Var.Q.e();
                h81Var.E0();
                return;
            }
            return;
        }
        boolean z2 = false;
        if (h81Var.h0.j.size() > 0 || z) {
            l81 l81Var = h81Var.h0;
            HashSet hashSet2 = l81Var.j;
            HashSet hashSet3 = l81Var.l;
            long j = a81Var.a;
            SparseArray sparseArray = a81Var.d;
            if (hashSet3.contains(Long.valueOf(j))) {
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    ArrayList arrayList = ((b81) sparseArray.valueAt(i2)).b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        k81 k81Var2 = (k81) obj;
                        if (hashSet2.remove(k81Var2)) {
                            l81Var.k -= k81Var2.c;
                        }
                    }
                }
            } else {
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    ArrayList arrayList2 = ((b81) sparseArray.valueAt(i4)).b;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        k81 k81Var3 = (k81) obj2;
                        if (hashSet2.add(k81Var3)) {
                            l81Var.k += k81Var3.c;
                        }
                    }
                }
            }
            l81Var.c();
            h81Var.Q.e();
            h81Var.E0();
            return;
        }
        if (h81Var.K <= 0 || h81Var.getParentActivity() == null) {
            return;
        }
        a81Var.getClass();
        l81 l81Var2 = new l81(true);
        SparseArray sparseArray2 = a81Var.d;
        Object obj3 = sparseArray2.get(0);
        ArrayList arrayList3 = l81Var2.d;
        if (obj3 != null) {
            arrayList3.addAll(((b81) sparseArray2.get(0)).b);
        }
        if (sparseArray2.get(1) != null) {
            arrayList3.addAll(((b81) sparseArray2.get(1)).b);
        }
        Object obj4 = sparseArray2.get(2);
        ArrayList arrayList4 = l81Var2.e;
        if (obj4 != null) {
            arrayList4.addAll(((b81) sparseArray2.get(2)).b);
        }
        Object obj5 = sparseArray2.get(3);
        ArrayList arrayList5 = l81Var2.f;
        if (obj5 != null) {
            arrayList5.addAll(((b81) sparseArray2.get(3)).b);
        }
        Object obj6 = sparseArray2.get(4);
        ArrayList arrayList6 = l81Var2.g;
        if (obj6 != null) {
            arrayList6.addAll(((b81) sparseArray2.get(4)).b);
        }
        int i6 = 0;
        while (true) {
            int size3 = arrayList3.size();
            hashSet = l81Var2.j;
            if (i6 >= size3) {
                break;
            }
            hashSet.add((k81) arrayList3.get(i6));
            if (((k81) arrayList3.get(i6)).d == 0) {
                l81Var2.r += ((k81) arrayList3.get(i6)).c;
                i = i6;
            } else {
                i = i6;
                l81Var2.s += ((k81) arrayList3.get(i)).c;
            }
            i6 = i + 1;
        }
        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
            hashSet.add((k81) arrayList4.get(i7));
            l81Var2.t += ((k81) arrayList4.get(i7)).c;
        }
        for (int i8 = 0; i8 < arrayList5.size(); i8++) {
            hashSet.add((k81) arrayList5.get(i8));
            l81Var2.u += ((k81) arrayList5.get(i8)).c;
        }
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            hashSet.add((k81) arrayList6.get(i9));
            l81Var2.v += ((k81) arrayList6.get(i9)).c;
        }
        l81Var2.m = true;
        l81Var2.n = true;
        l81Var2.o = true;
        l81Var2.p = true;
        l81Var2.q = true;
        byte b2 = 14;
        Collections.sort(arrayList3, new wa(b2));
        Collections.sort(arrayList4, new wa(b2));
        Collections.sort(arrayList5, new wa(b2));
        Collections.sort(arrayList6, new wa(b2));
        Collections.sort(l81Var2.h, new wa(b2));
        xg3 xg3Var = new xg3(h81Var, a81Var, l81Var2, new e17(h81Var, a81Var, z2, (byte) 11));
        h81Var.d0 = xg3Var;
        h81Var.showDialog(xg3Var);
    }

    @Override // ab5
    public final void l0() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.o();
    }

    @Override // s50
    public final void l1() {
        ((FfmpegAudioRenderer) this.a).e0 = true;
    }

    public final float l2(ek4 ek4Var, ek4 ek4Var2) {
        int i = (int) ek4Var.a;
        int i2 = (int) ek4Var.b;
        int i3 = (int) ek4Var2.a;
        int i4 = (int) ek4Var2.b;
        float q2 = q2(i, i2, i3, i4);
        float q22 = q2((int) ek4Var2.a, i4, (int) ek4Var.a, i2);
        return Float.isNaN(q2) ? q22 / 7.0f : Float.isNaN(q22) ? q2 / 7.0f : (q2 + q22) / 14.0f;
    }

    @Override // ac2
    public final void m() {
        a.t();
        boolean z = n21.a;
        a.q();
        j4h.u(((tg1) this.a).n.getParentActivity(), n21.g);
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
    public final uk m2(float f, float f2, int i, int i2) {
        float f3;
        char c2;
        int i3;
        int i4;
        int i5;
        il0 il0Var;
        int i6;
        int i7;
        int i8;
        int i9;
        float f4;
        il0 il0Var2;
        uk ukVar;
        int i10 = (int) (f2 * f);
        int i11 = 0;
        int max = Math.max(0, i - i10);
        il0 il0Var3 = (il0) this.a;
        int i12 = il0Var3.a;
        int i13 = il0Var3.b;
        boolean z = true;
        int min = Math.min(i12 - 1, i + i10) - max;
        float f5 = 3.0f;
        float f6 = f * 3.0f;
        if (min < f6) {
            throw fs7.a();
        }
        int max2 = Math.max(0, i2 - i10);
        int min2 = Math.min(i13 - 1, i2 + i10) - max2;
        if (min2 < f6) {
            throw fs7.a();
        }
        char c3 = 5;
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
            int c4 = il0Var3.c(max, i18, i11);
            if (c4 >= i15) {
                i3 = min2;
                i4 = max;
                i5 = i11;
                il0Var = il0Var3;
                f3 = f5;
            } else {
                f3 = f5;
                int i19 = -1;
                int c5 = il0Var3.c(c4, i18, -1);
                if (c5 >= i15) {
                    i3 = min2;
                    i4 = max;
                    i5 = i11;
                    il0Var = il0Var3;
                } else {
                    c2 = c3;
                    int min3 = Math.min(il0Var3.c(c5, i18, i11), i15);
                    iArr2[i11] = min3 - c5;
                    while (min3 < i15) {
                        int min4 = Math.min(il0Var3.c(min3, i18, i19), i15);
                        iArr2[z2 ? 1 : 0] = min4 - min3;
                        if (min4 >= i15) {
                            break;
                        }
                        min3 = Math.min(il0Var3.c(min4, i18, i11), i15);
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
                                while (i26 >= 0 && il0Var3.b(i24, i26)) {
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
                                    while (i28 >= 0 && !il0Var3.b(i24, i28)) {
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
                                        while (i31 < i13 && il0Var3.b(i24, i31)) {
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
                                            while (i31 < i13 && !il0Var3.b(i24, i31)) {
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
                                                    il0Var2 = il0Var3;
                                                } else {
                                                    float f9 = ((iArr2[i6] + iArr2[z2 ? 1 : 0]) + iArr2[2]) / f3;
                                                    int size = arrayList.size();
                                                    int i36 = i6;
                                                    while (i36 < size) {
                                                        Object obj = arrayList.get(i36);
                                                        i36++;
                                                        uk ukVar2 = (uk) obj;
                                                        il0Var2 = il0Var3;
                                                        float f10 = ukVar2.c;
                                                        float f11 = ukVar2.a;
                                                        float f12 = ukVar2.b;
                                                        if (Math.abs(f4 - f12) <= f9 && Math.abs(f8 - f11) <= f9) {
                                                            float abs = Math.abs(f9 - f10);
                                                            if (abs <= 1.0f || abs <= f10) {
                                                                ukVar = new uk((f11 + f8) / 2.0f, (f12 + f4) / 2.0f, (ukVar2.c + f9) / 2.0f);
                                                                break;
                                                            }
                                                        }
                                                        il0Var3 = il0Var2;
                                                    }
                                                    il0Var2 = il0Var3;
                                                    arrayList.add(new uk(f8, f4, f9));
                                                }
                                                ukVar = null;
                                                if (ukVar != null) {
                                                    return ukVar;
                                                }
                                            }
                                        }
                                        f4 = Float.NaN;
                                        if (Float.isNaN(f4)) {
                                        }
                                        ukVar = null;
                                        if (ukVar != null) {
                                        }
                                    }
                                }
                                i9 = max;
                                f4 = Float.NaN;
                                if (Float.isNaN(f4)) {
                                }
                                ukVar = null;
                                if (ukVar != null) {
                                }
                            } else {
                                if (Math.abs(f - iArr2[i20]) >= f7) {
                                    i7 = min2;
                                    i9 = max;
                                    i6 = i11;
                                    il0Var2 = il0Var3;
                                    break;
                                }
                                i20++;
                            }
                        }
                    }
                    i3 = min2;
                    i4 = max;
                    i5 = i11;
                    il0Var = il0Var3;
                    i17++;
                    z = z2 ? 1 : 0;
                    f5 = f3;
                    c3 = c2;
                    il0Var3 = il0Var;
                    i11 = i5;
                    min2 = i3;
                    max = i4;
                    i14 = 3;
                }
            }
            c2 = c3;
            i17++;
            z = z2 ? 1 : 0;
            f5 = f3;
            c3 = c2;
            il0Var3 = il0Var;
            i11 = i5;
            min2 = i3;
            max = i4;
            i14 = 3;
        }
        int i37 = i11;
        if (arrayList.isEmpty()) {
            throw fs7.a();
        }
        return (uk) arrayList.get(i37);
    }

    @Override // ab5
    public final Object n(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
        int size = arrayList.size();
        if (i < size) {
            return arrayList.get(i);
        }
        int i2 = i - size;
        wv4 wv4Var = ((ChatAttachAlertPhotoLayout) this.a).o1;
        if (wv4Var == null) {
            return null;
        }
        zv4[] zv4VarArr = wv4Var.e;
        if (i2 < zv4VarArr.length) {
            return zv4VarArr[i2];
        }
        return null;
    }

    @Override // ab5
    public final void n0(float f, float f2, int i, int i2) {
        int i3;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        c62 c62Var = chatAttachAlertPhotoLayout.V;
        c62Var.b();
        int i4 = chatAttachAlertPhotoLayout.a1;
        boolean z = c62Var.f;
        chatAttachAlertPhotoLayout.a1 = i;
        c62Var.b();
        boolean z2 = c62Var.f;
        o12 o12Var = chatAttachAlertPhotoLayout.b1;
        o12Var.b(chatAttachAlertPhotoLayout.g1, pm.M(2.0f), i, chatAttachAlertPhotoLayout.s0(i));
        chatAttachAlertPhotoLayout.Z0 = o12Var.c;
        o22 o22Var = chatAttachAlertPhotoLayout.U;
        o22Var.x1(i);
        int i5 = o12Var.d;
        int i6 = o12Var.e;
        n52 n52Var = chatAttachAlertPhotoLayout.T;
        if (n52Var.getPaddingLeft() != i5 || n52Var.getPaddingRight() != i6) {
            n52Var.setPadding(i5, n52Var.getPaddingTop(), i6, n52Var.getPaddingBottom());
        }
        if (i4 != i) {
            if (z) {
                if (z2) {
                    c62Var.j(i4, i);
                } else {
                    c62Var.s(i4);
                }
            } else if (z2) {
                c62Var.i(i);
            }
        }
        int x0 = chatAttachAlertPhotoLayout.x0(i, chatAttachAlertPhotoLayout.Z0, chatAttachAlertPhotoLayout.h1);
        if (x0 != chatAttachAlertPhotoLayout.b0) {
            chatAttachAlertPhotoLayout.b0 = x0;
            c62Var.g(c62Var.b() - 1);
        }
        boolean z3 = c62Var.e;
        if (i2 >= 0) {
            i3 = (z3 ? 1 : 0) + (chatAttachAlertPhotoLayout.E1 ? 1 : 0) + i2;
        } else if (i2 <= -3) {
            i3 = (z3 ? 1 : 0) + ((-3) - i2);
        } else {
            f2 = f - chatAttachAlertPhotoLayout.d1.c.m;
            i3 = 0;
        }
        if (i3 > 0 && z2 && i3 >= i) {
            i3++;
        }
        o22Var.g1(i3, Math.round(f2) - n52Var.getPaddingTop());
    }

    public final void n2(long j) {
        dc3 dc3Var = (dc3) this.a;
        c94 c94Var = dc3Var.o;
        a7i.f(j >= 0 || j == -9223372036854775807L);
        c94Var.b = j;
        v9f v9fVar = dc3Var.q;
        v9fVar.getClass();
        v9fVar.e();
        v9fVar.i.d(null, 4, 0, 0).b();
    }

    @Override // b99
    public final void o0(View view, p99 p99Var, boolean z, boolean z2) {
        ie2 ie2Var = (ie2) this.a;
        ie2Var.a.Hb(null, ie2Var.e, ie2Var.b, view, 0.0f, 0.0f, p99Var, false, z, z2, false);
        pm.h3(new p92(this, (byte) 4));
    }

    public final void o2(n39 n39Var, Thread thread, Throwable th) {
        fz2 fz2Var = (fz2) this.a;
        synchronized (fz2Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            brh.a();
            try {
                try {
                    dkf.a(((p03) fz2Var.e.b).b(new dz2(fz2Var, System.currentTimeMillis(), th, thread, n39Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e);
            }
        }
    }

    @Override // p23
    public final void onResult(Object obj) {
        m13 m13Var = (m13) obj;
        m13Var.getClass();
        xb1 xb1Var = (xb1) this.a;
        if (xb1Var.r() instanceof es7) {
            xb1Var.resumeWith(m13Var);
        }
    }

    @Override // jj8
    public final void p(z77 z77Var) {
        k kVar = ((l) this.a).y0[0];
        if (kVar != null) {
            kVar.b.P0(true);
        }
    }

    @Override // b99
    public final boolean p0() {
        return true;
    }

    public final float p2(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        dig digVar;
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
                digVar = this;
            } else {
                i12 = 0;
                digVar = this;
                i13 = abs;
            }
            if (i12 == ((il0) digVar.a).b(i10, i11)) {
                if (i22 == 2) {
                    return n3i.b(i20, i21, i5, i6);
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
            return n3i.b(i19, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override // ac2
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        return false;
    }

    public final float q2(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        il0 il0Var = (il0) this.a;
        float p2 = p2(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = il0Var.a;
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
            int i10 = il0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (p2(i, i2, (int) (((i5 - i) * f2) + i), i6) + p2) - 1.0f;
    }

    @Override // ia6
    public final boolean r() {
        return false;
    }

    @Override // ac2
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        j4h.u(hc2Var.getContext(), str);
    }

    public final synchronized void s2() {
        q7b q7bVar = (q7b) this.a;
        ReentrantLock reentrantLock = q7bVar.a;
        reentrantLock.lock();
        try {
            q7bVar.b.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // ab5
    public final boolean t0(float f) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        n52 n52Var = chatAttachAlertPhotoLayout.T;
        if (!chatAttachAlertPhotoLayout.K0 || chatAttachAlertPhotoLayout.k1 || chatAttachAlertPhotoLayout.o1 == null || chatAttachAlertPhotoLayout.g1 <= 0 || chatAttachAlertPhotoLayout.q0 || chatAttachAlertPhotoLayout.s0 || chatAttachAlertPhotoLayout.f0) {
            return false;
        }
        s12 s12Var = chatAttachAlertPhotoLayout.d;
        return (s12Var.Q || s12Var.K1 != chatAttachAlertPhotoLayout || s12Var.L1 != null || n52Var.getTranslationY() != 0.0f || n52Var.getFastScroll().n || n52Var.getFastScroll().p0 || PhotoViewer.q0().W0()) ? false : true;
    }

    @Override // ac2
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
        return false;
    }

    @Override // ac2
    public final String u(long j) {
        return null;
    }

    @Override // ia6
    public final boolean v(float f) {
        return false;
    }

    @Override // jj1
    public final void v1(RectF rectF) {
        rectF.set(((ywf) this.a).W);
    }

    @Override // ac2
    public final boolean w0(hc2 hc2Var) {
        return false;
    }

    @Override // lna
    public final void x(boolean z) {
        zn0 zn0Var = ((gu0) this.a).s;
        if (zn0Var != null) {
            zn0Var.a(z, true);
        }
    }

    @Override // ac2
    public final int x0() {
        return 0;
    }

    @Override // ab5
    public final int x1(Object obj) {
        if (!(obj instanceof zv4)) {
            int indexOf = ChatAttachAlertPhotoLayout.U1.indexOf(obj);
            return indexOf >= 0 ? indexOf : TLObject.FLAG_31;
        }
        wv4 wv4Var = ((ChatAttachAlertPhotoLayout) this.a).o1;
        if (wv4Var == null) {
            return TLObject.FLAG_31;
        }
        zv4 zv4Var = (zv4) obj;
        zv4[] zv4VarArr = wv4Var.e;
        for (int i = 0; i < zv4VarArr.length; i++) {
            zv4 zv4Var2 = zv4VarArr[i];
            if (zv4Var2 == zv4Var || zv4Var2.d(zv4Var)) {
                return ChatAttachAlertPhotoLayout.U1.size() + i;
            }
        }
        return TLObject.FLAG_31;
    }

    @Override // khb
    public final int y0() {
        return 1;
    }

    @Override // ac2
    public final boolean y1() {
        return false;
    }

    @Override // gb6
    public final void z(int i, int i2) {
        ((vb9) this.a).j(i, i2);
    }

    @Override // j43
    public final void z0() {
        ((z33) this.a).e.invalidate();
    }

    @Override // s50
    public final void z1(ojh ojhVar) {
        e17 e17Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new j50(e17Var, ojhVar, (byte) 0));
        }
    }

    @Override // ac2
    public final void E1() {
    }

    @Override // s50
    public final void I() {
    }

    @Override // s50
    public final void V1() {
    }

    @Override // ac2
    public final void W0() {
    }

    @Override // j43
    public final void Y1() {
    }

    @Override // ac2
    public final void Z1() {
    }

    @Override // ia6
    public final void a() {
    }

    @Override // t81
    public final void dismiss() {
    }

    @Override // ac2
    public final void i2() {
    }

    @Override // mb1
    public final void onDismiss() {
    }

    @Override // b99
    public final void p1() {
    }

    @Override // ac2
    public final void s() {
    }

    @Override // ac2
    public final void s0() {
    }

    @Override // ia6
    public final void y() {
    }

    @Override // ac2
    public final void A(hc2 hc2Var) {
    }

    @Override // ac2
    public final void D(hc2 hc2Var) {
    }

    @Override // mb1
    public final void D1(sl7 sl7Var) {
    }

    @Override // ac2
    public final void F0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void J1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void K1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void N(hc2 hc2Var) {
    }

    @Override // ac2
    public final void N0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void P(hc2 hc2Var) {
    }

    @Override // ac2
    public final void P1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void S(z77 z77Var) {
    }

    @Override // j43
    public final void S1(boolean z) {
    }

    @Override // j43
    public final void T0(boolean z) {
    }

    @Override // ac2
    public final void U0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void W(int i) {
    }

    @Override // ac2
    public final void X0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void Y0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void Z0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void a2(hc2 hc2Var) {
    }

    @Override // ac2
    public final void d0(z77 z77Var) {
    }

    @Override // ac2
    public final void e0(String str) {
    }

    @Override // ac2
    public final void e1(hc2 hc2Var) {
    }

    @Override // jj8
    public final void h0(z77 z77Var) {
    }

    @Override // ac2
    public final void i0(hc2 hc2Var) {
    }

    @Override // ia6
    public final void k(boolean z) {
    }

    @Override // ac2
    public final void k2(hc2 hc2Var) {
    }

    @Override // ac2
    public final void n1(w77 w77Var) {
    }

    @Override // ac2
    public final void q(hc2 hc2Var) {
    }

    @Override // ac2
    public final void w1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
    }

    @Override // ac2
    public final void E0(hc2 hc2Var, boolean z) {
    }

    @Override // ac2
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ac2
    public final void M1(String str, String str2) {
    }

    @Override // ac2
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // ac2
    public final void f0(hc2 hc2Var, int i) {
    }

    @Override // ac2
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ac2
    public final void m1(hc2 hc2Var, boolean z) {
    }

    @Override // ac2
    public final void q1(hc2 hc2Var, int i) {
    }

    @Override // ac2
    public final void t(hc2 hc2Var, gfc gfcVar) {
    }

    @Override // ac2
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
    }

    @Override // ac2
    public final void v0(hc2 hc2Var, long j) {
    }

    @Override // ac2
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // ac2
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    @Override // ac2
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // ac2
    public final void P0(hc2 hc2Var, float f, float f2) {
    }

    @Override // ac2
    public final void X1(hc2 hc2Var, float f, float f2) {
    }

    @Override // ac2
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override // ac2
    public final void d1(hc2 hc2Var, float f, float f2) {
    }

    @Override // ac2
    public final void m0(hc2 hc2Var, int i, int i2) {
    }

    @Override // ac2
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override // ac2
    public final void w(hc2 hc2Var, float f, float f2) {
    }

    public dig(jo5 jo5Var) {
        z6i.h(jo5Var);
        this.a = jo5Var;
    }

    public dig(Context context) {
        String e;
        q7b a = q7b.a(context);
        this.a = a;
        a.b();
        String e2 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e2) || (e = a.e(q7b.f("googleSignInOptions", e2))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e);
        } catch (JSONException unused) {
        }
    }

    public dig(boolean z) {
        this.a = new AtomicBoolean(z);
    }

    public /* synthetic */ dig(Object obj) {
        this.a = obj;
    }

    @Override // ac2
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
    }

    @Override // ac2
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f, float f2) {
    }

    @Override // ac2
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    @Override // ac2
    public final void r0(hc2 hc2Var, float f, float f2, boolean z) {
    }

    @Override // ac2
    public final void G(hc2 hc2Var, int i, float f, float f2, boolean z) {
    }

    @Override // ac2
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // ac2
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f, float f2) {
    }

    @Override // ac2
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f, float f2, boolean z) {
    }

    @Override // b99
    public final void o1(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }

    @Override // ac2
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
