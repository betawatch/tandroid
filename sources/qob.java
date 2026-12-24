// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.RectF;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.util.LongSparseArray;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.SurfaceView;
import android.view.View;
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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class qob implements tw7, jh0 {
    public static boolean A1;
    public static boolean D1;
    public static boolean x1;
    public static TL_stories.StoryItem z1;
    public pob A0;
    public eh6 B0;
    public iob C0;
    public SurfaceView D0;
    public fh6 E0;
    public boolean F;
    public Uri F0;
    public ValueAnimator G;
    public k40 G0;
    public ValueAnimator H;
    public boolean H0;
    public ValueAnimator I;
    public boolean I0;
    public long J;
    public final qo J0;
    public int K;
    public boolean K0;
    public float L;
    public boolean L0;
    public float M;
    public final ArrayList M0;
    public dib N;
    public boolean N0;
    public float O;
    public rhb O0;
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
    public final fg8 b1;
    public float c0;
    public boolean c1;
    public boolean d0;
    public tib d1;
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
    public mcb n1;
    public gob o0;
    public fg8 o1;
    public boolean p1;
    public int q0;
    public float q1;
    public WindowManager.LayoutParams r;
    public boolean r0;
    public boolean r1;
    public eob s;
    public float s0;
    public boolean s1;
    public final nob t0;
    public long t1;
    public mob u0;
    public lp9 u1;
    public Dialog v0;
    public ValueAnimator v1;
    public fob w;
    public jh0 w0;
    public boolean w1;
    public dfa x;
    public boolean x0;
    public boolean y;
    public final ArrayList y0;
    public gy z0;
    public static final ArrayList y1 = new ArrayList();
    public static float B1 = 1.0f;
    public static boolean C1 = true;
    public static final LongSparseArray E1 = new LongSparseArray();
    public boolean a = hqa.W;
    public boolean b = true;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public final n83 E = new n83();
    public final RectF U = new RectF();
    public final float[] p0 = new float[2];

    public qob(e eVar) {
        nob nobVar = new nob();
        nobVar.k = 1.0f;
        this.t0 = nobVar;
        this.y0 = new ArrayList();
        this.H0 = true;
        this.J0 = new qo((int[]) null);
        this.M0 = new ArrayList();
        this.Z0 = false;
        this.b1 = new fg8(this, (byte) 4);
        this.e1 = new LongSparseIntArray();
        new Paint(1);
        this.f = eVar;
    }

    public static boolean B(fc7 fc7Var) {
        if (z1 != null) {
            return (fc7Var.D == 23 || fc7Var.j5()) && !A1 && z1.messageId == fc7Var.i1() && z1.messageType != 3;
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
        vg8 currentPeerView;
        int selectedPosition;
        this.d = true;
        nob nobVar = this.t0;
        ImageReceiver imageReceiver = nobVar.b;
        if (imageReceiver != null) {
            imageReceiver.t0(true, true);
        }
        ImageReceiver imageReceiver2 = nobVar.c;
        if (imageReceiver2 != null) {
            imageReceiver2.setAlpha(1.0f);
            nobVar.c.t0(true, true);
        }
        if (this.O0 != null && (currentPeerView = this.o0.getCurrentPeerView()) != null && (selectedPosition = currentPeerView.getSelectedPosition()) >= 0 && selectedPosition < this.O0.i.size()) {
            this.U0 = ((fc7) this.O0.i.get(selectedPosition)).i1();
        }
        if (this.u0 != null) {
            long currentDialogId = this.o0.getCurrentDialogId();
            int i = this.U0;
            if (this.O0 instanceof thb) {
                vg8 currentPeerView2 = this.o0.getCurrentPeerView();
                int selectedPosition2 = currentPeerView2 == null ? 0 : currentPeerView2.getSelectedPosition();
                if (currentPeerView2 != null) {
                    ArrayList arrayList = currentPeerView2.W0;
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
            this.u0.g0(currentDialogId, i, new fg8(this, (byte) 5));
        }
    }

    public final void D(boolean z) {
        Activity X = bm.X(this.f.getContext());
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

    public final void E(int i, Context context, TL_stories.StoryItem storyItem, gib gibVar) {
        if (storyItem != null) {
            this.h = i;
            if (storyItem.dialogId <= 0 || pk7.u1(i).Z1(Long.valueOf(storyItem.dialogId)) != null) {
                if (storyItem.dialogId >= 0 || pk7.u1(this.h).M0(Long.valueOf(-storyItem.dialogId)) != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem.dialogId));
                    F(i, context, storyItem, arrayList, 0, null, null, gibVar, false);
                }
            }
        }
    }

    public final void F(int i, Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i2, rhb rhbVar, TL_stories.PeerStories peerStories, mob mobVar, boolean z) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        boolean G1 = bm.G1(context);
        ArrayList arrayList2 = this.y0;
        if (!G1) {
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
        pob pobVar = this.A0;
        if (pobVar != null) {
            pobVar.setSpeed(1.0f);
        }
        boolean z2 = (bm.S1() || this.r1) ? false : true;
        this.b = z2;
        this.a = hqa.W && z2;
        this.U0 = storyItem == null ? 0 : storyItem.messageId;
        this.N0 = storyItem != null && rhbVar == null && peerStories == null;
        this.S0 = false;
        if (storyItem != null) {
            this.T0 = storyItem;
            z1 = storyItem;
        }
        this.O0 = rhbVar;
        this.Q0 = peerStories;
        this.u0 = mobVar;
        this.R0 = z;
        this.h = i;
        this.X = 0.0f;
        this.Y = 0.0f;
        gob gobVar = this.o0;
        if (gobVar != null) {
            gobVar.setHorizontalProgressToDismiss(0.0f);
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
        bm.r(this.b1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.r = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        layoutParams.softInputMode = 16;
        bm.m(layoutParams);
        this.r.flags = -2147417728;
        this.H0 = false;
        this.c1 = false;
        e R = LaunchActivity.R();
        if (this.s == null) {
            this.j0 = new GestureDetector(new aob(this));
            this.s = new eob(this, context, R);
        }
        if (this.w == null) {
            this.w = new fob(this, context);
            gob gobVar2 = new gob(this, this.h, context, this, this.E);
            this.o0 = gobVar2;
            gobVar2.setDelegate(new hob(this, rhbVar, arrayList, context));
            this.w.addView(this.o0, o6f.e(-1, -1, 1));
            this.z0 = new gy(context);
            if (this.a) {
                SurfaceView surfaceView = new SurfaceView(context);
                this.D0 = surfaceView;
                surfaceView.setZOrderMediaOverlay(false);
                this.D0.setZOrderOnTop(false);
                this.z0.addView(this.D0);
            } else {
                iob iobVar = new iob(this, context);
                this.C0 = iobVar;
                this.z0.addView(iobVar);
            }
            fh6 fh6Var = new fh6(context, this.h);
            this.E0 = fh6Var;
            fh6Var.setVisibility(8);
            this.z0.addView(this.E0);
            tib tibVar = new tib(context);
            Paint paint = new Paint(1);
            tibVar.a = paint;
            tibVar.c = new uva((Object) tibVar, (byte) 6);
            tibVar.d = new gn(tibVar);
            tibVar.e = new gn(tibVar);
            paint.setColor(-1);
            this.d1 = tibVar;
            this.w.addView(tibVar, o6f.d(-1, -1.0f, 0, 4.0f, 0.0f, 4.0f, 0.0f));
        }
        fh6 fh6Var2 = this.E0;
        if (fh6Var2 != null) {
            fh6Var2.setAccount(this.h);
        }
        bm.F2(this.z0);
        this.s.addView(this.z0);
        SurfaceView surfaceView2 = this.D0;
        byte b = 4;
        if (surfaceView2 != null) {
            surfaceView2.setVisibility(4);
        }
        bm.F2(this.w);
        this.s.addView(this.w);
        this.s.setClipChildren(false);
        if (this.N0) {
            W();
        }
        gob gobVar3 = this.o0;
        if (rhbVar != null) {
            gobVar3.D(this.h, rhbVar.d, rhbVar.h());
        } else {
            int i3 = this.h;
            gobVar3.B0 = arrayList;
            gobVar3.z0 = i3;
            gobVar3.setAdapter(null);
            gobVar3.setAdapter(gobVar3.A0);
            gobVar3.setCurrentItem(i2);
            gobVar3.D0 = true;
        }
        this.n = (WindowManager) context.getSystemService("window");
        if (R == null || R.getLayoutContainer() == null || R.isSupportEdgeToEdge()) {
            this.b = false;
        }
        this.c = this.b && R != null && R.isSupportEdgeToEdge();
        fob fobVar = this.w;
        eea eeaVar = new eea(this, (byte) 26);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(fobVar, eeaVar);
        boolean z3 = this.b;
        eob eobVar = this.s;
        if (z3) {
            bm.F2(eobVar);
            this.s.setTag(R.id.sheet_attached_to_fragment_tag, new Object());
            R.getLayoutContainer().addView(this.s);
            if (!this.c) {
                bm.Z2(R.getParentActivity(), R.getClassGuid());
            }
        } else {
            eobVar.setFocusable(false);
            this.w.setFocusable(false);
            this.w.setSystemUiVisibility(1792);
            bm.w3(this.n, this.s, this.r);
            this.n.addView(this.s, this.r);
            if (Build.VERSION.SDK_INT >= 33 && (findOnBackInvokedDispatcher = this.s.findOnBackInvokedDispatcher()) != null) {
                findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new up(this, b));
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
        if (R != null) {
            bm.x1(R.getFragmentView());
        }
    }

    public final void G(Context context, int i, rhb rhbVar, gib gibVar) {
        this.h = znc.t0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(rhbVar.d));
        this.P0 = i;
        K(context, null, arrayList, 0, rhbVar, null, gibVar, false);
    }

    public final void H(Context context, long j, mob mobVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        this.h = znc.t0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j));
        yhb Q1 = pk7.u1(this.h).Q1();
        int i = Q1.a;
        TL_stories.PeerStories x = Q1.x(j);
        if (x != null) {
            int i2 = 0;
            while (true) {
                int size = x.stories.size();
                arrayList = x.stories;
                if (i2 >= size) {
                    break;
                }
                if (oib.w(i, arrayList.get(i2))) {
                    x.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (arrayList.isEmpty() && !Q1.K(j)) {
                Q1.g.remove(x);
                Q1.h.remove(x);
                xw7.f(i).k(xw7.D5, new Object[0]);
            }
        }
        K(context, null, arrayList2, 0, null, null, mobVar, false);
    }

    public final void I(Context context, TL_stories.PeerStories peerStories, hm8 hm8Var) {
        ArrayList<TL_stories.StoryItem> arrayList;
        if (peerStories == null || (arrayList = peerStories.stories) == null || arrayList.isEmpty()) {
            this.y0.clear();
            return;
        }
        this.h = znc.t0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(qi3.n(peerStories.peer)));
        K(context, peerStories.stories.get(0), arrayList2, 0, null, peerStories, hm8Var, false);
    }

    public final void J(Context context, TL_stories.StoryItem storyItem, gib gibVar) {
        E(znc.t0, context, storyItem, gibVar);
    }

    public final void K(Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i, rhb rhbVar, TL_stories.PeerStories peerStories, mob mobVar, boolean z) {
        F(znc.t0, context, storyItem, arrayList, i, rhbVar, peerStories, mobVar, z);
    }

    public final void L(e eVar) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        if (this.b) {
            R.presentFragment(eVar);
        } else {
            R.presentFragment(eVar);
            o(false);
        }
    }

    public final void M() {
        ArrayList arrayList;
        this.F0 = null;
        O(false);
        c(true);
        pob pobVar = this.A0;
        if (pobVar != null) {
            pobVar.release(null);
            this.A0 = null;
        }
        fh6 fh6Var = this.E0;
        if (fh6Var != null) {
            fh6Var.e(0L, null);
        }
        eh6 eh6Var = this.B0;
        if (eh6Var != null && !ih6.a(eh6Var)) {
            eh6 eh6Var2 = this.B0;
            if (eh6Var2.n) {
                eh6Var2.d();
            } else {
                eh6Var2.h();
            }
        }
        this.B0 = null;
        ih6 ih6Var = ih6.E;
        if (ih6Var != null && ih6Var.c == this) {
            ih6Var.c = null;
            gh6 gh6Var = ih6Var.w;
            LaunchActivity launchActivity = ih6Var.x;
            if (launchActivity != null) {
                if (launchActivity != null) {
                    launchActivity.a1.remove(gh6Var);
                }
                ih6Var.x = null;
            }
            zo8 zo8Var = ih6Var.a;
            if (zo8Var != null && zo8Var.f()) {
                zo8 zo8Var2 = ih6Var.a;
                if (zo8Var2.c == 0) {
                    ih6Var.a = null;
                    ih6Var.b(null);
                    zo8Var2.h();
                }
            }
        }
        int i = 0;
        while (true) {
            arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((pob) arrayList.get(i)).release(null);
            i++;
        }
        arrayList.clear();
        kp6 kp6Var = pk7.u1(this.h).Q1().m;
        for (int i2 = 0; i2 < kp6Var.m(); i2++) {
            ((axc) kp6Var.n(i2)).b(false);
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
            uva uvaVar = this.d1.c;
            bm.r(uvaVar);
            uvaVar.run();
        }
        U();
    }

    public final void P(boolean z) {
        vg8 currentPeerView;
        vg8 currentPeerView2;
        ug8 ug8Var;
        pob pobVar;
        k40 k40Var;
        if (this.a1 != z) {
            this.a1 = z;
            if (z && !this.f1 && (currentPeerView2 = this.o0.getCurrentPeerView()) != null && (ug8Var = currentPeerView2.p1) != null && !ug8Var.f && ug8Var.b == null) {
                if (!this.l0 && !this.k0 && (k40Var = this.G0) != null && ((pob) k40Var.c) != null) {
                    currentPeerView2.D0.invalidate();
                    cy0.e.a();
                }
                k40 k40Var2 = this.G0;
                if (k40Var2 != null && (pobVar = (pob) k40Var2.c) != null && !this.l0) {
                    pobVar.setSeeking(true);
                }
                this.l0 = true;
            }
            U();
            gob gobVar = this.o0;
            if (gobVar == null || (currentPeerView = gobVar.getCurrentPeerView()) == null) {
                return;
            }
            currentPeerView.setLongpressed(this.a1);
        }
    }

    public final void Q(boolean z) {
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (!this.b || launchActivity == null) {
            return;
        }
        if (z) {
            this.x0 = bm.Q0(launchActivity.getWindow());
        }
        if (this.x0) {
            bm.l3(launchActivity, !z);
        }
    }

    public final void R() {
        ac acVar;
        zw3 editField;
        vg8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView == null || currentPeerView.C1 == null || (((acVar = currentPeerView.C2) != null && acVar.getVisibility() == 0) || (editField = currentPeerView.C1.getEditField()) == null)) {
            h();
            return;
        }
        editField.requestFocus();
        bm.I3(editField);
        bm.h3(new fg8(this, (byte) 6), 200L);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S() {
        e eVar;
        Activity X;
        k40 k40Var;
        if (this.B0 == null || (eVar = this.f) == null || this.E0 == null || (X = bm.X(eVar.getContext())) == null) {
            return;
        }
        eh6 eh6Var = this.B0;
        Bitmap bitmap = this.E0.getBitmap();
        ih6 ih6Var = ih6.E;
        if (ih6Var == null) {
            ih6Var = new ih6();
            ih6.E = ih6Var;
        }
        zo8 zo8Var = ih6Var.a;
        if (zo8Var != null && zo8Var.f()) {
            zo8 zo8Var2 = ih6Var.a;
            if (zo8Var2.c != 0) {
                if (ih6Var.b != eh6Var) {
                    zo8Var2.b();
                }
                this.B0 = null;
                k40Var = this.G0;
                if (k40Var != null) {
                    k40Var.b = null;
                }
                this.E0.e(0L, null);
                o(true);
            }
        }
        ih6Var.c = this;
        ih6Var.b(eh6Var);
        zo8 zo8Var3 = ih6Var.a;
        if (zo8Var3 == null || !zo8Var3.f()) {
            ih6Var.a = xe3.c().k(ih6Var);
        }
        ap8 i = ih6Var.a.i(X, bitmap, true);
        if (i != null) {
            if (eh6Var instanceof e1a) {
                kh6 kh6Var = new kh6(i);
                ih6Var.f = kh6Var;
                ((e1a) eh6Var).L(kh6Var);
            } else {
                ih6Var.e = new xo8(i);
                ih6Var.f().a = ih6Var.e;
                ((x0a) eh6Var).L(ih6Var.f());
            }
            eh6Var.F(1.0f);
            String str = "floating, call " + eh6Var.j();
            if (l21.a) {
                zf4.b("live story pip: ".concat(str));
            }
            this.B0 = null;
            k40Var = this.G0;
            if (k40Var != null) {
            }
            this.E0.e(0L, null);
            o(true);
        }
    }

    public final void T() {
        boolean z = D1;
        D1 = !z;
        pob pobVar = this.A0;
        int i = 0;
        if (pobVar != null) {
            pobVar.setAudioEnabled(z, false);
        }
        while (true) {
            ArrayList arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((pob) arrayList.get(i)).setAudioEnabled(!D1, true);
            i++;
        }
        vg8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.Y0.a(D1, true);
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
        pob pobVar = this.A0;
        if (pobVar != null) {
            if (A) {
                pobVar.pause();
            } else {
                pobVar.play(B1);
            }
        }
        this.o0.E0 = (this.y || this.H0 || this.I0 || this.a1 || this.f1 || this.f0 != 0.0f || this.j1) ? false : true;
    }

    public final void V() {
        float l = Utilities.l(Math.abs(Math.max(this.Y, this.X) / bm.M(80.0f)));
        if (this.W != l) {
            this.W = l;
            l();
            vg8 currentPeerView = this.o0.getCurrentPeerView();
            if (currentPeerView != null && currentPeerView.Y1) {
                currentPeerView.invalidate();
            }
            eh6 eh6Var = this.B0;
            if (eh6Var != null) {
                eh6Var.F((1.0f - this.W) * this.V);
            }
        }
        eob eobVar = this.s;
        if (eobVar != null) {
            eobVar.invalidate();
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
        rhb rhbVar;
        long j;
        int i2;
        if (this.u0 == null) {
            this.V0 = false;
            this.P = 0.0f;
            this.O = 0.0f;
            return;
        }
        nob nobVar = this.t0;
        ImageReceiver imageReceiver = nobVar.b;
        if (imageReceiver != null) {
            imageReceiver.t0(true, true);
        }
        ImageReceiver imageReceiver2 = nobVar.c;
        if (imageReceiver2 != null) {
            imageReceiver2.setAlpha(1.0f);
            nobVar.c.t0(true, true);
        }
        vg8 currentPeerView = this.o0.getCurrentPeerView();
        int selectedPosition = currentPeerView == null ? 0 : currentPeerView.getSelectedPosition();
        if (currentPeerView != null) {
            ArrayList arrayList = currentPeerView.W0;
            if (selectedPosition >= 0 && selectedPosition < arrayList.size()) {
                i = ((TL_stories.StoryItem) arrayList.get(selectedPosition)).id;
                if (currentPeerView != null) {
                    ArrayList arrayList2 = currentPeerView.W0;
                    if (selectedPosition >= 0 && selectedPosition < arrayList2.size()) {
                        storyItem = (TL_stories.StoryItem) arrayList2.get(selectedPosition);
                        if (storyItem == null && this.N0) {
                            storyItem = this.T0;
                        }
                        long currentDialogId = this.o0.getCurrentDialogId();
                        rhbVar = this.O0;
                        if (!(rhbVar instanceof mhb) && storyItem != null) {
                            currentDialogId = storyItem.dialogId;
                            i = storyItem.messageId;
                        } else if (!(rhbVar instanceof thb) && storyItem != null) {
                            currentDialogId = storyItem.dialogId;
                            i = storyItem.id;
                        } else if (rhbVar != null) {
                            i = this.P0;
                        }
                        j = currentDialogId;
                        i2 = i;
                        nobVar.a = null;
                        nobVar.m = null;
                        nobVar.b = null;
                        nobVar.c = null;
                        nobVar.e = null;
                        nobVar.f = null;
                        nobVar.g = null;
                        nobVar.d = null;
                        nobVar.l = null;
                        nobVar.h = 0.0f;
                        nobVar.i = 0.0f;
                        nobVar.o = 0;
                        nobVar.j = null;
                        nobVar.k = 1.0f;
                        if (!this.u0.v(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, nobVar)) {
                            this.V0 = false;
                            this.P = 0.0f;
                            this.O = 0.0f;
                            return;
                        }
                        nobVar.o = i2;
                        View view = nobVar.a;
                        if (view == null) {
                            this.V0 = false;
                            this.P = 0.0f;
                            this.O = 0.0f;
                            return;
                        }
                        int[] iArr = new int[2];
                        view.getLocationOnScreen(iArr);
                        View view2 = nobVar.a;
                        if (view2 instanceof yd2) {
                            iArr[1] = view2.getPaddingTop() + iArr[1];
                        }
                        float f = iArr[0];
                        this.L = f;
                        this.M = iArr[1];
                        KeyEvent.Callback callback = nobVar.a;
                        if (callback instanceof dib) {
                            this.N = (dib) callback;
                        } else {
                            this.N = null;
                        }
                        this.V0 = false;
                        ImageReceiver imageReceiver3 = nobVar.b;
                        if (imageReceiver3 != null) {
                            this.O = imageReceiver3.q() + f;
                            this.P = nobVar.b.r() + iArr[1];
                            ImageReceiver imageReceiver4 = nobVar.b;
                            float f2 = imageReceiver4.N0;
                            this.S = f2;
                            this.T = imageReceiver4.O0;
                            lib libVar = nobVar.m;
                            if (libVar != null) {
                                this.S = libVar.b() * f2;
                                this.T = nobVar.m.b() * this.T;
                            }
                            if (nobVar.a.getParent() instanceof View) {
                                View view3 = (View) nobVar.a.getParent();
                                this.O = (view3.getScaleX() * nobVar.b.q()) + iArr[0];
                                this.P = (view3.getScaleY() * nobVar.b.r()) + iArr[1];
                                this.S = view3.getScaleX() * this.S;
                                this.T = view3.getScaleY() * this.T;
                            }
                            this.V0 = true;
                        } else {
                            ImageReceiver imageReceiver5 = nobVar.c;
                            if (imageReceiver5 != null) {
                                this.O = imageReceiver5.q() + f;
                                this.P = nobVar.c.r() + iArr[1];
                                ImageReceiver imageReceiver6 = nobVar.c;
                                this.S = imageReceiver6.N0;
                                this.T = imageReceiver6.O0;
                                this.W0 = imageReceiver6.X0;
                            }
                        }
                        nobVar.g.getLocationOnScreen(iArr);
                        float f3 = nobVar.h;
                        if (f3 == 0.0f && nobVar.i == 0.0f) {
                            this.Q = 0.0f;
                            this.R = 0.0f;
                            return;
                        } else {
                            float f4 = iArr[1];
                            this.Q = f3 + f4;
                            this.R = f4 + nobVar.i;
                            return;
                        }
                    }
                }
                storyItem = null;
                if (storyItem == null) {
                    storyItem = this.T0;
                }
                long currentDialogId2 = this.o0.getCurrentDialogId();
                rhbVar = this.O0;
                if (!(rhbVar instanceof mhb)) {
                }
                if (!(rhbVar instanceof thb)) {
                }
                if (rhbVar != null) {
                }
                j = currentDialogId2;
                i2 = i;
                nobVar.a = null;
                nobVar.m = null;
                nobVar.b = null;
                nobVar.c = null;
                nobVar.e = null;
                nobVar.f = null;
                nobVar.g = null;
                nobVar.d = null;
                nobVar.l = null;
                nobVar.h = 0.0f;
                nobVar.i = 0.0f;
                nobVar.o = 0;
                nobVar.j = null;
                nobVar.k = 1.0f;
                if (!this.u0.v(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, nobVar)) {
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
        rhbVar = this.O0;
        if (!(rhbVar instanceof mhb)) {
        }
        if (!(rhbVar instanceof thb)) {
        }
        if (rhbVar != null) {
        }
        j = currentDialogId22;
        i2 = i;
        nobVar.a = null;
        nobVar.m = null;
        nobVar.b = null;
        nobVar.c = null;
        nobVar.e = null;
        nobVar.f = null;
        nobVar.g = null;
        nobVar.d = null;
        nobVar.l = null;
        nobVar.h = 0.0f;
        nobVar.i = 0.0f;
        nobVar.o = 0;
        nobVar.j = null;
        nobVar.k = 1.0f;
        if (!this.u0.v(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, nobVar)) {
        }
    }

    @Override // jh0, iz0
    public final void a(boolean z) {
        o(true);
    }

    public final void c(boolean z) {
        boolean z2 = l21.a;
        boolean z3 = !this.n0 || z;
        if (this.e != z3) {
            this.e = z3;
            SurfaceView surfaceView = this.D0;
            if (surfaceView != null) {
                surfaceView.setSecure(!z3);
            }
            fh6 fh6Var = this.E0;
            if (fh6Var != null) {
                fh6Var.setSecure(!z3);
            }
            if (this.b) {
                e eVar = this.f;
                if (eVar.getParentActivity() != null) {
                    if (z3) {
                        eVar.getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                        bm.j2();
                        return;
                    } else {
                        eVar.getParentActivity().getWindow().addFlags(TLObject.FLAG_13);
                        bm.j2();
                        return;
                    }
                }
                return;
            }
            WindowManager.LayoutParams layoutParams = this.r;
            if (z3) {
                layoutParams.flags &= -8193;
                bm.j2();
            } else {
                layoutParams.flags |= TLObject.FLAG_13;
                bm.j2();
            }
            try {
                this.n.updateViewLayout(this.s, this.r);
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override // jh0
    public final View d() {
        return this.s;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = 0;
        if (i == xw7.F5) {
            if (this.O0 == ((rhb) objArr[0])) {
                x();
                gob gobVar = this.o0;
                rhb rhbVar = this.O0;
                gobVar.D(this.h, rhbVar.d, rhbVar.h());
                dfa dfaVar = this.x;
                if (dfaVar != null) {
                    TL_stories.StoryItem selectedStory = dfaVar.getSelectedStory();
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (i3 < this.O0.i.size()) {
                        if (selectedStory != null && selectedStory.id == ((fc7) this.O0.i.get(i3)).l.id) {
                            i4 = i3;
                        }
                        arrayList.add(((fc7) this.O0.i.get(i3)).l);
                        i3++;
                    }
                    this.x.b(i4, this.O0.d, arrayList);
                    return;
                }
                return;
            }
            return;
        }
        if (i == xw7.D5) {
            mob mobVar = this.u0;
            if (mobVar instanceof gib) {
                gib gibVar = (gib) mobVar;
                if (!gibVar.r || gibVar.n) {
                    return;
                }
                yhb Q1 = pk7.u1(this.h).Q1();
                ArrayList arrayList2 = gibVar.f ? Q1.h : Q1.g;
                ArrayList<Long> dialogIds = this.o0.getDialogIds();
                boolean z = false;
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    long n = qi3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer);
                    if ((!gibVar.h || Q1.K(n)) && !dialogIds.contains(Long.valueOf(n))) {
                        dialogIds.add(Long.valueOf(n));
                        z = true;
                    }
                }
                if (z) {
                    this.o0.getAdapter().g();
                }
            }
            dfa dfaVar2 = this.x;
            if (dfaVar2 != null) {
                ArrayList arrayList3 = dfaVar2.h.H;
                while (i3 < arrayList3.size()) {
                    ((cea) arrayList3.get(i3)).b();
                    i3++;
                }
                return;
            }
            return;
        }
        int i6 = xw7.e1;
        if (i != i6 && i != xw7.f1) {
            if (i == xw7.E5) {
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
            x().W0(false);
            return;
        }
        pob pobVar = this.A0;
        if (pobVar == null) {
            this.t1 = 0L;
            return;
        }
        this.t1 = pobVar.currentPosition;
        this.A0.release(null);
        this.A0 = null;
    }

    @Override // jh0, android.content.DialogInterface
    public final void dismiss() {
        o(true);
    }

    @Override // jh0, iz0
    public final int e(int i) {
        return fp2.f((((1.0f - this.W) * 0.5f) + 0.5f) * this.V, i, -16777216);
    }

    @Override // jh0
    public final boolean f() {
        return false;
    }

    @Override // jh0
    public final void g(int i) {
        if (this.q0 != i) {
            this.q0 = i;
            this.o0.setKeyboardHeight(i);
            this.o0.requestLayout();
            dfa dfaVar = this.x;
            if (dfaVar != null) {
                dfaVar.setKeyboardHeight(i);
            }
        }
    }

    public final void h() {
        if (this.I == null) {
            this.k0 = false;
            this.m0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, 0.0f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new ynb(this, (byte) 2));
            this.I.addListener(new znb(this, (byte) 1));
            this.I.setDuration(250L);
            this.I.setInterpolator(kb.w);
            this.I.start();
        }
    }

    @Override // jh0
    public final boolean i() {
        return this.K0;
    }

    @Override // jh0
    public final j41 j() {
        return null;
    }

    public final void k(boolean z) {
        if (this.v1 == null) {
            if (this.q0 != 0) {
                bm.x1(this.x);
                return;
            }
            if (this.d0 || this.f0 != 0.0f) {
                this.J0.d();
                if (!z) {
                    float f = this.f0;
                    dfa dfaVar = this.x;
                    float f2 = dfaVar.c;
                    if (f == f2) {
                        float f3 = f2 - 1.0f;
                        this.f0 = f3;
                        dfaVar.setOffset(f3);
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f0, z ? this.x.c : 0.0f);
                this.v1 = ofFloat;
                ofFloat.addUpdateListener(new ynb(this, (byte) 3));
                this.v1.addListener(new uma((byte) 5, this, z));
                ValueAnimator valueAnimator = this.v1;
                if (z) {
                    valueAnimator.setDuration(350L);
                    this.v1.setInterpolator(a73.h);
                } else {
                    valueAnimator.setDuration(350L);
                    this.v1.setInterpolator(a73.f);
                }
                this.v1.start();
            }
        }
    }

    public final void l() {
        LaunchActivity launchActivity;
        if (!this.b || (launchActivity = LaunchActivity.L1) == null) {
            return;
        }
        launchActivity.I(true, true, true);
    }

    public final void m() {
        if (this.x == null) {
            dfa dfaVar = new dfa(this, this.w.getContext());
            this.x = dfaVar;
            this.w.addView(dfaVar, 0);
        }
        vg8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (this.O0 == null) {
                this.x.b(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer(), currentPeerView.getStoryItems());
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.O0.i.size(); i++) {
                arrayList.add(((fc7) this.O0.i.get(i)).l);
            }
            this.x.b(currentPeerView.getListPosition(), this.O0.d, arrayList);
        }
    }

    public final void o(boolean z) {
        bm.x1(this.s);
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
        ofFloat.addUpdateListener(new ynb(this, (byte) 0));
        if (z) {
            C();
        } else {
            this.P = 0.0f;
            this.O = 0.0f;
            nob nobVar = this.t0;
            ImageReceiver imageReceiver = nobVar.b;
            if (imageReceiver != null) {
                imageReceiver.t0(true, true);
            }
            ImageReceiver imageReceiver2 = nobVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.t0(true, true);
            }
            nobVar.c = null;
            nobVar.b = null;
        }
        bm.h3(new fg8(this, b), 16L);
        if (this.c1) {
            this.c1 = false;
        }
    }

    @Override // jh0
    public final void p() {
        vg8 currentPeerView;
        boolean z = false;
        if (this.f0 == 0.0f) {
            gob gobVar = this.o0;
            if (gobVar != null && (currentPeerView = gobVar.getCurrentPeerView()) != null) {
                z = currentPeerView.c0();
            }
            if (z) {
                return;
            }
            o(true);
            return;
        }
        dfa dfaVar = this.x;
        if (dfaVar.y > 0) {
            bm.x1(dfaVar);
            return;
        }
        wea currentPage = dfaVar.getCurrentPage();
        if (currentPage != null) {
            fea feaVar = currentPage.r;
            nea neaVar = currentPage.f;
            if (neaVar != null && neaVar.a) {
                neaVar.a();
                return;
            } else if (Math.abs(currentPage.c.getTranslationY() - feaVar.getPaddingTop()) > bm.M(2.0f)) {
                feaVar.dispatchTouchEvent(bm.S());
                feaVar.E0(0);
                return;
            }
        }
        k(false);
    }

    public final void q() {
        vg8 vg8Var;
        gob gobVar = this.o0;
        if (gobVar != null) {
            ArrayList arrayList = gobVar.Q0;
            for (int i = 0; i < gobVar.getChildCount(); i++) {
                View childAt = gobVar.getChildAt(i);
                if ((childAt instanceof rib) && (vg8Var = ((rib) childAt).a) != null && !vg8Var.v3) {
                    vg8Var.v3 = true;
                    pf8 pf8Var = vg8Var.C1;
                    if (pf8Var != null) {
                        pf8Var.g1();
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                vg8 vg8Var2 = (vg8) arrayList.get(i2);
                if (!vg8Var2.v3) {
                    vg8Var2.v3 = true;
                    pf8 pf8Var2 = vg8Var2.C1;
                    if (pf8Var2 != null) {
                        pf8Var2.g1();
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
        vg8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            ug8 ug8Var = currentPeerView.p1;
            if (!ug8Var.h() && ug8Var.e) {
                currentPeerView.R0(true);
                return;
            }
        }
        this.d1.onKeyDown(keyEvent.getKeyCode(), keyEvent);
    }

    @Override // jh0
    public final boolean s() {
        return !this.H0;
    }

    @Override // jh0
    public final boolean t(Dialog dialog) {
        try {
            this.v0 = dialog;
            dialog.setOnDismissListener(new qk8(this, (byte) 11));
            dialog.show();
            U();
            return true;
        } catch (Throwable th) {
            zf4.g(th, true);
            this.v0 = null;
            return false;
        }
    }

    public final void u(Runnable runnable) {
        if (runnable != null) {
            this.y0.add(runnable);
        }
    }

    public final boolean v(eob eobVar, float f, float f2, boolean z) {
        pf8 pf8Var;
        pf8 pf8Var2;
        if (eobVar == null) {
            return false;
        }
        if (this.X0) {
            return true;
        }
        if (this.x != null && this.f0 != 0.0f) {
            return true;
        }
        vg8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (currentPeerView.s0(currentPeerView, ((f - this.w.getX()) - this.o0.getX()) - currentPeerView.getX(), ((f2 - this.w.getY()) - this.o0.getY()) - currentPeerView.getY(), z)) {
                return true;
            }
            if (currentPeerView.W1) {
                return false;
            }
        }
        if (z) {
            return false;
        }
        if (currentPeerView != null && (pf8Var2 = currentPeerView.C1) != null && pf8Var2.getVisibility() == 0) {
            if (f2 > currentPeerView.C1.getY() + currentPeerView.getY() + this.o0.getY() + this.w.getY()) {
                return true;
            }
        }
        if ((currentPeerView == null || (pf8Var = currentPeerView.C1) == null || !pf8Var.X0()) && this.u1 == null) {
            return bm.Z(eobVar, f, f2, currentPeerView);
        }
        return true;
    }

    @Override // jh0
    public final boolean w() {
        return this.b && this.s != null;
    }

    public final vg8 x() {
        gob gobVar = this.o0;
        if (gobVar == null) {
            return null;
        }
        return gobVar.getCurrentPeerView();
    }

    public final void z() {
        if (this.n0) {
            bm.x1(this.s);
            this.H0 = true;
            this.K0 = false;
            this.V = 0.0f;
            this.W = 0.0f;
            U();
            this.P = 0.0f;
            this.O = 0.0f;
            nob nobVar = this.t0;
            ImageReceiver imageReceiver = nobVar.b;
            if (imageReceiver != null) {
                imageReceiver.t0(true, true);
            }
            ImageReceiver imageReceiver2 = nobVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.t0(true, true);
            }
            nobVar.c = null;
            nobVar.b = null;
            fob fobVar = this.w;
            if (fobVar != null) {
                fobVar.a(true);
            }
            this.J0.e();
            k40 k40Var = this.G0;
            if (k40Var != null) {
                k40Var.m();
            }
            M();
            if (this.b) {
                bm.F2(this.s);
            } else {
                this.n.removeView(this.s);
            }
            this.s = null;
            q();
            this.n0 = false;
            this.d = false;
            l();
            fg8 fg8Var = this.o1;
            if (fg8Var != null) {
                fg8Var.run();
                this.o1 = null;
            }
        }
    }

    @Override // jh0, iz0
    public final void b(boolean z) {
    }

    @Override // jh0
    public final void n(Runnable runnable) {
    }
}
