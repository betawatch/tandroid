// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.util.LongSparseArray;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.window.OnBackInvokedDispatcher;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class gib implements zr7, xg0 {
    public static boolean A1;
    public static boolean D1;
    public static boolean x1;
    public static TL_stories.StoryItem z1;
    public fib A0;
    public wd6 B0;
    public yhb C0;
    public SurfaceView D0;
    public xd6 E0;
    public boolean F;
    public Uri F0;
    public ValueAnimator G;
    public z30 G0;
    public ValueAnimator H;
    public boolean H0;
    public ValueAnimator I;
    public boolean I0;
    public long J;
    public final bo J0;
    public int K;
    public boolean K0;
    public float L;
    public boolean L0;
    public float M;
    public final ArrayList M0;
    public bcb N;
    public boolean N0;
    public float O;
    public pbb O0;
    public float P;
    public int P0;
    public float Q;
    public TL_stories.PeerStories Q0;
    public float R;
    public boolean R0;
    public float S;
    public boolean S0;
    public float T;
    public TL_stories.StoryItem T0;
    public int U0;
    public float V;
    public boolean V0;
    public float W;
    public int[] W0;
    public float X;
    public boolean X0;
    public float Y;
    public boolean Y0;
    public float Z;
    public boolean Z0;
    public float a0;
    public boolean a1;
    public boolean b0;
    public final va8 b1;
    public float c0;
    public boolean c1;
    public boolean d0;
    public scb d1;
    public float e0;
    public final LongSparseIntArray e1;
    public final e f;
    public float f0;
    public boolean f1;
    public boolean g0;
    public boolean g1;
    public int h;
    public boolean h0;
    public boolean h1;
    public boolean i0;
    public boolean i1;
    public GestureDetector j0;
    public boolean j1;
    public boolean k0;
    public boolean k1;
    public boolean l0;
    public boolean l1;
    public boolean m0;
    public boolean m1;
    public WindowManager n;
    public boolean n0;
    public ncb n1;
    public whb o0;
    public va8 o1;
    public boolean p1;
    public int q0;
    public float q1;
    public WindowManager.LayoutParams r;
    public boolean r0;
    public boolean r1;
    public uhb s;
    public float s0;
    public boolean s1;
    public final dib t0;
    public long t1;
    public cib u0;
    public bk9 u1;
    public Dialog v0;
    public ValueAnimator v1;
    public vhb w;
    public xg0 w0;
    public boolean w1;
    public q9a x;
    public boolean x0;
    public boolean y;
    public final ArrayList y0;
    public ux z0;
    public static final ArrayList y1 = new ArrayList();
    public static float B1 = 1.0f;
    public static boolean C1 = true;
    public static final LongSparseArray E1 = new LongSparseArray();
    public boolean a = lka.X;
    public boolean b = true;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public final w73 E = new w73();
    public final RectF U = new RectF();
    public final float[] p0 = new float[2];

    public gib(e eVar) {
        dib dibVar = new dib();
        dibVar.k = 1.0f;
        this.t0 = dibVar;
        this.y0 = new ArrayList();
        this.H0 = true;
        this.J0 = new bo((int[]) null);
        this.M0 = new ArrayList();
        this.Z0 = false;
        this.b1 = new va8(this, (byte) 4);
        this.e1 = new LongSparseIntArray();
        new Paint(1);
        this.f = eVar;
    }

    public static boolean B(s87 s87Var) {
        if (z1 != null) {
            return (s87Var.D == 23 || s87Var.Y4()) && !A1 && z1.messageId == s87Var.e1() && z1.messageType != 3;
        }
        return false;
    }

    public static void N(long j, TL_stories.StoryItem storyItem, Editable editable) {
        if (j == 0 || storyItem == null) {
            return;
        }
        E1.put(j + (j >> 16) + (storyItem.id << 16), editable);
    }

    public static CharSequence y(long j, TL_stories.StoryItem storyItem) {
        if (j == 0 || storyItem == null) {
            return "";
        }
        return (CharSequence) E1.get(j + (j >> 16) + (storyItem.id << 16), "");
    }

    public final boolean A() {
        e eVar;
        if (this.X0 || this.Z0 || this.Y0 || this.L0 || this.r0 || this.y || this.v0 != null || this.w0 != null || this.H0 || this.I0 || this.V != 1.0f || this.f0 != 0.0f || this.i1) {
            return true;
        }
        if ((this.l1 && this.a) || this.k1 || this.j1 || this.p1 || this.W != 0.0f || this.u1 != null) {
            return true;
        }
        return (!this.b || (eVar = this.f) == null || eVar.getLastStoryViewer() == this) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        TL_stories.StoryItem storyItem;
        nb8 currentPeerView;
        int selectedPosition;
        this.d = true;
        dib dibVar = this.t0;
        ImageReceiver imageReceiver = dibVar.b;
        if (imageReceiver != null) {
            imageReceiver.v0(true, true);
        }
        ImageReceiver imageReceiver2 = dibVar.c;
        if (imageReceiver2 != null) {
            imageReceiver2.setAlpha(1.0f);
            dibVar.c.v0(true, true);
        }
        if (this.O0 != null && (currentPeerView = this.o0.getCurrentPeerView()) != null && (selectedPosition = currentPeerView.getSelectedPosition()) >= 0 && selectedPosition < this.O0.i.size()) {
            this.U0 = ((s87) this.O0.i.get(selectedPosition)).e1();
        }
        if (this.u0 != null) {
            long currentDialogId = this.o0.getCurrentDialogId();
            int i = this.U0;
            if (this.O0 instanceof rbb) {
                nb8 currentPeerView2 = this.o0.getCurrentPeerView();
                int selectedPosition2 = currentPeerView2 == null ? 0 : currentPeerView2.getSelectedPosition();
                if (currentPeerView2 != null) {
                    ArrayList arrayList = currentPeerView2.p1;
                    if (selectedPosition2 >= 0 && selectedPosition2 < arrayList.size()) {
                        storyItem = (TL_stories.StoryItem) arrayList.get(selectedPosition2);
                        if (storyItem != null) {
                            currentDialogId = storyItem.dialogId;
                            i = storyItem.id;
                        }
                    }
                }
                storyItem = null;
                if (storyItem != null) {
                }
            }
            this.u0.C(currentDialogId, i, new va8(this, (byte) 5));
        }
    }

    public final void D(boolean z) {
        Activity X = ol.X(this.f.getContext());
        if (X != null) {
            try {
                X.setRequestedOrientation(z ? 1 : -1);
            } catch (Exception unused) {
            }
            if (z) {
                X.getWindow().addFlags(128);
            } else {
                X.getWindow().clearFlags(128);
            }
        }
    }

    public final void E(int i, Context context, TL_stories.StoryItem storyItem, ecb ecbVar) {
        if (storyItem != null) {
            this.h = i;
            if (storyItem.dialogId <= 0 || yg7.s1(i).X1(Long.valueOf(storyItem.dialogId)) != null) {
                if (storyItem.dialogId >= 0 || yg7.s1(this.h).M0(Long.valueOf(-storyItem.dialogId)) != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem.dialogId));
                    F(i, context, storyItem, arrayList, 0, null, null, ecbVar, false);
                }
            }
        }
    }

    public final void F(int i, Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i2, pbb pbbVar, TL_stories.PeerStories peerStories, cib cibVar, boolean z) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        boolean D12 = ol.D1(context);
        ArrayList arrayList2 = this.y0;
        if (!D12) {
            arrayList2.clear();
            return;
        }
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        if (this.n0) {
            arrayList2.clear();
            return;
        }
        B1 = 1.0f;
        fib fibVar = this.A0;
        if (fibVar != null) {
            fibVar.setSpeed(1.0f);
        }
        boolean z2 = (ol.P1() || this.r1) ? false : true;
        this.b = z2;
        this.a = lka.X && z2;
        this.U0 = storyItem == null ? 0 : storyItem.messageId;
        this.N0 = storyItem != null && pbbVar == null && peerStories == null;
        this.S0 = false;
        if (storyItem != null) {
            this.T0 = storyItem;
            z1 = storyItem;
        }
        this.O0 = pbbVar;
        this.Q0 = peerStories;
        this.u0 = cibVar;
        this.R0 = z;
        this.h = i;
        this.X = 0.0f;
        this.Y = 0.0f;
        whb whbVar = this.o0;
        if (whbVar != null) {
            whbVar.setHorizontalProgressToDismiss(0.0f);
            this.o0.G0 = 0;
        }
        this.e0 = 0.0f;
        this.a0 = 0.0f;
        this.m0 = false;
        this.W = 0.0f;
        this.n0 = true;
        this.a1 = false;
        this.Z0 = false;
        this.e1.clear();
        ol.r(this.b1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.r = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        layoutParams.softInputMode = 16;
        ol.m(layoutParams);
        this.r.flags = -2147417728;
        this.H0 = false;
        this.c1 = false;
        e Q = LaunchActivity.Q();
        if (this.s == null) {
            this.j0 = new GestureDetector(new qhb(this));
            this.s = new uhb(this, context, Q);
        }
        if (this.w == null) {
            this.w = new vhb(this, context);
            whb whbVar2 = new whb(this, this.h, context, this, this.E);
            this.o0 = whbVar2;
            whbVar2.setDelegate(new xhb(this, pbbVar, arrayList, context));
            this.w.addView(this.o0, sye.e(-1, -1, 1));
            this.z0 = new ux(context);
            if (this.a) {
                SurfaceView surfaceView = new SurfaceView(context);
                this.D0 = surfaceView;
                surfaceView.setZOrderMediaOverlay(false);
                this.D0.setZOrderOnTop(false);
                this.z0.addView(this.D0);
            } else {
                yhb yhbVar = new yhb(this, context);
                this.C0 = yhbVar;
                this.z0.addView(yhbVar);
            }
            xd6 xd6Var = new xd6(context, this.h);
            this.E0 = xd6Var;
            xd6Var.setVisibility(8);
            this.z0.addView(this.E0);
            scb scbVar = new scb(context);
            Paint paint = new Paint(1);
            scbVar.a = paint;
            scbVar.c = new opa((Object) scbVar, (byte) 8);
            scbVar.d = new tm(scbVar);
            scbVar.e = new tm(scbVar);
            paint.setColor(-1);
            this.d1 = scbVar;
            this.w.addView(scbVar, sye.d(-1, -1.0f, 0, 4.0f, 0.0f, 4.0f, 0.0f));
        }
        xd6 xd6Var2 = this.E0;
        if (xd6Var2 != null) {
            xd6Var2.setAccount(this.h);
        }
        ol.C2(this.z0);
        this.s.addView(this.z0);
        SurfaceView surfaceView2 = this.D0;
        byte b = 4;
        if (surfaceView2 != null) {
            surfaceView2.setVisibility(4);
        }
        ol.C2(this.w);
        this.s.addView(this.w);
        this.s.setClipChildren(false);
        if (this.N0) {
            W();
        }
        whb whbVar3 = this.o0;
        if (pbbVar != null) {
            whbVar3.D(this.h, pbbVar.d, pbbVar.h());
        } else {
            int i3 = this.h;
            whbVar3.B0 = arrayList;
            whbVar3.z0 = i3;
            whbVar3.setAdapter(null);
            whbVar3.setAdapter(whbVar3.A0);
            whbVar3.setCurrentItem(i2);
            whbVar3.D0 = true;
        }
        this.n = (WindowManager) context.getSystemService("window");
        if (Q == null || Q.getLayoutContainer() == null || Q.isSupportEdgeToEdge()) {
            this.b = false;
        }
        this.c = this.b && Q != null && Q.isSupportEdgeToEdge();
        vhb vhbVar = this.w;
        woa woaVar = new woa(this, (byte) 21);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(vhbVar, woaVar);
        boolean z3 = this.b;
        uhb uhbVar = this.s;
        if (z3) {
            ol.C2(uhbVar);
            this.s.setTag(R.id.sheet_attached_to_fragment_tag, new Object());
            Q.getLayoutContainer().addView(this.s);
            if (!this.c) {
                ol.W2(Q.getParentActivity(), Q.getClassGuid());
            }
        } else {
            uhbVar.setFocusable(false);
            this.w.setFocusable(false);
            this.w.setSystemUiVisibility(1792);
            ol.t3(this.n, this.s, this.r);
            this.n.addView(this.s, this.r);
            if (Build.VERSION.SDK_INT >= 33 && (findOnBackInvokedDispatcher = this.s.findOnBackInvokedDispatcher()) != null) {
                findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new gp(this, b));
            }
        }
        this.s.requestLayout();
        A1 = true;
        W();
        this.V = 0.0f;
        l();
        x1 = true;
        if (C1) {
            C1 = false;
            D1 = ((AudioManager) this.s.getContext().getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND)).getRingerMode() != 2;
        }
        if (this.b) {
            D(true);
        }
        if (!this.b) {
            y1.add(this);
        }
        if (Q != null) {
            ol.u1(Q.getFragmentView());
        }
    }

    public final void G(Context context, int i, pbb pbbVar, ecb ecbVar) {
        this.h = xgc.t0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(pbbVar.d));
        this.P0 = i;
        K(context, null, arrayList, 0, pbbVar, null, ecbVar, false);
    }

    public final void H(Context context, long j, cib cibVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        this.h = xgc.t0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j));
        wbb O1 = yg7.s1(this.h).O1();
        int i = O1.a;
        TL_stories.PeerStories x = O1.x(j);
        if (x != null) {
            int i2 = 0;
            while (true) {
                int size = x.stories.size();
                arrayList = x.stories;
                if (i2 >= size) {
                    break;
                }
                if (mcb.w(i, arrayList.get(i2))) {
                    x.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (arrayList.isEmpty() && !O1.K(j)) {
                O1.g.remove(x);
                O1.h.remove(x);
                ds7.f(i).k(ds7.y5, new Object[0]);
            }
        }
        K(context, null, arrayList2, 0, null, null, cibVar, false);
    }

    public final void I(Context context, TL_stories.PeerStories peerStories, xt8 xt8Var) {
        ArrayList<TL_stories.StoryItem> arrayList;
        if (peerStories == null || (arrayList = peerStories.stories) == null || arrayList.isEmpty()) {
            this.y0.clear();
            return;
        }
        this.h = xgc.t0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(uh3.n(peerStories.peer)));
        K(context, peerStories.stories.get(0), arrayList2, 0, null, peerStories, xt8Var, false);
    }

    public final void J(Context context, TL_stories.StoryItem storyItem, ecb ecbVar) {
        E(xgc.t0, context, storyItem, ecbVar);
    }

    public final void K(Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i, pbb pbbVar, TL_stories.PeerStories peerStories, cib cibVar, boolean z) {
        F(xgc.t0, context, storyItem, arrayList, i, pbbVar, peerStories, cibVar, z);
    }

    public final void L(e eVar) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        if (this.b) {
            Q.presentFragment(eVar);
        } else {
            Q.presentFragment(eVar);
            o(false);
        }
    }

    public final void M() {
        ArrayList arrayList;
        this.F0 = null;
        O(false);
        c(true);
        fib fibVar = this.A0;
        if (fibVar != null) {
            fibVar.release(null);
            this.A0 = null;
        }
        xd6 xd6Var = this.E0;
        if (xd6Var != null) {
            xd6Var.e(0L, null);
        }
        wd6 wd6Var = this.B0;
        if (wd6Var != null && !ae6.a(wd6Var)) {
            wd6 wd6Var2 = this.B0;
            if (wd6Var2.n) {
                wd6Var2.d();
            } else {
                wd6Var2.h();
            }
        }
        this.B0 = null;
        ae6 ae6Var = ae6.E;
        if (ae6Var != null && ae6Var.c == this) {
            ae6Var.c = null;
            yd6 yd6Var = ae6Var.w;
            LaunchActivity launchActivity = ae6Var.x;
            if (launchActivity != null) {
                if (launchActivity != null) {
                    launchActivity.a1.remove(yd6Var);
                }
                ae6Var.x = null;
            }
            rj8 rj8Var = ae6Var.a;
            if (rj8Var != null && rj8Var.f()) {
                rj8 rj8Var2 = ae6Var.a;
                if (rj8Var2.c == 0) {
                    ae6Var.a = null;
                    ae6Var.c(null);
                    rj8Var2.h();
                }
            }
        }
        int i = 0;
        while (true) {
            arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((fib) arrayList.get(i)).release(null);
            i++;
        }
        arrayList.clear();
        zl6 zl6Var = yg7.s1(this.h).O1().m;
        for (int i2 = 0; i2 < zl6Var.m(); i2++) {
            ((ipc) zl6Var.n(i2)).b(false);
        }
        if (this.b) {
            D(false);
        }
        e eVar = this.f;
        if (eVar != null) {
            eVar.removeSheet(this);
        }
        y1.remove(this);
        this.y0.clear();
        this.f0 = 0.0f;
        z1 = null;
    }

    public final void O(boolean z) {
        this.r0 = z;
        if (z) {
            opa opaVar = this.d1.c;
            ol.r(opaVar);
            opaVar.run();
        }
        U();
    }

    public final void P(boolean z) {
        nb8 currentPeerView;
        nb8 currentPeerView2;
        mb8 mb8Var;
        fib fibVar;
        z30 z30Var;
        if (this.a1 != z) {
            this.a1 = z;
            if (z && !this.f1 && (currentPeerView2 = this.o0.getCurrentPeerView()) != null && (mb8Var = currentPeerView2.I1) != null && !mb8Var.f && mb8Var.b == null) {
                if (!this.l0 && !this.k0 && (z30Var = this.G0) != null && ((fib) z30Var.c) != null) {
                    currentPeerView2.W0.invalidate();
                    vx0.e.a();
                }
                z30 z30Var2 = this.G0;
                if (z30Var2 != null && (fibVar = (fib) z30Var2.c) != null && !this.l0) {
                    fibVar.setSeeking(true);
                }
                this.l0 = true;
            }
            U();
            whb whbVar = this.o0;
            if (whbVar == null || (currentPeerView = whbVar.getCurrentPeerView()) == null) {
                return;
            }
            currentPeerView.setLongpressed(this.a1);
        }
    }

    public final void Q(boolean z) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (!this.b || launchActivity == null) {
            return;
        }
        if (z) {
            Window window = launchActivity.getWindow();
            Typeface typeface = ol.a;
            this.x0 = Build.VERSION.SDK_INT >= 26 ? a0e.a(window.getDecorView().getSystemUiVisibility(), 16) : false;
        }
        if (this.x0) {
            ol.i3(launchActivity, !z);
        }
    }

    public final void R() {
        xb xbVar;
        zv3 editField;
        nb8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView == null || currentPeerView.V1 == null || (((xbVar = currentPeerView.V2) != null && xbVar.getVisibility() == 0) || (editField = currentPeerView.V1.getEditField()) == null)) {
            h();
            return;
        }
        editField.requestFocus();
        ol.F3(editField);
        ol.e3(new va8(this, (byte) 6), 200L);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S() {
        e eVar;
        Activity X;
        z30 z30Var;
        if (this.B0 == null || (eVar = this.f) == null || this.E0 == null || (X = ol.X(eVar.getContext())) == null) {
            return;
        }
        wd6 wd6Var = this.B0;
        Bitmap bitmap = this.E0.getBitmap();
        ae6 ae6Var = ae6.E;
        if (ae6Var == null) {
            ae6Var = new ae6();
            ae6.E = ae6Var;
        }
        rj8 rj8Var = ae6Var.a;
        if (rj8Var != null && rj8Var.f()) {
            rj8 rj8Var2 = ae6Var.a;
            if (rj8Var2.c != 0) {
                if (ae6Var.b != wd6Var) {
                    rj8Var2.b();
                }
                this.B0 = null;
                z30Var = this.G0;
                if (z30Var != null) {
                    z30Var.b = null;
                }
                this.E0.e(0L, null);
                o(true);
            }
        }
        ae6Var.c = this;
        ae6Var.c(wd6Var);
        rj8 rj8Var3 = ae6Var.a;
        if (rj8Var3 == null || !rj8Var3.f()) {
            ae6Var.a = ee3.b().h(ae6Var);
        }
        sj8 i = ae6Var.a.i(X, bitmap, true);
        if (i != null) {
            if (wd6Var instanceof tv9) {
                ce6 ce6Var = new ce6(i);
                ae6Var.f = ce6Var;
                ((tv9) wd6Var).L(ce6Var);
            } else {
                ae6Var.e = new oj8(i);
                ae6Var.f().a = ae6Var.e;
                ((mv9) wd6Var).L(ae6Var.f());
            }
            wd6Var.F(1.0f);
            String str = "floating, call " + wd6Var.j();
            if (d21.a) {
                ue4.b("live story pip: ".concat(str));
            }
            this.B0 = null;
            z30Var = this.G0;
            if (z30Var != null) {
            }
            this.E0.e(0L, null);
            o(true);
        }
    }

    public final void T() {
        boolean z = D1;
        D1 = !z;
        fib fibVar = this.A0;
        int i = 0;
        if (fibVar != null) {
            fibVar.setAudioEnabled(z, false);
        }
        while (true) {
            ArrayList arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((fib) arrayList.get(i)).setAudioEnabled(!D1, true);
            i++;
        }
        nb8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.r1.a(D1, true);
        }
        if (D1) {
            return;
        }
        this.d1.b();
    }

    public final void U() {
        if (this.o0 == null) {
            return;
        }
        boolean A = A();
        if (this.b) {
            e eVar = this.f;
            if (eVar.isPaused() || !eVar.isLastFragment()) {
                A = true;
            }
        }
        if (o.u().W) {
            A = true;
        }
        this.o0.setPaused(A);
        fib fibVar = this.A0;
        if (fibVar != null) {
            if (A) {
                fibVar.pause();
            } else {
                fibVar.play(B1);
            }
        }
        this.o0.E0 = (this.y || this.H0 || this.I0 || this.a1 || this.f1 || this.f0 != 0.0f || this.j1) ? false : true;
    }

    public final void V() {
        float l = Utilities.l(Math.abs(Math.max(this.Y, this.X) / ol.M(80.0f)));
        if (this.W != l) {
            this.W = l;
            l();
            nb8 currentPeerView = this.o0.getCurrentPeerView();
            if (currentPeerView != null && currentPeerView.r2) {
                currentPeerView.invalidate();
            }
            wd6 wd6Var = this.B0;
            if (wd6Var != null) {
                wd6Var.F((1.0f - this.W) * this.V);
            }
        }
        uhb uhbVar = this.s;
        if (uhbVar != null) {
            uhbVar.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0079 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W() {
        int i;
        TL_stories.StoryItem storyItem;
        pbb pbbVar;
        long j;
        int i2;
        if (this.u0 == null) {
            this.V0 = false;
            this.P = 0.0f;
            this.O = 0.0f;
            return;
        }
        dib dibVar = this.t0;
        ImageReceiver imageReceiver = dibVar.b;
        if (imageReceiver != null) {
            imageReceiver.v0(true, true);
        }
        ImageReceiver imageReceiver2 = dibVar.c;
        if (imageReceiver2 != null) {
            imageReceiver2.setAlpha(1.0f);
            dibVar.c.v0(true, true);
        }
        nb8 currentPeerView = this.o0.getCurrentPeerView();
        int selectedPosition = currentPeerView == null ? 0 : currentPeerView.getSelectedPosition();
        if (currentPeerView != null) {
            ArrayList arrayList = currentPeerView.p1;
            if (selectedPosition >= 0 && selectedPosition < arrayList.size()) {
                i = ((TL_stories.StoryItem) arrayList.get(selectedPosition)).id;
                if (currentPeerView != null) {
                    ArrayList arrayList2 = currentPeerView.p1;
                    if (selectedPosition >= 0 && selectedPosition < arrayList2.size()) {
                        storyItem = (TL_stories.StoryItem) arrayList2.get(selectedPosition);
                        if (storyItem == null && this.N0) {
                            storyItem = this.T0;
                        }
                        long currentDialogId = this.o0.getCurrentDialogId();
                        pbbVar = this.O0;
                        if (!(pbbVar instanceof kbb) && storyItem != null) {
                            currentDialogId = storyItem.dialogId;
                            i = storyItem.messageId;
                        } else if (!(pbbVar instanceof rbb) && storyItem != null) {
                            currentDialogId = storyItem.dialogId;
                            i = storyItem.id;
                        } else if (pbbVar != null) {
                            i = this.P0;
                        }
                        j = currentDialogId;
                        i2 = i;
                        dibVar.a = null;
                        dibVar.m = null;
                        dibVar.b = null;
                        dibVar.c = null;
                        dibVar.e = null;
                        dibVar.f = null;
                        dibVar.g = null;
                        dibVar.d = null;
                        dibVar.l = null;
                        dibVar.h = 0.0f;
                        dibVar.i = 0.0f;
                        dibVar.o = 0;
                        dibVar.j = null;
                        dibVar.k = 1.0f;
                        if (!this.u0.m(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, dibVar)) {
                            this.V0 = false;
                            this.P = 0.0f;
                            this.O = 0.0f;
                            return;
                        }
                        dibVar.o = i2;
                        View view = dibVar.a;
                        if (view == null) {
                            this.V0 = false;
                            this.P = 0.0f;
                            this.O = 0.0f;
                            return;
                        }
                        int[] iArr = new int[2];
                        view.getLocationOnScreen(iArr);
                        View view2 = dibVar.a;
                        if (view2 instanceof ld2) {
                            iArr[1] = view2.getPaddingTop() + iArr[1];
                        }
                        float f = iArr[0];
                        this.L = f;
                        this.M = iArr[1];
                        KeyEvent.Callback callback = dibVar.a;
                        if (callback instanceof bcb) {
                            this.N = (bcb) callback;
                        } else {
                            this.N = null;
                        }
                        this.V0 = false;
                        ImageReceiver imageReceiver3 = dibVar.b;
                        if (imageReceiver3 != null) {
                            this.O = imageReceiver3.r() + f;
                            this.P = dibVar.b.s() + iArr[1];
                            ImageReceiver imageReceiver4 = dibVar.b;
                            float f2 = imageReceiver4.N0;
                            this.S = f2;
                            this.T = imageReceiver4.O0;
                            jcb jcbVar = dibVar.m;
                            if (jcbVar != null) {
                                this.S = jcbVar.b() * f2;
                                this.T = dibVar.m.b() * this.T;
                            }
                            if (dibVar.a.getParent() instanceof View) {
                                View view3 = (View) dibVar.a.getParent();
                                this.O = (view3.getScaleX() * dibVar.b.r()) + iArr[0];
                                this.P = (view3.getScaleY() * dibVar.b.s()) + iArr[1];
                                this.S = view3.getScaleX() * this.S;
                                this.T = view3.getScaleY() * this.T;
                            }
                            this.V0 = true;
                        } else {
                            ImageReceiver imageReceiver5 = dibVar.c;
                            if (imageReceiver5 != null) {
                                this.O = imageReceiver5.r() + f;
                                this.P = dibVar.c.s() + iArr[1];
                                ImageReceiver imageReceiver6 = dibVar.c;
                                this.S = imageReceiver6.N0;
                                this.T = imageReceiver6.O0;
                                this.W0 = imageReceiver6.X0;
                            }
                        }
                        dibVar.g.getLocationOnScreen(iArr);
                        float f3 = dibVar.h;
                        if (f3 == 0.0f && dibVar.i == 0.0f) {
                            this.Q = 0.0f;
                            this.R = 0.0f;
                            return;
                        } else {
                            float f4 = iArr[1];
                            this.Q = f3 + f4;
                            this.R = f4 + dibVar.i;
                            return;
                        }
                    }
                }
                storyItem = null;
                if (storyItem == null) {
                    storyItem = this.T0;
                }
                long currentDialogId2 = this.o0.getCurrentDialogId();
                pbbVar = this.O0;
                if (!(pbbVar instanceof kbb)) {
                }
                if (!(pbbVar instanceof rbb)) {
                }
                if (pbbVar != null) {
                }
                j = currentDialogId2;
                i2 = i;
                dibVar.a = null;
                dibVar.m = null;
                dibVar.b = null;
                dibVar.c = null;
                dibVar.e = null;
                dibVar.f = null;
                dibVar.g = null;
                dibVar.d = null;
                dibVar.l = null;
                dibVar.h = 0.0f;
                dibVar.i = 0.0f;
                dibVar.o = 0;
                dibVar.j = null;
                dibVar.k = 1.0f;
                if (!this.u0.m(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, dibVar)) {
                }
            }
        }
        i = 0;
        if (currentPeerView != null) {
        }
        storyItem = null;
        if (storyItem == null) {
        }
        long currentDialogId22 = this.o0.getCurrentDialogId();
        pbbVar = this.O0;
        if (!(pbbVar instanceof kbb)) {
        }
        if (!(pbbVar instanceof rbb)) {
        }
        if (pbbVar != null) {
        }
        j = currentDialogId22;
        i2 = i;
        dibVar.a = null;
        dibVar.m = null;
        dibVar.b = null;
        dibVar.c = null;
        dibVar.e = null;
        dibVar.f = null;
        dibVar.g = null;
        dibVar.d = null;
        dibVar.l = null;
        dibVar.h = 0.0f;
        dibVar.i = 0.0f;
        dibVar.o = 0;
        dibVar.j = null;
        dibVar.k = 1.0f;
        if (!this.u0.m(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, dibVar)) {
        }
    }

    @Override // xg0, bz0
    public final void a(boolean z) {
        o(true);
    }

    public final void c(boolean z) {
        boolean z2 = d21.a;
        boolean z3 = !this.n0 || z;
        if (this.e != z3) {
            this.e = z3;
            SurfaceView surfaceView = this.D0;
            if (surfaceView != null) {
                surfaceView.setSecure(!z3);
            }
            xd6 xd6Var = this.E0;
            if (xd6Var != null) {
                xd6Var.setSecure(!z3);
            }
            if (this.b) {
                e eVar = this.f;
                if (eVar.getParentActivity() != null) {
                    if (z3) {
                        eVar.getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                        ol.g2();
                        return;
                    } else {
                        eVar.getParentActivity().getWindow().addFlags(TLObject.FLAG_13);
                        ol.g2();
                        return;
                    }
                }
                return;
            }
            WindowManager.LayoutParams layoutParams = this.r;
            if (z3) {
                layoutParams.flags &= -8193;
                ol.g2();
            } else {
                layoutParams.flags |= TLObject.FLAG_13;
                ol.g2();
            }
            try {
                this.n.updateViewLayout(this.s, this.r);
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }

    @Override // xg0
    public final View d() {
        return this.s;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = 0;
        if (i == ds7.A5) {
            if (this.O0 == ((pbb) objArr[0])) {
                x();
                whb whbVar = this.o0;
                pbb pbbVar = this.O0;
                whbVar.D(this.h, pbbVar.d, pbbVar.h());
                q9a q9aVar = this.x;
                if (q9aVar != null) {
                    TL_stories.StoryItem selectedStory = q9aVar.getSelectedStory();
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (i3 < this.O0.i.size()) {
                        if (selectedStory != null && selectedStory.id == ((s87) this.O0.i.get(i3)).l.id) {
                            i4 = i3;
                        }
                        arrayList.add(((s87) this.O0.i.get(i3)).l);
                        i3++;
                    }
                    this.x.b(i4, this.O0.d, arrayList);
                    return;
                }
                return;
            }
            return;
        }
        if (i == ds7.y5) {
            cib cibVar = this.u0;
            if (cibVar instanceof ecb) {
                ecb ecbVar = (ecb) cibVar;
                if (!ecbVar.r || ecbVar.n) {
                    return;
                }
                wbb O1 = yg7.s1(this.h).O1();
                ArrayList arrayList2 = ecbVar.f ? O1.h : O1.g;
                ArrayList<Long> dialogIds = this.o0.getDialogIds();
                boolean z = false;
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    long n = uh3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer);
                    if ((!ecbVar.h || O1.K(n)) && !dialogIds.contains(Long.valueOf(n))) {
                        dialogIds.add(Long.valueOf(n));
                        z = true;
                    }
                }
                if (z) {
                    this.o0.getAdapter().g();
                }
            }
            q9a q9aVar2 = this.x;
            if (q9aVar2 != null) {
                ArrayList arrayList3 = q9aVar2.h.H;
                while (i3 < arrayList3.size()) {
                    ((q8a) arrayList3.get(i3)).b();
                    i3++;
                }
                return;
            }
            return;
        }
        int i6 = ds7.c1;
        if (i != i6 && i != ds7.d1) {
            if (i == ds7.z5) {
                long longValue = ((Long) objArr[0]).longValue();
                int intValue = ((Integer) objArr[1]).intValue();
                TL_stories.StoryItem storyItem = this.T0;
                if (storyItem != null && storyItem.dialogId == longValue && storyItem.id == intValue) {
                    this.S0 = true;
                    return;
                }
                return;
            }
            return;
        }
        U();
        if (i != i6) {
            if (this.s1 || x() == null) {
                return;
            }
            x().e1(false);
            return;
        }
        fib fibVar = this.A0;
        if (fibVar == null) {
            this.t1 = 0L;
            return;
        }
        this.t1 = fibVar.currentPosition;
        this.A0.release(null);
        this.A0 = null;
    }

    @Override // xg0, android.content.DialogInterface
    public final void dismiss() {
        o(true);
    }

    @Override // xg0, bz0
    public final int e(int i) {
        return lo2.f((((1.0f - this.W) * 0.5f) + 0.5f) * this.V, i, -16777216);
    }

    @Override // xg0
    public final boolean f() {
        return false;
    }

    @Override // xg0
    public final void g(int i) {
        if (this.q0 != i) {
            this.q0 = i;
            this.o0.setKeyboardHeight(i);
            this.o0.requestLayout();
            q9a q9aVar = this.x;
            if (q9aVar != null) {
                q9aVar.setKeyboardHeight(i);
            }
        }
    }

    public final void h() {
        if (this.I == null) {
            this.k0 = false;
            this.m0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, 0.0f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new ohb(this, (byte) 2));
            this.I.addListener(new phb(this, (byte) 1));
            this.I.setDuration(250L);
            this.I.setInterpolator(hb.w);
            this.I.start();
        }
    }

    @Override // xg0
    public final boolean i() {
        return this.K0;
    }

    @Override // xg0
    public final b41 j() {
        return null;
    }

    public final void k(boolean z) {
        if (this.v1 == null) {
            if (this.q0 != 0) {
                ol.u1(this.x);
                return;
            }
            if (this.d0 || this.f0 != 0.0f) {
                this.J0.d();
                if (!z) {
                    float f = this.f0;
                    q9a q9aVar = this.x;
                    float f2 = q9aVar.c;
                    if (f == f2) {
                        float f3 = f2 - 1.0f;
                        this.f0 = f3;
                        q9aVar.setOffset(f3);
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f0, z ? this.x.c : 0.0f);
                this.v1 = ofFloat;
                ofFloat.addUpdateListener(new ohb(this, (byte) 3));
                this.v1.addListener(new s6a((byte) 6, this, z));
                ValueAnimator valueAnimator = this.v1;
                if (z) {
                    valueAnimator.setDuration(350L);
                    this.v1.setInterpolator(j63.h);
                } else {
                    valueAnimator.setDuration(350L);
                    this.v1.setInterpolator(j63.f);
                }
                this.v1.start();
            }
        }
    }

    public final void l() {
        LaunchActivity launchActivity;
        if (!this.b || (launchActivity = LaunchActivity.H1) == null) {
            return;
        }
        launchActivity.H(true, true, true);
    }

    public final void m() {
        if (this.x == null) {
            q9a q9aVar = new q9a(this, this.w.getContext());
            this.x = q9aVar;
            this.w.addView(q9aVar, 0);
        }
        nb8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (this.O0 == null) {
                this.x.b(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer(), currentPeerView.getStoryItems());
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.O0.i.size(); i++) {
                arrayList.add(((s87) this.O0.i.get(i)).l);
            }
            this.x.b(currentPeerView.getListPosition(), this.O0.d, arrayList);
        }
    }

    public final void o(boolean z) {
        ol.u1(this.s);
        this.H0 = true;
        this.h1 = true;
        U();
        Q(false);
        W();
        this.J0.d();
        this.c0 = this.X;
        this.F = false;
        byte b = 2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.V, 0.0f);
        this.G = ofFloat;
        ofFloat.addUpdateListener(new ohb(this, (byte) 0));
        if (z) {
            C();
        } else {
            this.P = 0.0f;
            this.O = 0.0f;
            dib dibVar = this.t0;
            ImageReceiver imageReceiver = dibVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = dibVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            dibVar.c = null;
            dibVar.b = null;
        }
        ol.e3(new va8(this, b), 16L);
        if (this.c1) {
            this.c1 = false;
        }
    }

    @Override // xg0
    public final void p() {
        nb8 currentPeerView;
        boolean z = false;
        if (this.f0 == 0.0f) {
            whb whbVar = this.o0;
            if (whbVar != null && (currentPeerView = whbVar.getCurrentPeerView()) != null) {
                z = currentPeerView.k0();
            }
            if (z) {
                return;
            }
            o(true);
            return;
        }
        q9a q9aVar = this.x;
        if (q9aVar.y > 0) {
            ol.u1(q9aVar);
            return;
        }
        j9a currentPage = q9aVar.getCurrentPage();
        if (currentPage != null) {
            s8a s8aVar = currentPage.r;
            a9a a9aVar = currentPage.f;
            if (a9aVar != null && a9aVar.a) {
                a9aVar.a();
                return;
            } else if (Math.abs(currentPage.c.getTranslationY() - s8aVar.getPaddingTop()) > ol.M(2.0f)) {
                s8aVar.dispatchTouchEvent(ol.S());
                s8aVar.C0(0);
                return;
            }
        }
        k(false);
    }

    public final void q() {
        nb8 nb8Var;
        whb whbVar = this.o0;
        if (whbVar != null) {
            ArrayList arrayList = whbVar.Q0;
            for (int i = 0; i < whbVar.getChildCount(); i++) {
                View childAt = whbVar.getChildAt(i);
                if ((childAt instanceof qcb) && (nb8Var = ((qcb) childAt).a) != null && !nb8Var.O3) {
                    nb8Var.O3 = true;
                    fa8 fa8Var = nb8Var.V1;
                    if (fa8Var != null) {
                        fa8Var.g1();
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                nb8 nb8Var2 = (nb8) arrayList.get(i2);
                if (!nb8Var2.O3) {
                    nb8Var2.O3 = true;
                    fa8 fa8Var2 = nb8Var2.V1;
                    if (fa8Var2 != null) {
                        fa8Var2.g1();
                    }
                }
            }
        }
    }

    public final void r(KeyEvent keyEvent) {
        if (D1) {
            T();
            return;
        }
        nb8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            mb8 mb8Var = currentPeerView.I1;
            if (!mb8Var.h() && mb8Var.e) {
                currentPeerView.Z0(true);
                return;
            }
        }
        this.d1.onKeyDown(keyEvent.getKeyCode(), keyEvent);
    }

    @Override // xg0
    public final boolean s() {
        return !this.H0;
    }

    @Override // xg0
    public final boolean t(Dialog dialog) {
        try {
            this.v0 = dialog;
            dialog.setOnDismissListener(new if8(this, (byte) 11));
            dialog.show();
            U();
            return true;
        } catch (Throwable th) {
            ue4.g(th, true);
            this.v0 = null;
            return false;
        }
    }

    public final void u(Runnable runnable) {
        if (runnable != null) {
            this.y0.add(runnable);
        }
    }

    public final boolean v(uhb uhbVar, float f, float f2, boolean z) {
        fa8 fa8Var;
        fa8 fa8Var2;
        if (uhbVar == null) {
            return false;
        }
        if (this.X0) {
            return true;
        }
        if (this.x != null && this.f0 != 0.0f) {
            return true;
        }
        nb8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (currentPeerView.A0(currentPeerView, ((f - this.w.getX()) - this.o0.getX()) - currentPeerView.getX(), ((f2 - this.w.getY()) - this.o0.getY()) - currentPeerView.getY(), z)) {
                return true;
            }
            if (currentPeerView.p2) {
                return false;
            }
        }
        if (z) {
            return false;
        }
        if (currentPeerView != null && (fa8Var2 = currentPeerView.V1) != null && fa8Var2.getVisibility() == 0) {
            if (f2 > currentPeerView.V1.getY() + currentPeerView.getY() + this.o0.getY() + this.w.getY()) {
                return true;
            }
        }
        if ((currentPeerView == null || (fa8Var = currentPeerView.V1) == null || !fa8Var.X0()) && this.u1 == null) {
            return ol.Z(uhbVar, f, f2, currentPeerView);
        }
        return true;
    }

    @Override // xg0
    public final boolean w() {
        return this.b && this.s != null;
    }

    public final nb8 x() {
        whb whbVar = this.o0;
        if (whbVar == null) {
            return null;
        }
        return whbVar.getCurrentPeerView();
    }

    public final void z() {
        if (this.n0) {
            ol.u1(this.s);
            this.H0 = true;
            this.K0 = false;
            this.V = 0.0f;
            this.W = 0.0f;
            U();
            this.P = 0.0f;
            this.O = 0.0f;
            dib dibVar = this.t0;
            ImageReceiver imageReceiver = dibVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = dibVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            dibVar.c = null;
            dibVar.b = null;
            vhb vhbVar = this.w;
            if (vhbVar != null) {
                vhbVar.a(true);
            }
            this.J0.e();
            z30 z30Var = this.G0;
            if (z30Var != null) {
                z30Var.m();
            }
            M();
            if (this.b) {
                ol.C2(this.s);
            } else {
                this.n.removeView(this.s);
            }
            this.s = null;
            q();
            this.n0 = false;
            this.d = false;
            l();
            va8 va8Var = this.o1;
            if (va8Var != null) {
                va8Var.run();
                this.o1 = null;
            }
        }
    }

    @Override // xg0, bz0
    public final void b(boolean z) {
    }

    @Override // xg0
    public final void n(Runnable runnable) {
    }
}
