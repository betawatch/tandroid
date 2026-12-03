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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class hib implements as7, xg0 {
    public static boolean A1;
    public static boolean D1;
    public static boolean x1;
    public static TL_stories.StoryItem z1;
    public gib A0;
    public xd6 B0;
    public zhb C0;
    public SurfaceView D0;
    public yd6 E0;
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
    public ccb N;
    public boolean N0;
    public float O;
    public qbb O0;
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
    public final wa8 b1;
    public float c0;
    public boolean c1;
    public boolean d0;
    public tcb d1;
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
    public ocb n1;
    public xhb o0;
    public wa8 o1;
    public boolean p1;
    public int q0;
    public float q1;
    public WindowManager.LayoutParams r;
    public boolean r0;
    public boolean r1;
    public vhb s;
    public float s0;
    public boolean s1;
    public final eib t0;
    public long t1;
    public dib u0;
    public ck9 u1;
    public Dialog v0;
    public ValueAnimator v1;
    public whb w;
    public xg0 w0;
    public boolean w1;
    public r9a x;
    public boolean x0;
    public boolean y;
    public final ArrayList y0;
    public ux z0;
    public static final ArrayList y1 = new ArrayList();
    public static float B1 = 1.0f;
    public static boolean C1 = true;
    public static final LongSparseArray E1 = new LongSparseArray();
    public boolean a = mka.X;
    public boolean b = true;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public final w73 E = new w73();
    public final RectF U = new RectF();
    public final float[] p0 = new float[2];

    public hib(e eVar) {
        eib eibVar = new eib();
        eibVar.k = 1.0f;
        this.t0 = eibVar;
        this.y0 = new ArrayList();
        this.H0 = true;
        this.J0 = new bo((int[]) null);
        this.M0 = new ArrayList();
        this.Z0 = false;
        this.b1 = new wa8(this, (byte) 4);
        this.e1 = new LongSparseIntArray();
        new Paint(1);
        this.f = eVar;
    }

    public static boolean B(t87 t87Var) {
        if (z1 != null) {
            return (t87Var.D == 23 || t87Var.Y4()) && !A1 && z1.messageId == t87Var.e1() && z1.messageType != 3;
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
        ob8 currentPeerView;
        int selectedPosition;
        this.d = true;
        eib eibVar = this.t0;
        ImageReceiver imageReceiver = eibVar.b;
        if (imageReceiver != null) {
            imageReceiver.v0(true, true);
        }
        ImageReceiver imageReceiver2 = eibVar.c;
        if (imageReceiver2 != null) {
            imageReceiver2.setAlpha(1.0f);
            eibVar.c.v0(true, true);
        }
        if (this.O0 != null && (currentPeerView = this.o0.getCurrentPeerView()) != null && (selectedPosition = currentPeerView.getSelectedPosition()) >= 0 && selectedPosition < this.O0.i.size()) {
            this.U0 = ((t87) this.O0.i.get(selectedPosition)).e1();
        }
        if (this.u0 != null) {
            long currentDialogId = this.o0.getCurrentDialogId();
            int i = this.U0;
            if (this.O0 instanceof sbb) {
                ob8 currentPeerView2 = this.o0.getCurrentPeerView();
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
            this.u0.C(currentDialogId, i, new wa8(this, (byte) 5));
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

    public final void E(int i, Context context, TL_stories.StoryItem storyItem, fcb fcbVar) {
        if (storyItem != null) {
            this.h = i;
            if (storyItem.dialogId <= 0 || zg7.s1(i).X1(Long.valueOf(storyItem.dialogId)) != null) {
                if (storyItem.dialogId >= 0 || zg7.s1(this.h).M0(Long.valueOf(-storyItem.dialogId)) != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem.dialogId));
                    F(i, context, storyItem, arrayList, 0, null, null, fcbVar, false);
                }
            }
        }
    }

    public final void F(int i, Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i2, qbb qbbVar, TL_stories.PeerStories peerStories, dib dibVar, boolean z) {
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
        gib gibVar = this.A0;
        if (gibVar != null) {
            gibVar.setSpeed(1.0f);
        }
        boolean z2 = (ol.P1() || this.r1) ? false : true;
        this.b = z2;
        this.a = mka.X && z2;
        this.U0 = storyItem == null ? 0 : storyItem.messageId;
        this.N0 = storyItem != null && qbbVar == null && peerStories == null;
        this.S0 = false;
        if (storyItem != null) {
            this.T0 = storyItem;
            z1 = storyItem;
        }
        this.O0 = qbbVar;
        this.Q0 = peerStories;
        this.u0 = dibVar;
        this.R0 = z;
        this.h = i;
        this.X = 0.0f;
        this.Y = 0.0f;
        xhb xhbVar = this.o0;
        if (xhbVar != null) {
            xhbVar.setHorizontalProgressToDismiss(0.0f);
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
            this.j0 = new GestureDetector(new rhb(this));
            this.s = new vhb(this, context, Q);
        }
        if (this.w == null) {
            this.w = new whb(this, context);
            xhb xhbVar2 = new xhb(this, this.h, context, this, this.E);
            this.o0 = xhbVar2;
            xhbVar2.setDelegate(new yhb(this, qbbVar, arrayList, context));
            this.w.addView(this.o0, tye.e(-1, -1, 1));
            this.z0 = new ux(context);
            if (this.a) {
                SurfaceView surfaceView = new SurfaceView(context);
                this.D0 = surfaceView;
                surfaceView.setZOrderMediaOverlay(false);
                this.D0.setZOrderOnTop(false);
                this.z0.addView(this.D0);
            } else {
                zhb zhbVar = new zhb(this, context);
                this.C0 = zhbVar;
                this.z0.addView(zhbVar);
            }
            yd6 yd6Var = new yd6(context, this.h);
            this.E0 = yd6Var;
            yd6Var.setVisibility(8);
            this.z0.addView(this.E0);
            tcb tcbVar = new tcb(context);
            Paint paint = new Paint(1);
            tcbVar.a = paint;
            tcbVar.c = new ppa((Object) tcbVar, (byte) 8);
            tcbVar.d = new tm(tcbVar);
            tcbVar.e = new tm(tcbVar);
            paint.setColor(-1);
            this.d1 = tcbVar;
            this.w.addView(tcbVar, tye.d(-1, -1.0f, 0, 4.0f, 0.0f, 4.0f, 0.0f));
        }
        yd6 yd6Var2 = this.E0;
        if (yd6Var2 != null) {
            yd6Var2.setAccount(this.h);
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
        xhb xhbVar3 = this.o0;
        if (qbbVar != null) {
            xhbVar3.D(this.h, qbbVar.d, qbbVar.h());
        } else {
            int i3 = this.h;
            xhbVar3.B0 = arrayList;
            xhbVar3.z0 = i3;
            xhbVar3.setAdapter(null);
            xhbVar3.setAdapter(xhbVar3.A0);
            xhbVar3.setCurrentItem(i2);
            xhbVar3.D0 = true;
        }
        this.n = (WindowManager) context.getSystemService("window");
        if (Q == null || Q.getLayoutContainer() == null || Q.isSupportEdgeToEdge()) {
            this.b = false;
        }
        this.c = this.b && Q != null && Q.isSupportEdgeToEdge();
        whb whbVar = this.w;
        xoa xoaVar = new xoa(this, (byte) 21);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(whbVar, xoaVar);
        boolean z3 = this.b;
        vhb vhbVar = this.s;
        if (z3) {
            ol.C2(vhbVar);
            this.s.setTag(R.id.sheet_attached_to_fragment_tag, new Object());
            Q.getLayoutContainer().addView(this.s);
            if (!this.c) {
                ol.W2(Q.getParentActivity(), Q.getClassGuid());
            }
        } else {
            vhbVar.setFocusable(false);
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

    public final void G(Context context, int i, qbb qbbVar, fcb fcbVar) {
        this.h = ygc.t0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(qbbVar.d));
        this.P0 = i;
        K(context, null, arrayList, 0, qbbVar, null, fcbVar, false);
    }

    public final void H(Context context, long j, dib dibVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        this.h = ygc.t0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j));
        xbb O1 = zg7.s1(this.h).O1();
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
                if (ncb.w(i, arrayList.get(i2))) {
                    x.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (arrayList.isEmpty() && !O1.K(j)) {
                O1.g.remove(x);
                O1.h.remove(x);
                es7.f(i).k(es7.y5, new Object[0]);
            }
        }
        K(context, null, arrayList2, 0, null, null, dibVar, false);
    }

    public final void I(Context context, TL_stories.PeerStories peerStories, yt8 yt8Var) {
        ArrayList<TL_stories.StoryItem> arrayList;
        if (peerStories == null || (arrayList = peerStories.stories) == null || arrayList.isEmpty()) {
            this.y0.clear();
            return;
        }
        this.h = ygc.t0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(uh3.n(peerStories.peer)));
        K(context, peerStories.stories.get(0), arrayList2, 0, null, peerStories, yt8Var, false);
    }

    public final void J(Context context, TL_stories.StoryItem storyItem, fcb fcbVar) {
        E(ygc.t0, context, storyItem, fcbVar);
    }

    public final void K(Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i, qbb qbbVar, TL_stories.PeerStories peerStories, dib dibVar, boolean z) {
        F(ygc.t0, context, storyItem, arrayList, i, qbbVar, peerStories, dibVar, z);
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
        gib gibVar = this.A0;
        if (gibVar != null) {
            gibVar.release(null);
            this.A0 = null;
        }
        yd6 yd6Var = this.E0;
        if (yd6Var != null) {
            yd6Var.e(0L, null);
        }
        xd6 xd6Var = this.B0;
        if (xd6Var != null && !be6.a(xd6Var)) {
            xd6 xd6Var2 = this.B0;
            if (xd6Var2.n) {
                xd6Var2.d();
            } else {
                xd6Var2.h();
            }
        }
        this.B0 = null;
        be6 be6Var = be6.E;
        if (be6Var != null && be6Var.c == this) {
            be6Var.c = null;
            zd6 zd6Var = be6Var.w;
            LaunchActivity launchActivity = be6Var.x;
            if (launchActivity != null) {
                if (launchActivity != null) {
                    launchActivity.a1.remove(zd6Var);
                }
                be6Var.x = null;
            }
            sj8 sj8Var = be6Var.a;
            if (sj8Var != null && sj8Var.f()) {
                sj8 sj8Var2 = be6Var.a;
                if (sj8Var2.c == 0) {
                    be6Var.a = null;
                    be6Var.c(null);
                    sj8Var2.h();
                }
            }
        }
        int i = 0;
        while (true) {
            arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((gib) arrayList.get(i)).release(null);
            i++;
        }
        arrayList.clear();
        am6 am6Var = zg7.s1(this.h).O1().m;
        for (int i2 = 0; i2 < am6Var.m(); i2++) {
            ((jpc) am6Var.n(i2)).b(false);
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
            ppa ppaVar = this.d1.c;
            ol.r(ppaVar);
            ppaVar.run();
        }
        U();
    }

    public final void P(boolean z) {
        ob8 currentPeerView;
        ob8 currentPeerView2;
        nb8 nb8Var;
        gib gibVar;
        z30 z30Var;
        if (this.a1 != z) {
            this.a1 = z;
            if (z && !this.f1 && (currentPeerView2 = this.o0.getCurrentPeerView()) != null && (nb8Var = currentPeerView2.I1) != null && !nb8Var.f && nb8Var.b == null) {
                if (!this.l0 && !this.k0 && (z30Var = this.G0) != null && ((gib) z30Var.c) != null) {
                    currentPeerView2.W0.invalidate();
                    vx0.e.a();
                }
                z30 z30Var2 = this.G0;
                if (z30Var2 != null && (gibVar = (gib) z30Var2.c) != null && !this.l0) {
                    gibVar.setSeeking(true);
                }
                this.l0 = true;
            }
            U();
            xhb xhbVar = this.o0;
            if (xhbVar == null || (currentPeerView = xhbVar.getCurrentPeerView()) == null) {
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
            this.x0 = Build.VERSION.SDK_INT >= 26 ? b0e.a(window.getDecorView().getSystemUiVisibility(), 16) : false;
        }
        if (this.x0) {
            ol.i3(launchActivity, !z);
        }
    }

    public final void R() {
        xb xbVar;
        zv3 editField;
        ob8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView == null || currentPeerView.V1 == null || (((xbVar = currentPeerView.V2) != null && xbVar.getVisibility() == 0) || (editField = currentPeerView.V1.getEditField()) == null)) {
            h();
            return;
        }
        editField.requestFocus();
        ol.F3(editField);
        ol.e3(new wa8(this, (byte) 6), 200L);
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
        xd6 xd6Var = this.B0;
        Bitmap bitmap = this.E0.getBitmap();
        be6 be6Var = be6.E;
        if (be6Var == null) {
            be6Var = new be6();
            be6.E = be6Var;
        }
        sj8 sj8Var = be6Var.a;
        if (sj8Var != null && sj8Var.f()) {
            sj8 sj8Var2 = be6Var.a;
            if (sj8Var2.c != 0) {
                if (be6Var.b != xd6Var) {
                    sj8Var2.b();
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
        be6Var.c = this;
        be6Var.c(xd6Var);
        sj8 sj8Var3 = be6Var.a;
        if (sj8Var3 == null || !sj8Var3.f()) {
            be6Var.a = ee3.b().h(be6Var);
        }
        tj8 i = be6Var.a.i(X, bitmap, true);
        if (i != null) {
            if (xd6Var instanceof uv9) {
                de6 de6Var = new de6(i);
                be6Var.f = de6Var;
                ((uv9) xd6Var).L(de6Var);
            } else {
                be6Var.e = new pj8(i);
                be6Var.f().a = be6Var.e;
                ((nv9) xd6Var).L(be6Var.f());
            }
            xd6Var.F(1.0f);
            String str = "floating, call " + xd6Var.j();
            if (d21.a) {
                ve4.b("live story pip: ".concat(str));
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
        gib gibVar = this.A0;
        int i = 0;
        if (gibVar != null) {
            gibVar.setAudioEnabled(z, false);
        }
        while (true) {
            ArrayList arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((gib) arrayList.get(i)).setAudioEnabled(!D1, true);
            i++;
        }
        ob8 currentPeerView = this.o0.getCurrentPeerView();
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
        gib gibVar = this.A0;
        if (gibVar != null) {
            if (A) {
                gibVar.pause();
            } else {
                gibVar.play(B1);
            }
        }
        this.o0.E0 = (this.y || this.H0 || this.I0 || this.a1 || this.f1 || this.f0 != 0.0f || this.j1) ? false : true;
    }

    public final void V() {
        float l = Utilities.l(Math.abs(Math.max(this.Y, this.X) / ol.M(80.0f)));
        if (this.W != l) {
            this.W = l;
            l();
            ob8 currentPeerView = this.o0.getCurrentPeerView();
            if (currentPeerView != null && currentPeerView.r2) {
                currentPeerView.invalidate();
            }
            xd6 xd6Var = this.B0;
            if (xd6Var != null) {
                xd6Var.F((1.0f - this.W) * this.V);
            }
        }
        vhb vhbVar = this.s;
        if (vhbVar != null) {
            vhbVar.invalidate();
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
        qbb qbbVar;
        long j;
        int i2;
        if (this.u0 == null) {
            this.V0 = false;
            this.P = 0.0f;
            this.O = 0.0f;
            return;
        }
        eib eibVar = this.t0;
        ImageReceiver imageReceiver = eibVar.b;
        if (imageReceiver != null) {
            imageReceiver.v0(true, true);
        }
        ImageReceiver imageReceiver2 = eibVar.c;
        if (imageReceiver2 != null) {
            imageReceiver2.setAlpha(1.0f);
            eibVar.c.v0(true, true);
        }
        ob8 currentPeerView = this.o0.getCurrentPeerView();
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
                        qbbVar = this.O0;
                        if (!(qbbVar instanceof lbb) && storyItem != null) {
                            currentDialogId = storyItem.dialogId;
                            i = storyItem.messageId;
                        } else if (!(qbbVar instanceof sbb) && storyItem != null) {
                            currentDialogId = storyItem.dialogId;
                            i = storyItem.id;
                        } else if (qbbVar != null) {
                            i = this.P0;
                        }
                        j = currentDialogId;
                        i2 = i;
                        eibVar.a = null;
                        eibVar.m = null;
                        eibVar.b = null;
                        eibVar.c = null;
                        eibVar.e = null;
                        eibVar.f = null;
                        eibVar.g = null;
                        eibVar.d = null;
                        eibVar.l = null;
                        eibVar.h = 0.0f;
                        eibVar.i = 0.0f;
                        eibVar.o = 0;
                        eibVar.j = null;
                        eibVar.k = 1.0f;
                        if (!this.u0.m(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, eibVar)) {
                            this.V0 = false;
                            this.P = 0.0f;
                            this.O = 0.0f;
                            return;
                        }
                        eibVar.o = i2;
                        View view = eibVar.a;
                        if (view == null) {
                            this.V0 = false;
                            this.P = 0.0f;
                            this.O = 0.0f;
                            return;
                        }
                        int[] iArr = new int[2];
                        view.getLocationOnScreen(iArr);
                        View view2 = eibVar.a;
                        if (view2 instanceof ld2) {
                            iArr[1] = view2.getPaddingTop() + iArr[1];
                        }
                        float f = iArr[0];
                        this.L = f;
                        this.M = iArr[1];
                        KeyEvent.Callback callback = eibVar.a;
                        if (callback instanceof ccb) {
                            this.N = (ccb) callback;
                        } else {
                            this.N = null;
                        }
                        this.V0 = false;
                        ImageReceiver imageReceiver3 = eibVar.b;
                        if (imageReceiver3 != null) {
                            this.O = imageReceiver3.r() + f;
                            this.P = eibVar.b.s() + iArr[1];
                            ImageReceiver imageReceiver4 = eibVar.b;
                            float f2 = imageReceiver4.N0;
                            this.S = f2;
                            this.T = imageReceiver4.O0;
                            kcb kcbVar = eibVar.m;
                            if (kcbVar != null) {
                                this.S = kcbVar.b() * f2;
                                this.T = eibVar.m.b() * this.T;
                            }
                            if (eibVar.a.getParent() instanceof View) {
                                View view3 = (View) eibVar.a.getParent();
                                this.O = (view3.getScaleX() * eibVar.b.r()) + iArr[0];
                                this.P = (view3.getScaleY() * eibVar.b.s()) + iArr[1];
                                this.S = view3.getScaleX() * this.S;
                                this.T = view3.getScaleY() * this.T;
                            }
                            this.V0 = true;
                        } else {
                            ImageReceiver imageReceiver5 = eibVar.c;
                            if (imageReceiver5 != null) {
                                this.O = imageReceiver5.r() + f;
                                this.P = eibVar.c.s() + iArr[1];
                                ImageReceiver imageReceiver6 = eibVar.c;
                                this.S = imageReceiver6.N0;
                                this.T = imageReceiver6.O0;
                                this.W0 = imageReceiver6.X0;
                            }
                        }
                        eibVar.g.getLocationOnScreen(iArr);
                        float f3 = eibVar.h;
                        if (f3 == 0.0f && eibVar.i == 0.0f) {
                            this.Q = 0.0f;
                            this.R = 0.0f;
                            return;
                        } else {
                            float f4 = iArr[1];
                            this.Q = f3 + f4;
                            this.R = f4 + eibVar.i;
                            return;
                        }
                    }
                }
                storyItem = null;
                if (storyItem == null) {
                    storyItem = this.T0;
                }
                long currentDialogId2 = this.o0.getCurrentDialogId();
                qbbVar = this.O0;
                if (!(qbbVar instanceof lbb)) {
                }
                if (!(qbbVar instanceof sbb)) {
                }
                if (qbbVar != null) {
                }
                j = currentDialogId2;
                i2 = i;
                eibVar.a = null;
                eibVar.m = null;
                eibVar.b = null;
                eibVar.c = null;
                eibVar.e = null;
                eibVar.f = null;
                eibVar.g = null;
                eibVar.d = null;
                eibVar.l = null;
                eibVar.h = 0.0f;
                eibVar.i = 0.0f;
                eibVar.o = 0;
                eibVar.j = null;
                eibVar.k = 1.0f;
                if (!this.u0.m(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, eibVar)) {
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
        qbbVar = this.O0;
        if (!(qbbVar instanceof lbb)) {
        }
        if (!(qbbVar instanceof sbb)) {
        }
        if (qbbVar != null) {
        }
        j = currentDialogId22;
        i2 = i;
        eibVar.a = null;
        eibVar.m = null;
        eibVar.b = null;
        eibVar.c = null;
        eibVar.e = null;
        eibVar.f = null;
        eibVar.g = null;
        eibVar.d = null;
        eibVar.l = null;
        eibVar.h = 0.0f;
        eibVar.i = 0.0f;
        eibVar.o = 0;
        eibVar.j = null;
        eibVar.k = 1.0f;
        if (!this.u0.m(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, eibVar)) {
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
            yd6 yd6Var = this.E0;
            if (yd6Var != null) {
                yd6Var.setSecure(!z3);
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
                ve4.g(e, true);
            }
        }
    }

    @Override // xg0
    public final View d() {
        return this.s;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = 0;
        if (i == es7.A5) {
            if (this.O0 == ((qbb) objArr[0])) {
                x();
                xhb xhbVar = this.o0;
                qbb qbbVar = this.O0;
                xhbVar.D(this.h, qbbVar.d, qbbVar.h());
                r9a r9aVar = this.x;
                if (r9aVar != null) {
                    TL_stories.StoryItem selectedStory = r9aVar.getSelectedStory();
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (i3 < this.O0.i.size()) {
                        if (selectedStory != null && selectedStory.id == ((t87) this.O0.i.get(i3)).l.id) {
                            i4 = i3;
                        }
                        arrayList.add(((t87) this.O0.i.get(i3)).l);
                        i3++;
                    }
                    this.x.b(i4, this.O0.d, arrayList);
                    return;
                }
                return;
            }
            return;
        }
        if (i == es7.y5) {
            dib dibVar = this.u0;
            if (dibVar instanceof fcb) {
                fcb fcbVar = (fcb) dibVar;
                if (!fcbVar.r || fcbVar.n) {
                    return;
                }
                xbb O1 = zg7.s1(this.h).O1();
                ArrayList arrayList2 = fcbVar.f ? O1.h : O1.g;
                ArrayList<Long> dialogIds = this.o0.getDialogIds();
                boolean z = false;
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    long n = uh3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer);
                    if ((!fcbVar.h || O1.K(n)) && !dialogIds.contains(Long.valueOf(n))) {
                        dialogIds.add(Long.valueOf(n));
                        z = true;
                    }
                }
                if (z) {
                    this.o0.getAdapter().g();
                }
            }
            r9a r9aVar2 = this.x;
            if (r9aVar2 != null) {
                ArrayList arrayList3 = r9aVar2.h.H;
                while (i3 < arrayList3.size()) {
                    ((r8a) arrayList3.get(i3)).b();
                    i3++;
                }
                return;
            }
            return;
        }
        int i6 = es7.c1;
        if (i != i6 && i != es7.d1) {
            if (i == es7.z5) {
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
        gib gibVar = this.A0;
        if (gibVar == null) {
            this.t1 = 0L;
            return;
        }
        this.t1 = gibVar.currentPosition;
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
            r9a r9aVar = this.x;
            if (r9aVar != null) {
                r9aVar.setKeyboardHeight(i);
            }
        }
    }

    public final void h() {
        if (this.I == null) {
            this.k0 = false;
            this.m0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, 0.0f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new phb(this, (byte) 2));
            this.I.addListener(new qhb(this, (byte) 1));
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
                    r9a r9aVar = this.x;
                    float f2 = r9aVar.c;
                    if (f == f2) {
                        float f3 = f2 - 1.0f;
                        this.f0 = f3;
                        r9aVar.setOffset(f3);
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f0, z ? this.x.c : 0.0f);
                this.v1 = ofFloat;
                ofFloat.addUpdateListener(new phb(this, (byte) 3));
                this.v1.addListener(new t6a((byte) 6, this, z));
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
            r9a r9aVar = new r9a(this, this.w.getContext());
            this.x = r9aVar;
            this.w.addView(r9aVar, 0);
        }
        ob8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (this.O0 == null) {
                this.x.b(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer(), currentPeerView.getStoryItems());
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.O0.i.size(); i++) {
                arrayList.add(((t87) this.O0.i.get(i)).l);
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
        ofFloat.addUpdateListener(new phb(this, (byte) 0));
        if (z) {
            C();
        } else {
            this.P = 0.0f;
            this.O = 0.0f;
            eib eibVar = this.t0;
            ImageReceiver imageReceiver = eibVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = eibVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            eibVar.c = null;
            eibVar.b = null;
        }
        ol.e3(new wa8(this, b), 16L);
        if (this.c1) {
            this.c1 = false;
        }
    }

    @Override // xg0
    public final void p() {
        ob8 currentPeerView;
        boolean z = false;
        if (this.f0 == 0.0f) {
            xhb xhbVar = this.o0;
            if (xhbVar != null && (currentPeerView = xhbVar.getCurrentPeerView()) != null) {
                z = currentPeerView.k0();
            }
            if (z) {
                return;
            }
            o(true);
            return;
        }
        r9a r9aVar = this.x;
        if (r9aVar.y > 0) {
            ol.u1(r9aVar);
            return;
        }
        k9a currentPage = r9aVar.getCurrentPage();
        if (currentPage != null) {
            t8a t8aVar = currentPage.r;
            b9a b9aVar = currentPage.f;
            if (b9aVar != null && b9aVar.a) {
                b9aVar.a();
                return;
            } else if (Math.abs(currentPage.c.getTranslationY() - t8aVar.getPaddingTop()) > ol.M(2.0f)) {
                t8aVar.dispatchTouchEvent(ol.S());
                t8aVar.C0(0);
                return;
            }
        }
        k(false);
    }

    public final void q() {
        ob8 ob8Var;
        xhb xhbVar = this.o0;
        if (xhbVar != null) {
            ArrayList arrayList = xhbVar.Q0;
            for (int i = 0; i < xhbVar.getChildCount(); i++) {
                View childAt = xhbVar.getChildAt(i);
                if ((childAt instanceof rcb) && (ob8Var = ((rcb) childAt).a) != null && !ob8Var.O3) {
                    ob8Var.O3 = true;
                    ga8 ga8Var = ob8Var.V1;
                    if (ga8Var != null) {
                        ga8Var.g1();
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ob8 ob8Var2 = (ob8) arrayList.get(i2);
                if (!ob8Var2.O3) {
                    ob8Var2.O3 = true;
                    ga8 ga8Var2 = ob8Var2.V1;
                    if (ga8Var2 != null) {
                        ga8Var2.g1();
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
        ob8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            nb8 nb8Var = currentPeerView.I1;
            if (!nb8Var.h() && nb8Var.e) {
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
            dialog.setOnDismissListener(new jf8(this, (byte) 11));
            dialog.show();
            U();
            return true;
        } catch (Throwable th) {
            ve4.g(th, true);
            this.v0 = null;
            return false;
        }
    }

    public final void u(Runnable runnable) {
        if (runnable != null) {
            this.y0.add(runnable);
        }
    }

    public final boolean v(vhb vhbVar, float f, float f2, boolean z) {
        ga8 ga8Var;
        ga8 ga8Var2;
        if (vhbVar == null) {
            return false;
        }
        if (this.X0) {
            return true;
        }
        if (this.x != null && this.f0 != 0.0f) {
            return true;
        }
        ob8 currentPeerView = this.o0.getCurrentPeerView();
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
        if (currentPeerView != null && (ga8Var2 = currentPeerView.V1) != null && ga8Var2.getVisibility() == 0) {
            if (f2 > currentPeerView.V1.getY() + currentPeerView.getY() + this.o0.getY() + this.w.getY()) {
                return true;
            }
        }
        if ((currentPeerView == null || (ga8Var = currentPeerView.V1) == null || !ga8Var.X0()) && this.u1 == null) {
            return ol.Z(vhbVar, f, f2, currentPeerView);
        }
        return true;
    }

    @Override // xg0
    public final boolean w() {
        return this.b && this.s != null;
    }

    public final ob8 x() {
        xhb xhbVar = this.o0;
        if (xhbVar == null) {
            return null;
        }
        return xhbVar.getCurrentPeerView();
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
            eib eibVar = this.t0;
            ImageReceiver imageReceiver = eibVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = eibVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            eibVar.c = null;
            eibVar.b = null;
            whb whbVar = this.w;
            if (whbVar != null) {
                whbVar.a(true);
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
            wa8 wa8Var = this.o1;
            if (wa8Var != null) {
                wa8Var.run();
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
