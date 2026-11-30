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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class cfb implements ap7, ag0 {
    public static boolean A1;
    public static boolean D1;
    public static boolean x1;
    public static TL_stories.StoryItem z1;
    public bfb A0;
    public ab6 B0;
    public ueb C0;
    public SurfaceView D0;
    public bb6 E0;
    public boolean F;
    public Uri F0;
    public ValueAnimator G;
    public c30 G0;
    public ValueAnimator H;
    public boolean H0;
    public ValueAnimator I;
    public boolean I0;
    public long J;
    public final on J0;
    public int K;
    public boolean K0;
    public float L;
    public boolean L0;
    public float M;
    public final ArrayList M0;
    public x8b N;
    public boolean N0;
    public float O;
    public l8b O0;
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
    public final v78 b1;
    public float c0;
    public boolean c1;
    public boolean d0;
    public n9b d1;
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
    public ibb n1;
    public seb o0;
    public v78 o1;
    public boolean p1;
    public int q0;
    public float q1;
    public WindowManager.LayoutParams r;
    public boolean r0;
    public boolean r1;
    public qeb s;
    public float s0;
    public boolean s1;
    public final zeb t0;
    public long t1;
    public yeb u0;
    public bh9 u1;
    public Dialog v0;
    public ValueAnimator v1;
    public reb w;
    public ag0 w0;
    public boolean w1;
    public r6a x;
    public boolean x0;
    public boolean y;
    public final ArrayList y0;
    public ix z0;
    public static final ArrayList y1 = new ArrayList();
    public static float B1 = 1.0f;
    public static boolean C1 = true;
    public static final LongSparseArray E1 = new LongSparseArray();
    public boolean a = kha.Y;
    public boolean b = true;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public final g63 E = new g63();
    public final RectF U = new RectF();
    public final float[] p0 = new float[2];

    public cfb(e eVar) {
        zeb zebVar = new zeb();
        zebVar.k = 1.0f;
        this.t0 = zebVar;
        this.y0 = new ArrayList();
        this.H0 = true;
        this.J0 = new on(null);
        this.M0 = new ArrayList();
        this.Z0 = false;
        this.b1 = new v78(this, (byte) 4);
        this.e1 = new LongSparseIntArray();
        new Paint(1);
        this.f = eVar;
    }

    public static boolean B(y57 y57Var) {
        if (z1 != null) {
            return (y57Var.D == 23 || y57Var.Y4()) && !A1 && z1.messageId == y57Var.e1() && z1.messageType != 3;
        }
        return false;
    }

    public static void N(long j, TL_stories.StoryItem storyItem, Editable editable) {
        if (j == 0 || storyItem == null) {
            return;
        }
        E1.put(j + (j >> 16) + (storyItem.id << 16), editable);
    }

    public static CharSequence x(long j, TL_stories.StoryItem storyItem) {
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
        m88 currentPeerView;
        int selectedPosition;
        this.d = true;
        zeb zebVar = this.t0;
        ImageReceiver imageReceiver = zebVar.b;
        if (imageReceiver != null) {
            imageReceiver.v0(true, true);
        }
        ImageReceiver imageReceiver2 = zebVar.c;
        if (imageReceiver2 != null) {
            imageReceiver2.setAlpha(1.0f);
            zebVar.c.v0(true, true);
        }
        if (this.O0 != null && (currentPeerView = this.o0.getCurrentPeerView()) != null && (selectedPosition = currentPeerView.getSelectedPosition()) >= 0 && selectedPosition < this.O0.i.size()) {
            this.U0 = ((y57) this.O0.i.get(selectedPosition)).e1();
        }
        if (this.u0 != null) {
            long currentDialogId = this.o0.getCurrentDialogId();
            int i = this.U0;
            if (this.O0 instanceof n8b) {
                m88 currentPeerView2 = this.o0.getCurrentPeerView();
                int selectedPosition2 = currentPeerView2 == null ? 0 : currentPeerView2.getSelectedPosition();
                if (currentPeerView2 != null) {
                    ArrayList arrayList = currentPeerView2.f1;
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
            this.u0.x(currentDialogId, i, new v78(this, (byte) 5));
        }
    }

    public final void D(boolean z) {
        Activity X = gl.X(this.f.getContext());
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

    public final void E(int i, Context context, TL_stories.StoryItem storyItem, a9b a9bVar) {
        if (storyItem != null) {
            this.h = i;
            if (storyItem.dialogId <= 0 || ce7.s1(i).X1(Long.valueOf(storyItem.dialogId)) != null) {
                if (storyItem.dialogId >= 0 || ce7.s1(this.h).M0(Long.valueOf(-storyItem.dialogId)) != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem.dialogId));
                    F(i, context, storyItem, arrayList, 0, null, null, a9bVar, false);
                }
            }
        }
    }

    public final void F(int i, Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i2, l8b l8bVar, TL_stories.PeerStories peerStories, yeb yebVar, boolean z) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        boolean D12 = gl.D1(context);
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
        bfb bfbVar = this.A0;
        if (bfbVar != null) {
            bfbVar.setSpeed(1.0f);
        }
        boolean z2 = (gl.P1() || this.r1) ? false : true;
        this.b = z2;
        this.a = kha.Y && z2;
        this.U0 = storyItem == null ? 0 : storyItem.messageId;
        this.N0 = storyItem != null && l8bVar == null && peerStories == null;
        this.S0 = false;
        if (storyItem != null) {
            this.T0 = storyItem;
            z1 = storyItem;
        }
        this.O0 = l8bVar;
        this.Q0 = peerStories;
        this.u0 = yebVar;
        this.R0 = z;
        this.h = i;
        this.X = 0.0f;
        this.Y = 0.0f;
        seb sebVar = this.o0;
        if (sebVar != null) {
            sebVar.setHorizontalProgressToDismiss(0.0f);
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
        gl.r(this.b1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.r = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        layoutParams.softInputMode = 16;
        gl.m(layoutParams);
        this.r.flags = -2147417728;
        this.H0 = false;
        this.c1 = false;
        e Q = LaunchActivity.Q();
        if (this.s == null) {
            this.j0 = new GestureDetector(new meb(this));
            this.s = new qeb(this, context, Q);
        }
        if (this.w == null) {
            this.w = new reb(this, context);
            seb sebVar2 = new seb(this, this.h, context, this, this.E);
            this.o0 = sebVar2;
            sebVar2.setDelegate(new teb(this, l8bVar, arrayList, context));
            this.w.addView(this.o0, que.e(-1, -1, 1));
            this.z0 = new ix(context);
            if (this.a) {
                SurfaceView surfaceView = new SurfaceView(context);
                this.D0 = surfaceView;
                surfaceView.setZOrderMediaOverlay(false);
                this.D0.setZOrderOnTop(false);
                this.z0.addView(this.D0);
            } else {
                ueb uebVar = new ueb(this, context);
                this.C0 = uebVar;
                this.z0.addView(uebVar);
            }
            bb6 bb6Var = new bb6(context, this.h);
            this.E0 = bb6Var;
            bb6Var.setVisibility(8);
            this.z0.addView(this.E0);
            n9b n9bVar = new n9b(context);
            Paint paint = new Paint(1);
            n9bVar.a = paint;
            n9bVar.c = new pxa((Object) n9bVar, (byte) 5);
            n9bVar.d = new lm(n9bVar);
            n9bVar.e = new lm(n9bVar);
            paint.setColor(-1);
            this.d1 = n9bVar;
            this.w.addView(n9bVar, que.d(-1, -1.0f, 0, 4.0f, 0.0f, 4.0f, 0.0f));
        }
        bb6 bb6Var2 = this.E0;
        if (bb6Var2 != null) {
            bb6Var2.setAccount(this.h);
        }
        gl.C2(this.z0);
        this.s.addView(this.z0);
        SurfaceView surfaceView2 = this.D0;
        byte b = 4;
        if (surfaceView2 != null) {
            surfaceView2.setVisibility(4);
        }
        gl.C2(this.w);
        this.s.addView(this.w);
        this.s.setClipChildren(false);
        if (this.N0) {
            W();
        }
        seb sebVar3 = this.o0;
        if (l8bVar != null) {
            sebVar3.D(this.h, l8bVar.d, l8bVar.h());
        } else {
            int i3 = this.h;
            sebVar3.B0 = arrayList;
            sebVar3.z0 = i3;
            sebVar3.setAdapter(null);
            sebVar3.setAdapter(sebVar3.A0);
            sebVar3.setCurrentItem(i2);
            sebVar3.D0 = true;
        }
        this.n = (WindowManager) context.getSystemService("window");
        if (Q == null || Q.getLayoutContainer() == null || Q.isSupportEdgeToEdge()) {
            this.b = false;
        }
        this.c = this.b && Q != null && Q.isSupportEdgeToEdge();
        reb rebVar = this.w;
        qia qiaVar = new qia(this, (byte) 22);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(rebVar, qiaVar);
        boolean z3 = this.b;
        qeb qebVar = this.s;
        if (z3) {
            gl.C2(qebVar);
            this.s.setTag(R.id.sheet_attached_to_fragment_tag, new Object());
            Q.getLayoutContainer().addView(this.s);
            if (!this.c) {
                gl.W2(Q.getParentActivity(), Q.getClassGuid());
            }
        } else {
            qebVar.setFocusable(false);
            this.w.setFocusable(false);
            this.w.setSystemUiVisibility(1792);
            gl.t3(this.n, this.s, this.r);
            this.n.addView(this.s, this.r);
            if (Build.VERSION.SDK_INT >= 33 && (findOnBackInvokedDispatcher = this.s.findOnBackInvokedDispatcher()) != null) {
                findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new uo(this, b));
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
            gl.u1(Q.getFragmentView());
        }
    }

    public final void G(Context context, int i, l8b l8bVar, a9b a9bVar) {
        this.h = pdc.t0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(l8bVar.d));
        this.P0 = i;
        K(context, null, arrayList, 0, l8bVar, null, a9bVar, false);
    }

    public final void H(Context context, long j, yeb yebVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        this.h = pdc.t0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j));
        s8b O1 = ce7.s1(this.h).O1();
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
                if (i9b.w(i, arrayList.get(i2))) {
                    x.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (arrayList.isEmpty() && !O1.K(j)) {
                O1.g.remove(x);
                O1.h.remove(x);
                ep7.f(i).k(ep7.y5, new Object[0]);
            }
        }
        K(context, null, arrayList2, 0, null, null, yebVar, false);
    }

    public final void I(Context context, TL_stories.PeerStories peerStories, ui4 ui4Var) {
        ArrayList<TL_stories.StoryItem> arrayList;
        if (peerStories == null || (arrayList = peerStories.stories) == null || arrayList.isEmpty()) {
            this.y0.clear();
            return;
        }
        this.h = pdc.t0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(fg3.n(peerStories.peer)));
        K(context, peerStories.stories.get(0), arrayList2, 0, null, peerStories, ui4Var, false);
    }

    public final void J(Context context, TL_stories.StoryItem storyItem, a9b a9bVar) {
        E(pdc.t0, context, storyItem, a9bVar);
    }

    public final void K(Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i, l8b l8bVar, TL_stories.PeerStories peerStories, yeb yebVar, boolean z) {
        F(pdc.t0, context, storyItem, arrayList, i, l8bVar, peerStories, yebVar, z);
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
        bfb bfbVar = this.A0;
        if (bfbVar != null) {
            bfbVar.release(null);
            this.A0 = null;
        }
        bb6 bb6Var = this.E0;
        if (bb6Var != null) {
            bb6Var.e(0L, null);
        }
        ab6 ab6Var = this.B0;
        if (ab6Var != null && !eb6.a(ab6Var)) {
            ab6 ab6Var2 = this.B0;
            if (ab6Var2.n) {
                ab6Var2.d();
            } else {
                ab6Var2.h();
            }
        }
        this.B0 = null;
        eb6 eb6Var = eb6.E;
        if (eb6Var != null && eb6Var.c == this) {
            eb6Var.c = null;
            cb6 cb6Var = eb6Var.w;
            LaunchActivity launchActivity = eb6Var.x;
            if (launchActivity != null) {
                if (launchActivity != null) {
                    launchActivity.a1.remove(cb6Var);
                }
                eb6Var.x = null;
            }
            og8 og8Var = eb6Var.a;
            if (og8Var != null && og8Var.f()) {
                og8 og8Var2 = eb6Var.a;
                if (og8Var2.c == 0) {
                    eb6Var.a = null;
                    eb6Var.c(null);
                    og8Var2.h();
                }
            }
        }
        int i = 0;
        while (true) {
            arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((bfb) arrayList.get(i)).release(null);
            i++;
        }
        arrayList.clear();
        ej6 ej6Var = ce7.s1(this.h).O1().m;
        for (int i2 = 0; i2 < ej6Var.m(); i2++) {
            ((ylc) ej6Var.n(i2)).b(false);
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
            pxa pxaVar = this.d1.c;
            gl.r(pxaVar);
            pxaVar.run();
        }
        U();
    }

    public final void P(boolean z) {
        m88 currentPeerView;
        m88 currentPeerView2;
        l88 l88Var;
        bfb bfbVar;
        c30 c30Var;
        if (this.a1 != z) {
            this.a1 = z;
            if (z && !this.f1 && (currentPeerView2 = this.o0.getCurrentPeerView()) != null && (l88Var = currentPeerView2.y1) != null && !l88Var.f && l88Var.b == null) {
                if (!this.l0 && !this.k0 && (c30Var = this.G0) != null && ((bfb) c30Var.c) != null) {
                    currentPeerView2.M0.invalidate();
                    yw0.e.a();
                }
                c30 c30Var2 = this.G0;
                if (c30Var2 != null && (bfbVar = (bfb) c30Var2.c) != null && !this.l0) {
                    bfbVar.setSeeking(true);
                }
                this.l0 = true;
            }
            U();
            seb sebVar = this.o0;
            if (sebVar == null || (currentPeerView = sebVar.getCurrentPeerView()) == null) {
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
            Typeface typeface = gl.a;
            this.x0 = Build.VERSION.SDK_INT >= 26 ? svd.a(window.getDecorView().getSystemUiVisibility(), 16) : false;
        }
        if (this.x0) {
            gl.i3(launchActivity, !z);
        }
    }

    public final void R() {
        wb wbVar;
        hu3 editField;
        m88 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView == null || currentPeerView.L1 == null || (((wbVar = currentPeerView.L2) != null && wbVar.getVisibility() == 0) || (editField = currentPeerView.L1.getEditField()) == null)) {
            i();
            return;
        }
        editField.requestFocus();
        gl.F3(editField);
        gl.e3(new v78(this, (byte) 6), 200L);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S() {
        e eVar;
        Activity X;
        c30 c30Var;
        if (this.B0 == null || (eVar = this.f) == null || this.E0 == null || (X = gl.X(eVar.getContext())) == null) {
            return;
        }
        ab6 ab6Var = this.B0;
        Bitmap bitmap = this.E0.getBitmap();
        eb6 eb6Var = eb6.E;
        if (eb6Var == null) {
            eb6Var = new eb6();
            eb6.E = eb6Var;
        }
        og8 og8Var = eb6Var.a;
        if (og8Var != null && og8Var.f()) {
            og8 og8Var2 = eb6Var.a;
            if (og8Var2.c != 0) {
                if (eb6Var.b != ab6Var) {
                    og8Var2.b();
                }
                this.B0 = null;
                c30Var = this.G0;
                if (c30Var != null) {
                    c30Var.b = null;
                }
                this.E0.e(0L, null);
                o(true);
            }
        }
        eb6Var.c = this;
        eb6Var.c(ab6Var);
        og8 og8Var3 = eb6Var.a;
        if (og8Var3 == null || !og8Var3.f()) {
            eb6Var.a = oc3.b().k(eb6Var);
        }
        pg8 i = eb6Var.a.i(X, bitmap, true);
        if (i != null) {
            if (ab6Var instanceof us9) {
                hb6 hb6Var = new hb6(i);
                eb6Var.f = hb6Var;
                ((us9) ab6Var).L(hb6Var);
            } else {
                eb6Var.e = new mg8(i);
                eb6Var.e().a = eb6Var.e;
                ((ns9) ab6Var).L(eb6Var.e());
            }
            ab6Var.F(1.0f);
            String str = "floating, call " + ab6Var.j();
            if (g11.a) {
                yc4.b("live story pip: ".concat(str));
            }
            this.B0 = null;
            c30Var = this.G0;
            if (c30Var != null) {
            }
            this.E0.e(0L, null);
            o(true);
        }
    }

    public final void T() {
        boolean z = D1;
        D1 = !z;
        bfb bfbVar = this.A0;
        int i = 0;
        if (bfbVar != null) {
            bfbVar.setAudioEnabled(z, false);
        }
        while (true) {
            ArrayList arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((bfb) arrayList.get(i)).setAudioEnabled(!D1, true);
            i++;
        }
        m88 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.h1.a(D1, true);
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
        bfb bfbVar = this.A0;
        if (bfbVar != null) {
            if (A) {
                bfbVar.pause();
            } else {
                bfbVar.play(B1);
            }
        }
        this.o0.E0 = (this.y || this.H0 || this.I0 || this.a1 || this.f1 || this.f0 != 0.0f || this.j1) ? false : true;
    }

    public final void V() {
        float l = Utilities.l(Math.abs(Math.max(this.Y, this.X) / gl.M(80.0f)));
        if (this.W != l) {
            this.W = l;
            l();
            m88 currentPeerView = this.o0.getCurrentPeerView();
            if (currentPeerView != null && currentPeerView.h2) {
                currentPeerView.invalidate();
            }
            ab6 ab6Var = this.B0;
            if (ab6Var != null) {
                ab6Var.F((1.0f - this.W) * this.V);
            }
        }
        qeb qebVar = this.s;
        if (qebVar != null) {
            qebVar.invalidate();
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
        l8b l8bVar;
        long j;
        int i2;
        if (this.u0 == null) {
            this.V0 = false;
            this.P = 0.0f;
            this.O = 0.0f;
            return;
        }
        zeb zebVar = this.t0;
        ImageReceiver imageReceiver = zebVar.b;
        if (imageReceiver != null) {
            imageReceiver.v0(true, true);
        }
        ImageReceiver imageReceiver2 = zebVar.c;
        if (imageReceiver2 != null) {
            imageReceiver2.setAlpha(1.0f);
            zebVar.c.v0(true, true);
        }
        m88 currentPeerView = this.o0.getCurrentPeerView();
        int selectedPosition = currentPeerView == null ? 0 : currentPeerView.getSelectedPosition();
        if (currentPeerView != null) {
            ArrayList arrayList = currentPeerView.f1;
            if (selectedPosition >= 0 && selectedPosition < arrayList.size()) {
                i = ((TL_stories.StoryItem) arrayList.get(selectedPosition)).id;
                if (currentPeerView != null) {
                    ArrayList arrayList2 = currentPeerView.f1;
                    if (selectedPosition >= 0 && selectedPosition < arrayList2.size()) {
                        storyItem = (TL_stories.StoryItem) arrayList2.get(selectedPosition);
                        if (storyItem == null && this.N0) {
                            storyItem = this.T0;
                        }
                        long currentDialogId = this.o0.getCurrentDialogId();
                        l8bVar = this.O0;
                        if (!(l8bVar instanceof g8b) && storyItem != null) {
                            currentDialogId = storyItem.dialogId;
                            i = storyItem.messageId;
                        } else if (!(l8bVar instanceof n8b) && storyItem != null) {
                            currentDialogId = storyItem.dialogId;
                            i = storyItem.id;
                        } else if (l8bVar != null) {
                            i = this.P0;
                        }
                        j = currentDialogId;
                        i2 = i;
                        zebVar.a = null;
                        zebVar.m = null;
                        zebVar.b = null;
                        zebVar.c = null;
                        zebVar.e = null;
                        zebVar.f = null;
                        zebVar.g = null;
                        zebVar.d = null;
                        zebVar.l = null;
                        zebVar.h = 0.0f;
                        zebVar.i = 0.0f;
                        zebVar.o = 0;
                        zebVar.j = null;
                        zebVar.k = 1.0f;
                        if (!this.u0.j(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, zebVar)) {
                            this.V0 = false;
                            this.P = 0.0f;
                            this.O = 0.0f;
                            return;
                        }
                        zebVar.o = i2;
                        View view = zebVar.a;
                        if (view == null) {
                            this.V0 = false;
                            this.P = 0.0f;
                            this.O = 0.0f;
                            return;
                        }
                        int[] iArr = new int[2];
                        view.getLocationOnScreen(iArr);
                        View view2 = zebVar.a;
                        if (view2 instanceof ec2) {
                            iArr[1] = view2.getPaddingTop() + iArr[1];
                        }
                        float f = iArr[0];
                        this.L = f;
                        this.M = iArr[1];
                        KeyEvent.Callback callback = zebVar.a;
                        if (callback instanceof x8b) {
                            this.N = (x8b) callback;
                        } else {
                            this.N = null;
                        }
                        this.V0 = false;
                        ImageReceiver imageReceiver3 = zebVar.b;
                        if (imageReceiver3 != null) {
                            this.O = imageReceiver3.r() + f;
                            this.P = zebVar.b.s() + iArr[1];
                            ImageReceiver imageReceiver4 = zebVar.b;
                            float f2 = imageReceiver4.N0;
                            this.S = f2;
                            this.T = imageReceiver4.O0;
                            f9b f9bVar = zebVar.m;
                            if (f9bVar != null) {
                                this.S = f9bVar.b() * f2;
                                this.T = zebVar.m.b() * this.T;
                            }
                            if (zebVar.a.getParent() instanceof View) {
                                View view3 = (View) zebVar.a.getParent();
                                this.O = (view3.getScaleX() * zebVar.b.r()) + iArr[0];
                                this.P = (view3.getScaleY() * zebVar.b.s()) + iArr[1];
                                this.S = view3.getScaleX() * this.S;
                                this.T = view3.getScaleY() * this.T;
                            }
                            this.V0 = true;
                        } else {
                            ImageReceiver imageReceiver5 = zebVar.c;
                            if (imageReceiver5 != null) {
                                this.O = imageReceiver5.r() + f;
                                this.P = zebVar.c.s() + iArr[1];
                                ImageReceiver imageReceiver6 = zebVar.c;
                                this.S = imageReceiver6.N0;
                                this.T = imageReceiver6.O0;
                                this.W0 = imageReceiver6.X0;
                            }
                        }
                        zebVar.g.getLocationOnScreen(iArr);
                        float f3 = zebVar.h;
                        if (f3 == 0.0f && zebVar.i == 0.0f) {
                            this.Q = 0.0f;
                            this.R = 0.0f;
                            return;
                        } else {
                            float f4 = iArr[1];
                            this.Q = f3 + f4;
                            this.R = f4 + zebVar.i;
                            return;
                        }
                    }
                }
                storyItem = null;
                if (storyItem == null) {
                    storyItem = this.T0;
                }
                long currentDialogId2 = this.o0.getCurrentDialogId();
                l8bVar = this.O0;
                if (!(l8bVar instanceof g8b)) {
                }
                if (!(l8bVar instanceof n8b)) {
                }
                if (l8bVar != null) {
                }
                j = currentDialogId2;
                i2 = i;
                zebVar.a = null;
                zebVar.m = null;
                zebVar.b = null;
                zebVar.c = null;
                zebVar.e = null;
                zebVar.f = null;
                zebVar.g = null;
                zebVar.d = null;
                zebVar.l = null;
                zebVar.h = 0.0f;
                zebVar.i = 0.0f;
                zebVar.o = 0;
                zebVar.j = null;
                zebVar.k = 1.0f;
                if (!this.u0.j(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, zebVar)) {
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
        l8bVar = this.O0;
        if (!(l8bVar instanceof g8b)) {
        }
        if (!(l8bVar instanceof n8b)) {
        }
        if (l8bVar != null) {
        }
        j = currentDialogId22;
        i2 = i;
        zebVar.a = null;
        zebVar.m = null;
        zebVar.b = null;
        zebVar.c = null;
        zebVar.e = null;
        zebVar.f = null;
        zebVar.g = null;
        zebVar.d = null;
        zebVar.l = null;
        zebVar.h = 0.0f;
        zebVar.i = 0.0f;
        zebVar.o = 0;
        zebVar.j = null;
        zebVar.k = 1.0f;
        if (!this.u0.j(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, zebVar)) {
        }
    }

    @Override // ag0
    public final void a(boolean z) {
        o(true);
    }

    public final void c(boolean z) {
        boolean z2 = g11.a;
        boolean z3 = !this.n0 || z;
        if (this.e != z3) {
            this.e = z3;
            SurfaceView surfaceView = this.D0;
            if (surfaceView != null) {
                surfaceView.setSecure(!z3);
            }
            bb6 bb6Var = this.E0;
            if (bb6Var != null) {
                bb6Var.setSecure(!z3);
            }
            if (this.b) {
                e eVar = this.f;
                if (eVar.getParentActivity() != null) {
                    if (z3) {
                        eVar.getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                        gl.g2();
                        return;
                    } else {
                        eVar.getParentActivity().getWindow().addFlags(TLObject.FLAG_13);
                        gl.g2();
                        return;
                    }
                }
                return;
            }
            WindowManager.LayoutParams layoutParams = this.r;
            if (z3) {
                layoutParams.flags &= -8193;
                gl.g2();
            } else {
                layoutParams.flags |= TLObject.FLAG_13;
                gl.g2();
            }
            try {
                this.n.updateViewLayout(this.s, this.r);
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    @Override // ag0
    public final View d() {
        return this.s;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = 0;
        if (i == ep7.A5) {
            if (this.O0 == ((l8b) objArr[0])) {
                w();
                seb sebVar = this.o0;
                l8b l8bVar = this.O0;
                sebVar.D(this.h, l8bVar.d, l8bVar.h());
                r6a r6aVar = this.x;
                if (r6aVar != null) {
                    TL_stories.StoryItem selectedStory = r6aVar.getSelectedStory();
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (i3 < this.O0.i.size()) {
                        if (selectedStory != null && selectedStory.id == ((y57) this.O0.i.get(i3)).l.id) {
                            i4 = i3;
                        }
                        arrayList.add(((y57) this.O0.i.get(i3)).l);
                        i3++;
                    }
                    this.x.b(i4, this.O0.d, arrayList);
                    return;
                }
                return;
            }
            return;
        }
        if (i == ep7.y5) {
            yeb yebVar = this.u0;
            if (yebVar instanceof a9b) {
                a9b a9bVar = (a9b) yebVar;
                if (!a9bVar.r || a9bVar.n) {
                    return;
                }
                s8b O1 = ce7.s1(this.h).O1();
                ArrayList arrayList2 = a9bVar.f ? O1.h : O1.g;
                ArrayList<Long> dialogIds = this.o0.getDialogIds();
                boolean z = false;
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    long n = fg3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer);
                    if ((!a9bVar.h || O1.K(n)) && !dialogIds.contains(Long.valueOf(n))) {
                        dialogIds.add(Long.valueOf(n));
                        z = true;
                    }
                }
                if (z) {
                    this.o0.getAdapter().g();
                }
            }
            r6a r6aVar2 = this.x;
            if (r6aVar2 != null) {
                ArrayList arrayList3 = r6aVar2.h.H;
                while (i3 < arrayList3.size()) {
                    ((r5a) arrayList3.get(i3)).b();
                    i3++;
                }
                return;
            }
            return;
        }
        int i6 = ep7.c1;
        if (i != i6 && i != ep7.d1) {
            if (i == ep7.z5) {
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
            if (this.s1 || w() == null) {
                return;
            }
            w().c1(false);
            return;
        }
        bfb bfbVar = this.A0;
        if (bfbVar == null) {
            this.t1 = 0L;
            return;
        }
        this.t1 = bfbVar.currentPosition;
        this.A0.release(null);
        this.A0 = null;
    }

    @Override // ag0, android.content.DialogInterface
    public final void dismiss() {
        o(true);
    }

    @Override // ag0
    public final int e(int i) {
        return en2.f((((1.0f - this.W) * 0.5f) + 0.5f) * this.V, i, -16777216);
    }

    @Override // ag0
    public final boolean f() {
        return false;
    }

    @Override // ag0
    public final void g(int i) {
        if (this.q0 != i) {
            this.q0 = i;
            this.o0.setKeyboardHeight(i);
            this.o0.requestLayout();
            r6a r6aVar = this.x;
            if (r6aVar != null) {
                r6aVar.setKeyboardHeight(i);
            }
        }
    }

    @Override // ag0
    public final boolean h() {
        return this.K0;
    }

    public final void i() {
        if (this.I == null) {
            this.k0 = false;
            this.m0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, 0.0f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new keb(this, (byte) 2));
            this.I.addListener(new leb(this, (byte) 1));
            this.I.setDuration(250L);
            this.I.setInterpolator(gb.w);
            this.I.start();
        }
    }

    @Override // ag0
    public final e31 j() {
        return null;
    }

    public final void k(boolean z) {
        if (this.v1 == null) {
            if (this.q0 != 0) {
                gl.u1(this.x);
                return;
            }
            if (this.d0 || this.f0 != 0.0f) {
                this.J0.d();
                if (!z) {
                    float f = this.f0;
                    r6a r6aVar = this.x;
                    float f2 = r6aVar.c;
                    if (f == f2) {
                        float f3 = f2 - 1.0f;
                        this.f0 = f3;
                        r6aVar.setOffset(f3);
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f0, z ? this.x.c : 0.0f);
                this.v1 = ofFloat;
                ofFloat.addUpdateListener(new keb(this, (byte) 3));
                this.v1.addListener(new t3a((byte) 6, this, z));
                ValueAnimator valueAnimator = this.v1;
                if (z) {
                    valueAnimator.setDuration(350L);
                    this.v1.setInterpolator(t43.h);
                } else {
                    valueAnimator.setDuration(350L);
                    this.v1.setInterpolator(t43.f);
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
            r6a r6aVar = new r6a(this, this.w.getContext());
            this.x = r6aVar;
            this.w.addView(r6aVar, 0);
        }
        m88 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (this.O0 == null) {
                this.x.b(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer(), currentPeerView.getStoryItems());
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.O0.i.size(); i++) {
                arrayList.add(((y57) this.O0.i.get(i)).l);
            }
            this.x.b(currentPeerView.getListPosition(), this.O0.d, arrayList);
        }
    }

    public final void o(boolean z) {
        gl.u1(this.s);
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
        ofFloat.addUpdateListener(new keb(this, (byte) 0));
        if (z) {
            C();
        } else {
            this.P = 0.0f;
            this.O = 0.0f;
            zeb zebVar = this.t0;
            ImageReceiver imageReceiver = zebVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = zebVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            zebVar.c = null;
            zebVar.b = null;
        }
        gl.e3(new v78(this, b), 16L);
        if (this.c1) {
            this.c1 = false;
        }
    }

    @Override // ag0
    public final void p() {
        m88 currentPeerView;
        boolean z = false;
        if (this.f0 == 0.0f) {
            seb sebVar = this.o0;
            if (sebVar != null && (currentPeerView = sebVar.getCurrentPeerView()) != null) {
                z = currentPeerView.i0();
            }
            if (z) {
                return;
            }
            o(true);
            return;
        }
        r6a r6aVar = this.x;
        if (r6aVar.y > 0) {
            gl.u1(r6aVar);
            return;
        }
        k6a currentPage = r6aVar.getCurrentPage();
        if (currentPage != null) {
            t5a t5aVar = currentPage.r;
            b6a b6aVar = currentPage.f;
            if (b6aVar != null && b6aVar.a) {
                b6aVar.a();
                return;
            } else if (Math.abs(currentPage.c.getTranslationY() - t5aVar.getPaddingTop()) > gl.M(2.0f)) {
                t5aVar.dispatchTouchEvent(gl.S());
                t5aVar.B0(0);
                return;
            }
        }
        k(false);
    }

    public final void q() {
        m88 m88Var;
        seb sebVar = this.o0;
        if (sebVar != null) {
            ArrayList arrayList = sebVar.Q0;
            for (int i = 0; i < sebVar.getChildCount(); i++) {
                View childAt = sebVar.getChildAt(i);
                if ((childAt instanceof l9b) && (m88Var = ((l9b) childAt).a) != null && !m88Var.E3) {
                    m88Var.E3 = true;
                    f78 f78Var = m88Var.L1;
                    if (f78Var != null) {
                        f78Var.g1();
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                m88 m88Var2 = (m88) arrayList.get(i2);
                if (!m88Var2.E3) {
                    m88Var2.E3 = true;
                    f78 f78Var2 = m88Var2.L1;
                    if (f78Var2 != null) {
                        f78Var2.g1();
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
        m88 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            l88 l88Var = currentPeerView.y1;
            if (!l88Var.h() && l88Var.e) {
                currentPeerView.X0(true);
                return;
            }
        }
        this.d1.onKeyDown(keyEvent.getKeyCode(), keyEvent);
    }

    @Override // ag0
    public final boolean s() {
        return !this.H0;
    }

    public final void t(Runnable runnable) {
        if (runnable != null) {
            this.y0.add(runnable);
        }
    }

    @Override // ag0
    public final boolean u(Dialog dialog) {
        try {
            this.v0 = dialog;
            dialog.setOnDismissListener(new gn8(this, (byte) 10));
            dialog.show();
            U();
            return true;
        } catch (Throwable th) {
            yc4.g(th, true);
            this.v0 = null;
            return false;
        }
    }

    public final boolean v(qeb qebVar, float f, float f2, boolean z) {
        f78 f78Var;
        f78 f78Var2;
        if (qebVar == null) {
            return false;
        }
        if (this.X0) {
            return true;
        }
        if (this.x != null && this.f0 != 0.0f) {
            return true;
        }
        m88 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (currentPeerView.y0(currentPeerView, ((f - this.w.getX()) - this.o0.getX()) - currentPeerView.getX(), ((f2 - this.w.getY()) - this.o0.getY()) - currentPeerView.getY(), z)) {
                return true;
            }
            if (currentPeerView.f2) {
                return false;
            }
        }
        if (z) {
            return false;
        }
        if (currentPeerView != null && (f78Var2 = currentPeerView.L1) != null && f78Var2.getVisibility() == 0) {
            if (f2 > currentPeerView.L1.getY() + currentPeerView.getY() + this.o0.getY() + this.w.getY()) {
                return true;
            }
        }
        if ((currentPeerView == null || (f78Var = currentPeerView.L1) == null || !f78Var.X0()) && this.u1 == null) {
            return gl.Z(qebVar, f, f2, currentPeerView);
        }
        return true;
    }

    public final m88 w() {
        seb sebVar = this.o0;
        if (sebVar == null) {
            return null;
        }
        return sebVar.getCurrentPeerView();
    }

    public final void y() {
        if (this.n0) {
            gl.u1(this.s);
            this.H0 = true;
            this.K0 = false;
            this.V = 0.0f;
            this.W = 0.0f;
            U();
            this.P = 0.0f;
            this.O = 0.0f;
            zeb zebVar = this.t0;
            ImageReceiver imageReceiver = zebVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = zebVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            zebVar.c = null;
            zebVar.b = null;
            reb rebVar = this.w;
            if (rebVar != null) {
                rebVar.a(true);
            }
            this.J0.e();
            c30 c30Var = this.G0;
            if (c30Var != null) {
                c30Var.m();
            }
            M();
            if (this.b) {
                gl.C2(this.s);
            } else {
                this.n.removeView(this.s);
            }
            this.s = null;
            q();
            this.n0 = false;
            this.d = false;
            l();
            v78 v78Var = this.o1;
            if (v78Var != null) {
                v78Var.run();
                this.o1 = null;
            }
        }
    }

    @Override // ag0
    public final boolean z() {
        return this.b && this.s != null;
    }

    @Override // ag0
    public final void b(boolean z) {
    }

    @Override // ag0
    public final void n(Runnable runnable) {
    }
}
