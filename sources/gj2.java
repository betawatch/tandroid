// default package

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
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
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.cast.CastDevice;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class gj2 implements cka, ud5, yd5, ul0, tm7, mu1, ds9, b90, wwa, g93, tg9 {
    public static volatile gj2 d;
    public static final int[] e = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final d8i f = new d8i(22);
    public static final Object h = new Object();
    public static int n;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public gj2(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                break;
            case 8:
                this.b = ByteBuffer.allocateDirect(500);
                break;
            case 25:
                this.b = new HashSet();
                break;
            default:
                ze1 c = ze1.c(a.b);
                ay1 ay1Var = new ay1((byte) 15);
                c.getClass();
                ryh.e("Must be called from the main thread.");
                bka bkaVar = c.c;
                bkaVar.getClass();
                try {
                    qgg qggVar = bkaVar.a;
                    xbg xbgVar = new xbg(ay1Var);
                    Parcel R = qggVar.R();
                    jmg.d(R, xbgVar);
                    qggVar.V(R, 4);
                } catch (RemoteException e2) {
                    bka.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", qgg.class.getSimpleName());
                }
                this.b = new d57((byte) 29);
                bka b2 = c.b();
                this.c = b2;
                b2.a(this);
                q0(b2.c());
                break;
        }
    }

    public static gj2 M() {
        gj2 gj2Var;
        gj2 gj2Var2 = d;
        if (gj2Var2 != null) {
            return gj2Var2;
        }
        synchronized (gj2.class) {
            gj2Var = d;
            if (gj2Var == null) {
                gj2Var = new gj2((byte) 0);
                d = gj2Var;
            }
        }
        return gj2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static gj2 a(Context context) {
        FileChannel fileChannel;
        FileLock fileLock;
        try {
            fileChannel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLock = fileChannel.lock();
            } catch (IOException | Error | OverlappingFileLockException e2) {
                e = e2;
                fileLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException e3) {
            e = e3;
            fileChannel = null;
            fileLock = null;
        }
        try {
            return new gj2(fileChannel, fileLock, (byte) 22);
        } catch (IOException e4) {
            e = e4;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (IOException unused) {
                }
            }
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException unused2) {
                }
            }
            return null;
        } catch (Error e5) {
            e = e5;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLock != null) {
            }
            if (fileChannel != null) {
            }
            return null;
        } catch (OverlappingFileLockException e6) {
            e = e6;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLock != null) {
            }
            if (fileChannel != null) {
            }
            return null;
        }
    }

    public final void A() {
        String str = (String) this.b;
        try {
            new File((File) ((bi4) this.c).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    @Override // yd5
    public final void A0(Canvas canvas, View view, long j) {
        ((bt0) this.c).c.drawChild(canvas, view, j);
    }

    @Override // cka
    public final void B(aja ajaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((df1) ajaVar).a());
    }

    @Override // cka
    public final void C(aja ajaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((df1) ajaVar).a() + " " + z);
    }

    @Override // ud5
    public final int C0() {
        return ((bt0) this.c).d.J;
    }

    @Override // cka
    public final void D(aja ajaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((df1) ajaVar).a() + " " + i);
    }

    @Override // ul0
    public final we6 D0(byte[] bArr) {
        byte[] bArr2;
        d57 d57Var = (d57) this.c;
        if (d57Var == null || (bArr2 = (byte[]) d57Var.b) == null || !Arrays.equals(bArr2, bArr)) {
            we6 D0 = ((ul0) this.b).D0(bArr);
            this.c = new d57(bArr, D0);
            return D0;
        }
        we6 we6Var = (we6) ((d57) this.c).d;
        we6Var.getClass();
        return we6Var;
    }

    @Override // ud5
    public final void E0(int i, boolean z) {
        bt0 bt0Var = (bt0) this.c;
        us0 us0Var = bt0Var.c;
        if (z) {
            dqa dqaVar = bt0Var.J;
            bt0Var.b = i;
            dqaVar.H = i;
            apa.G(i);
        }
        us0Var.K1();
        nm.a4(us0Var);
        bt0Var.b();
        us0Var.invalidate();
    }

    @Override // ud5
    public final void F() {
        ((bt0) this.c).c.K1();
    }

    @Override // ds9
    public final void G() {
        ks9 ks9Var = ((i92) this.c).O;
        if (ks9Var != null) {
            int i = ks9Var.e0;
            if (i == 2) {
                i = 0;
            }
            ks9Var.f0 = i;
            ks9Var.e(false, false);
            ks9Var.g(2, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.List] */
    public final ArrayList H() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        kq6 kq6Var = (kq6) this.c;
        Context context = (Context) this.b;
        Class cls = (Class) kq6Var.b;
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) cls), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", cls + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new ps2((String) it.next(), (byte) 0));
        }
        return arrayList2;
    }

    @Override // ud5
    public final void I(float f2, float f3, int i, int i2) {
        bt0 bt0Var = (bt0) this.c;
        j8f j8fVar = bt0Var.d;
        j8fVar.x1(i);
        us0 us0Var = bt0Var.c;
        bt0Var.d(us0Var.getWidth());
        us0Var.e0();
        if (i2 >= 0) {
            f2 = f3;
        } else {
            i2 = 0;
        }
        j8fVar.g1(i2, Math.round(f2) - us0Var.getPaddingTop());
    }

    public final xb4 J(Object... objArr) {
        Constructor c;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        c = ((ic3) this.b).c();
                    } catch (Exception e2) {
                        throw new RuntimeException("Error instantiating extension", e2);
                    }
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.c).set(true);
                }
            }
            c = null;
        }
        if (c == null) {
            return null;
        }
        try {
            return (xb4) c.newInstance(objArr);
        } catch (Exception e3) {
            bs3.e("Unexpected error creating extractor", e3);
            return null;
        }
    }

    @Override // ud5
    public final boolean K(float f2) {
        bt0 bt0Var = (bt0) this.c;
        us0 us0Var = bt0Var.c;
        dqa dqaVar = bt0Var.J;
        return (bt0Var.a == null || bt0Var.getParent() == null || dqaVar.n.getCurrentView() != bt0Var || dqaVar.L.r1 || bt0Var.y || bt0Var.n.b() <= 0 || us0Var.getFastScroll().n || f2 < ((float) (us0Var.getPaddingTop() - nm.M(2.0f)))) ? false : true;
    }

    @Override // ds9
    public final void L(wp9 wp9Var, boolean z) {
        ((i92) this.c).d.A0(wp9Var, z);
    }

    @Override // ds9
    public final void N() {
        i92 i92Var = (i92) this.c;
        if (i92Var.getCurrentItemTop() != i92Var.a0) {
            i92Var.d.q1(i92Var, 0);
        }
        i92Var.y0();
        i92Var.t0();
    }

    public final KeyListener O(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        if (keyListener instanceof l14) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new l14(keyListener);
    }

    @Override // ds9
    public final void P(nm0 nm0Var) {
        i92 i92Var = (i92) this.c;
        w22 w22Var = i92Var.d;
        e eVar = w22Var.n1;
        if (eVar == null || nm0Var == null || !(nm0Var.b instanceof TL_iv.pageBlockMap) || !nm.L1(eVar)) {
            return;
        }
        w22 w22Var2 = new w22(i92Var.getContext(), w22Var.n1, false, false, false, null);
        w22Var2.g3 = new ll2((byte) 16);
        w22Var2.T0 = true;
        w22Var2.E2.setVisibility(8);
        w22Var2.y4 = new ag((Object) i92Var, (Object) nm0Var, (Object) w22Var2, (byte) 26);
        w22Var2.v0();
        w22Var2.show();
    }

    @Override // ds9
    public final void Q(int i) {
        i92 i92Var = (i92) this.c;
        i92Var.d.q1(i92Var, i);
        i92Var.y0();
        i92Var.t0();
    }

    public final boolean R() {
        return ((fj2) ((d57) this.b).d) != null;
    }

    public void S(AttributeSet attributeSet, int i) {
        switch (this.a) {
            case 1:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
                cc7 L = cc7.L(absSeekBar.getContext(), attributeSet, e, i);
                Drawable A = L.A(0);
                if (A != null) {
                    if (A instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) A;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable m0 = m0(animationDrawable.getFrame(i2), true);
                            m0.setLevel(10000);
                            animationDrawable2.addFrame(m0, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(10000);
                        A = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(A);
                }
                Drawable A2 = L.A(1);
                if (A2 != null) {
                    absSeekBar.setProgressDrawable(m0(A2, false));
                }
                L.Q();
                return;
            default:
                TypedArray obtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, dc9.i, i, 0);
                try {
                    boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
                    obtainStyledAttributes.recycle();
                    j0(z);
                    return;
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    @Override // cka
    public final void T(aja ajaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((df1) ajaVar).a() + " " + i);
    }

    @Override // ud5
    public final void U() {
        bt0 bt0Var = (bt0) this.c;
        bt0Var.b();
        bt0Var.c.invalidate();
    }

    @Override // ds9
    public final void V(es9 es9Var, View view) {
        i92 i92Var = (i92) this.c;
        h16 h16Var = new h16(i92Var, (ule) this.b, view, false, false, true);
        h16Var.h0 = true;
        e eVar = i92Var.d.n1;
        i92Var.getContext();
        i92Var.W = ss9.b(h16Var, eVar, es9Var, true);
    }

    public final i14 W(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        oag oagVar = (oag) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            ey3 ey3Var = (ey3) oagVar.a;
            if (!(inputConnection instanceof i14)) {
                inputConnection = new i14((EditText) ey3Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (i14) inputConnection2;
    }

    public final void X(long j, byte[] bArr) {
        char c;
        long j2;
        int i = ex7.t2;
        v40 v40Var = (v40) this.c;
        if (v40Var.h) {
            v40Var.h = false;
            v40Var.b.i();
            return;
        }
        j50 j50Var = v40Var.b;
        j50Var.getClass();
        j50.s();
        g50 g50Var = j50Var.z;
        uz6 uz6Var = null;
        File file = (j50Var.G != 5 || g50Var == null) ? null : g50Var.b;
        mv6 mv6Var = (mv6) this.b;
        if (file == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Preview file is unavailable");
            MediaController mediaController = mv6Var.a;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            ug4.e("AudioRecorderV2 failed", illegalStateException);
            ex7.f(mediaController.j1).k(ex7.o2, Integer.valueOf(mediaController.i1));
            mediaController.s(false);
            return;
        }
        MediaController mediaController2 = mv6Var.a;
        mediaController2.k1 = file;
        mediaController2.l1 = j;
        mediaController2.E0(file, j, bArr);
        uz6 uz6Var2 = mediaController2.F1;
        mediaController2.F1 = null;
        ex7.f(mediaController2.j1).k(ex7.q2, new Object[0]);
        int i2 = mediaController2.j1;
        if (uz6Var2 != null) {
            ex7.f(i2).k(i, Integer.valueOf(mediaController2.i1), mediaController2.h1, file.getAbsolutePath(), Boolean.TRUE, Float.valueOf(uz6Var2.d), Float.valueOf(uz6Var2.e));
        } else {
            zz6 e0 = zz6.e0(i2);
            long j3 = mediaController2.m1;
            long j4 = mediaController2.n1;
            String absolutePath = file.getAbsolutePath();
            boolean z = mediaController2.D1;
            if (mediaController2.h1 == null) {
                c = 2;
                j2 = j3;
            } else {
                uz6Var = new uz6();
                uz6Var.a = absolutePath;
                c = 2;
                j2 = j3;
                uz6Var.b = mediaController2.l1;
                uz6Var.c = z;
                uz6Var.d = 0.0f;
                uz6Var.e = 1.0f;
            }
            e0.F1(j2, j4, uz6Var);
            ex7 f2 = ex7.f(mediaController2.j1);
            Integer valueOf = Integer.valueOf(mediaController2.i1);
            TLRPC.TL_document tL_document = mediaController2.h1;
            String absolutePath2 = file.getAbsolutePath();
            Object[] objArr = new Object[3];
            objArr[0] = valueOf;
            objArr[1] = tL_document;
            objArr[c] = absolutePath2;
            f2.k(i, objArr);
        }
        if (uz6Var2 == null) {
            mediaController2.W(false);
            MediaController.h0(false);
        }
    }

    @Override // ud5
    public final void Y() {
        ((bt0) this.c).c.P0(true);
    }

    @Override // ul0
    public final we6 Z(c17 c17Var) {
        Uri uri;
        byte[] bArr;
        d57 d57Var = (d57) this.c;
        if (d57Var != null && (((uri = (Uri) d57Var.c) != null && uri.equals(c17Var.n)) || ((bArr = (byte[]) d57Var.b) != null && Arrays.equals(bArr, c17Var.k)))) {
            we6 we6Var = (we6) ((d57) this.c).d;
            we6Var.getClass();
            return we6Var;
        }
        we6 Z = ((ul0) this.b).Z(c17Var);
        if (Z == null) {
            return null;
        }
        this.c = new d57(c17Var, Z);
        return Z;
    }

    @Override // ds9
    public final void a0() {
        ks9 ks9Var = ((i92) this.c).O;
        if (ks9Var != null) {
            ks9Var.e(false, true);
            int i = ks9Var.f0;
            ks9Var.g(i != 2 ? i : 0, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023 A[RETURN] */
    @Override // ds9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(float f2) {
        boolean z;
        ks9 ks9Var = ((i92) this.c).O;
        if (ks9Var != null) {
            FrameLayout frameLayout = ks9Var.L;
            if (frameLayout != null) {
                frameLayout.getLocationOnScreen(new int[2]);
                if (f2 >= r3[1]) {
                    z = true;
                    ks9Var.e(z, true);
                    if (!z) {
                        return true;
                    }
                }
            }
            z = false;
            ks9Var.e(z, true);
            if (!z) {
            }
        }
        return false;
    }

    @Override // ds9
    public final h16 b0(View view) {
        i92 i92Var = (i92) this.c;
        h16 h16Var = new h16(i92Var, (ule) this.b, view, false, false, true);
        i92Var.W = h16Var;
        return h16Var;
    }

    @Override // ds9
    public final void c(bw9 bw9Var, String str) {
        i92 i92Var = (i92) this.c;
        sve sveVar = i92Var.P;
        if (sveVar == null) {
            ule uleVar = (ule) this.b;
            sveVar = new sve(new f92((Object) this, (Object) uleVar, (byte) 0), uleVar);
            i92Var.P = sveVar;
        }
        sveVar.k(bw9Var, str);
    }

    @Override // ds9
    public final void c0() {
        i92 i92Var = (i92) this.c;
        i92Var.v0();
        i92Var.w0();
    }

    @Override // g93
    public final i93 createDataSource() {
        return new ad3((Context) this.b, ((tm4) this.c).createDataSource());
    }

    @Override // ud5, yd5
    public final int d(View view) {
        if (!(view instanceof qsa) || !(view.getLayoutParams() instanceof oh9)) {
            return TLObject.FLAG_31;
        }
        ((bt0) this.c).c.getClass();
        int U = RecyclerView.U(view);
        return U != -1 ? U : TLObject.FLAG_31;
    }

    @Override // ud5
    public final int d0(Object obj) {
        jfb jfbVar;
        vs0 vs0Var = ((bt0) this.c).n;
        int indexOf = vs0Var.d.indexOf(obj);
        if (indexOf >= 0) {
            return indexOf;
        }
        if (!(obj instanceof dc7) || (jfbVar = vs0Var.e) == null) {
            return TLObject.FLAG_31;
        }
        dc7 dc7Var = (dc7) obj;
        ArrayList arrayList = jfbVar.i;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            dc7 dc7Var2 = (dc7) arrayList.get(i);
            if (dc7Var2 == dc7Var || dc7Var2.j1() == dc7Var.j1()) {
                return vs0Var.d.size() + i;
            }
        }
        return TLObject.FLAG_31;
    }

    @Override // b90
    public final void dismiss() {
        m8 m8Var = ((m8[]) this.b)[0];
        if (m8Var != null) {
            m8Var.dismiss();
        }
    }

    @Override // tg9
    public final boolean e(float f2, float f3, int i, View view) {
        an3 an3Var = (an3) this.c;
        if (view instanceof yi3) {
            yi3 yi3Var = (yi3) view;
            if (yi3Var.r2) {
                an3Var.q5(yi3Var.getDialogId(), view);
                return true;
            }
        }
        om3 om3Var = an3Var.D0;
        if (om3Var != null && om3Var.getVisibility() == 0 && an3Var.D0.n) {
            return false;
        }
        return an3Var.L4(view, i, f2, ((zm3) this.b).d);
    }

    public final void e0(Exception exc, boolean z) {
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        fv5 q = fv5.q(hashSet);
        hashSet.clear();
        yr4 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            dd3 dd3Var = (dd3) listIterator.next();
            dd3Var.getClass();
            dd3Var.l(z ? 1 : 3, exc);
        }
    }

    @Override // mu1
    public final void f(boolean z, boolean z2) {
        k31 k31Var;
        int i;
        yv1 yv1Var = (yv1) this.b;
        yv1 yv1Var2 = (yv1) this.c;
        if (!z) {
            dc7 dc7Var = (dc7) yv1Var2.c5.get(Integer.valueOf(yv1Var2.e5));
            if (dc7Var == null) {
                dc7Var = (dc7) yv1Var2.L6[0].get(yv1Var2.e5);
            }
            yv1Var2.bd(dc7Var);
            return;
        }
        ArrayList arrayList = new ArrayList(yv1Var2.a5);
        ArrayList arrayList2 = new ArrayList(yv1Var2.c5.values());
        o41 o41Var = null;
        if (z2) {
            i = ((e) yv1Var2).currentAccount;
            SharedPreferences sharedPreferences = mk7.w1(i).c4;
            if (yv1Var2.a5.isEmpty()) {
                sharedPreferences.edit().remove("pin_" + yv1Var2.q6).commit();
            } else {
                sharedPreferences.edit().putInt("pin_" + yv1Var2.q6, ((Integer) yv1Var2.a5.get(0)).intValue()).commit();
            }
            yv1Var2.Bd(0, true);
        } else {
            yv1Var2.getNotificationCenter().k(ex7.v0, Long.valueOf(yv1Var2.q6), arrayList, Boolean.FALSE, null, null, 0, 0, Boolean.TRUE);
        }
        o41 o41Var2 = yv1Var2.T3;
        if (o41Var2 != null) {
            o41Var2.b();
        }
        yv1Var2.U3 = true;
        int i2 = yv1Var2.V3 + 1;
        yv1Var2.V3 = i2;
        int l7 = yv1Var2.B4 ? yv1Var.l7() : yv1Var2.l7();
        if (!yv1Var2.B4) {
            yv1Var = yv1Var2;
        }
        ArrayList arrayList3 = new ArrayList(yv1Var.a5);
        kfa kfaVar = new kfa(this, z2, arrayList, arrayList2, l7, i2);
        tt1 tt1Var = new tt1(this, z2, arrayList3, i2);
        wv1 wv1Var = yv1Var2.Na;
        if (yv1Var2.getParentActivity() == null) {
            tt1Var.run();
        } else {
            if (z2) {
                l41 l41Var = new l41(yv1Var2.getParentActivity(), wv1Var);
                l41Var.g(org.telegram.messenger.beta.R.raw.ic_unpin, 28, 28, "Pin", "Line");
                l41Var.b.setText(fj6.M0(2131746755, null));
                l41Var.c.setText(fj6.M0(2131746754, null));
                k31Var = l41Var;
            } else {
                v31 v31Var = new v31(yv1Var2.getParentActivity(), wv1Var);
                v31Var.g(org.telegram.messenger.beta.R.raw.ic_unpin, 28, 28, "Pin", "Line");
                v31Var.b.setText(fj6.G(l7, "MessagesUnpinned", new Object[0]));
                k31Var = v31Var;
            }
            m41 m41Var = new m41(wv1Var, yv1Var2.getParentActivity(), true);
            m41Var.b = kfaVar;
            m41Var.c = tt1Var;
            k31Var.setButton(m41Var);
            o41Var = o41.g(yv1Var2, k31Var, 5000);
        }
        yv1Var2.T3 = o41Var;
    }

    public final void f0(dd3 dd3Var) {
        ((HashSet) this.b).add(dd3Var);
        if (((dd3) this.c) != null) {
            return;
        }
        this.c = dd3Var;
        m94 g = dd3Var.b.g();
        dd3Var.z = g;
        bd3 bd3Var = dd3Var.s;
        String str = lbf.a;
        g.getClass();
        bd3Var.getClass();
        bd3Var.obtainMessage(1, new cd3(ih6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), g)).sendToTarget();
    }

    @Override // cka
    public final void g(aja ajaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((df1) ajaVar).a() + " " + i);
        ((d57) this.b).i0(null);
    }

    public final void g0() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    @Override // ds9
    public final void h0(cs9 cs9Var, View view) {
        i92 i92Var = (i92) this.c;
        h16 h16Var = new h16(i92Var, (ule) this.b, view, false, false, true);
        h16Var.h0 = true;
        i92Var.W = ss9.c(h16Var, i92Var.d.n1, i92Var.getContext(), (ule) this.b, cs9Var, true);
    }

    @Override // ud5
    public final boolean i() {
        return !((bt0) this.c).J.L.a;
    }

    public final void i0(lj2 lj2Var) {
        ij2 ij2Var;
        lj2 lj2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        d57 d57Var = (d57) this.b;
        lj2 lj2Var3 = (lj2) d57Var.c;
        if (sp.w()) {
            if (lj2Var3 != null) {
                ArrayList arrayList = lj2Var3.a;
                if (lj2Var != null && arrayList.size() == lj2Var.a.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        kj2 b = lj2Var3.b(i);
                        kj2 b2 = lj2Var.b(i);
                        if (b == null) {
                            if (b2 == null) {
                            }
                        } else if (b2 != null && Objects.equals(b.a, b2.a) && Objects.equals(b.b, b2.b) && Objects.equals(b.c, b2.c) && b.d.equals(b2.d) && b.e == b2.e && b.f == b2.f) {
                        }
                    }
                    return;
                }
            } else if (lj2Var == null) {
                return;
            }
        }
        if (((fj2) d57Var.d) != null && lj2Var != null) {
            d57Var.l(lj2Var);
        }
        if (((fj2) d57Var.d) != null && (lj2Var2 = (lj2) d57Var.c) != null) {
            d57Var.d0(lj2Var2);
        }
        if (lj2Var != null && lj2Var.a.size() > 0 && !lj2Var.b(0).a.startsWith("audio/") && (ij2Var = (ij2) d57Var.b) != null) {
            ij2Var.k(null, null);
        }
        fj2 fj2Var = (fj2) d57Var.d;
        if (fj2Var != null && lj2Var != null) {
            fj2Var.d = lj2Var;
            fj2Var.g = 0;
            fj2Var.h = 0;
            fj2Var.p();
        }
        d57Var.c = lj2Var;
    }

    @Override // tg9
    public final void j() {
        Point point = nm.q;
        if (point.x > point.y) {
            ((an3) this.c).finishPreviewFragment();
        }
    }

    public final void j0(boolean z) {
        v24 v24Var = (v24) ((ey3) ((oag) this.c).a).c;
        if (v24Var.c != z) {
            if (v24Var.b != null) {
                d14 a = d14.a();
                u24 u24Var = v24Var.b;
                a.getClass();
                azh.a(u24Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(u24Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            v24Var.c = z;
            if (z) {
                v24.a(v24Var.a, d14.a().b());
            }
        }
    }

    @Override // cka
    public final void k(aja ajaVar) {
        df1 df1Var = (df1) ajaVar;
        Log.d("CAST_SESSION", "onSessionStarting " + df1Var.a());
        q0(df1Var);
    }

    @Override // yd5
    public final int k0() {
        return nm.M(18.0f);
    }

    @Override // yd5
    public final int l() {
        return 0;
    }

    public final void l0(zy8 zy8Var) {
        this.b = zy8Var;
        if (zy8Var.a() != null) {
            zy8Var.a().getClass();
            String str = zy8Var.a().d;
            if (str != null) {
                this.c = str;
            }
        }
    }

    @Override // wwa
    public final void m(int i) {
        sk2 sk2Var = (sk2) this.c;
        sk2Var.s1 = i;
        sk2Var.A0(true);
    }

    public final Drawable m0(Drawable drawable, boolean z) {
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
            drawableArr[i] = m0(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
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

    @Override // tm7
    public final void n(boolean z) {
        ba1 ba1Var = ((z91) this.c).b;
        ba1Var.y.finishFragment();
        yv1 yv1Var = (yv1) this.b;
        ea1 ea1Var = ba1Var.y;
        yv1Var.q6(ea1Var.T, ea1Var.U + 86400, z);
    }

    @Override // cka
    public final void n0(aja ajaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((df1) ajaVar).a() + " " + str);
    }

    @Override // wwa
    public final void o() {
        qk2 qk2Var = (qk2) this.b;
        qk2Var.z(0 - qk2Var.getScrollX(), ((sk2) this.c).m1.getMeasuredHeight() - qk2Var.getScrollY(), false);
    }

    @Override // cka
    public final void o0(aja ajaVar, String str) {
        df1 df1Var = (df1) ajaVar;
        Log.d("CAST_SESSION", "onSessionStarted " + df1Var.a() + " " + str);
        q0(df1Var);
    }

    @Override // ds9
    public final void onContentChanged() {
        i92 i92Var = (i92) this.c;
        ks9 ks9Var = i92Var.O;
        if (ks9Var != null) {
            ks9Var.setSendLoading(i92Var.N.r3());
        }
        i92Var.s0(true);
        i92Var.w0();
        a92 a92Var = i92Var.p0;
        nm.r(a92Var);
        nm.i3(a92Var, 1000L);
    }

    @Override // tg9
    public final void p(float f2) {
        Point point = nm.q;
        if (point.x > point.y) {
            ((an3) this.c).movePreviewFragment(f2);
        }
    }

    @Override // ud5
    public final void p0(xd5 xd5Var) {
        s22 s22Var = (s22) this.b;
        bt0 bt0Var = (bt0) this.c;
        int b = bt0Var.n.b();
        us0 us0Var = bt0Var.c;
        int paddingBottom = us0Var.getPaddingBottom();
        xd5Var.j = false;
        xd5Var.k = false;
        xd5Var.l = b;
        xd5Var.m = 0;
        xd5Var.n = paddingBottom;
        int width = us0Var.getWidth();
        for (int i : (int[]) xd5Var.c.clone()) {
            s22Var.b(width, nm.M(2.0f), i, nm.M(2.0f));
            int i2 = s22Var.c;
            int i3 = s22Var.b;
            int i4 = s22Var.d;
            int i5 = s22Var.a;
            xd5Var.p(i, i2, (int) (i2 * 1.25f), i3, i4, oq1.i(i5, 1, i3, i2 * i5), 0);
        }
    }

    @Override // ud5
    public final Object q(int i) {
        vs0 vs0Var = ((bt0) this.c).n;
        if (i < 0) {
            return null;
        }
        if (i < vs0Var.d.size()) {
            return vs0Var.d.get(i);
        }
        int size = i - vs0Var.d.size();
        jfb jfbVar = vs0Var.e;
        if (jfbVar == null || size >= jfbVar.i.size()) {
            return null;
        }
        return vs0Var.e.i.get(size);
    }

    public final void q0(df1 df1Var) {
        d57 d57Var = (d57) this.b;
        if (df1Var != null) {
            ryh.e("Must be called from the main thread.");
            sj9 sj9Var = df1Var.j;
            String a = df1Var.a();
            if (TextUtils.isEmpty(a) || sj9Var == null) {
                return;
            }
            fj2 fj2Var = (fj2) d57Var.d;
            if (fj2Var == null || !TextUtils.equals(fj2Var.c.a(), a)) {
                d57Var.i0(new fj2(df1Var, (bka) this.c, sj9Var));
                ryh.e("Must be called from the main thread.");
                CastDevice castDevice = df1Var.k;
                String str = castDevice != null ? castDevice.d : null;
                PhotoViewer s0 = PhotoViewer.s0();
                ij2.h();
                if (s0.I == null || s0.i0 == null || !s0.W0()) {
                    return;
                }
                new v41(s0.i0, new y73()).Q(org.telegram.messenger.beta.R.raw.forward, 36, !TextUtils.isEmpty(str) ? fj6.a0(null, null, 2131752025, str) : fj6.M0(2131752026, null)).j();
            }
        }
    }

    public final dk0 r() {
        if (((zy8) this.b) != null) {
            return new dk0(this);
        }
        i3g.j("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    @Override // ud5
    public final float r0() {
        return ((bt0) this.c).c.getPaddingTop();
    }

    @Override // cka
    public final void s(aja ajaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((df1) ajaVar).a() + " " + i);
    }

    public final void s0(ArrayList arrayList) {
        y08 y08Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((x08) arrayList.get(i)).a == 1) {
                try {
                    y08Var = new y08((x08) arrayList.get(i));
                } catch (w08 unused) {
                    y08Var = null;
                }
                this.c = y08Var;
            }
        }
    }

    @Override // ds9
    public final void t(int i) {
        ((i92) this.c).l0(74, i);
    }

    public final int t0(int i) {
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

    @Override // mu1
    public final void u(String str) {
        ((yv1) this.c).Da(str, false);
    }

    @Override // mu1
    public final void v(int i) {
        ((yv1) this.c).l(i, 0, true, 0, true, 0);
    }

    @Override // ds9
    public final void w() {
        i92 i92Var = (i92) this.c;
        fs9 fs9Var = i92Var.N;
        ks9 ks9Var = i92Var.O;
        if (ks9Var != null) {
            tr9 tr9Var = fs9Var.y3;
            int i = (tr9Var != null && tr9Var.w() && fs9Var.N4()) ? 1 : 0;
            if (ks9Var.e0 == 2) {
                ks9Var.f0 = i;
            } else {
                ks9Var.g(i, true);
            }
            if (i != 0) {
                i92Var.u0();
            }
        }
        i92Var.x0();
    }

    @Override // b90
    public final void x(int i, int i2) {
        yv1 yv1Var = ((v92) this.c).K;
        if (yv1Var != null) {
            yv1Var.getMessagesController().a5(i, yv1Var.a());
            dxb dxbVar = yv1Var.y8;
            l2d l2dVar = yv1Var.z8;
            if (l2dVar == null && dxbVar == null) {
                return;
            }
            yv1Var.o6();
            UndoView undoView = yv1Var.R3;
            if (undoView != null) {
                undoView.k(yv1Var.a(), i2, yv1Var.i(), Integer.valueOf(l2dVar != null ? l2dVar.ttl_period : dxbVar.ttl_period), null, null);
            }
        }
    }

    public final boolean y(int i) {
        return ((dp4) this.b).a.get(i);
    }

    @Override // ud5
    public final void E() {
    }

    @Override // b90
    public final void z() {
    }

    public /* synthetic */ gj2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ gj2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ gj2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ gj2(byte b, boolean z) {
        this.a = b;
    }

    public gj2(bi4 bi4Var) {
        this.a = (byte) 2;
        this.b = bi4Var;
        this.c = f;
    }

    public gj2(EditText editText) {
        this.a = (byte) 6;
        this.b = editText;
        this.c = new oag(editText);
    }

    public gj2(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 28:
                this.b = context;
                this.c = null;
                break;
            default:
                tm4 tm4Var = new tm4((byte) 6);
                this.b = context.getApplicationContext();
                this.c = tm4Var;
                break;
        }
    }

    public gj2(dp4 dp4Var, SparseArray sparseArray) {
        this.a = (byte) 5;
        this.b = dp4Var;
        SparseBooleanArray sparseBooleanArray = dp4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = dp4Var.a(i);
            al alVar = (al) sparseArray.get(a);
            alVar.getClass();
            sparseArray2.append(a, alVar);
        }
        this.c = sparseArray2;
    }

    public gj2(bh3 bh3Var) {
        this.a = (byte) 27;
        this.c = bh3Var;
    }

    public gj2(ic3 ic3Var) {
        this.a = (byte) 26;
        this.b = ic3Var;
        this.c = new AtomicBoolean(false);
    }

    public gj2(bt0 bt0Var) {
        this.a = (byte) 11;
        this.c = bt0Var;
        this.b = new s22();
    }

    @Override // yd5
    public final void h(Canvas canvas, float f2, float f3, float f4, float f5, boolean z) {
    }
}
