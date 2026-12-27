// default package

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class rl2 implements rra, uh5, yh5, qm0, ds7, ot2, SuccessContinuation, g95, ia1, l04, xd8 {
    public static volatile rl2 d;
    public static final int[] e = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final vt7 f = new vt7();
    public static final Object h = new Object();
    public static int n;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public rl2(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                break;
            case 7:
                this.b = ByteBuffer.allocateDirect(500);
                break;
            case 22:
                this.b = EGL14.EGL_NO_CONTEXT;
                this.c = new ArrayList();
                break;
            case 25:
                int i = d16.c;
                this.c = new u4b(-2);
                this.b = new p06(4);
                break;
            case 27:
                this.b = new HashMap();
                this.c = xo2.b;
                break;
            default:
                gg1 c = gg1.c(a.b);
                tz1 tz1Var = new tz1((byte) 15);
                c.getClass();
                t2h.e("Must be called from the main thread.");
                qra qraVar = c.c;
                qraVar.getClass();
                try {
                    zkf zkfVar = qraVar.a;
                    hgf hgfVar = new hgf(tz1Var);
                    Parcel R = zkfVar.R();
                    sqf.d(R, hgfVar);
                    zkfVar.V(R, 4);
                } catch (RemoteException e2) {
                    qra.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", zkf.class.getSimpleName());
                }
                this.b = new fa7((byte) 27);
                qra b2 = c.b();
                this.c = b2;
                b2.a(this);
                e0(b2.c());
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055 A[ADDED_TO_REGION, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean J(int i, int i2, CharSequence charSequence) {
        char charAt;
        char charAt2 = charSequence.charAt(i2);
        int F = g09.F(i);
        if (F != 0) {
            if (F == 1) {
                return charAt2 == 241 || charAt2 == 242 || charAt2 == 243 || charAt2 == 244 || " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u007fÿ".indexOf(charAt2) >= 0;
            }
            if (F == 2) {
                if (charAt2 != 241) {
                    int i3 = i2 + 1;
                    return i3 < charSequence.length() && charAt2 >= '0' && charAt2 <= '9' && (charAt = charSequence.charAt(i3)) >= '0' && charAt <= '9';
                }
            }
        }
        if (charAt2 == 241 || charAt2 == 242 || charAt2 == 243 || charAt2 == 244 || " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001fÿ".indexOf(charAt2) >= 0) {
        }
    }

    public static xo2 P(xo2 xo2Var, List list) {
        xo2Var.getClass();
        Map map = xo2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new xo2(hashMap);
    }

    public static rl2 R() {
        rl2 rl2Var;
        rl2 rl2Var2 = d;
        if (rl2Var2 != null) {
            return rl2Var2;
        }
        synchronized (rl2.class) {
            rl2Var = d;
            if (rl2Var == null) {
                rl2Var = new rl2((byte) 0);
                d = rl2Var;
            }
        }
        return rl2Var;
    }

    public static void a(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(he3.a[i]);
        if (i2 != 0) {
            iArr2[0] = (iArr2[0] + 1) % q28.n1;
        }
        iArr[0] = ((i * iArr2[0]) + iArr[0]) % q28.n1;
    }

    @Override // uh5
    public final void A() {
        ((yt0) this.c).c.P0(true);
    }

    @Override // ot2
    public final void B(long j) {
        ((e) this.b).presentFragment(qx1.ra(j));
        ((ht2) this.c).dismiss();
    }

    @Override // rra
    public final void C(kqa kqaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((kg1) kqaVar).a() + " " + str);
    }

    @Override // rra
    public final void D(kqa kqaVar, String str) {
        kg1 kg1Var = (kg1) kqaVar;
        Log.d("CAST_SESSION", "onSessionStarted " + kg1Var.a() + " " + str);
        e0(kg1Var);
    }

    @Override // uh5
    public final int E(Object obj) {
        aob aobVar;
        tt0 tt0Var = ((yt0) this.c).n;
        int indexOf = tt0Var.d.indexOf(obj);
        if (indexOf >= 0) {
            return indexOf;
        }
        if (!(obj instanceof hh7) || (aobVar = tt0Var.e) == null) {
            return TLObject.FLAG_31;
        }
        hh7 hh7Var = (hh7) obj;
        ArrayList arrayList = aobVar.i;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            hh7 hh7Var2 = (hh7) arrayList.get(i);
            if (hh7Var2 == hh7Var || hh7Var2.i1() == hh7Var.i1()) {
                return tt0Var.d.size() + i;
            }
        }
        return TLObject.FLAG_31;
    }

    @Override // g95
    public final EGLSurface F(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return qkf.i(eGLContext, eGLDisplay);
    }

    @Override // uh5
    public final void G(xh5 xh5Var) {
        o42 o42Var = (o42) this.b;
        yt0 yt0Var = (yt0) this.c;
        int b = yt0Var.n.b();
        st0 st0Var = yt0Var.c;
        int paddingBottom = st0Var.getPaddingBottom();
        xh5Var.j = false;
        xh5Var.k = false;
        xh5Var.l = b;
        xh5Var.m = 0;
        xh5Var.n = paddingBottom;
        int width = st0Var.getWidth();
        for (int i : (int[]) xh5Var.c.clone()) {
            o42Var.b(width, an.M(2.0f), i, an.M(2.0f));
            int i2 = o42Var.c;
            int i3 = o42Var.b;
            int i4 = o42Var.d;
            int i5 = o42Var.a;
            xh5Var.p(i, i2, (int) (i2 * 1.25f), i3, i4, wr1.i(i5, 1, i3, i2 * i5), 0);
        }
    }

    @Override // g95
    public final void H(EGLDisplay eGLDisplay) {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            qkf.k((EGLContext) arrayList.get(i), eGLDisplay);
        }
        EGL14.eglReleaseThread();
        qkf.c("Error releasing thread");
        EGL14.eglTerminate(eGLDisplay);
        qkf.c("Error terminating display");
    }

    @Override // uh5
    public final float I() {
        return ((yt0) this.c).c.getPaddingTop();
    }

    @Override // uh5
    public final int K() {
        return ((yt0) this.c).d.J;
    }

    public final void L(int i, int i2, CharSequence charSequence) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        String str;
        int i9 = i2 + 1;
        boolean z = i9 >= charSequence.length();
        int[] iArr = {1, 2};
        int i10 = 0;
        int i11 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i12 = 5;
        for (int i13 = 1; i10 <= i13; i13 = 1) {
            if (J(iArr[i10], i2, charSequence)) {
                int i14 = iArr[i10];
                if (i != i14) {
                    i5 = i9;
                    if (i14 == i13) {
                        i6 = 4;
                        str = "A";
                    } else if (i14 == 2) {
                        i6 = 4;
                        str = "B";
                    } else if (i14 != 3) {
                        i6 = 4;
                        if (i14 != 4) {
                            throw null;
                        }
                        str = "NONE";
                    } else {
                        i6 = 4;
                        str = "C";
                    }
                    if (str.equals("A")) {
                        i8 = 1;
                    } else if (str.equals("B")) {
                        i8 = 2;
                    } else if (str.equals("C")) {
                        i8 = 3;
                    } else if (str.equals("SHIFT")) {
                        i8 = i6;
                    } else if (str.equals("NONE")) {
                        i8 = 5;
                    } else {
                        no6.j("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
                        i8 = 0;
                    }
                    i7 = 2;
                } else {
                    i5 = i9;
                    i6 = 4;
                    i7 = 1;
                    i8 = 5;
                }
                if (!z) {
                    i7 += ((int[][]) this.b)[g09.F(iArr[i10])][i5];
                }
                if (i7 < i11) {
                    i11 = i7;
                    i12 = i8;
                }
                if (i == iArr[(i10 + 1) % 2]) {
                    int i15 = !z ? ((int[][]) this.b)[g09.F(i)][i5] + 2 : 2;
                    if (i15 < i11) {
                        i11 = i15;
                        i12 = i6;
                    }
                }
            } else {
                i5 = i9;
            }
            i10++;
            i9 = i5;
        }
        if (J(3, i2, charSequence)) {
            if (i != 3) {
                i4 = 3;
                i3 = 2;
            } else {
                i3 = 1;
                i4 = 5;
            }
            int i16 = i2 + (charSequence.charAt(i2) == 241 ? 1 : 2);
            if (i16 < charSequence.length()) {
                i3 += ((int[][]) this.b)[2][i16];
            }
            if (i3 < i11) {
                i11 = i3;
                i12 = i4;
            }
        }
        if (i11 == Integer.MAX_VALUE) {
            ns7.i(charSequence.charAt(i2), "Bad character in input: ASCII value=");
        } else {
            ((int[][]) this.b)[g09.F(i)][i2] = i11;
            ((int[][]) this.c)[g09.F(i)][i2] = i12;
        }
    }

    @Override // qm0
    public final vk6 M(f67 f67Var) {
        Uri uri;
        byte[] bArr;
        fa7 fa7Var = (fa7) this.c;
        if (fa7Var != null && (((uri = (Uri) fa7Var.c) != null && uri.equals(f67Var.n)) || ((bArr = (byte[]) fa7Var.b) != null && Arrays.equals(bArr, f67Var.k)))) {
            vk6 vk6Var = (vk6) ((fa7) this.c).d;
            vk6Var.getClass();
            return vk6Var;
        }
        vk6 M = ((qm0) this.b).M(f67Var);
        if (M == null) {
            return null;
        }
        this.c = new fa7(f67Var, M);
        return M;
    }

    @Override // uh5
    public final void N(int i, boolean z) {
        yt0 yt0Var = (yt0) this.c;
        st0 st0Var = yt0Var.c;
        if (z) {
            uxa uxaVar = yt0Var.J;
            yt0Var.b = i;
            uxaVar.H = i;
            pwa.G(i);
        }
        st0Var.K1();
        an.a4(st0Var);
        yt0Var.b();
        st0Var.invalidate();
    }

    public final boolean O(int i) {
        return ((zs4) this.b).a.get(i);
    }

    public final void Q() {
        z72 z72Var = (z72) this.c;
        if (z72Var.Y0 == this.b) {
            z72Var.Y0 = null;
            z72Var.X0 = false;
        }
    }

    @Override // qm0
    public final vk6 S(byte[] bArr) {
        byte[] bArr2;
        fa7 fa7Var = (fa7) this.c;
        if (fa7Var == null || (bArr2 = (byte[]) fa7Var.b) == null || !Arrays.equals(bArr2, bArr)) {
            vk6 S = ((qm0) this.b).S(bArr);
            this.c = new fa7(bArr, S);
            return S;
        }
        vk6 vk6Var = (vk6) ((fa7) this.c).d;
        vk6Var.getClass();
        return vk6Var;
    }

    @Override // ot2
    public final void T() {
        ht2 ht2Var = (ht2) this.c;
        ht2Var.u1.d.j3.O(true);
        ht2Var.t1.d.j3.O(true);
    }

    public final KeyListener U(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        if (keyListener instanceof m44) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new m44(keyListener);
    }

    public final boolean V() {
        return ((ql2) ((fa7) this.b).d) != null;
    }

    public void W(AttributeSet attributeSet, int i) {
        switch (this.a) {
            case 1:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
                sg8 T = sg8.T(absSeekBar.getContext(), attributeSet, e, i);
                Drawable L = T.L(0);
                if (L != null) {
                    if (L instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) L;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable d0 = d0(animationDrawable.getFrame(i2), true);
                            d0.setLevel(10000);
                            animationDrawable2.addFrame(d0, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(10000);
                        L = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(L);
                }
                Drawable L2 = T.L(1);
                if (L2 != null) {
                    absSeekBar.setProgressDrawable(d0(L2, false));
                }
                T.X();
                return;
            default:
                TypedArray obtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, li9.i, i, 0);
                try {
                    boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
                    obtainStyledAttributes.recycle();
                    b0(z);
                    return;
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public final j44 X(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        gk3 gk3Var = (gk3) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            ea7 ea7Var = (ea7) gk3Var.b;
            if (!(inputConnection instanceof j44)) {
                inputConnection = new j44((EditText) ea7Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (j44) inputConnection2;
    }

    @Override // xd8
    public final Object X0(Uri uri, hc3 hc3Var) {
        so4 so4Var = (so4) ((xd8) this.b).X0(uri, hc3Var);
        List list = (List) this.c;
        return (list == null || list.isEmpty()) ? so4Var : (so4) so4Var.a(list);
    }

    public final void Y(xo2 xo2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() != null) {
                mvd.f();
                return;
            } else {
                List list = (List) entry.getValue();
                if (!P(xo2Var, list).equals(P((xo2) this.c, list))) {
                    throw null;
                }
            }
        }
        this.c = xo2Var;
    }

    public final void Z(long j, byte[] bArr) {
        char c;
        long j2;
        int i = q28.t2;
        k50 k50Var = (k50) this.c;
        if (k50Var.h) {
            k50Var.h = false;
            k50Var.b.i();
            return;
        }
        y50 y50Var = k50Var.b;
        y50Var.getClass();
        y50.s();
        v50 v50Var = y50Var.z;
        x47 x47Var = null;
        File file = (y50Var.G != 5 || v50Var == null) ? null : v50Var.b;
        q07 q07Var = (q07) this.b;
        if (file == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Preview file is unavailable");
            MediaController mediaController = q07Var.a;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            lk4.e("AudioRecorderV2 failed", illegalStateException);
            q28.f(mediaController.j1).k(q28.o2, Integer.valueOf(mediaController.i1));
            mediaController.s(false);
            return;
        }
        MediaController mediaController2 = q07Var.a;
        mediaController2.k1 = file;
        mediaController2.l1 = j;
        mediaController2.E0(file, j, bArr);
        x47 x47Var2 = mediaController2.F1;
        mediaController2.F1 = null;
        q28.f(mediaController2.j1).k(q28.q2, new Object[0]);
        int i2 = mediaController2.j1;
        if (x47Var2 != null) {
            q28.f(i2).k(i, Integer.valueOf(mediaController2.i1), mediaController2.h1, file.getAbsolutePath(), Boolean.TRUE, Float.valueOf(x47Var2.d), Float.valueOf(x47Var2.e));
        } else {
            c57 e0 = c57.e0(i2);
            long j3 = mediaController2.m1;
            long j4 = mediaController2.n1;
            String absolutePath = file.getAbsolutePath();
            boolean z = mediaController2.D1;
            if (mediaController2.h1 == null) {
                c = 2;
                j2 = j3;
            } else {
                x47Var = new x47();
                x47Var.a = absolutePath;
                c = 2;
                j2 = j3;
                x47Var.b = mediaController2.l1;
                x47Var.c = z;
                x47Var.d = 0.0f;
                x47Var.e = 1.0f;
            }
            e0.F1(j2, j4, x47Var);
            q28 f2 = q28.f(mediaController2.j1);
            Integer valueOf = Integer.valueOf(mediaController2.i1);
            TLRPC.TL_document tL_document = mediaController2.h1;
            String absolutePath2 = file.getAbsolutePath();
            Object[] objArr = new Object[3];
            objArr[0] = valueOf;
            objArr[1] = tL_document;
            objArr[c] = absolutePath2;
            f2.k(i, objArr);
        }
        if (x47Var2 == null) {
            mediaController2.W(false);
            MediaController.h0(false);
        }
    }

    public final void a0(wl2 wl2Var) {
        tl2 tl2Var;
        wl2 wl2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        fa7 fa7Var = (fa7) this.b;
        wl2 wl2Var3 = (wl2) fa7Var.c;
        if (fq.w()) {
            if (wl2Var3 != null) {
                ArrayList arrayList = wl2Var3.a;
                if (wl2Var != null && arrayList.size() == wl2Var.a.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        vl2 a = wl2Var3.a(i);
                        vl2 a2 = wl2Var.a(i);
                        if (a == null) {
                            if (a2 == null) {
                            }
                        } else if (a2 != null && Objects.equals(a.a, a2.a) && Objects.equals(a.b, a2.b) && Objects.equals(a.c, a2.c) && a.d.equals(a2.d) && a.e == a2.e && a.f == a2.f) {
                        }
                    }
                    return;
                }
            } else if (wl2Var == null) {
                return;
            }
        }
        if (((ql2) fa7Var.d) != null && wl2Var != null) {
            fa7Var.j(wl2Var);
        }
        if (((ql2) fa7Var.d) != null && (wl2Var2 = (wl2) fa7Var.c) != null) {
            fa7Var.m0(wl2Var2);
        }
        if (wl2Var != null && wl2Var.a.size() > 0 && !wl2Var.a(0).a.startsWith("audio/") && (tl2Var = (tl2) fa7Var.b) != null) {
            tl2Var.k(null, null);
        }
        ql2 ql2Var = (ql2) fa7Var.d;
        if (ql2Var != null && wl2Var != null) {
            ql2Var.d = wl2Var;
            ql2Var.g = 0;
            ql2Var.h = 0;
            ql2Var.p();
        }
        fa7Var.c = wl2Var;
    }

    @Override // g95
    public final EGLContext b(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext h2 = qkf.h((EGLContext) this.b, eGLDisplay, i, iArr);
        ((ArrayList) this.c).add(h2);
        return h2;
    }

    public final void b0(boolean z) {
        x54 x54Var = (x54) ((ea7) ((gk3) this.c).b).c;
        if (x54Var.c != z) {
            if (x54Var.b != null) {
                e44 a = e44.a();
                w54 w54Var = x54Var.b;
                a.getClass();
                b3h.a(w54Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(w54Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            x54Var.c = z;
            if (z) {
                x54.a(x54Var.a, e44.a().b());
            }
        }
    }

    @Override // uh5
    public final int c(View view) {
        if (!(view instanceof w0b) || !(view.getLayoutParams() instanceof co9)) {
            return TLObject.FLAG_31;
        }
        ((yt0) this.c).c.getClass();
        int U = RecyclerView.U(view);
        return U != -1 ? U : TLObject.FLAG_31;
    }

    public final void c0(x49 x49Var) {
        this.b = x49Var;
        if (x49Var.a() != null) {
            x49Var.a().getClass();
            String str = x49Var.a().d;
            if (str != null) {
                this.c = str;
            }
        }
    }

    @Override // ot2
    public final void close() {
        ((ht2) this.c).m1.E(0);
    }

    @Override // rra
    public final void d(kqa kqaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((kg1) kqaVar).a() + " " + i);
        ((fa7) this.b).s0(null);
    }

    public final Drawable d0(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.c) == null) {
                this.c = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i = 0; i < numberOfLayers; i++) {
            int id = layerDrawable.getId(i);
            drawableArr[i] = d0(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            layerDrawable2.setId(i2, layerDrawable.getId(i2));
            layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
            layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
            layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
            layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
            layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
            layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
            layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
            layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
            layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
        }
        return layerDrawable2;
    }

    @Override // ia1
    public final void dismiss() {
        ((jl3) this.c).dismiss();
    }

    public final void e0(kg1 kg1Var) {
        fa7 fa7Var = (fa7) this.b;
        if (kg1Var != null) {
            t2h.e("Must be called from the main thread.");
            gq9 gq9Var = kg1Var.j;
            String a = kg1Var.a();
            if (TextUtils.isEmpty(a) || gq9Var == null) {
                return;
            }
            ql2 ql2Var = (ql2) fa7Var.d;
            if (ql2Var == null || !TextUtils.equals(ql2Var.c.a(), a)) {
                fa7Var.s0(new ql2(kg1Var, (qra) this.c, gq9Var));
                t2h.e("Must be called from the main thread.");
                CastDevice castDevice = kg1Var.k;
                String str = castDevice != null ? castDevice.d : null;
                PhotoViewer s0 = PhotoViewer.s0();
                tl2.h();
                if (s0.I == null || s0.i0 == null || !s0.W0()) {
                    return;
                }
                new w51(s0.i0, new ta3()).Q(org.telegram.messenger.beta.R.raw.forward, 36, !TextUtils.isEmpty(str) ? oo6.a0(null, null, 2131752025, str) : oo6.M0(2131752026, null)).j();
            }
        }
    }

    @Override // ia1
    public final void f(p91 p91Var, z91 z91Var, boolean z) {
        jl3 jl3Var = (jl3) this.c;
        il3 il3Var = jl3Var.R1;
        if (z91Var != null) {
            ((aa1) this.b).i(z91Var);
            jl3Var.Y1.e();
            aa1 aa1Var = jl3Var.a2;
            ef5[] ef5VarArr = jl3Var.V1;
            zk2[] zk2VarArr = jl3Var.W1;
            zk2 zk2Var = zk2VarArr[0];
            if (zk2Var != null) {
                ef5 ef5Var = ef5VarArr[0];
                boolean z2 = aa1Var.m;
                ef5Var.b = z2;
                zk2Var.c(z2, true);
            }
            zk2 zk2Var2 = zk2VarArr[1];
            if (zk2Var2 != null) {
                ef5 ef5Var2 = ef5VarArr[1];
                boolean z3 = aa1Var.n;
                ef5Var2.b = z3;
                zk2Var2.c(z3, true);
            }
            zk2 zk2Var3 = zk2VarArr[2];
            if (zk2Var3 != null) {
                ef5 ef5Var3 = ef5VarArr[2];
                boolean z4 = aa1Var.o;
                ef5Var3.b = z4;
                zk2Var3.c(z4, true);
            }
            zk2 zk2Var4 = zk2VarArr[3];
            if (zk2Var4 != null) {
                ef5 ef5Var4 = ef5VarArr[3];
                boolean z5 = aa1Var.p;
                ef5Var4.b = z5;
                zk2Var4.c(z5, true);
            }
            zk2 zk2Var5 = zk2VarArr[4];
            if (zk2Var5 != null) {
                ef5 ef5Var5 = ef5VarArr[4];
                boolean z6 = aa1Var.q;
                ef5Var5.b = z6;
                zk2Var5.c(z6, true);
            }
            jl3Var.U1.a(il3Var.d(), true);
            il3Var.c(true);
        }
    }

    public final void f0(ArrayList arrayList) {
        l68 l68Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((k68) arrayList.get(i)).a == 1) {
                try {
                    l68Var = new l68((k68) arrayList.get(i));
                } catch (j68 unused) {
                    l68Var = null;
                }
                this.c = l68Var;
            }
        }
    }

    @Override // uh5
    public final boolean g() {
        return !((yt0) this.c).J.L.a;
    }

    public final int g0(int i) {
        synchronized (h) {
            int i2 = ((SparseIntArray) this.b).get(i, -1);
            if (i2 != -1) {
                return i2;
            }
            int i3 = n;
            n = i3 + 1;
            ((SparseIntArray) this.b).append(i, i3);
            ((SparseIntArray) this.c).append(i3, i);
            return i3;
        }
    }

    @Override // l04
    public final void h() {
        ((d04) this.c).b(((n04) this.b).getText());
    }

    @Override // uh5
    public final Object i(int i) {
        tt0 tt0Var = ((yt0) this.c).n;
        if (i < 0) {
            return null;
        }
        if (i < tt0Var.d.size()) {
            return tt0Var.d.get(i);
        }
        int size = i - tt0Var.d.size();
        aob aobVar = tt0Var.e;
        if (aobVar == null || size >= aobVar.i.size()) {
            return null;
        }
        return tt0Var.e.i.get(size);
    }

    @Override // yh5
    public final void i0(Canvas canvas, View view, long j) {
        ((yt0) this.c).c.drawChild(canvas, view, j);
    }

    @Override // g95
    public final EGLSurface j(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        int[] iArr;
        int[] iArr2 = qkf.e;
        if (i == 3 || i == 10) {
            iArr = qkf.a;
        } else {
            if (i != 7 && i != 6) {
                no6.j(uwb.i(i, "Unsupported color transfer: "));
                return null;
            }
            iArr = qkf.b;
            if (!z) {
                if (i == 6) {
                    if (!qkf.s()) {
                        throw new p95("BT.2020 PQ OpenGL output isn't supported.");
                    }
                    iArr2 = qkf.c;
                } else {
                    if (!qkf.t("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                        throw new p95("BT.2020 HLG OpenGL output isn't supported.");
                    }
                    iArr2 = qkf.d;
                }
            }
        }
        EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, qkf.q(eGLDisplay, iArr), obj, iArr2, 0);
        qkf.c("Error creating a new EGL surface");
        return eglCreateWindowSurface;
    }

    public final wk0 k() {
        if (((x49) this.b) != null) {
            return new wk0(this);
        }
        j9f.i("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    @Override // yh5
    public final int l() {
        return 0;
    }

    @Override // rra
    public final void m(kqa kqaVar) {
        kg1 kg1Var = (kg1) kqaVar;
        Log.d("CAST_SESSION", "onSessionStarting " + kg1Var.a());
        e0(kg1Var);
    }

    @Override // rra
    public final void n(kqa kqaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((kg1) kqaVar).a() + " " + i);
    }

    @Override // rra
    public final void o(kqa kqaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((kg1) kqaVar).a());
    }

    @Override // ds7
    public final void p(boolean z) {
        eb1 eb1Var = ((cb1) this.c).b;
        eb1Var.y.finishFragment();
        qx1 qx1Var = (qx1) this.b;
        hb1 hb1Var = eb1Var.y;
        qx1Var.q6(hb1Var.T, hb1Var.U + 86400, z);
    }

    @Override // rra
    public final void r(kqa kqaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((kg1) kqaVar).a() + " " + z);
    }

    @Override // uh5
    public final void s() {
        ((yt0) this.c).c.K1();
    }

    @Override // rra
    public final void t(kqa kqaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((kg1) kqaVar).a() + " " + i);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        m33 m33Var = (m33) this.c;
        if (bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
            }
            boolean booleanValue = bool.booleanValue();
            lb3 lb3Var = m33Var.b;
            if (booleanValue) {
                lb3Var.h.trySetResult(null);
                return ((Task) this.b).onSuccessTask((x43) m33Var.e.b, new xef((Object) this, (byte) 24));
            }
            ujd.b("An invalid data collection token was used.");
            return null;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
        }
        sl4 sl4Var = m33Var.g;
        Iterator it = sl4.e(((File) sl4Var.c).listFiles(m33.r)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        sl4 sl4Var2 = m33Var.m.b.b;
        v43.b(sl4.e(((File) sl4Var2.e).listFiles()));
        v43.b(sl4.e(((File) sl4Var2.f).listFiles()));
        v43.b(sl4.e(((File) sl4Var2.h).listFiles()));
        m33Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override // g95
    public final n95 u(int i, int i2, int i3) {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        qkf.d();
        GLES20.glBindFramebuffer(36160, iArr[0]);
        qkf.d();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
        qkf.d();
        return new n95(i, iArr[0], i2, i3);
    }

    @Override // uh5
    public final void v(float f2, float f3, int i, int i2) {
        yt0 yt0Var = (yt0) this.c;
        nce nceVar = yt0Var.d;
        nceVar.x1(i);
        st0 st0Var = yt0Var.c;
        yt0Var.d(st0Var.getWidth());
        st0Var.e0();
        if (i2 >= 0) {
            f2 = f3;
        } else {
            i2 = 0;
        }
        nceVar.g1(i2, Math.round(f2) - st0Var.getPaddingTop());
    }

    @Override // uh5
    public final boolean w(float f2) {
        yt0 yt0Var = (yt0) this.c;
        st0 st0Var = yt0Var.c;
        uxa uxaVar = yt0Var.J;
        return (yt0Var.a == null || yt0Var.getParent() == null || uxaVar.n.getCurrentView() != yt0Var || uxaVar.L.r1 || yt0Var.y || yt0Var.n.b() <= 0 || st0Var.getFastScroll().n || f2 < ((float) (st0Var.getPaddingTop() - an.M(2.0f)))) ? false : true;
    }

    @Override // yh5
    public final int x() {
        return an.M(18.0f);
    }

    @Override // rra
    public final void y(kqa kqaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((kg1) kqaVar).a() + " " + i);
    }

    @Override // uh5
    public final void z() {
        yt0 yt0Var = (yt0) this.c;
        yt0Var.b();
        yt0Var.c.invalidate();
    }

    @Override // ia1
    public final void clear() {
    }

    @Override // ia1
    public final void m0() {
    }

    @Override // uh5
    public final void q() {
    }

    public /* synthetic */ rl2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ rl2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ rl2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ rl2(byte b, boolean z) {
        this.a = b;
    }

    public rl2(sl4 sl4Var) {
        this.a = (byte) 2;
        this.b = sl4Var;
        this.c = f;
    }

    public rl2(EditText editText) {
        this.a = (byte) 5;
        this.b = editText;
        this.c = new gk3(editText);
    }

    public rl2(Context context) {
        this.a = (byte) 20;
        this.b = context.getApplicationContext();
        this.c = new df3((byte) 16);
    }

    public rl2(bc3 bc3Var) {
        this.a = (byte) 19;
        g61 g61Var = new g61((byte) 0);
        g61Var.c = new nch((byte) 18);
        this.c = g61Var;
        this.b = bc3Var;
    }

    public rl2(zs4 zs4Var, SparseArray sparseArray) {
        this.a = (byte) 4;
        this.b = zs4Var;
        SparseBooleanArray sparseBooleanArray = zs4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = zs4Var.a(i);
            nl nlVar = (nl) sparseArray.get(a);
            nlVar.getClass();
            sparseArray2.append(a, nlVar);
        }
        this.c = sparseArray2;
    }

    public rl2(String str) {
        this.a = (byte) 28;
        this.c = null;
        this.b = str;
    }

    public rl2(Set set) {
        this.a = (byte) 25;
        v2h.q(!set.isEmpty());
        v2h.p("trackTypes must only contain TRACK_TYPE_AUDIO and/or TRACK_TYPE_VIDEO.", l14.e.containsAll(set));
        this.c = d16.q(set);
        this.b = new p06(4);
    }

    public rl2(List list) {
        this.a = (byte) 25;
        int i = d16.c;
        this.c = new u4b(-2);
        p06 p06Var = new p06(4);
        p06Var.d(list);
        this.b = p06Var;
    }

    public rl2(z44 z44Var) {
        this.a = (byte) 26;
        this.c = z44Var;
    }

    public rl2(yt0 yt0Var) {
        this.a = (byte) 10;
        this.c = yt0Var;
        this.b = new o42();
    }

    @Override // yh5
    public final void e(Canvas canvas, float f2, float f3, float f4, float f5, boolean z) {
    }
}
