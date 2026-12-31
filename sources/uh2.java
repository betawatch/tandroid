// default package

import android.R;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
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
import android.os.Bundle;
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
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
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
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class uh2 implements uda, ab5, eb5, ol0, ni7, xc2, mm9, w80, ResultCallback, mp2, SuccessContinuation, m25, t81, li4 {
    public static volatile uh2 d;
    public static final int[] e = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final wii f = new wii(22);
    public static final Object h = new Object();
    public static int n;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public uh2(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                break;
            case 7:
                this.b = ByteBuffer.allocateDirect(500);
                break;
            case 27:
                this.b = EGL14.EGL_NO_CONTEXT;
                this.c = new ArrayList();
                break;
            default:
                ke1 c = ke1.c(a.b);
                zw1 zw1Var = new zw1((byte) 15);
                c.getClass();
                z6i.e("Must be called from the main thread.");
                tda tdaVar = c.c;
                tdaVar.getClass();
                byte b2 = 1;
                boolean z = false;
                try {
                    fog fogVar = tdaVar.a;
                    mjg mjgVar = new mjg(zw1Var);
                    Parcel R = fogVar.R();
                    ytg.d(R, mjgVar);
                    fogVar.V(R, 4);
                } catch (RemoteException e2) {
                    tda.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", fog.class.getSimpleName());
                }
                this.b = new oh2(b2, z);
                tda b3 = c.b();
                this.c = b3;
                b3.a(this);
                v0(b3.c());
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055 A[ADDED_TO_REGION, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean U(int i, int i2, CharSequence charSequence) {
        char charAt;
        char charAt2 = charSequence.charAt(i2);
        int F = qp8.F(i);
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

    public static uh2 a0() {
        uh2 uh2Var;
        uh2 uh2Var2 = d;
        if (uh2Var2 != null) {
            return uh2Var2;
        }
        synchronized (uh2.class) {
            uh2Var = d;
            if (uh2Var == null) {
                uh2Var = new uh2((byte) 0);
                d = uh2Var;
            }
        }
        return uh2Var;
    }

    public static void e(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(x93.a[i]);
        if (i2 != 0) {
            iArr2[0] = (iArr2[0] + 1) % ws7.n1;
        }
        iArr[0] = ((i * iArr2[0]) + iArr[0]) % ws7.n1;
    }

    @Override // xc2
    public final void A() {
        ((wx5) this.b).v();
        wu1 wu1Var = (wu1) this.c;
        wu1Var.Zc(true);
        j41.A(wu1Var, wu1Var.getMessagesController().t2(wu1Var.q6, wu1Var.b(), null), wu1Var.Na).j();
    }

    @Override // mm9
    public final void B() {
        tm9 tm9Var = ((b82) this.c).O;
        if (tm9Var != null) {
            int i = tm9Var.e0;
            if (i == 2) {
                i = 0;
            }
            tm9Var.f0 = i;
            tm9Var.e(false, false);
            tm9Var.g(2, true);
        }
    }

    @Override // m25
    public final EGLSurface C(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return wng.i(eGLContext, eGLDisplay);
    }

    @Override // li4
    public final void C0(mi4 mi4Var, boolean z) {
        int i;
        int i2;
        jl3 jl3Var = (jl3) this.c;
        int i3 = jl3Var.i0[0].h;
        int i4 = mi4Var.a;
        if (i3 != i4) {
            if (mi4Var.f) {
                jl3Var.D0.n(i4);
                Context context = (Context) this.b;
                i2 = ((e) jl3Var).currentAccount;
                jl3Var.showDialog(new z76(3, i2, null, context, jl3Var));
                return;
            }
            ArrayList V0 = jl3Var.getMessagesController().V0();
            if (mi4Var.e || ((i = mi4Var.a) >= 0 && i < V0.size())) {
                il3 il3Var = jl3Var.i0[1];
                il3Var.h = mi4Var.a;
                il3Var.setVisibility(0);
                jl3Var.i0[1].setTranslationX(r7[0].getMeasuredWidth());
                jl3Var.s5(false);
                jl3Var.x5(true);
                jl3Var.P5(mi4Var.a, true);
                jl3Var.n3 = z;
            }
        }
    }

    @Override // mm9
    public final void D(gk9 gk9Var, boolean z) {
        ((b82) this.c).d.z0(gk9Var, z);
    }

    @Override // mp2
    public final void D0() {
        fp2 fp2Var = (fp2) this.c;
        fp2Var.u1.d.j3.O(true);
        fp2Var.t1.d.j3.O(true);
    }

    @Override // uda
    public final void E(tca tcaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((oe1) tcaVar).a() + " " + z);
    }

    @Override // li4
    public final boolean F() {
        wx5 wx5Var = ((jl3) this.c).P0;
        return wx5Var != null && wx5Var.G();
    }

    @Override // li4
    public final void G(int i) {
        r0((mf7) ((jl3) this.c).getMessagesController().V0().get(i));
    }

    @Override // ab5
    public final void G1(db5 db5Var) {
        o12 o12Var = (o12) this.b;
        qs0 qs0Var = (qs0) this.c;
        int b = qs0Var.n.b();
        ks0 ks0Var = qs0Var.c;
        int paddingBottom = ks0Var.getPaddingBottom();
        db5Var.j = false;
        db5Var.k = false;
        db5Var.l = b;
        db5Var.m = 0;
        db5Var.n = paddingBottom;
        int width = ks0Var.getWidth();
        for (int i : (int[]) db5Var.c.clone()) {
            o12Var.b(width, pm.M(2.0f), i, pm.M(2.0f));
            int i2 = o12Var.c;
            int i3 = o12Var.b;
            int i4 = o12Var.d;
            int i5 = o12Var.a;
            db5Var.p(i, i2, (int) (i2 * 1.25f), i3, i4, vp1.i(i5, 1, i3, i2 * i5), 0);
        }
    }

    @Override // mm9
    public final void H() {
        b82 b82Var = (b82) this.c;
        if (b82Var.getCurrentItemTop() != b82Var.a0) {
            b82Var.d.q1(b82Var, 0);
        }
        b82Var.x0();
        b82Var.s0();
    }

    @Override // xc2
    public final void I() {
        ((wx5) this.b).v();
        wu1 wu1Var = (wu1) this.c;
        if (wu1Var.q6 == 0 || wu1Var.k4 == 3) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", wu1Var.q6);
        if (wu1Var.b() != 0) {
            bundle.putLong("topic_id", wu1Var.b());
        }
        wu1Var.presentFragment(new d09(bundle, wu1Var.Na));
    }

    @Override // ol0
    public final ib6 J(ex6 ex6Var) {
        Uri uri;
        byte[] bArr;
        f17 f17Var = (f17) this.c;
        if (f17Var != null && (((uri = (Uri) f17Var.c) != null && uri.equals(ex6Var.n)) || ((bArr = (byte[]) f17Var.b) != null && Arrays.equals(bArr, ex6Var.k)))) {
            ib6 ib6Var = (ib6) ((f17) this.c).d;
            ib6Var.getClass();
            return ib6Var;
        }
        ib6 J = ((ol0) this.b).J(ex6Var);
        if (J == null) {
            return null;
        }
        this.c = new f17(ex6Var, J);
        return J;
    }

    @Override // w80
    public final void J0(int i, int i2) {
        wu1 wu1Var = ((o82) this.c).K;
        if (wu1Var != null) {
            wu1Var.getMessagesController().a5(i, wu1Var.a());
            lqb lqbVar = wu1Var.y8;
            t8d t8dVar = wu1Var.z8;
            if (t8dVar == null && lqbVar == null) {
                return;
            }
            wu1Var.o6();
            UndoView undoView = wu1Var.R3;
            if (undoView != null) {
                undoView.k(wu1Var.a(), i2, wu1Var.h(), Integer.valueOf(t8dVar != null ? t8dVar.ttl_period : lqbVar.ttl_period), null, null);
            }
        }
    }

    @Override // ol0
    public final ib6 K(byte[] bArr) {
        byte[] bArr2;
        f17 f17Var = (f17) this.c;
        if (f17Var == null || (bArr2 = (byte[]) f17Var.b) == null || !Arrays.equals(bArr2, bArr)) {
            ib6 K = ((ol0) this.b).K(bArr);
            this.c = new f17(bArr, K);
            return K;
        }
        ib6 ib6Var = (ib6) ((f17) this.c).d;
        ib6Var.getClass();
        return ib6Var;
    }

    @Override // mp2
    public final void L(long j) {
        ((e) this.b).presentFragment(wu1.ra(j));
        ((fp2) this.c).dismiss();
    }

    @Override // m25
    public final void M(EGLDisplay eGLDisplay) {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            wng.k((EGLContext) arrayList.get(i), eGLDisplay);
        }
        EGL14.eglReleaseThread();
        wng.c("Error releasing thread");
        EGL14.eglTerminate(eGLDisplay);
        wng.c("Error terminating display");
    }

    @Override // mm9
    public final void N(hm0 hm0Var) {
        b82 b82Var = (b82) this.c;
        s12 s12Var = b82Var.d;
        e eVar = s12Var.n1;
        if (eVar == null || hm0Var == null || !(hm0Var.b instanceof elc) || !pm.L1(eVar)) {
            return;
        }
        s12 s12Var2 = new s12(b82Var.getContext(), s12Var.n1, false, false, false, null);
        s12Var2.g3 = new yj2((byte) 16);
        s12Var2.T0 = true;
        s12Var2.E2.setVisibility(8);
        s12Var2.y4 = new cg((Object) b82Var, (Object) hm0Var, (Object) s12Var2, (byte) 26);
        s12Var2.u0();
        s12Var2.show();
    }

    @Override // xc2
    public final void O() {
        int i;
        ((wx5) this.b).v();
        wu1 wu1Var = (wu1) this.c;
        i = ((e) wu1Var).currentAccount;
        SharedPreferences sharedPreferences = gg7.w1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + vu7.r(wu1Var.q6, wu1Var.b(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + vu7.r(wu1Var.q6, wu1Var.b(), false), z2).apply();
        if (j41.a(wu1Var)) {
            j41.S(z ? 1 : 0, wu1Var.getResourceProvider(), wu1Var).j();
        }
        wu1Var.Td(false);
    }

    @Override // mm9
    public final void P(int i) {
        b82 b82Var = (b82) this.c;
        b82Var.d.q1(b82Var, i);
        b82Var.x0();
        b82Var.s0();
    }

    @Override // xc2
    public final void Q(int i) {
        ((wx5) this.b).v();
        wu1 wu1Var = (wu1) this.c;
        if (i != 0) {
            wu1Var.getNotificationsController().K(wu1Var.q6, i, wu1Var.b());
            if (j41.a(wu1Var)) {
                j41.z(wu1Var, 5, i, wu1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (wu1Var.getMessagesController().t2(wu1Var.q6, wu1Var.b(), null)) {
            wu1Var.Zc(true);
        }
        if (j41.a(wu1Var)) {
            j41.z(wu1Var, 4, i, wu1Var.getResourceProvider()).j();
        }
    }

    @Override // mm9
    public final void R(nm9 nm9Var, View view) {
        b82 b82Var = (b82) this.c;
        wx5 wx5Var = new wx5(b82Var, (wue) this.b, view, false, false, true);
        wx5Var.h0 = true;
        e eVar = b82Var.d.n1;
        b82Var.getContext();
        b82Var.W = bn9.b(wx5Var, eVar, nm9Var, true);
    }

    public final xj0 S() {
        if (((zt8) this.b) != null) {
            return new xj0(this);
        }
        scg.i("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    @Override // uda
    public final void V(tca tcaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((oe1) tcaVar).a() + " " + i);
    }

    public final void W(int i, int i2, CharSequence charSequence) {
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
            if (U(iArr[i10], i2, charSequence)) {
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
                        qf6.j("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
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
                    i7 += ((int[][]) this.b)[qp8.F(iArr[i10])][i5];
                }
                if (i7 < i11) {
                    i11 = i7;
                    i12 = i8;
                }
                if (i == iArr[(i10 + 1) % 2]) {
                    int i15 = !z ? ((int[][]) this.b)[qp8.F(i)][i5] + 2 : 2;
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
        if (U(3, i2, charSequence)) {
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
            xi7.i(charSequence.charAt(i2), "Bad character in input: ASCII value=");
        } else {
            ((int[][]) this.b)[qp8.F(i)][i2] = i11;
            ((int[][]) this.c)[qp8.F(i)][i2] = i12;
        }
    }

    @Override // ab5
    public final float W1() {
        return ((qs0) this.c).c.getPaddingTop();
    }

    public final boolean X(int i) {
        return ((rm4) this.b).a.get(i);
    }

    @Override // mm9
    public final void Y() {
        tm9 tm9Var = ((b82) this.c).O;
        if (tm9Var != null) {
            tm9Var.e(false, true);
            int i = tm9Var.f0;
            tm9Var.g(i != 2 ? i : 0, true);
        }
    }

    @Override // mm9
    public final wx5 Z(View view) {
        b82 b82Var = (b82) this.c;
        wx5 wx5Var = new wx5(b82Var, (wue) this.b, view, false, false, true);
        b82Var.W = wx5Var;
        return wx5Var;
    }

    @Override // li4, cz9
    public final void a(float f2) {
        jl3 jl3Var = (jl3) this.c;
        if (f2 != 1.0f || jl3Var.i0[1].getVisibility() == 0 || jl3Var.o2) {
            boolean z = jl3Var.n3;
            il3[] il3VarArr = jl3Var.i0;
            if (z) {
                il3VarArr[0].setTranslationX((-f2) * r2.getMeasuredWidth());
                jl3Var.i0[1].setTranslationX(r2[0].getMeasuredWidth() - (f2 * jl3Var.i0[0].getMeasuredWidth()));
            } else {
                il3VarArr[0].setTranslationX(r2.getMeasuredWidth() * f2);
                jl3Var.i0[1].setTranslationX((f2 * r2[0].getMeasuredWidth()) - jl3Var.i0[0].getMeasuredWidth());
            }
            if (f2 == 1.0f) {
                il3[] il3VarArr2 = jl3Var.i0;
                il3 il3Var = il3VarArr2[0];
                il3VarArr2[0] = il3VarArr2[1];
                il3VarArr2[1] = il3Var;
                il3Var.setVisibility(8);
                jl3Var.s5(true);
                jl3Var.z5(false);
                jl3Var.P5(-1, true);
                jl3Var.D0.T = false;
                jl3Var.T2(jl3Var.i0[0]);
                jl3Var.i0[0].d.getClass();
                jl3Var.i0[1].d.getClass();
            }
        }
    }

    @Override // ab5, eb5
    public final int b(View view) {
        if (!(view instanceof wla) || !(view.getLayoutParams() instanceof dc9)) {
            return TLObject.FLAG_31;
        }
        ((qs0) this.c).c.getClass();
        int U = RecyclerView.U(view);
        return U != -1 ? U : TLObject.FLAG_31;
    }

    public final KeyListener b0(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        if (keyListener instanceof uz3) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new uz3(keyListener);
    }

    @Override // li4
    public final boolean c() {
        return !((jl3) this.c).o2;
    }

    public final boolean c0() {
        return ((th2) ((oh2) this.b).d) != null;
    }

    @Override // ab5
    public final void c1() {
        qs0 qs0Var = (qs0) this.c;
        qs0Var.b();
        qs0Var.c.invalidate();
    }

    @Override // mp2
    public final void close() {
        ((fp2) this.c).m1.C(0);
    }

    @Override // mm9
    public final void d0() {
        b82 b82Var = (b82) this.c;
        b82Var.u0();
        b82Var.v0();
    }

    @Override // xc2
    public final void dismiss() {
        switch (this.a) {
            case 14:
                ((wx5) this.b).v();
                break;
            case 17:
                o8 o8Var = ((o8[]) this.b)[0];
                if (o8Var != null) {
                    o8Var.dismiss();
                    break;
                }
                break;
            default:
                ((xg3) this.c).dismiss();
                break;
        }
    }

    public void e0(AttributeSet attributeSet, int i) {
        switch (this.a) {
            case 1:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
                c27 I = c27.I(absSeekBar.getContext(), attributeSet, e, i);
                Drawable D = I.D(0);
                if (D != null) {
                    if (D instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) D;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable s0 = s0(animationDrawable.getFrame(i2), true);
                            s0.setLevel(10000);
                            animationDrawable2.addFrame(s0, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(10000);
                        D = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(D);
                }
                Drawable D2 = I.D(1);
                if (D2 != null) {
                    absSeekBar.setProgressDrawable(s0(D2, false));
                }
                I.N();
                return;
            default:
                TypedArray obtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, v69.i, i, 0);
                try {
                    boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
                    obtainStyledAttributes.recycle();
                    o0(z);
                    return;
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    @Override // ab5
    public final int e2() {
        return ((qs0) this.c).d.J;
    }

    @Override // li4, cz9
    public final void f() {
        ((jl3) this.c).Z4(true, false);
    }

    @Override // mm9
    public final void f0(lm9 lm9Var, View view) {
        b82 b82Var = (b82) this.c;
        wx5 wx5Var = new wx5(b82Var, (wue) this.b, view, false, false, true);
        wx5Var.h0 = true;
        b82Var.W = bn9.c(wx5Var, b82Var.d.n1, b82Var.getContext(), (wue) this.b, lm9Var, true);
    }

    @Override // ab5
    public final void f1() {
        ((qs0) this.c).c.P0(true);
    }

    @Override // ab5
    public final boolean g() {
        return !((qs0) this.c).J.L.a;
    }

    @Override // uda
    public final void g0(tca tcaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((oe1) tcaVar).a() + " " + i);
    }

    @Override // uda
    public final void h(tca tcaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((oe1) tcaVar).a() + " " + i);
        ((oh2) this.b).L(null);
    }

    public final rz3 h0(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        tm6 tm6Var = (tm6) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            nw3 nw3Var = (nw3) tm6Var.b;
            if (!(inputConnection instanceof rz3)) {
                inputConnection = new rz3((EditText) nw3Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (rz3) inputConnection2;
    }

    @Override // ab5
    public final void h2(int i, boolean z) {
        qs0 qs0Var = (qs0) this.c;
        ks0 ks0Var = qs0Var.c;
        if (z) {
            rja rjaVar = qs0Var.J;
            qs0Var.b = i;
            rjaVar.H = i;
            oia.G(i);
        }
        ks0Var.K1();
        pm.a4(ks0Var);
        qs0Var.b();
        ks0Var.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023 A[RETURN] */
    @Override // mm9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(float f2) {
        boolean z;
        tm9 tm9Var = ((b82) this.c).O;
        if (tm9Var != null) {
            FrameLayout frameLayout = tm9Var.L;
            if (frameLayout != null) {
                frameLayout.getLocationOnScreen(new int[2]);
                if (f2 >= r3[1]) {
                    z = true;
                    tm9Var.e(z, true);
                    if (!z) {
                        return true;
                    }
                }
            }
            z = false;
            tm9Var.e(z, true);
            if (!z) {
            }
        }
        return false;
    }

    @Override // eb5
    public final int j() {
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c5, code lost:
    
        if ((r10 & (-1537)) != 0) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0182  */
    @Override // li4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(oi4 oi4Var) {
        org.telegram.ui.ActionBar.a aVar;
        mf7 mf7Var;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        mf7 mf7Var2;
        mf7 mf7Var3;
        boolean z4;
        int i;
        String str;
        int i2;
        CharSequence M0;
        int i3;
        int i4;
        int i5;
        boolean z5;
        iqb O0;
        jl3 jl3Var = (jl3) this.c;
        byte b = 0;
        if (jl3Var.W0 == 0) {
            aVar = ((e) jl3Var).actionBar;
            if (!aVar.D() && jl3Var.X == 0.0f) {
                wx5 wx5Var = jl3Var.P0;
                if (wx5Var != null && wx5Var.G()) {
                    jl3Var.P0.v();
                    jl3Var.P0 = null;
                    return false;
                }
                if (oi4Var.getId() != jl3Var.D0.getDefaultTabId()) {
                    ArrayList V0 = jl3Var.getMessagesController().V0();
                    int id = oi4Var.getId();
                    if (V0 != null && id >= 0 && id < V0.size()) {
                        mf7Var = (mf7) V0.get(oi4Var.getId());
                        z = mf7Var != null;
                        boolean[] zArr = {true};
                        gg7 messagesController = jl3Var.getMessagesController();
                        arrayList = new ArrayList(!z ? messagesController.Y0(jl3Var.b3) : messagesController.y);
                        if (mf7Var == null) {
                            mf7Var2 = (mf7) jl3Var.getMessagesController().V0().get(oi4Var.getId());
                            int i6 = 0;
                            int i7 = i6;
                            if (mf7Var2 != null) {
                                while (i7 < arrayList.size()) {
                                    if (!mf7Var2.a(jl3Var.getAccountInstance(), ((qub) arrayList.get(i7)).id)) {
                                        arrayList.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (!mf7Var2.c()) {
                                    if (mf7Var2.i.isEmpty()) {
                                        int i8 = mf7Var2.g;
                                        int i9 = gg7.A5;
                                    }
                                    i6 = 0;
                                    if (i6 != 0) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= mf7Var2.h.size()) {
                                                break;
                                            }
                                            long longValue = ((Long) mf7Var2.h.get(i10)).longValue();
                                            if (longValue < 0 && (O0 = jl3Var.getMessagesController().O0(Long.valueOf(-longValue))) != null && yh4.q0(O0)) {
                                                zArr[0] = false;
                                                break;
                                            }
                                            i10++;
                                        }
                                    }
                                }
                                i6 = 1;
                                if (i6 != 0) {
                                }
                            }
                            if (arrayList.isEmpty()) {
                                z3 = false;
                                z2 = i6;
                            } else {
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= arrayList.size()) {
                                        z5 = true;
                                        break;
                                    }
                                    if (!jl3Var.getMessagesController().t2(((qub) arrayList.get(i11)).id, 0L, null)) {
                                        z5 = false;
                                        break;
                                    }
                                    i11++;
                                }
                                z3 = !z5;
                                z2 = i6;
                            }
                        } else {
                            z2 = 0;
                            z3 = false;
                            mf7Var2 = null;
                        }
                        if (z) {
                            jl3Var.getMessagesController().getClass();
                            if (mf7Var2 != null && (mf7Var2.g & 64) == 0) {
                                mf7Var3 = mf7Var2;
                            }
                            mf7Var3 = null;
                        } else {
                            ArrayList V02 = jl3Var.getMessagesController().V0();
                            for (int i12 = 0; i12 < V02.size(); i12++) {
                                if (((mf7) V02.get(i12)).d()) {
                                    mf7Var3 = (mf7) V02.get(i12);
                                    break;
                                }
                            }
                            mf7Var3 = null;
                        }
                        z4 = mf7Var3 == null && jl3Var.getMessagesController().w0(mf7Var3);
                        boolean z6 = false;
                        for (i = 0; i < arrayList.size(); i++) {
                            if (((qub) arrayList.get(i)).unread_mark || ((qub) arrayList.get(i)).unread_count > 0) {
                                z6 = true;
                            }
                        }
                        wx5 K = wx5.K(jl3Var, oi4Var);
                        al3 al3Var = new al3(b);
                        Paint paint = new Paint(1);
                        al3Var.b = paint;
                        al3Var.c = new RectF();
                        paint.setColor(jl3Var.getThemedColor(ave.A8));
                        K.Z(al3Var);
                        K.l(org.telegram.messenger.beta.R.drawable.tabs_reorder, rf6.M0(2131750628, null), new qb3((Object) this, (byte) 14), jl3Var.getMessagesController().V0().size() <= 1);
                        if (z) {
                            str = null;
                            i2 = 2131750704;
                        } else {
                            i2 = 2131750703;
                            str = null;
                        }
                        K.b(org.telegram.messenger.beta.R.drawable.msg_edit, rf6.M0(i2, str), new zk3(this, z, mf7Var), false);
                        boolean z7 = mf7Var == null && !arrayList.isEmpty();
                        if (z3) {
                            M0 = rf6.M0(2131750618, null);
                            i3 = org.telegram.messenger.beta.R.drawable.msg_unmute;
                        } else {
                            M0 = rf6.M0(2131750660, null);
                            i3 = org.telegram.messenger.beta.R.drawable.msg_mute;
                        }
                        boolean z8 = z;
                        K.l(i3, M0, new kd7((Object) this, (Object) arrayList, z3, (byte) 17), z7);
                        K.l(org.telegram.messenger.beta.R.drawable.msg_markread, rf6.M0(2131748288, null), new jf3(this, arrayList, (byte) 7), z6);
                        boolean z9 = mf7Var3 == null;
                        if (z4) {
                            i4 = org.telegram.messenger.beta.R.drawable.msg_markunread;
                            i5 = 2131750620;
                        } else {
                            i4 = org.telegram.messenger.beta.R.drawable.msg_discussion;
                            i5 = 2131750624;
                        }
                        K.l(i4, rf6.M0(i5, null), new zk3(this, mf7Var3, z4), z9);
                        K.l(org.telegram.messenger.beta.R.drawable.msg_share, yh4.M0((mf7Var2 == null && mf7Var2.e()) ? -1 : 0, rf6.M0(2131748561, null), true), new ov2(this, zArr, mf7Var2, (byte) 5), z2);
                        K.m(org.telegram.messenger.beta.R.drawable.msg_delete, new jf3(this, mf7Var, (byte) 8), rf6.M0(2131750710, null), !z8, true);
                        K.s = (short) 96;
                        K.i = (byte) 3;
                        K.d0(pm.M(-12.0f), pm.M(-4.0f));
                        K.c0();
                        jl3Var.P0 = K;
                        return true;
                    }
                }
                mf7Var = null;
                if (mf7Var != null) {
                }
                boolean[] zArr2 = {true};
                gg7 messagesController2 = jl3Var.getMessagesController();
                arrayList = new ArrayList(!z ? messagesController2.Y0(jl3Var.b3) : messagesController2.y);
                if (mf7Var == null) {
                }
                if (z) {
                }
                if (mf7Var3 == null) {
                }
                boolean z62 = false;
                while (i < arrayList.size()) {
                }
                wx5 K2 = wx5.K(jl3Var, oi4Var);
                al3 al3Var2 = new al3(b);
                Paint paint2 = new Paint(1);
                al3Var2.b = paint2;
                al3Var2.c = new RectF();
                paint2.setColor(jl3Var.getThemedColor(ave.A8));
                K2.Z(al3Var2);
                K2.l(org.telegram.messenger.beta.R.drawable.tabs_reorder, rf6.M0(2131750628, null), new qb3((Object) this, (byte) 14), jl3Var.getMessagesController().V0().size() <= 1);
                if (z) {
                }
                K2.b(org.telegram.messenger.beta.R.drawable.msg_edit, rf6.M0(i2, str), new zk3(this, z, mf7Var), false);
                if (mf7Var == null) {
                }
                if (z3) {
                }
                boolean z82 = z;
                K2.l(i3, M0, new kd7((Object) this, (Object) arrayList, z3, (byte) 17), z7);
                K2.l(org.telegram.messenger.beta.R.drawable.msg_markread, rf6.M0(2131748288, null), new jf3(this, arrayList, (byte) 7), z62);
                if (mf7Var3 == null) {
                }
                if (z4) {
                }
                K2.l(i4, rf6.M0(i5, null), new zk3(this, mf7Var3, z4), z9);
                K2.l(org.telegram.messenger.beta.R.drawable.msg_share, yh4.M0((mf7Var2 == null && mf7Var2.e()) ? -1 : 0, rf6.M0(2131748561, null), true), new ov2(this, zArr2, mf7Var2, (byte) 5), z2);
                K2.m(org.telegram.messenger.beta.R.drawable.msg_delete, new jf3(this, mf7Var, (byte) 8), rf6.M0(2131750710, null), !z82, true);
                K2.s = (short) 96;
                K2.i = (byte) 3;
                K2.d0(pm.M(-12.0f), pm.M(-4.0f));
                K2.c0();
                jl3Var.P0 = K2;
                return true;
            }
        }
        return false;
    }

    public final void k0(long j, byte[] bArr) {
        char c;
        long j2;
        int i = ws7.t2;
        q40 q40Var = (q40) this.c;
        if (q40Var.h) {
            q40Var.h = false;
            q40Var.b.i();
            return;
        }
        e50 e50Var = q40Var.b;
        e50Var.getClass();
        e50.s();
        b50 b50Var = e50Var.z;
        xv6 xv6Var = null;
        File file = (e50Var.G != 5 || b50Var == null) ? null : b50Var.b;
        pr6 pr6Var = (pr6) this.b;
        if (file == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Preview file is unavailable");
            MediaController mediaController = pr6Var.a;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            qe4.e("AudioRecorderV2 failed", illegalStateException);
            ws7.f(mediaController.j1).k(ws7.o2, Integer.valueOf(mediaController.i1));
            mediaController.s(false);
            return;
        }
        MediaController mediaController2 = pr6Var.a;
        mediaController2.k1 = file;
        mediaController2.l1 = j;
        mediaController2.E0(file, j, bArr);
        xv6 xv6Var2 = mediaController2.F1;
        mediaController2.F1 = null;
        ws7.f(mediaController2.j1).k(ws7.q2, new Object[0]);
        int i2 = mediaController2.j1;
        if (xv6Var2 != null) {
            ws7.f(i2).k(i, Integer.valueOf(mediaController2.i1), mediaController2.h1, file.getAbsolutePath(), Boolean.TRUE, Float.valueOf(xv6Var2.d), Float.valueOf(xv6Var2.e));
        } else {
            cw6 e0 = cw6.e0(i2);
            long j3 = mediaController2.m1;
            long j4 = mediaController2.n1;
            String absolutePath = file.getAbsolutePath();
            boolean z = mediaController2.D1;
            if (mediaController2.h1 == null) {
                c = 2;
                j2 = j3;
            } else {
                xv6Var = new xv6();
                xv6Var.a = absolutePath;
                c = 2;
                j2 = j3;
                xv6Var.b = mediaController2.l1;
                xv6Var.c = z;
                xv6Var.d = 0.0f;
                xv6Var.e = 1.0f;
            }
            e0.F1(j2, j4, xv6Var);
            ws7 f2 = ws7.f(mediaController2.j1);
            Integer valueOf = Integer.valueOf(mediaController2.i1);
            TLRPC.TL_document tL_document = mediaController2.h1;
            String absolutePath2 = file.getAbsolutePath();
            Object[] objArr = new Object[3];
            objArr[0] = valueOf;
            objArr[1] = tL_document;
            objArr[c] = absolutePath2;
            f2.k(i, objArr);
        }
        if (xv6Var2 == null) {
            mediaController2.W(false);
            MediaController.h0(false);
        }
    }

    @Override // t81
    public final void l(a81 a81Var, k81 k81Var, boolean z) {
        xg3 xg3Var = (xg3) this.c;
        wg3 wg3Var = xg3Var.R1;
        if (k81Var != null) {
            ((l81) this.b).i(k81Var);
            xg3Var.Y1.e();
            l81 l81Var = xg3Var.a2;
            k85[] k85VarArr = xg3Var.V1;
            bh2[] bh2VarArr = xg3Var.W1;
            bh2 bh2Var = bh2VarArr[0];
            if (bh2Var != null) {
                k85 k85Var = k85VarArr[0];
                boolean z2 = l81Var.m;
                k85Var.b = z2;
                bh2Var.c(z2, true);
            }
            bh2 bh2Var2 = bh2VarArr[1];
            if (bh2Var2 != null) {
                k85 k85Var2 = k85VarArr[1];
                boolean z3 = l81Var.n;
                k85Var2.b = z3;
                bh2Var2.c(z3, true);
            }
            bh2 bh2Var3 = bh2VarArr[2];
            if (bh2Var3 != null) {
                k85 k85Var3 = k85VarArr[2];
                boolean z4 = l81Var.o;
                k85Var3.b = z4;
                bh2Var3.c(z4, true);
            }
            bh2 bh2Var4 = bh2VarArr[3];
            if (bh2Var4 != null) {
                k85 k85Var4 = k85VarArr[3];
                boolean z5 = l81Var.p;
                k85Var4.b = z5;
                bh2Var4.c(z5, true);
            }
            bh2 bh2Var5 = bh2VarArr[4];
            if (bh2Var5 != null) {
                k85 k85Var5 = k85VarArr[4];
                boolean z6 = l81Var.q;
                k85Var5.b = z6;
                bh2Var5.c(z6, true);
            }
            xg3Var.U1.a(wg3Var.d(), true);
            wg3Var.c(true);
        }
    }

    @Override // ab5
    public final void l0() {
        ((qs0) this.c).c.K1();
    }

    @Override // m25
    public final EGLContext m(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext h2 = wng.h((EGLContext) this.b, eGLDisplay, i, iArr);
        ((ArrayList) this.c).add(h2);
        return h2;
    }

    public final void m0(zh2 zh2Var) {
        wh2 wh2Var;
        zh2 zh2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        oh2 oh2Var = (oh2) this.b;
        zh2 zh2Var3 = (zh2) oh2Var.c;
        if (up.x()) {
            if (zh2Var3 != null) {
                ArrayList arrayList = zh2Var3.a;
                if (zh2Var != null && arrayList.size() == zh2Var.a.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        yh2 b = zh2Var3.b(i);
                        yh2 b2 = zh2Var.b(i);
                        if (b == null) {
                            if (b2 == null) {
                            }
                        } else if (b2 != null && Objects.equals(b.a, b2.a) && Objects.equals(b.b, b2.b) && Objects.equals(b.c, b2.c) && b.d.equals(b2.d) && b.e == b2.e && b.f == b2.f) {
                        }
                    }
                    return;
                }
            } else if (zh2Var == null) {
                return;
            }
        }
        if (((th2) oh2Var.d) != null && zh2Var != null) {
            oh2Var.h(zh2Var);
        }
        if (((th2) oh2Var.d) != null && (zh2Var2 = (zh2) oh2Var.c) != null) {
            oh2Var.J(zh2Var2);
        }
        if (zh2Var != null && zh2Var.a.size() > 0 && !zh2Var.b(0).a.startsWith("audio/") && (wh2Var = (wh2) oh2Var.b) != null) {
            wh2Var.k(null, null);
        }
        th2 th2Var = (th2) oh2Var.d;
        if (th2Var != null && zh2Var != null) {
            th2Var.d = zh2Var;
            th2Var.g = 0;
            th2Var.h = 0;
            th2Var.p();
        }
        oh2Var.c = zh2Var;
    }

    @Override // ab5
    public final Object n(int i) {
        ls0 ls0Var = ((qs0) this.c).n;
        if (i < 0) {
            return null;
        }
        if (i < ls0Var.d.size()) {
            return ls0Var.d.get(i);
        }
        int size = i - ls0Var.d.size();
        f8b f8bVar = ls0Var.e;
        if (f8bVar == null || size >= f8bVar.i.size()) {
            return null;
        }
        return ls0Var.e.i.get(size);
    }

    @Override // ab5
    public final void n0(float f2, float f3, int i, int i2) {
        qs0 qs0Var = (qs0) this.c;
        ngf ngfVar = qs0Var.d;
        ngfVar.x1(i);
        ks0 ks0Var = qs0Var.c;
        qs0Var.d(ks0Var.getWidth());
        ks0Var.e0();
        if (i2 >= 0) {
            f2 = f3;
        } else {
            i2 = 0;
        }
        ngfVar.g1(i2, Math.round(f2) - ks0Var.getPaddingTop());
    }

    @Override // mm9
    public final void o(cq9 cq9Var, String str) {
        b82 b82Var = (b82) this.c;
        o4f o4fVar = b82Var.P;
        if (o4fVar == null) {
            wue wueVar = (wue) this.b;
            o4fVar = new o4f(new y72((Object) this, (Object) wueVar, (byte) 0), wueVar);
            b82Var.P = o4fVar;
        }
        o4fVar.k(cq9Var, str);
    }

    public final void o0(boolean z) {
        b14 b14Var = (b14) ((nw3) ((tm6) this.c).b).c;
        if (b14Var.c != z) {
            if (b14Var.b != null) {
                mz3 a = mz3.a();
                a14 a14Var = b14Var.b;
                a.getClass();
                e7i.a(a14Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(a14Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            b14Var.c = z;
            if (z) {
                b14.a(b14Var.a, mz3.a().b());
            }
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        switch (this.a) {
            case 18:
                ArrayList d2 = ((gf2) this.b).d(7);
                we2 we2Var = (we2) this.c;
                ws7.f(we2Var.a).d(new sa2(this, d2, (byte) 9));
                we2Var.T1 = false;
                break;
            default:
                xl1 xl1Var = (xl1) this.c;
                for (e14 e14Var : (List) obj) {
                    if (((gwe) this.b).equals(e14Var.c)) {
                        e14Var.l();
                        xl1Var.onComplete(e14Var);
                        break;
                    }
                }
                xl1Var.onComplete(null);
                break;
        }
    }

    @Override // mm9
    public final void onContentChanged() {
        b82 b82Var = (b82) this.c;
        tm9 tm9Var = b82Var.O;
        if (tm9Var != null) {
            tm9Var.setSendLoading(b82Var.N.r3());
        }
        b82Var.r0(true);
        b82Var.v0();
        t72 t72Var = b82Var.p0;
        pm.r(t72Var);
        pm.i3(t72Var, 1000L);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(jxb jxbVar) {
        switch (this.a) {
            case 18:
                Toast.makeText(((we2) this.c).getContext(), jxbVar.text, 0).show();
                break;
            default:
                ((xl1) this.c).onComplete(null);
                break;
        }
    }

    @Override // li4
    public final void p0(int i, int i2) {
        int i3 = 0;
        while (true) {
            il3[] il3VarArr = ((jl3) this.c).i0;
            if (i3 >= il3VarArr.length) {
                return;
            }
            il3 il3Var = il3VarArr[i3];
            int i4 = il3Var.h;
            if (i4 == i) {
                il3Var.h = i2;
            } else if (i4 == i2) {
                il3Var.h = i;
            }
            i3++;
        }
    }

    @Override // m25
    public final EGLSurface q(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        int[] iArr;
        int[] iArr2 = wng.e;
        if (i == 3 || i == 10) {
            iArr = wng.a;
        } else {
            if (i != 7 && i != 6) {
                qf6.j(loa.k(i, "Unsupported color transfer: "));
                return null;
            }
            iArr = wng.b;
            if (!z) {
                if (i == 6) {
                    if (!wng.s()) {
                        throw new v25("BT.2020 PQ OpenGL output isn't supported.");
                    }
                    iArr2 = wng.c;
                } else {
                    if (!wng.t("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                        throw new v25("BT.2020 HLG OpenGL output isn't supported.");
                    }
                    iArr2 = wng.d;
                }
            }
        }
        EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, wng.q(eGLDisplay, iArr), obj, iArr2, 0);
        wng.c("Error creating a new EGL surface");
        return eglCreateWindowSurface;
    }

    public final void q0(zt8 zt8Var) {
        this.b = zt8Var;
        if (zt8Var.a() != null) {
            zt8Var.a().getClass();
            String str = zt8Var.a().d;
            if (str != null) {
                this.c = str;
            }
        }
    }

    @Override // uda
    public final void r(tca tcaVar) {
        oe1 oe1Var = (oe1) tcaVar;
        Log.d("CAST_SESSION", "onSessionStarting " + oe1Var.a());
        v0(oe1Var);
    }

    public final void r0(mf7 mf7Var) {
        boolean c = mf7Var.c();
        jl3 jl3Var = (jl3) this.c;
        if (c) {
            vp4.X0(jl3Var, mf7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jl3Var.getParentActivity());
        String M0 = rf6.M0(2131750713, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131750712, null);
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.j(rf6.M0(2131751521, null), new y72((Object) this, (Object) mf7Var, (byte) 29));
        jl3Var.showDialog(bfVar);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            bwe.X(textView, ave.k7, jl3Var.getResourceProvider());
        }
    }

    @Override // ni7
    public final void s(boolean z) {
        n91 n91Var = (n91) ((r31) this.c).c;
        n91Var.y.finishFragment();
        wu1 wu1Var = (wu1) this.b;
        q91 q91Var = n91Var.y;
        wu1Var.q6(q91Var.T, q91Var.U + 86400, z);
    }

    public final Drawable s0(Drawable drawable, boolean z) {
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
            drawableArr[i] = s0(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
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

    @Override // eb5
    public final int t() {
        return pm.M(18.0f);
    }

    @Override // ab5
    public final boolean t0(float f2) {
        qs0 qs0Var = (qs0) this.c;
        ks0 ks0Var = qs0Var.c;
        rja rjaVar = qs0Var.J;
        return (qs0Var.a == null || qs0Var.getParent() == null || rjaVar.n.getCurrentView() != qs0Var || rjaVar.L.r1 || qs0Var.y || qs0Var.n.b() <= 0 || ks0Var.getFastScroll().n || f2 < ((float) (ks0Var.getPaddingTop() - pm.M(2.0f)))) ? false : true;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        fz2 fz2Var = (fz2) this.c;
        if (bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
            }
            boolean booleanValue = bool.booleanValue();
            b73 b73Var = fz2Var.b;
            if (booleanValue) {
                b73Var.h.trySetResult(null);
                return ((Task) this.b).onSuccessTask((p03) fz2Var.e.b, new jt2((Object) this, (byte) 27));
            }
            une.b("An invalid data collection token was used.");
            return null;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
        }
        xf4 xf4Var = fz2Var.g;
        Iterator it = xf4.e(((File) xf4Var.c).listFiles(fz2.r)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        xf4 xf4Var2 = fz2Var.m.b.b;
        n03.b(xf4.e(((File) xf4Var2.e).listFiles()));
        n03.b(xf4.e(((File) xf4Var2.f).listFiles()));
        n03.b(xf4.e(((File) xf4Var2.h).listFiles()));
        fz2Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override // mm9
    public final void u(int i) {
        ((b82) this.c).k0(74, i);
    }

    @Override // li4
    public final int u0(int i) {
        jl3 jl3Var = (jl3) this.c;
        if (jl3Var.W0 == 3) {
            return 0;
        }
        if (i == jl3Var.D0.getDefaultTabId()) {
            return jl3Var.getMessagesStorage().O;
        }
        ArrayList V0 = jl3Var.getMessagesController().V0();
        if (i < 0 || i >= V0.size()) {
            return 0;
        }
        return ((mf7) jl3Var.getMessagesController().V0().get(i)).d;
    }

    @Override // eb5
    public final void v(Canvas canvas, View view, long j) {
        ((qs0) this.c).c.drawChild(canvas, view, j);
    }

    public final void v0(oe1 oe1Var) {
        oh2 oh2Var = (oh2) this.b;
        if (oe1Var != null) {
            z6i.e("Must be called from the main thread.");
            ie9 ie9Var = oe1Var.j;
            String a = oe1Var.a();
            if (TextUtils.isEmpty(a) || ie9Var == null) {
                return;
            }
            th2 th2Var = (th2) oh2Var.d;
            if (th2Var == null || !TextUtils.equals(th2Var.c.a(), a)) {
                oh2Var.L(new th2(oe1Var, (tda) this.c, ie9Var));
                z6i.e("Must be called from the main thread.");
                CastDevice castDevice = oe1Var.k;
                String str = castDevice != null ? castDevice.d : null;
                PhotoViewer q0 = PhotoViewer.q0();
                wh2.h();
                if (q0.I == null || q0.i0 == null || !q0.W0()) {
                    return;
                }
                new j41(q0.i0, new j63()).Q(org.telegram.messenger.beta.R.raw.forward, 36, !TextUtils.isEmpty(str) ? rf6.a0(null, null, 2131752025, str) : rf6.M0(2131752026, null)).j();
            }
        }
    }

    @Override // mm9
    public final void w() {
        b82 b82Var = (b82) this.c;
        om9 om9Var = b82Var.N;
        tm9 tm9Var = b82Var.O;
        if (tm9Var != null) {
            cm9 cm9Var = om9Var.y3;
            int i = (cm9Var != null && cm9Var.w() && om9Var.N4()) ? 1 : 0;
            if (tm9Var.e0 == 2) {
                tm9Var.f0 = i;
            } else {
                tm9Var.g(i, true);
            }
            if (i != 0) {
                b82Var.t0();
            }
        }
        b82Var.w0();
    }

    public final void w0(ArrayList arrayList) {
        rw7 rw7Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((qw7) arrayList.get(i)).a == 1) {
                try {
                    rw7Var = new rw7((qw7) arrayList.get(i));
                } catch (pw7 unused) {
                    rw7Var = null;
                }
                this.c = rw7Var;
            }
        }
    }

    @Override // uda
    public final void x(tca tcaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((oe1) tcaVar).a() + " " + i);
    }

    public final int x0(int i) {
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

    @Override // ab5
    public final int x1(Object obj) {
        f8b f8bVar;
        ls0 ls0Var = ((qs0) this.c).n;
        int indexOf = ls0Var.d.indexOf(obj);
        if (indexOf >= 0) {
            return indexOf;
        }
        if (!(obj instanceof z77) || (f8bVar = ls0Var.e) == null) {
            return TLObject.FLAG_31;
        }
        z77 z77Var = (z77) obj;
        ArrayList arrayList = f8bVar.i;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            z77 z77Var2 = (z77) arrayList.get(i);
            if (z77Var2 == z77Var || z77Var2.j1() == z77Var.j1()) {
                return ls0Var.d.size() + i;
            }
        }
        return TLObject.FLAG_31;
    }

    @Override // uda
    public final void y(tca tcaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((oe1) tcaVar).a());
    }

    @Override // uda
    public final void y0(tca tcaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((oe1) tcaVar).a() + " " + str);
    }

    @Override // m25
    public final t25 z(int i, int i2, int i3) {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        wng.d();
        GLES20.glBindFramebuffer(36160, iArr[0]);
        wng.d();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
        wng.d();
        return new t25(i, iArr[0], i2, i3);
    }

    @Override // uda
    public final void z0(tca tcaVar, String str) {
        oe1 oe1Var = (oe1) tcaVar;
        Log.d("CAST_SESSION", "onSessionStarted " + oe1Var.a() + " " + str);
        v0(oe1Var);
    }

    @Override // t81
    public final void B1() {
    }

    @Override // ab5
    public final void T() {
    }

    @Override // t81
    public final void clear() {
    }

    @Override // xc2
    public final void p() {
    }

    @Override // w80
    public final void p1() {
    }

    private final void i0(Throwable th) {
    }

    private final void j0(Throwable th) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
        byte b = this.a;
    }

    public /* synthetic */ uh2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ uh2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ uh2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ uh2(byte b, boolean z) {
        this.a = b;
    }

    public uh2(xf4 xf4Var) {
        this.a = (byte) 2;
        this.b = xf4Var;
        this.c = f;
    }

    public uh2(EditText editText) {
        this.a = (byte) 5;
        this.b = editText;
        this.c = new tm6(editText);
    }

    public uh2(Context context) {
        this.a = (byte) 25;
        this.b = context.getApplicationContext();
        this.c = new ta3((byte) 16);
    }

    public uh2(r73 r73Var) {
        this.a = (byte) 24;
        t41 t41Var = new t41((byte) 0);
        t41Var.c = new jri((byte) 18);
        this.c = t41Var;
        this.b = r73Var;
    }

    public uh2(rm4 rm4Var, SparseArray sparseArray) {
        this.a = (byte) 4;
        this.b = rm4Var;
        SparseBooleanArray sparseBooleanArray = rm4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = rm4Var.a(i);
            cl clVar = (cl) sparseArray.get(a);
            clVar.getClass();
            sparseArray2.append(a, clVar);
        }
        this.c = sparseArray2;
    }

    public uh2(qs0 qs0Var) {
        this.a = (byte) 10;
        this.c = qs0Var;
        this.b = new o12();
    }

    @Override // eb5
    public final void d(Canvas canvas, float f2, float f3, float f4, float f5, boolean z) {
    }
}
