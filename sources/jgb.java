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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class jgb implements hq7, ag0 {
    public static boolean A1;
    public static boolean D1;
    public static boolean x1;
    public static TL_stories.StoryItem z1;
    public igb A0;
    public fc6 B0;
    public bgb C0;
    public SurfaceView D0;
    public gc6 E0;
    public boolean F;
    public Uri F0;
    public ValueAnimator G;
    public c30 G0;
    public ValueAnimator H;
    public boolean H0;
    public ValueAnimator I;
    public boolean I0;
    public long J;
    public final pn J0;
    public int K;
    public boolean K0;
    public float L;
    public boolean L0;
    public float M;
    public final ArrayList M0;
    public eab N;
    public boolean N0;
    public float O;
    public s9b O0;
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
    public final c98 b1;
    public float c0;
    public boolean c1;
    public boolean d0;
    public uab d1;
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
    public qbb n1;
    public zfb o0;
    public c98 o1;
    public boolean p1;
    public int q0;
    public float q1;
    public WindowManager.LayoutParams r;
    public boolean r0;
    public boolean r1;
    public xfb s;
    public float s0;
    public boolean s1;
    public final ggb t0;
    public long t1;
    public fgb u0;
    public ii9 u1;
    public Dialog v0;
    public ValueAnimator v1;
    public yfb w;
    public ag0 w0;
    public boolean w1;
    public y7a x;
    public boolean x0;
    public boolean y;
    public final ArrayList y0;
    public ix z0;
    public static final ArrayList y1 = new ArrayList();
    public static float B1 = 1.0f;
    public static boolean C1 = true;
    public static final LongSparseArray E1 = new LongSparseArray();
    public boolean a = qia.Y;
    public boolean b = true;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public final j63 E = new j63();
    public final RectF U = new RectF();
    public final float[] p0 = new float[2];

    public jgb(e eVar) {
        ggb ggbVar = new ggb();
        ggbVar.k = 1.0f;
        this.t0 = ggbVar;
        this.y0 = new ArrayList();
        this.H0 = true;
        this.J0 = new pn((int[]) null);
        this.M0 = new ArrayList();
        this.Z0 = false;
        this.b1 = new c98(this, (byte) 4);
        this.e1 = new LongSparseIntArray();
        new Paint(1);
        this.f = eVar;
    }

    public static boolean B(a77 a77Var) {
        if (z1 != null) {
            return (a77Var.D == 23 || a77Var.Y4()) && !A1 && z1.messageId == a77Var.e1() && z1.messageType != 3;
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
        t98 currentPeerView;
        int selectedPosition;
        this.d = true;
        ggb ggbVar = this.t0;
        ImageReceiver imageReceiver = ggbVar.b;
        if (imageReceiver != null) {
            imageReceiver.v0(true, true);
        }
        ImageReceiver imageReceiver2 = ggbVar.c;
        if (imageReceiver2 != null) {
            imageReceiver2.setAlpha(1.0f);
            ggbVar.c.v0(true, true);
        }
        if (this.O0 != null && (currentPeerView = this.o0.getCurrentPeerView()) != null && (selectedPosition = currentPeerView.getSelectedPosition()) >= 0 && selectedPosition < this.O0.i.size()) {
            this.U0 = ((a77) this.O0.i.get(selectedPosition)).e1();
        }
        if (this.u0 != null) {
            long currentDialogId = this.o0.getCurrentDialogId();
            int i = this.U0;
            if (this.O0 instanceof u9b) {
                t98 currentPeerView2 = this.o0.getCurrentPeerView();
                int selectedPosition2 = currentPeerView2 == null ? 0 : currentPeerView2.getSelectedPosition();
                if (currentPeerView2 != null) {
                    ArrayList arrayList = currentPeerView2.l1;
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
            this.u0.D(currentDialogId, i, new c98(this, (byte) 5));
        }
    }

    public final void D(boolean z) {
        Activity X = hl.X(this.f.getContext());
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

    public final void E(int i, Context context, TL_stories.StoryItem storyItem, hab habVar) {
        if (storyItem != null) {
            this.h = i;
            if (storyItem.dialogId <= 0 || ef7.s1(i).X1(Long.valueOf(storyItem.dialogId)) != null) {
                if (storyItem.dialogId >= 0 || ef7.s1(this.h).M0(Long.valueOf(-storyItem.dialogId)) != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem.dialogId));
                    F(i, context, storyItem, arrayList, 0, null, null, habVar, false);
                }
            }
        }
    }

    public final void F(int i, Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i2, s9b s9bVar, TL_stories.PeerStories peerStories, fgb fgbVar, boolean z) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        boolean D12 = hl.D1(context);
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
        igb igbVar = this.A0;
        if (igbVar != null) {
            igbVar.setSpeed(1.0f);
        }
        boolean z2 = (hl.P1() || this.r1) ? false : true;
        this.b = z2;
        this.a = qia.Y && z2;
        this.U0 = storyItem == null ? 0 : storyItem.messageId;
        this.N0 = storyItem != null && s9bVar == null && peerStories == null;
        this.S0 = false;
        if (storyItem != null) {
            this.T0 = storyItem;
            z1 = storyItem;
        }
        this.O0 = s9bVar;
        this.Q0 = peerStories;
        this.u0 = fgbVar;
        this.R0 = z;
        this.h = i;
        this.X = 0.0f;
        this.Y = 0.0f;
        zfb zfbVar = this.o0;
        if (zfbVar != null) {
            zfbVar.setHorizontalProgressToDismiss(0.0f);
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
        hl.r(this.b1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.r = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        layoutParams.softInputMode = 16;
        hl.m(layoutParams);
        this.r.flags = -2147417728;
        this.H0 = false;
        this.c1 = false;
        e Q = LaunchActivity.Q();
        if (this.s == null) {
            this.j0 = new GestureDetector(new tfb(this));
            this.s = new xfb(this, context, Q);
        }
        if (this.w == null) {
            this.w = new yfb(this, context);
            zfb zfbVar2 = new zfb(this, this.h, context, this, this.E);
            this.o0 = zfbVar2;
            zfbVar2.setDelegate(new agb(this, s9bVar, arrayList, context));
            this.w.addView(this.o0, rwe.e(-1, -1, 1));
            this.z0 = new ix(context);
            if (this.a) {
                SurfaceView surfaceView = new SurfaceView(context);
                this.D0 = surfaceView;
                surfaceView.setZOrderMediaOverlay(false);
                this.D0.setZOrderOnTop(false);
                this.z0.addView(this.D0);
            } else {
                bgb bgbVar = new bgb(this, context);
                this.C0 = bgbVar;
                this.z0.addView(bgbVar);
            }
            gc6 gc6Var = new gc6(context, this.h);
            this.E0 = gc6Var;
            gc6Var.setVisibility(8);
            this.z0.addView(this.E0);
            uab uabVar = new uab(context);
            Paint paint = new Paint(1);
            uabVar.a = paint;
            uabVar.c = new mqa((Object) uabVar, (byte) 6);
            uabVar.d = new mm(uabVar);
            uabVar.e = new mm(uabVar);
            paint.setColor(-1);
            this.d1 = uabVar;
            this.w.addView(uabVar, rwe.d(-1, -1.0f, 0, 4.0f, 0.0f, 4.0f, 0.0f));
        }
        gc6 gc6Var2 = this.E0;
        if (gc6Var2 != null) {
            gc6Var2.setAccount(this.h);
        }
        hl.C2(this.z0);
        this.s.addView(this.z0);
        SurfaceView surfaceView2 = this.D0;
        byte b = 4;
        if (surfaceView2 != null) {
            surfaceView2.setVisibility(4);
        }
        hl.C2(this.w);
        this.s.addView(this.w);
        this.s.setClipChildren(false);
        if (this.N0) {
            W();
        }
        zfb zfbVar3 = this.o0;
        if (s9bVar != null) {
            zfbVar3.D(this.h, s9bVar.d, s9bVar.h());
        } else {
            int i3 = this.h;
            zfbVar3.B0 = arrayList;
            zfbVar3.z0 = i3;
            zfbVar3.setAdapter(null);
            zfbVar3.setAdapter(zfbVar3.A0);
            zfbVar3.setCurrentItem(i2);
            zfbVar3.D0 = true;
        }
        this.n = (WindowManager) context.getSystemService("window");
        if (Q == null || Q.getLayoutContainer() == null || Q.isSupportEdgeToEdge()) {
            this.b = false;
        }
        this.c = this.b && Q != null && Q.isSupportEdgeToEdge();
        yfb yfbVar = this.w;
        bna bnaVar = new bna(this, (byte) 21);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(yfbVar, bnaVar);
        boolean z3 = this.b;
        xfb xfbVar = this.s;
        if (z3) {
            hl.C2(xfbVar);
            this.s.setTag(R.id.sheet_attached_to_fragment_tag, new Object());
            Q.getLayoutContainer().addView(this.s);
            if (!this.c) {
                hl.W2(Q.getParentActivity(), Q.getClassGuid());
            }
        } else {
            xfbVar.setFocusable(false);
            this.w.setFocusable(false);
            this.w.setSystemUiVisibility(1792);
            hl.t3(this.n, this.s, this.r);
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
            hl.u1(Q.getFragmentView());
        }
    }

    public final void G(Context context, int i, s9b s9bVar, hab habVar) {
        this.h = wec.t0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(s9bVar.d));
        this.P0 = i;
        K(context, null, arrayList, 0, s9bVar, null, habVar, false);
    }

    public final void H(Context context, long j, fgb fgbVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        this.h = wec.t0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j));
        z9b O1 = ef7.s1(this.h).O1();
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
                if (pab.w(i, arrayList.get(i2))) {
                    x.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (arrayList.isEmpty() && !O1.K(j)) {
                O1.g.remove(x);
                O1.h.remove(x);
                lq7.f(i).k(lq7.y5, new Object[0]);
            }
        }
        K(context, null, arrayList2, 0, null, null, fgbVar, false);
    }

    public final void I(Context context, TL_stories.PeerStories peerStories, es8 es8Var) {
        ArrayList<TL_stories.StoryItem> arrayList;
        if (peerStories == null || (arrayList = peerStories.stories) == null || arrayList.isEmpty()) {
            this.y0.clear();
            return;
        }
        this.h = wec.t0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(ig3.n(peerStories.peer)));
        K(context, peerStories.stories.get(0), arrayList2, 0, null, peerStories, es8Var, false);
    }

    public final void J(Context context, TL_stories.StoryItem storyItem, hab habVar) {
        E(wec.t0, context, storyItem, habVar);
    }

    public final void K(Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i, s9b s9bVar, TL_stories.PeerStories peerStories, fgb fgbVar, boolean z) {
        F(wec.t0, context, storyItem, arrayList, i, s9bVar, peerStories, fgbVar, z);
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
        igb igbVar = this.A0;
        if (igbVar != null) {
            igbVar.release(null);
            this.A0 = null;
        }
        gc6 gc6Var = this.E0;
        if (gc6Var != null) {
            gc6Var.e(0L, null);
        }
        fc6 fc6Var = this.B0;
        if (fc6Var != null && !jc6.a(fc6Var)) {
            fc6 fc6Var2 = this.B0;
            if (fc6Var2.n) {
                fc6Var2.d();
            } else {
                fc6Var2.h();
            }
        }
        this.B0 = null;
        jc6 jc6Var = jc6.E;
        if (jc6Var != null && jc6Var.c == this) {
            jc6Var.c = null;
            hc6 hc6Var = jc6Var.w;
            LaunchActivity launchActivity = jc6Var.x;
            if (launchActivity != null) {
                if (launchActivity != null) {
                    launchActivity.a1.remove(hc6Var);
                }
                jc6Var.x = null;
            }
            wh8 wh8Var = jc6Var.a;
            if (wh8Var != null && wh8Var.f()) {
                wh8 wh8Var2 = jc6Var.a;
                if (wh8Var2.c == 0) {
                    jc6Var.a = null;
                    jc6Var.c(null);
                    wh8Var2.h();
                }
            }
        }
        int i = 0;
        while (true) {
            arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((igb) arrayList.get(i)).release(null);
            i++;
        }
        arrayList.clear();
        ik6 ik6Var = ef7.s1(this.h).O1().m;
        for (int i2 = 0; i2 < ik6Var.m(); i2++) {
            ((gnc) ik6Var.n(i2)).b(false);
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
            mqa mqaVar = this.d1.c;
            hl.r(mqaVar);
            mqaVar.run();
        }
        U();
    }

    public final void P(boolean z) {
        t98 currentPeerView;
        t98 currentPeerView2;
        s98 s98Var;
        igb igbVar;
        c30 c30Var;
        if (this.a1 != z) {
            this.a1 = z;
            if (z && !this.f1 && (currentPeerView2 = this.o0.getCurrentPeerView()) != null && (s98Var = currentPeerView2.E1) != null && !s98Var.f && s98Var.b == null) {
                if (!this.l0 && !this.k0 && (c30Var = this.G0) != null && ((igb) c30Var.c) != null) {
                    currentPeerView2.S0.invalidate();
                    yw0.e.a();
                }
                c30 c30Var2 = this.G0;
                if (c30Var2 != null && (igbVar = (igb) c30Var2.c) != null && !this.l0) {
                    igbVar.setSeeking(true);
                }
                this.l0 = true;
            }
            U();
            zfb zfbVar = this.o0;
            if (zfbVar == null || (currentPeerView = zfbVar.getCurrentPeerView()) == null) {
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
            Typeface typeface = hl.a;
            this.x0 = Build.VERSION.SDK_INT >= 26 ? uxd.a(window.getDecorView().getSystemUiVisibility(), 16) : false;
        }
        if (this.x0) {
            hl.i3(launchActivity, !z);
        }
    }

    public final void R() {
        xb xbVar;
        lu3 editField;
        t98 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView == null || currentPeerView.R1 == null || (((xbVar = currentPeerView.R2) != null && xbVar.getVisibility() == 0) || (editField = currentPeerView.R1.getEditField()) == null)) {
            h();
            return;
        }
        editField.requestFocus();
        hl.F3(editField);
        hl.e3(new c98(this, (byte) 6), 200L);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S() {
        e eVar;
        Activity X;
        c30 c30Var;
        if (this.B0 == null || (eVar = this.f) == null || this.E0 == null || (X = hl.X(eVar.getContext())) == null) {
            return;
        }
        fc6 fc6Var = this.B0;
        Bitmap bitmap = this.E0.getBitmap();
        jc6 jc6Var = jc6.E;
        if (jc6Var == null) {
            jc6Var = new jc6();
            jc6.E = jc6Var;
        }
        wh8 wh8Var = jc6Var.a;
        if (wh8Var != null && wh8Var.f()) {
            wh8 wh8Var2 = jc6Var.a;
            if (wh8Var2.c != 0) {
                if (jc6Var.b != fc6Var) {
                    wh8Var2.b();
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
        jc6Var.c = this;
        jc6Var.c(fc6Var);
        wh8 wh8Var3 = jc6Var.a;
        if (wh8Var3 == null || !wh8Var3.f()) {
            jc6Var.a = rc3.b().k(jc6Var);
        }
        xh8 i = jc6Var.a.i(X, bitmap, true);
        if (i != null) {
            if (fc6Var instanceof bu9) {
                lc6 lc6Var = new lc6(i);
                jc6Var.f = lc6Var;
                ((bu9) fc6Var).L(lc6Var);
            } else {
                jc6Var.e = new uh8(i);
                jc6Var.e().a = jc6Var.e;
                ((ut9) fc6Var).L(jc6Var.e());
            }
            fc6Var.F(1.0f);
            String str = "floating, call " + fc6Var.j();
            if (g11.a) {
                ed4.b("live story pip: ".concat(str));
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
        igb igbVar = this.A0;
        int i = 0;
        if (igbVar != null) {
            igbVar.setAudioEnabled(z, false);
        }
        while (true) {
            ArrayList arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((igb) arrayList.get(i)).setAudioEnabled(!D1, true);
            i++;
        }
        t98 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.n1.a(D1, true);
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
        igb igbVar = this.A0;
        if (igbVar != null) {
            if (A) {
                igbVar.pause();
            } else {
                igbVar.play(B1);
            }
        }
        this.o0.E0 = (this.y || this.H0 || this.I0 || this.a1 || this.f1 || this.f0 != 0.0f || this.j1) ? false : true;
    }

    public final void V() {
        float l = Utilities.l(Math.abs(Math.max(this.Y, this.X) / hl.M(80.0f)));
        if (this.W != l) {
            this.W = l;
            l();
            t98 currentPeerView = this.o0.getCurrentPeerView();
            if (currentPeerView != null && currentPeerView.n2) {
                currentPeerView.invalidate();
            }
            fc6 fc6Var = this.B0;
            if (fc6Var != null) {
                fc6Var.F((1.0f - this.W) * this.V);
            }
        }
        xfb xfbVar = this.s;
        if (xfbVar != null) {
            xfbVar.invalidate();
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
        s9b s9bVar;
        long j;
        int i2;
        if (this.u0 == null) {
            this.V0 = false;
            this.P = 0.0f;
            this.O = 0.0f;
            return;
        }
        ggb ggbVar = this.t0;
        ImageReceiver imageReceiver = ggbVar.b;
        if (imageReceiver != null) {
            imageReceiver.v0(true, true);
        }
        ImageReceiver imageReceiver2 = ggbVar.c;
        if (imageReceiver2 != null) {
            imageReceiver2.setAlpha(1.0f);
            ggbVar.c.v0(true, true);
        }
        t98 currentPeerView = this.o0.getCurrentPeerView();
        int selectedPosition = currentPeerView == null ? 0 : currentPeerView.getSelectedPosition();
        if (currentPeerView != null) {
            ArrayList arrayList = currentPeerView.l1;
            if (selectedPosition >= 0 && selectedPosition < arrayList.size()) {
                i = ((TL_stories.StoryItem) arrayList.get(selectedPosition)).id;
                if (currentPeerView != null) {
                    ArrayList arrayList2 = currentPeerView.l1;
                    if (selectedPosition >= 0 && selectedPosition < arrayList2.size()) {
                        storyItem = (TL_stories.StoryItem) arrayList2.get(selectedPosition);
                        if (storyItem == null && this.N0) {
                            storyItem = this.T0;
                        }
                        long currentDialogId = this.o0.getCurrentDialogId();
                        s9bVar = this.O0;
                        if (!(s9bVar instanceof n9b) && storyItem != null) {
                            currentDialogId = storyItem.dialogId;
                            i = storyItem.messageId;
                        } else if (!(s9bVar instanceof u9b) && storyItem != null) {
                            currentDialogId = storyItem.dialogId;
                            i = storyItem.id;
                        } else if (s9bVar != null) {
                            i = this.P0;
                        }
                        j = currentDialogId;
                        i2 = i;
                        ggbVar.a = null;
                        ggbVar.m = null;
                        ggbVar.b = null;
                        ggbVar.c = null;
                        ggbVar.e = null;
                        ggbVar.f = null;
                        ggbVar.g = null;
                        ggbVar.d = null;
                        ggbVar.l = null;
                        ggbVar.h = 0.0f;
                        ggbVar.i = 0.0f;
                        ggbVar.o = 0;
                        ggbVar.j = null;
                        ggbVar.k = 1.0f;
                        if (!this.u0.l(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, ggbVar)) {
                            this.V0 = false;
                            this.P = 0.0f;
                            this.O = 0.0f;
                            return;
                        }
                        ggbVar.o = i2;
                        View view = ggbVar.a;
                        if (view == null) {
                            this.V0 = false;
                            this.P = 0.0f;
                            this.O = 0.0f;
                            return;
                        }
                        int[] iArr = new int[2];
                        view.getLocationOnScreen(iArr);
                        View view2 = ggbVar.a;
                        if (view2 instanceof fc2) {
                            iArr[1] = view2.getPaddingTop() + iArr[1];
                        }
                        float f = iArr[0];
                        this.L = f;
                        this.M = iArr[1];
                        KeyEvent.Callback callback = ggbVar.a;
                        if (callback instanceof eab) {
                            this.N = (eab) callback;
                        } else {
                            this.N = null;
                        }
                        this.V0 = false;
                        ImageReceiver imageReceiver3 = ggbVar.b;
                        if (imageReceiver3 != null) {
                            this.O = imageReceiver3.r() + f;
                            this.P = ggbVar.b.s() + iArr[1];
                            ImageReceiver imageReceiver4 = ggbVar.b;
                            float f2 = imageReceiver4.N0;
                            this.S = f2;
                            this.T = imageReceiver4.O0;
                            mab mabVar = ggbVar.m;
                            if (mabVar != null) {
                                this.S = mabVar.b() * f2;
                                this.T = ggbVar.m.b() * this.T;
                            }
                            if (ggbVar.a.getParent() instanceof View) {
                                View view3 = (View) ggbVar.a.getParent();
                                this.O = (view3.getScaleX() * ggbVar.b.r()) + iArr[0];
                                this.P = (view3.getScaleY() * ggbVar.b.s()) + iArr[1];
                                this.S = view3.getScaleX() * this.S;
                                this.T = view3.getScaleY() * this.T;
                            }
                            this.V0 = true;
                        } else {
                            ImageReceiver imageReceiver5 = ggbVar.c;
                            if (imageReceiver5 != null) {
                                this.O = imageReceiver5.r() + f;
                                this.P = ggbVar.c.s() + iArr[1];
                                ImageReceiver imageReceiver6 = ggbVar.c;
                                this.S = imageReceiver6.N0;
                                this.T = imageReceiver6.O0;
                                this.W0 = imageReceiver6.X0;
                            }
                        }
                        ggbVar.g.getLocationOnScreen(iArr);
                        float f3 = ggbVar.h;
                        if (f3 == 0.0f && ggbVar.i == 0.0f) {
                            this.Q = 0.0f;
                            this.R = 0.0f;
                            return;
                        } else {
                            float f4 = iArr[1];
                            this.Q = f3 + f4;
                            this.R = f4 + ggbVar.i;
                            return;
                        }
                    }
                }
                storyItem = null;
                if (storyItem == null) {
                    storyItem = this.T0;
                }
                long currentDialogId2 = this.o0.getCurrentDialogId();
                s9bVar = this.O0;
                if (!(s9bVar instanceof n9b)) {
                }
                if (!(s9bVar instanceof u9b)) {
                }
                if (s9bVar != null) {
                }
                j = currentDialogId2;
                i2 = i;
                ggbVar.a = null;
                ggbVar.m = null;
                ggbVar.b = null;
                ggbVar.c = null;
                ggbVar.e = null;
                ggbVar.f = null;
                ggbVar.g = null;
                ggbVar.d = null;
                ggbVar.l = null;
                ggbVar.h = 0.0f;
                ggbVar.i = 0.0f;
                ggbVar.o = 0;
                ggbVar.j = null;
                ggbVar.k = 1.0f;
                if (!this.u0.l(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, ggbVar)) {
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
        s9bVar = this.O0;
        if (!(s9bVar instanceof n9b)) {
        }
        if (!(s9bVar instanceof u9b)) {
        }
        if (s9bVar != null) {
        }
        j = currentDialogId22;
        i2 = i;
        ggbVar.a = null;
        ggbVar.m = null;
        ggbVar.b = null;
        ggbVar.c = null;
        ggbVar.e = null;
        ggbVar.f = null;
        ggbVar.g = null;
        ggbVar.d = null;
        ggbVar.l = null;
        ggbVar.h = 0.0f;
        ggbVar.i = 0.0f;
        ggbVar.o = 0;
        ggbVar.j = null;
        ggbVar.k = 1.0f;
        if (!this.u0.l(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, ggbVar)) {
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
            gc6 gc6Var = this.E0;
            if (gc6Var != null) {
                gc6Var.setSecure(!z3);
            }
            if (this.b) {
                e eVar = this.f;
                if (eVar.getParentActivity() != null) {
                    if (z3) {
                        eVar.getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                        hl.g2();
                        return;
                    } else {
                        eVar.getParentActivity().getWindow().addFlags(TLObject.FLAG_13);
                        hl.g2();
                        return;
                    }
                }
                return;
            }
            WindowManager.LayoutParams layoutParams = this.r;
            if (z3) {
                layoutParams.flags &= -8193;
                hl.g2();
            } else {
                layoutParams.flags |= TLObject.FLAG_13;
                hl.g2();
            }
            try {
                this.n.updateViewLayout(this.s, this.r);
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    @Override // ag0
    public final View d() {
        return this.s;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = 0;
        if (i == lq7.A5) {
            if (this.O0 == ((s9b) objArr[0])) {
                w();
                zfb zfbVar = this.o0;
                s9b s9bVar = this.O0;
                zfbVar.D(this.h, s9bVar.d, s9bVar.h());
                y7a y7aVar = this.x;
                if (y7aVar != null) {
                    TL_stories.StoryItem selectedStory = y7aVar.getSelectedStory();
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (i3 < this.O0.i.size()) {
                        if (selectedStory != null && selectedStory.id == ((a77) this.O0.i.get(i3)).l.id) {
                            i4 = i3;
                        }
                        arrayList.add(((a77) this.O0.i.get(i3)).l);
                        i3++;
                    }
                    this.x.b(i4, this.O0.d, arrayList);
                    return;
                }
                return;
            }
            return;
        }
        if (i == lq7.y5) {
            fgb fgbVar = this.u0;
            if (fgbVar instanceof hab) {
                hab habVar = (hab) fgbVar;
                if (!habVar.r || habVar.n) {
                    return;
                }
                z9b O1 = ef7.s1(this.h).O1();
                ArrayList arrayList2 = habVar.f ? O1.h : O1.g;
                ArrayList<Long> dialogIds = this.o0.getDialogIds();
                boolean z = false;
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    long n = ig3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer);
                    if ((!habVar.h || O1.K(n)) && !dialogIds.contains(Long.valueOf(n))) {
                        dialogIds.add(Long.valueOf(n));
                        z = true;
                    }
                }
                if (z) {
                    this.o0.getAdapter().g();
                }
            }
            y7a y7aVar2 = this.x;
            if (y7aVar2 != null) {
                ArrayList arrayList3 = y7aVar2.h.H;
                while (i3 < arrayList3.size()) {
                    ((y6a) arrayList3.get(i3)).b();
                    i3++;
                }
                return;
            }
            return;
        }
        int i6 = lq7.c1;
        if (i != i6 && i != lq7.d1) {
            if (i == lq7.z5) {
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
        igb igbVar = this.A0;
        if (igbVar == null) {
            this.t1 = 0L;
            return;
        }
        this.t1 = igbVar.currentPosition;
        this.A0.release(null);
        this.A0 = null;
    }

    @Override // ag0, android.content.DialogInterface
    public final void dismiss() {
        o(true);
    }

    @Override // ag0
    public final int e(int i) {
        return fn2.f((((1.0f - this.W) * 0.5f) + 0.5f) * this.V, i, -16777216);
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
            y7a y7aVar = this.x;
            if (y7aVar != null) {
                y7aVar.setKeyboardHeight(i);
            }
        }
    }

    public final void h() {
        if (this.I == null) {
            this.k0 = false;
            this.m0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, 0.0f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new rfb(this, (byte) 2));
            this.I.addListener(new sfb(this, (byte) 1));
            this.I.setDuration(250L);
            this.I.setInterpolator(hb.w);
            this.I.start();
        }
    }

    @Override // ag0
    public final boolean i() {
        return this.K0;
    }

    @Override // ag0
    public final e31 j() {
        return null;
    }

    public final void k(boolean z) {
        if (this.v1 == null) {
            if (this.q0 != 0) {
                hl.u1(this.x);
                return;
            }
            if (this.d0 || this.f0 != 0.0f) {
                this.J0.d();
                if (!z) {
                    float f = this.f0;
                    y7a y7aVar = this.x;
                    float f2 = y7aVar.c;
                    if (f == f2) {
                        float f3 = f2 - 1.0f;
                        this.f0 = f3;
                        y7aVar.setOffset(f3);
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f0, z ? this.x.c : 0.0f);
                this.v1 = ofFloat;
                ofFloat.addUpdateListener(new rfb(this, (byte) 3));
                this.v1.addListener(new a5a((byte) 6, this, z));
                ValueAnimator valueAnimator = this.v1;
                if (z) {
                    valueAnimator.setDuration(350L);
                    this.v1.setInterpolator(v43.h);
                } else {
                    valueAnimator.setDuration(350L);
                    this.v1.setInterpolator(v43.f);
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
            y7a y7aVar = new y7a(this, this.w.getContext());
            this.x = y7aVar;
            this.w.addView(y7aVar, 0);
        }
        t98 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (this.O0 == null) {
                this.x.b(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer(), currentPeerView.getStoryItems());
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.O0.i.size(); i++) {
                arrayList.add(((a77) this.O0.i.get(i)).l);
            }
            this.x.b(currentPeerView.getListPosition(), this.O0.d, arrayList);
        }
    }

    public final void o(boolean z) {
        hl.u1(this.s);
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
        ofFloat.addUpdateListener(new rfb(this, (byte) 0));
        if (z) {
            C();
        } else {
            this.P = 0.0f;
            this.O = 0.0f;
            ggb ggbVar = this.t0;
            ImageReceiver imageReceiver = ggbVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = ggbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            ggbVar.c = null;
            ggbVar.b = null;
        }
        hl.e3(new c98(this, b), 16L);
        if (this.c1) {
            this.c1 = false;
        }
    }

    @Override // ag0
    public final void p() {
        t98 currentPeerView;
        boolean z = false;
        if (this.f0 == 0.0f) {
            zfb zfbVar = this.o0;
            if (zfbVar != null && (currentPeerView = zfbVar.getCurrentPeerView()) != null) {
                z = currentPeerView.i0();
            }
            if (z) {
                return;
            }
            o(true);
            return;
        }
        y7a y7aVar = this.x;
        if (y7aVar.y > 0) {
            hl.u1(y7aVar);
            return;
        }
        r7a currentPage = y7aVar.getCurrentPage();
        if (currentPage != null) {
            a7a a7aVar = currentPage.r;
            i7a i7aVar = currentPage.f;
            if (i7aVar != null && i7aVar.a) {
                i7aVar.a();
                return;
            } else if (Math.abs(currentPage.c.getTranslationY() - a7aVar.getPaddingTop()) > hl.M(2.0f)) {
                a7aVar.dispatchTouchEvent(hl.S());
                a7aVar.B0(0);
                return;
            }
        }
        k(false);
    }

    public final void q() {
        t98 t98Var;
        zfb zfbVar = this.o0;
        if (zfbVar != null) {
            ArrayList arrayList = zfbVar.Q0;
            for (int i = 0; i < zfbVar.getChildCount(); i++) {
                View childAt = zfbVar.getChildAt(i);
                if ((childAt instanceof sab) && (t98Var = ((sab) childAt).a) != null && !t98Var.K3) {
                    t98Var.K3 = true;
                    m88 m88Var = t98Var.R1;
                    if (m88Var != null) {
                        m88Var.g1();
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                t98 t98Var2 = (t98) arrayList.get(i2);
                if (!t98Var2.K3) {
                    t98Var2.K3 = true;
                    m88 m88Var2 = t98Var2.R1;
                    if (m88Var2 != null) {
                        m88Var2.g1();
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
        t98 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            s98 s98Var = currentPeerView.E1;
            if (!s98Var.h() && s98Var.e) {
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

    @Override // ag0
    public final boolean t(Dialog dialog) {
        try {
            this.v0 = dialog;
            dialog.setOnDismissListener(new oo8(this, (byte) 10));
            dialog.show();
            U();
            return true;
        } catch (Throwable th) {
            ed4.g(th, true);
            this.v0 = null;
            return false;
        }
    }

    public final void u(Runnable runnable) {
        if (runnable != null) {
            this.y0.add(runnable);
        }
    }

    public final boolean v(xfb xfbVar, float f, float f2, boolean z) {
        m88 m88Var;
        m88 m88Var2;
        if (xfbVar == null) {
            return false;
        }
        if (this.X0) {
            return true;
        }
        if (this.x != null && this.f0 != 0.0f) {
            return true;
        }
        t98 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (currentPeerView.y0(currentPeerView, ((f - this.w.getX()) - this.o0.getX()) - currentPeerView.getX(), ((f2 - this.w.getY()) - this.o0.getY()) - currentPeerView.getY(), z)) {
                return true;
            }
            if (currentPeerView.l2) {
                return false;
            }
        }
        if (z) {
            return false;
        }
        if (currentPeerView != null && (m88Var2 = currentPeerView.R1) != null && m88Var2.getVisibility() == 0) {
            if (f2 > currentPeerView.R1.getY() + currentPeerView.getY() + this.o0.getY() + this.w.getY()) {
                return true;
            }
        }
        if ((currentPeerView == null || (m88Var = currentPeerView.R1) == null || !m88Var.X0()) && this.u1 == null) {
            return hl.Z(xfbVar, f, f2, currentPeerView);
        }
        return true;
    }

    public final t98 w() {
        zfb zfbVar = this.o0;
        if (zfbVar == null) {
            return null;
        }
        return zfbVar.getCurrentPeerView();
    }

    @Override // ag0
    public final boolean y() {
        return this.b && this.s != null;
    }

    public final void z() {
        if (this.n0) {
            hl.u1(this.s);
            this.H0 = true;
            this.K0 = false;
            this.V = 0.0f;
            this.W = 0.0f;
            U();
            this.P = 0.0f;
            this.O = 0.0f;
            ggb ggbVar = this.t0;
            ImageReceiver imageReceiver = ggbVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = ggbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            ggbVar.c = null;
            ggbVar.b = null;
            yfb yfbVar = this.w;
            if (yfbVar != null) {
                yfbVar.a(true);
            }
            this.J0.e();
            c30 c30Var = this.G0;
            if (c30Var != null) {
                c30Var.m();
            }
            M();
            if (this.b) {
                hl.C2(this.s);
            } else {
                this.n.removeView(this.s);
            }
            this.s = null;
            q();
            this.n0 = false;
            this.d = false;
            l();
            c98 c98Var = this.o1;
            if (c98Var != null) {
                c98Var.run();
                this.o1 = null;
            }
        }
    }

    @Override // ag0
    public final void b(boolean z) {
    }

    @Override // ag0
    public final void n(Runnable runnable) {
    }
}
