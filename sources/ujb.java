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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class ujb implements nt7, yg0 {
    public static boolean A1;
    public static boolean D1;
    public static boolean x1;
    public static TL_stories.StoryItem z1;
    public tjb A0;
    public ie6 B0;
    public mjb C0;
    public SurfaceView D0;
    public je6 E0;
    public boolean F;
    public Uri F0;
    public ValueAnimator G;
    public a40 G0;
    public ValueAnimator H;
    public boolean H0;
    public ValueAnimator I;
    public boolean I0;
    public long J;
    public final co J0;
    public int K;
    public boolean K0;
    public float L;
    public boolean L0;
    public float M;
    public final ArrayList M0;
    public rdb N;
    public boolean N0;
    public float O;
    public fdb O0;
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
    public final gc8 b1;
    public float c0;
    public boolean c1;
    public boolean d0;
    public ieb d1;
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
    public icb n1;
    public kjb o0;
    public gc8 o1;
    public boolean p1;
    public int q0;
    public float q1;
    public WindowManager.LayoutParams r;
    public boolean r0;
    public boolean r1;
    public ijb s;
    public float s0;
    public boolean s1;
    public final rjb t0;
    public long t1;
    public qjb u0;
    public il9 u1;
    public Dialog v0;
    public ValueAnimator v1;
    public jjb w;
    public yg0 w0;
    public boolean w1;
    public zaa x;
    public boolean x0;
    public boolean y;
    public final ArrayList y0;
    public vx z0;
    public static final ArrayList y1 = new ArrayList();
    public static float B1 = 1.0f;
    public static boolean C1 = true;
    public static final LongSparseArray E1 = new LongSparseArray();
    public boolean a = tla.X;
    public boolean b = true;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public final w73 E = new w73();
    public final RectF U = new RectF();
    public final float[] p0 = new float[2];

    public ujb(e eVar) {
        rjb rjbVar = new rjb();
        rjbVar.k = 1.0f;
        this.t0 = rjbVar;
        this.y0 = new ArrayList();
        this.H0 = true;
        this.J0 = new co((int[]) null);
        this.M0 = new ArrayList();
        this.Z0 = false;
        this.b1 = new gc8(this, (byte) 4);
        this.e1 = new LongSparseIntArray();
        new Paint(1);
        this.f = eVar;
    }

    public static boolean B(e97 e97Var) {
        if (z1 != null) {
            return (e97Var.D == 23 || e97Var.Z4()) && !A1 && z1.messageId == e97Var.f1() && z1.messageType != 3;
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
        wc8 currentPeerView;
        int selectedPosition;
        this.d = true;
        rjb rjbVar = this.t0;
        ImageReceiver imageReceiver = rjbVar.b;
        if (imageReceiver != null) {
            imageReceiver.v0(true, true);
        }
        ImageReceiver imageReceiver2 = rjbVar.c;
        if (imageReceiver2 != null) {
            imageReceiver2.setAlpha(1.0f);
            rjbVar.c.v0(true, true);
        }
        if (this.O0 != null && (currentPeerView = this.o0.getCurrentPeerView()) != null && (selectedPosition = currentPeerView.getSelectedPosition()) >= 0 && selectedPosition < this.O0.i.size()) {
            this.U0 = ((e97) this.O0.i.get(selectedPosition)).f1();
        }
        if (this.u0 != null) {
            long currentDialogId = this.o0.getCurrentDialogId();
            int i = this.U0;
            if (this.O0 instanceof hdb) {
                wc8 currentPeerView2 = this.o0.getCurrentPeerView();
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
            this.u0.B(currentDialogId, i, new gc8(this, (byte) 5));
        }
    }

    public final void D(boolean z) {
        Activity X = pl.X(this.f.getContext());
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

    public final void E(int i, Context context, TL_stories.StoryItem storyItem, udb udbVar) {
        if (storyItem != null) {
            this.h = i;
            if (storyItem.dialogId <= 0 || kh7.s1(i).X1(Long.valueOf(storyItem.dialogId)) != null) {
                if (storyItem.dialogId >= 0 || kh7.s1(this.h).M0(Long.valueOf(-storyItem.dialogId)) != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem.dialogId));
                    F(i, context, storyItem, arrayList, 0, null, null, udbVar, false);
                }
            }
        }
    }

    public final void F(int i, Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i2, fdb fdbVar, TL_stories.PeerStories peerStories, qjb qjbVar, boolean z) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        boolean E12 = pl.E1(context);
        ArrayList arrayList2 = this.y0;
        if (!E12) {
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
        tjb tjbVar = this.A0;
        if (tjbVar != null) {
            tjbVar.setSpeed(1.0f);
        }
        boolean z2 = (pl.Q1() || this.r1) ? false : true;
        this.b = z2;
        this.a = tla.X && z2;
        this.U0 = storyItem == null ? 0 : storyItem.messageId;
        this.N0 = storyItem != null && fdbVar == null && peerStories == null;
        this.S0 = false;
        if (storyItem != null) {
            this.T0 = storyItem;
            z1 = storyItem;
        }
        this.O0 = fdbVar;
        this.Q0 = peerStories;
        this.u0 = qjbVar;
        this.R0 = z;
        this.h = i;
        this.X = 0.0f;
        this.Y = 0.0f;
        kjb kjbVar = this.o0;
        if (kjbVar != null) {
            kjbVar.setHorizontalProgressToDismiss(0.0f);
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
        pl.r(this.b1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.r = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        layoutParams.softInputMode = 16;
        pl.m(layoutParams);
        this.r.flags = -2147417728;
        this.H0 = false;
        this.c1 = false;
        e Q = LaunchActivity.Q();
        if (this.s == null) {
            this.j0 = new GestureDetector(new ejb(this));
            this.s = new ijb(this, context, Q);
        }
        if (this.w == null) {
            this.w = new jjb(this, context);
            kjb kjbVar2 = new kjb(this, this.h, context, this, this.E);
            this.o0 = kjbVar2;
            kjbVar2.setDelegate(new ljb(this, fdbVar, arrayList, context));
            this.w.addView(this.o0, j0f.e(-1, -1, 1));
            this.z0 = new vx(context);
            if (this.a) {
                SurfaceView surfaceView = new SurfaceView(context);
                this.D0 = surfaceView;
                surfaceView.setZOrderMediaOverlay(false);
                this.D0.setZOrderOnTop(false);
                this.z0.addView(this.D0);
            } else {
                mjb mjbVar = new mjb(this, context);
                this.C0 = mjbVar;
                this.z0.addView(mjbVar);
            }
            je6 je6Var = new je6(context, this.h);
            this.E0 = je6Var;
            je6Var.setVisibility(8);
            this.z0.addView(this.E0);
            ieb iebVar = new ieb(context);
            Paint paint = new Paint(1);
            iebVar.a = paint;
            iebVar.c = new wqa((Object) iebVar, (byte) 8);
            iebVar.d = new um(iebVar);
            iebVar.e = new um(iebVar);
            paint.setColor(-1);
            this.d1 = iebVar;
            this.w.addView(iebVar, j0f.d(-1, -1.0f, 0, 4.0f, 0.0f, 4.0f, 0.0f));
        }
        je6 je6Var2 = this.E0;
        if (je6Var2 != null) {
            je6Var2.setAccount(this.h);
        }
        pl.D2(this.z0);
        this.s.addView(this.z0);
        SurfaceView surfaceView2 = this.D0;
        byte b = 4;
        if (surfaceView2 != null) {
            surfaceView2.setVisibility(4);
        }
        pl.D2(this.w);
        this.s.addView(this.w);
        this.s.setClipChildren(false);
        if (this.N0) {
            W();
        }
        kjb kjbVar3 = this.o0;
        if (fdbVar != null) {
            kjbVar3.D(this.h, fdbVar.d, fdbVar.h());
        } else {
            int i3 = this.h;
            kjbVar3.B0 = arrayList;
            kjbVar3.z0 = i3;
            kjbVar3.setAdapter(null);
            kjbVar3.setAdapter(kjbVar3.A0);
            kjbVar3.setCurrentItem(i2);
            kjbVar3.D0 = true;
        }
        this.n = (WindowManager) context.getSystemService("window");
        if (Q == null || Q.getLayoutContainer() == null || Q.isSupportEdgeToEdge()) {
            this.b = false;
        }
        this.c = this.b && Q != null && Q.isSupportEdgeToEdge();
        jjb jjbVar = this.w;
        eqa eqaVar = new eqa(this, (byte) 21);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(jjbVar, eqaVar);
        boolean z3 = this.b;
        ijb ijbVar = this.s;
        if (z3) {
            pl.D2(ijbVar);
            this.s.setTag(R.id.sheet_attached_to_fragment_tag, new Object());
            Q.getLayoutContainer().addView(this.s);
            if (!this.c) {
                pl.X2(Q.getParentActivity(), Q.getClassGuid());
            }
        } else {
            ijbVar.setFocusable(false);
            this.w.setFocusable(false);
            this.w.setSystemUiVisibility(1792);
            pl.u3(this.n, this.s, this.r);
            this.n.addView(this.s, this.r);
            if (Build.VERSION.SDK_INT >= 33 && (findOnBackInvokedDispatcher = this.s.findOnBackInvokedDispatcher()) != null) {
                findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new hp(this, b));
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
            pl.v1(Q.getFragmentView());
        }
    }

    public final void G(Context context, int i, fdb fdbVar, udb udbVar) {
        this.h = nic.t0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(fdbVar.d));
        this.P0 = i;
        K(context, null, arrayList, 0, fdbVar, null, udbVar, false);
    }

    public final void H(Context context, long j, qjb qjbVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        this.h = nic.t0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j));
        mdb O1 = kh7.s1(this.h).O1();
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
                if (deb.w(i, arrayList.get(i2))) {
                    x.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (arrayList.isEmpty() && !O1.K(j)) {
                O1.g.remove(x);
                O1.h.remove(x);
                rt7.f(i).k(rt7.A5, new Object[0]);
            }
        }
        K(context, null, arrayList2, 0, null, null, qjbVar, false);
    }

    public final void I(Context context, TL_stories.PeerStories peerStories, vp8 vp8Var) {
        ArrayList<TL_stories.StoryItem> arrayList;
        if (peerStories == null || (arrayList = peerStories.stories) == null || arrayList.isEmpty()) {
            this.y0.clear();
            return;
        }
        this.h = nic.t0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(uh3.n(peerStories.peer)));
        K(context, peerStories.stories.get(0), arrayList2, 0, null, peerStories, vp8Var, false);
    }

    public final void J(Context context, TL_stories.StoryItem storyItem, udb udbVar) {
        E(nic.t0, context, storyItem, udbVar);
    }

    public final void K(Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i, fdb fdbVar, TL_stories.PeerStories peerStories, qjb qjbVar, boolean z) {
        F(nic.t0, context, storyItem, arrayList, i, fdbVar, peerStories, qjbVar, z);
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
        tjb tjbVar = this.A0;
        if (tjbVar != null) {
            tjbVar.release(null);
            this.A0 = null;
        }
        je6 je6Var = this.E0;
        if (je6Var != null) {
            je6Var.e(0L, null);
        }
        ie6 ie6Var = this.B0;
        if (ie6Var != null && !me6.a(ie6Var)) {
            ie6 ie6Var2 = this.B0;
            if (ie6Var2.n) {
                ie6Var2.d();
            } else {
                ie6Var2.h();
            }
        }
        this.B0 = null;
        me6 me6Var = me6.E;
        if (me6Var != null && me6Var.c == this) {
            me6Var.c = null;
            ke6 ke6Var = me6Var.w;
            LaunchActivity launchActivity = me6Var.x;
            if (launchActivity != null) {
                if (launchActivity != null) {
                    launchActivity.a1.remove(ke6Var);
                }
                me6Var.x = null;
            }
            zk8 zk8Var = me6Var.a;
            if (zk8Var != null && zk8Var.f()) {
                zk8 zk8Var2 = me6Var.a;
                if (zk8Var2.c == 0) {
                    me6Var.a = null;
                    me6Var.c(null);
                    zk8Var2.h();
                }
            }
        }
        int i = 0;
        while (true) {
            arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((tjb) arrayList.get(i)).release(null);
            i++;
        }
        arrayList.clear();
        lm6 lm6Var = kh7.s1(this.h).O1().m;
        for (int i2 = 0; i2 < lm6Var.m(); i2++) {
            ((yqc) lm6Var.n(i2)).b(false);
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
            wqa wqaVar = this.d1.c;
            pl.r(wqaVar);
            wqaVar.run();
        }
        U();
    }

    public final void P(boolean z) {
        wc8 currentPeerView;
        wc8 currentPeerView2;
        vc8 vc8Var;
        tjb tjbVar;
        a40 a40Var;
        if (this.a1 != z) {
            this.a1 = z;
            if (z && !this.f1 && (currentPeerView2 = this.o0.getCurrentPeerView()) != null && (vc8Var = currentPeerView2.I1) != null && !vc8Var.f && vc8Var.b == null) {
                if (!this.l0 && !this.k0 && (a40Var = this.G0) != null && ((tjb) a40Var.c) != null) {
                    currentPeerView2.W0.invalidate();
                    wx0.e.a();
                }
                a40 a40Var2 = this.G0;
                if (a40Var2 != null && (tjbVar = (tjb) a40Var2.c) != null && !this.l0) {
                    tjbVar.setSeeking(true);
                }
                this.l0 = true;
            }
            U();
            kjb kjbVar = this.o0;
            if (kjbVar == null || (currentPeerView = kjbVar.getCurrentPeerView()) == null) {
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
            Typeface typeface = pl.a;
            this.x0 = Build.VERSION.SDK_INT >= 26 ? q1e.a(window.getDecorView().getSystemUiVisibility(), 16) : false;
        }
        if (this.x0) {
            pl.j3(launchActivity, !z);
        }
    }

    public final void R() {
        xb xbVar;
        bw3 editField;
        wc8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView == null || currentPeerView.V1 == null || (((xbVar = currentPeerView.V2) != null && xbVar.getVisibility() == 0) || (editField = currentPeerView.V1.getEditField()) == null)) {
            i();
            return;
        }
        editField.requestFocus();
        pl.G3(editField);
        pl.f3(new gc8(this, (byte) 6), 200L);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S() {
        e eVar;
        Activity X;
        a40 a40Var;
        if (this.B0 == null || (eVar = this.f) == null || this.E0 == null || (X = pl.X(eVar.getContext())) == null) {
            return;
        }
        ie6 ie6Var = this.B0;
        Bitmap bitmap = this.E0.getBitmap();
        me6 me6Var = me6.E;
        if (me6Var == null) {
            me6Var = new me6();
            me6.E = me6Var;
        }
        zk8 zk8Var = me6Var.a;
        if (zk8Var != null && zk8Var.f()) {
            zk8 zk8Var2 = me6Var.a;
            if (zk8Var2.c != 0) {
                if (me6Var.b != ie6Var) {
                    zk8Var2.b();
                }
                this.B0 = null;
                a40Var = this.G0;
                if (a40Var != null) {
                    a40Var.b = null;
                }
                this.E0.e(0L, null);
                o(true);
            }
        }
        me6Var.c = this;
        me6Var.c(ie6Var);
        zk8 zk8Var3 = me6Var.a;
        if (zk8Var3 == null || !zk8Var3.f()) {
            me6Var.a = ee3.b().h(me6Var);
        }
        al8 i = me6Var.a.i(X, bitmap, true);
        if (i != null) {
            if (ie6Var instanceof cx9) {
                oe6 oe6Var = new oe6(i);
                me6Var.f = oe6Var;
                ((cx9) ie6Var).L(oe6Var);
            } else {
                me6Var.e = new xk8(i);
                me6Var.f().a = me6Var.e;
                ((uw9) ie6Var).L(me6Var.f());
            }
            ie6Var.F(1.0f);
            String str = "floating, call " + ie6Var.j();
            if (e21.a) {
                ef4.b("live story pip: ".concat(str));
            }
            this.B0 = null;
            a40Var = this.G0;
            if (a40Var != null) {
            }
            this.E0.e(0L, null);
            o(true);
        }
    }

    public final void T() {
        boolean z = D1;
        D1 = !z;
        tjb tjbVar = this.A0;
        int i = 0;
        if (tjbVar != null) {
            tjbVar.setAudioEnabled(z, false);
        }
        while (true) {
            ArrayList arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((tjb) arrayList.get(i)).setAudioEnabled(!D1, true);
            i++;
        }
        wc8 currentPeerView = this.o0.getCurrentPeerView();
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
        tjb tjbVar = this.A0;
        if (tjbVar != null) {
            if (A) {
                tjbVar.pause();
            } else {
                tjbVar.play(B1);
            }
        }
        this.o0.E0 = (this.y || this.H0 || this.I0 || this.a1 || this.f1 || this.f0 != 0.0f || this.j1) ? false : true;
    }

    public final void V() {
        float l = Utilities.l(Math.abs(Math.max(this.Y, this.X) / pl.M(80.0f)));
        if (this.W != l) {
            this.W = l;
            l();
            wc8 currentPeerView = this.o0.getCurrentPeerView();
            if (currentPeerView != null && currentPeerView.r2) {
                currentPeerView.invalidate();
            }
            ie6 ie6Var = this.B0;
            if (ie6Var != null) {
                ie6Var.F((1.0f - this.W) * this.V);
            }
        }
        ijb ijbVar = this.s;
        if (ijbVar != null) {
            ijbVar.invalidate();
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
        fdb fdbVar;
        long j;
        int i2;
        if (this.u0 == null) {
            this.V0 = false;
            this.P = 0.0f;
            this.O = 0.0f;
            return;
        }
        rjb rjbVar = this.t0;
        ImageReceiver imageReceiver = rjbVar.b;
        if (imageReceiver != null) {
            imageReceiver.v0(true, true);
        }
        ImageReceiver imageReceiver2 = rjbVar.c;
        if (imageReceiver2 != null) {
            imageReceiver2.setAlpha(1.0f);
            rjbVar.c.v0(true, true);
        }
        wc8 currentPeerView = this.o0.getCurrentPeerView();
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
                        fdbVar = this.O0;
                        if (!(fdbVar instanceof adb) && storyItem != null) {
                            currentDialogId = storyItem.dialogId;
                            i = storyItem.messageId;
                        } else if (!(fdbVar instanceof hdb) && storyItem != null) {
                            currentDialogId = storyItem.dialogId;
                            i = storyItem.id;
                        } else if (fdbVar != null) {
                            i = this.P0;
                        }
                        j = currentDialogId;
                        i2 = i;
                        rjbVar.a = null;
                        rjbVar.m = null;
                        rjbVar.b = null;
                        rjbVar.c = null;
                        rjbVar.e = null;
                        rjbVar.f = null;
                        rjbVar.g = null;
                        rjbVar.d = null;
                        rjbVar.l = null;
                        rjbVar.h = 0.0f;
                        rjbVar.i = 0.0f;
                        rjbVar.o = 0;
                        rjbVar.j = null;
                        rjbVar.k = 1.0f;
                        if (!this.u0.m(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, rjbVar)) {
                            this.V0 = false;
                            this.P = 0.0f;
                            this.O = 0.0f;
                            return;
                        }
                        rjbVar.o = i2;
                        View view = rjbVar.a;
                        if (view == null) {
                            this.V0 = false;
                            this.P = 0.0f;
                            this.O = 0.0f;
                            return;
                        }
                        int[] iArr = new int[2];
                        view.getLocationOnScreen(iArr);
                        View view2 = rjbVar.a;
                        if (view2 instanceof ld2) {
                            iArr[1] = view2.getPaddingTop() + iArr[1];
                        }
                        float f = iArr[0];
                        this.L = f;
                        this.M = iArr[1];
                        KeyEvent.Callback callback = rjbVar.a;
                        if (callback instanceof rdb) {
                            this.N = (rdb) callback;
                        } else {
                            this.N = null;
                        }
                        this.V0 = false;
                        ImageReceiver imageReceiver3 = rjbVar.b;
                        if (imageReceiver3 != null) {
                            this.O = imageReceiver3.r() + f;
                            this.P = rjbVar.b.s() + iArr[1];
                            ImageReceiver imageReceiver4 = rjbVar.b;
                            float f2 = imageReceiver4.N0;
                            this.S = f2;
                            this.T = imageReceiver4.O0;
                            aeb aebVar = rjbVar.m;
                            if (aebVar != null) {
                                this.S = aebVar.b() * f2;
                                this.T = rjbVar.m.b() * this.T;
                            }
                            if (rjbVar.a.getParent() instanceof View) {
                                View view3 = (View) rjbVar.a.getParent();
                                this.O = (view3.getScaleX() * rjbVar.b.r()) + iArr[0];
                                this.P = (view3.getScaleY() * rjbVar.b.s()) + iArr[1];
                                this.S = view3.getScaleX() * this.S;
                                this.T = view3.getScaleY() * this.T;
                            }
                            this.V0 = true;
                        } else {
                            ImageReceiver imageReceiver5 = rjbVar.c;
                            if (imageReceiver5 != null) {
                                this.O = imageReceiver5.r() + f;
                                this.P = rjbVar.c.s() + iArr[1];
                                ImageReceiver imageReceiver6 = rjbVar.c;
                                this.S = imageReceiver6.N0;
                                this.T = imageReceiver6.O0;
                                this.W0 = imageReceiver6.X0;
                            }
                        }
                        rjbVar.g.getLocationOnScreen(iArr);
                        float f3 = rjbVar.h;
                        if (f3 == 0.0f && rjbVar.i == 0.0f) {
                            this.Q = 0.0f;
                            this.R = 0.0f;
                            return;
                        } else {
                            float f4 = iArr[1];
                            this.Q = f3 + f4;
                            this.R = f4 + rjbVar.i;
                            return;
                        }
                    }
                }
                storyItem = null;
                if (storyItem == null) {
                    storyItem = this.T0;
                }
                long currentDialogId2 = this.o0.getCurrentDialogId();
                fdbVar = this.O0;
                if (!(fdbVar instanceof adb)) {
                }
                if (!(fdbVar instanceof hdb)) {
                }
                if (fdbVar != null) {
                }
                j = currentDialogId2;
                i2 = i;
                rjbVar.a = null;
                rjbVar.m = null;
                rjbVar.b = null;
                rjbVar.c = null;
                rjbVar.e = null;
                rjbVar.f = null;
                rjbVar.g = null;
                rjbVar.d = null;
                rjbVar.l = null;
                rjbVar.h = 0.0f;
                rjbVar.i = 0.0f;
                rjbVar.o = 0;
                rjbVar.j = null;
                rjbVar.k = 1.0f;
                if (!this.u0.m(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, rjbVar)) {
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
        fdbVar = this.O0;
        if (!(fdbVar instanceof adb)) {
        }
        if (!(fdbVar instanceof hdb)) {
        }
        if (fdbVar != null) {
        }
        j = currentDialogId22;
        i2 = i;
        rjbVar.a = null;
        rjbVar.m = null;
        rjbVar.b = null;
        rjbVar.c = null;
        rjbVar.e = null;
        rjbVar.f = null;
        rjbVar.g = null;
        rjbVar.d = null;
        rjbVar.l = null;
        rjbVar.h = 0.0f;
        rjbVar.i = 0.0f;
        rjbVar.o = 0;
        rjbVar.j = null;
        rjbVar.k = 1.0f;
        if (!this.u0.m(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, rjbVar)) {
        }
    }

    @Override // yg0, cz0
    public final void a(boolean z) {
        o(true);
    }

    public final void c(boolean z) {
        boolean z2 = e21.a;
        boolean z3 = !this.n0 || z;
        if (this.e != z3) {
            this.e = z3;
            SurfaceView surfaceView = this.D0;
            if (surfaceView != null) {
                surfaceView.setSecure(!z3);
            }
            je6 je6Var = this.E0;
            if (je6Var != null) {
                je6Var.setSecure(!z3);
            }
            if (this.b) {
                e eVar = this.f;
                if (eVar.getParentActivity() != null) {
                    if (z3) {
                        eVar.getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                        pl.h2();
                        return;
                    } else {
                        eVar.getParentActivity().getWindow().addFlags(TLObject.FLAG_13);
                        pl.h2();
                        return;
                    }
                }
                return;
            }
            WindowManager.LayoutParams layoutParams = this.r;
            if (z3) {
                layoutParams.flags &= -8193;
                pl.h2();
            } else {
                layoutParams.flags |= TLObject.FLAG_13;
                pl.h2();
            }
            try {
                this.n.updateViewLayout(this.s, this.r);
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    @Override // yg0
    public final View d() {
        return this.s;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = 0;
        if (i == rt7.C5) {
            if (this.O0 == ((fdb) objArr[0])) {
                x();
                kjb kjbVar = this.o0;
                fdb fdbVar = this.O0;
                kjbVar.D(this.h, fdbVar.d, fdbVar.h());
                zaa zaaVar = this.x;
                if (zaaVar != null) {
                    TL_stories.StoryItem selectedStory = zaaVar.getSelectedStory();
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (i3 < this.O0.i.size()) {
                        if (selectedStory != null && selectedStory.id == ((e97) this.O0.i.get(i3)).l.id) {
                            i4 = i3;
                        }
                        arrayList.add(((e97) this.O0.i.get(i3)).l);
                        i3++;
                    }
                    this.x.b(i4, this.O0.d, arrayList);
                    return;
                }
                return;
            }
            return;
        }
        if (i == rt7.A5) {
            qjb qjbVar = this.u0;
            if (qjbVar instanceof udb) {
                udb udbVar = (udb) qjbVar;
                if (!udbVar.r || udbVar.n) {
                    return;
                }
                mdb O1 = kh7.s1(this.h).O1();
                ArrayList arrayList2 = udbVar.f ? O1.h : O1.g;
                ArrayList<Long> dialogIds = this.o0.getDialogIds();
                boolean z = false;
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    long n = uh3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer);
                    if ((!udbVar.h || O1.K(n)) && !dialogIds.contains(Long.valueOf(n))) {
                        dialogIds.add(Long.valueOf(n));
                        z = true;
                    }
                }
                if (z) {
                    this.o0.getAdapter().g();
                }
            }
            zaa zaaVar2 = this.x;
            if (zaaVar2 != null) {
                ArrayList arrayList3 = zaaVar2.h.H;
                while (i3 < arrayList3.size()) {
                    ((y9a) arrayList3.get(i3)).b();
                    i3++;
                }
                return;
            }
            return;
        }
        int i6 = rt7.e1;
        if (i != i6 && i != rt7.f1) {
            if (i == rt7.B5) {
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
        tjb tjbVar = this.A0;
        if (tjbVar == null) {
            this.t1 = 0L;
            return;
        }
        this.t1 = tjbVar.currentPosition;
        this.A0.release(null);
        this.A0 = null;
    }

    @Override // yg0, android.content.DialogInterface
    public final void dismiss() {
        o(true);
    }

    @Override // yg0, cz0
    public final int e(int i) {
        return mo2.f((((1.0f - this.W) * 0.5f) + 0.5f) * this.V, i, -16777216);
    }

    @Override // yg0
    public final boolean f() {
        return false;
    }

    @Override // yg0
    public final void g(int i) {
        if (this.q0 != i) {
            this.q0 = i;
            this.o0.setKeyboardHeight(i);
            this.o0.requestLayout();
            zaa zaaVar = this.x;
            if (zaaVar != null) {
                zaaVar.setKeyboardHeight(i);
            }
        }
    }

    @Override // yg0
    public final boolean h() {
        return this.K0;
    }

    public final void i() {
        if (this.I == null) {
            this.k0 = false;
            this.m0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, 0.0f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new cjb(this, (byte) 2));
            this.I.addListener(new djb(this, (byte) 1));
            this.I.setDuration(250L);
            this.I.setInterpolator(hb.w);
            this.I.start();
        }
    }

    @Override // yg0
    public final c41 j() {
        return null;
    }

    public final void k(boolean z) {
        if (this.v1 == null) {
            if (this.q0 != 0) {
                pl.v1(this.x);
                return;
            }
            if (this.d0 || this.f0 != 0.0f) {
                this.J0.d();
                if (!z) {
                    float f = this.f0;
                    zaa zaaVar = this.x;
                    float f2 = zaaVar.c;
                    if (f == f2) {
                        float f3 = f2 - 1.0f;
                        this.f0 = f3;
                        zaaVar.setOffset(f3);
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f0, z ? this.x.c : 0.0f);
                this.v1 = ofFloat;
                ofFloat.addUpdateListener(new cjb(this, (byte) 3));
                this.v1.addListener(new b8a((byte) 6, this, z));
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
            zaa zaaVar = new zaa(this, this.w.getContext());
            this.x = zaaVar;
            this.w.addView(zaaVar, 0);
        }
        wc8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (this.O0 == null) {
                this.x.b(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer(), currentPeerView.getStoryItems());
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.O0.i.size(); i++) {
                arrayList.add(((e97) this.O0.i.get(i)).l);
            }
            this.x.b(currentPeerView.getListPosition(), this.O0.d, arrayList);
        }
    }

    public final void o(boolean z) {
        pl.v1(this.s);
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
        ofFloat.addUpdateListener(new cjb(this, (byte) 0));
        if (z) {
            C();
        } else {
            this.P = 0.0f;
            this.O = 0.0f;
            rjb rjbVar = this.t0;
            ImageReceiver imageReceiver = rjbVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = rjbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            rjbVar.c = null;
            rjbVar.b = null;
        }
        pl.f3(new gc8(this, b), 16L);
        if (this.c1) {
            this.c1 = false;
        }
    }

    @Override // yg0
    public final void p() {
        wc8 currentPeerView;
        boolean z = false;
        if (this.f0 == 0.0f) {
            kjb kjbVar = this.o0;
            if (kjbVar != null && (currentPeerView = kjbVar.getCurrentPeerView()) != null) {
                z = currentPeerView.k0();
            }
            if (z) {
                return;
            }
            o(true);
            return;
        }
        zaa zaaVar = this.x;
        if (zaaVar.y > 0) {
            pl.v1(zaaVar);
            return;
        }
        raa currentPage = zaaVar.getCurrentPage();
        if (currentPage != null) {
            aaa aaaVar = currentPage.r;
            iaa iaaVar = currentPage.f;
            if (iaaVar != null && iaaVar.a) {
                iaaVar.a();
                return;
            } else if (Math.abs(currentPage.c.getTranslationY() - aaaVar.getPaddingTop()) > pl.M(2.0f)) {
                aaaVar.dispatchTouchEvent(pl.S());
                aaaVar.C0(0);
                return;
            }
        }
        k(false);
    }

    public final void q() {
        wc8 wc8Var;
        kjb kjbVar = this.o0;
        if (kjbVar != null) {
            ArrayList arrayList = kjbVar.Q0;
            for (int i = 0; i < kjbVar.getChildCount(); i++) {
                View childAt = kjbVar.getChildAt(i);
                if ((childAt instanceof geb) && (wc8Var = ((geb) childAt).a) != null && !wc8Var.O3) {
                    wc8Var.O3 = true;
                    pb8 pb8Var = wc8Var.V1;
                    if (pb8Var != null) {
                        pb8Var.f1();
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                wc8 wc8Var2 = (wc8) arrayList.get(i2);
                if (!wc8Var2.O3) {
                    wc8Var2.O3 = true;
                    pb8 pb8Var2 = wc8Var2.V1;
                    if (pb8Var2 != null) {
                        pb8Var2.f1();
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
        wc8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            vc8 vc8Var = currentPeerView.I1;
            if (!vc8Var.h() && vc8Var.e) {
                currentPeerView.Z0(true);
                return;
            }
        }
        this.d1.onKeyDown(keyEvent.getKeyCode(), keyEvent);
    }

    @Override // yg0
    public final boolean s() {
        return !this.H0;
    }

    @Override // yg0
    public final boolean t(Dialog dialog) {
        try {
            this.v0 = dialog;
            dialog.setOnDismissListener(new rg8(this, (byte) 11));
            dialog.show();
            U();
            return true;
        } catch (Throwable th) {
            ef4.g(th, true);
            this.v0 = null;
            return false;
        }
    }

    public final void u(Runnable runnable) {
        if (runnable != null) {
            this.y0.add(runnable);
        }
    }

    public final boolean v(ijb ijbVar, float f, float f2, boolean z) {
        pb8 pb8Var;
        pb8 pb8Var2;
        if (ijbVar == null) {
            return false;
        }
        if (this.X0) {
            return true;
        }
        if (this.x != null && this.f0 != 0.0f) {
            return true;
        }
        wc8 currentPeerView = this.o0.getCurrentPeerView();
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
        if (currentPeerView != null && (pb8Var2 = currentPeerView.V1) != null && pb8Var2.getVisibility() == 0) {
            if (f2 > currentPeerView.V1.getY() + currentPeerView.getY() + this.o0.getY() + this.w.getY()) {
                return true;
            }
        }
        if ((currentPeerView == null || (pb8Var = currentPeerView.V1) == null || !pb8Var.W0()) && this.u1 == null) {
            return pl.Z(ijbVar, f, f2, currentPeerView);
        }
        return true;
    }

    @Override // yg0
    public final boolean w() {
        return this.b && this.s != null;
    }

    public final wc8 x() {
        kjb kjbVar = this.o0;
        if (kjbVar == null) {
            return null;
        }
        return kjbVar.getCurrentPeerView();
    }

    public final void z() {
        if (this.n0) {
            pl.v1(this.s);
            this.H0 = true;
            this.K0 = false;
            this.V = 0.0f;
            this.W = 0.0f;
            U();
            this.P = 0.0f;
            this.O = 0.0f;
            rjb rjbVar = this.t0;
            ImageReceiver imageReceiver = rjbVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = rjbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            rjbVar.c = null;
            rjbVar.b = null;
            jjb jjbVar = this.w;
            if (jjbVar != null) {
                jjbVar.a(true);
            }
            this.J0.e();
            a40 a40Var = this.G0;
            if (a40Var != null) {
                a40Var.m();
            }
            M();
            if (this.b) {
                pl.D2(this.s);
            } else {
                this.n.removeView(this.s);
            }
            this.s = null;
            q();
            this.n0 = false;
            this.d = false;
            l();
            gc8 gc8Var = this.o1;
            if (gc8Var != null) {
                gc8Var.run();
                this.o1 = null;
            }
        }
    }

    @Override // yg0, cz0
    public final void b(boolean z) {
    }

    @Override // yg0
    public final void n(Runnable runnable) {
    }
}
