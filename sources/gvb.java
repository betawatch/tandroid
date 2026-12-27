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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class gvb implements m28, si0 {
    public static boolean A1;
    public static TL_stories.StoryItem C1;
    public static boolean D1;
    public static boolean G1;
    public boolean A0;
    public final ArrayList B0;
    public gz C0;
    public fvb D0;
    public wm6 E0;
    public yub F0;
    public SurfaceView G0;
    public xm6 H0;
    public boolean I;
    public Uri I0;
    public ValueAnimator J;
    public s50 J0;
    public ValueAnimator K;
    public boolean K0;
    public ValueAnimator L;
    public boolean L0;
    public long M;
    public final pp M0;
    public int N;
    public boolean N0;
    public float O;
    public boolean O0;
    public float P;
    public final ArrayList P0;
    public sob Q;
    public boolean Q0;
    public float R;
    public gob R0;
    public float S;
    public int S0;
    public float T;
    public TL_stories.PeerStories T0;
    public float U;
    public boolean U0;
    public float V;
    public boolean V0;
    public float W;
    public TL_stories.StoryItem W0;
    public int X0;
    public float Y;
    public boolean Y0;
    public float Z;
    public int[] Z0;
    public float a0;
    public boolean a1;
    public float b0;
    public boolean b1;
    public float c0;
    public boolean c1;
    public float d0;
    public boolean d1;
    public boolean e0;
    public final pl8 e1;
    public final e f;
    public float f0;
    public boolean f1;
    public boolean g0;
    public jpb g1;
    public int h;
    public float h0;
    public final LongSparseIntArray h1;
    public float i0;
    public boolean i1;
    public boolean j0;
    public boolean j1;
    public boolean k0;
    public boolean k1;
    public boolean l0;
    public boolean l1;
    public GestureDetector m0;
    public boolean m1;
    public WindowManager n;
    public boolean n0;
    public boolean n1;
    public boolean o0;
    public boolean o1;
    public boolean p0;
    public boolean p1;
    public boolean q0;
    public ptb q1;
    public WindowManager.LayoutParams r;
    public wub r0;
    public pl8 r1;
    public uub s;
    public boolean s1;
    public int t0;
    public float t1;
    public boolean u0;
    public boolean u1;
    public float v0;
    public boolean v1;
    public vub w;
    public final dvb w0;
    public long w1;
    public lla x;
    public cvb x0;
    public av9 x1;
    public boolean y;
    public Dialog y0;
    public ValueAnimator y1;
    public si0 z0;
    public boolean z1;
    public static final ArrayList B1 = new ArrayList();
    public static float E1 = 1.0f;
    public static boolean F1 = true;
    public static final LongSparseArray H1 = new LongSparseArray();
    public boolean a = pwa.W;
    public boolean b = true;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public final ta3 H = new ta3();
    public final RectF X = new RectF();
    public final float[] s0 = new float[2];

    public gvb(e eVar) {
        dvb dvbVar = new dvb();
        dvbVar.k = 1.0f;
        this.w0 = dvbVar;
        this.B0 = new ArrayList();
        this.K0 = true;
        this.M0 = new pp((int[]) null);
        this.P0 = new ArrayList();
        this.c1 = false;
        this.e1 = new pl8(this, (byte) 4);
        this.h1 = new LongSparseIntArray();
        new Paint(1);
        this.f = eVar;
    }

    public static boolean B(hh7 hh7Var) {
        if (C1 != null) {
            return (hh7Var.D == 23 || hh7Var.l5()) && !D1 && C1.messageId == hh7Var.i1() && C1.messageType != 3;
        }
        return false;
    }

    public static void N(long j, TL_stories.StoryItem storyItem, Editable editable) {
        if (j == 0 || storyItem == null) {
            return;
        }
        H1.put(j + (j >> 16) + (storyItem.id << 16), editable);
    }

    public static CharSequence y(long j, TL_stories.StoryItem storyItem) {
        if (j == 0 || storyItem == null) {
            return "";
        }
        return (CharSequence) H1.get(j + (j >> 16) + (storyItem.id << 16), "");
    }

    public final boolean A() {
        e eVar;
        if (this.a1 || this.c1 || this.b1 || this.O0 || this.u0 || this.y || this.y0 != null || this.z0 != null || this.K0 || this.L0 || this.Y != 1.0f || this.i0 != 0.0f || this.l1) {
            return true;
        }
        if ((this.o1 && this.a) || this.n1 || this.m1 || this.s1 || this.Z != 0.0f || this.x1 != null) {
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
        fm8 currentPeerView;
        int selectedPosition;
        this.d = true;
        dvb dvbVar = this.w0;
        ImageReceiver imageReceiver = dvbVar.b;
        if (imageReceiver != null) {
            imageReceiver.u0(true, true);
        }
        ImageReceiver imageReceiver2 = dvbVar.c;
        if (imageReceiver2 != null) {
            imageReceiver2.setAlpha(1.0f);
            dvbVar.c.u0(true, true);
        }
        if (this.R0 != null && (currentPeerView = this.r0.getCurrentPeerView()) != null && (selectedPosition = currentPeerView.getSelectedPosition()) >= 0 && selectedPosition < this.R0.i.size()) {
            this.X0 = ((hh7) this.R0.i.get(selectedPosition)).i1();
        }
        if (this.x0 != null) {
            long currentDialogId = this.r0.getCurrentDialogId();
            int i = this.X0;
            if (this.R0 instanceof iob) {
                fm8 currentPeerView2 = this.r0.getCurrentPeerView();
                int selectedPosition2 = currentPeerView2 == null ? 0 : currentPeerView2.getSelectedPosition();
                if (currentPeerView2 != null) {
                    ArrayList arrayList = currentPeerView2.Z0;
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
            this.x0.b0(currentDialogId, i, new pl8(this, (byte) 5));
        }
    }

    public final void D(boolean z) {
        Activity X = an.X(this.f.getContext());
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

    public final void E(int i, Context context, TL_stories.StoryItem storyItem, vob vobVar) {
        if (storyItem != null) {
            this.h = i;
            if (storyItem.dialogId <= 0 || wp7.w1(i).b2(Long.valueOf(storyItem.dialogId)) != null) {
                if (storyItem.dialogId >= 0 || wp7.w1(this.h).O0(Long.valueOf(-storyItem.dialogId)) != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem.dialogId));
                    F(i, context, storyItem, arrayList, 0, null, null, vobVar, false);
                }
            }
        }
    }

    public final void F(int i, Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i2, gob gobVar, TL_stories.PeerStories peerStories, cvb cvbVar, boolean z) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        boolean G12 = an.G1(context);
        ArrayList arrayList2 = this.B0;
        if (!G12) {
            arrayList2.clear();
            return;
        }
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.J = null;
        }
        if (this.q0) {
            arrayList2.clear();
            return;
        }
        E1 = 1.0f;
        fvb fvbVar = this.D0;
        if (fvbVar != null) {
            fvbVar.setSpeed(1.0f);
        }
        boolean z2 = (an.S1() || this.u1) ? false : true;
        this.b = z2;
        this.a = pwa.W && z2;
        this.X0 = storyItem == null ? 0 : storyItem.messageId;
        this.Q0 = storyItem != null && gobVar == null && peerStories == null;
        this.V0 = false;
        if (storyItem != null) {
            this.W0 = storyItem;
            C1 = storyItem;
        }
        this.R0 = gobVar;
        this.T0 = peerStories;
        this.x0 = cvbVar;
        this.U0 = z;
        this.h = i;
        this.a0 = 0.0f;
        this.b0 = 0.0f;
        wub wubVar = this.r0;
        if (wubVar != null) {
            wubVar.setHorizontalProgressToDismiss(0.0f);
            this.r0.J0 = 0;
        }
        this.h0 = 0.0f;
        this.d0 = 0.0f;
        this.p0 = false;
        this.Z = 0.0f;
        this.q0 = true;
        this.d1 = false;
        this.c1 = false;
        this.h1.clear();
        an.r(this.e1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.r = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        layoutParams.softInputMode = 16;
        an.m(layoutParams);
        this.r.flags = -2147417728;
        this.K0 = false;
        this.f1 = false;
        e R = LaunchActivity.R();
        if (this.s == null) {
            this.m0 = new GestureDetector(new qub(this));
            this.s = new uub(this, context, R);
        }
        if (this.w == null) {
            this.w = new vub(this, context);
            wub wubVar2 = new wub(this, this.h, context, this, this.H);
            this.r0 = wubVar2;
            wubVar2.setDelegate(new xub(this, gobVar, arrayList, context));
            this.w.addView(this.r0, hyg.e(-1, -1, 1));
            this.C0 = new gz(context);
            if (this.a) {
                SurfaceView surfaceView = new SurfaceView(context);
                this.G0 = surfaceView;
                surfaceView.setZOrderMediaOverlay(false);
                this.G0.setZOrderOnTop(false);
                this.C0.addView(this.G0);
            } else {
                yub yubVar = new yub(this, context);
                this.F0 = yubVar;
                this.C0.addView(yubVar);
            }
            xm6 xm6Var = new xm6(context, this.h);
            this.H0 = xm6Var;
            xm6Var.setVisibility(8);
            this.C0.addView(this.H0);
            jpb jpbVar = new jpb(context);
            Paint paint = new Paint(1);
            jpbVar.a = paint;
            jpbVar.c = new e2b((Object) jpbVar, (byte) 6);
            jpbVar.d = new go(jpbVar);
            jpbVar.e = new go(jpbVar);
            paint.setColor(-1);
            this.g1 = jpbVar;
            this.w.addView(jpbVar, hyg.d(-1, -1.0f, 0, 4.0f, 0.0f, 4.0f, 0.0f));
        }
        xm6 xm6Var2 = this.H0;
        if (xm6Var2 != null) {
            xm6Var2.setAccount(this.h);
        }
        an.F2(this.C0);
        this.s.addView(this.C0);
        SurfaceView surfaceView2 = this.G0;
        byte b = 4;
        if (surfaceView2 != null) {
            surfaceView2.setVisibility(4);
        }
        an.F2(this.w);
        this.s.addView(this.w);
        this.s.setClipChildren(false);
        if (this.Q0) {
            W();
        }
        wub wubVar3 = this.r0;
        if (gobVar != null) {
            wubVar3.D(this.h, gobVar.d, gobVar.h());
        } else {
            int i3 = this.h;
            wubVar3.E0 = arrayList;
            wubVar3.C0 = i3;
            wubVar3.setAdapter(null);
            wubVar3.setAdapter(wubVar3.D0);
            wubVar3.setCurrentItem(i2);
            wubVar3.G0 = true;
        }
        this.n = (WindowManager) context.getSystemService("window");
        if (R == null || R.getLayoutContainer() == null || R.isSupportEdgeToEdge()) {
            this.b = false;
        }
        this.c = this.b && R != null && R.isSupportEdgeToEdge();
        vub vubVar = this.w;
        vja vjaVar = new vja(this, (byte) 27);
        WeakHashMap weakHashMap = dme.a;
        vle.i(vubVar, vjaVar);
        boolean z3 = this.b;
        uub uubVar = this.s;
        if (z3) {
            an.F2(uubVar);
            this.s.setTag(R.id.sheet_attached_to_fragment_tag, new Object());
            R.getLayoutContainer().addView(this.s);
            if (!this.c) {
                an.a3(R.getParentActivity(), R.getClassGuid());
            }
        } else {
            uubVar.setFocusable(false);
            this.w.setFocusable(false);
            this.w.setSystemUiVisibility(1792);
            an.x3(this.n, this.s, this.r);
            this.n.addView(this.s, this.r);
            if (Build.VERSION.SDK_INT >= 33 && (findOnBackInvokedDispatcher = this.s.findOnBackInvokedDispatcher()) != null) {
                findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new tq(this, b));
            }
        }
        this.s.requestLayout();
        D1 = true;
        W();
        this.Y = 0.0f;
        l();
        A1 = true;
        if (F1) {
            F1 = false;
            G1 = ((AudioManager) this.s.getContext().getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND)).getRingerMode() != 2;
        }
        if (this.b) {
            D(true);
        }
        if (!this.b) {
            B1.add(this);
        }
        if (R != null) {
            an.x1(R.getFragmentView());
        }
    }

    public final void G(Context context, int i, gob gobVar, vob vobVar) {
        this.h = aee.w0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(gobVar.d));
        this.S0 = i;
        K(context, null, arrayList, 0, gobVar, null, vobVar, false);
    }

    public final void H(Context context, long j, cvb cvbVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        this.h = aee.w0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j));
        nob S1 = wp7.w1(this.h).S1();
        int i = S1.a;
        TL_stories.PeerStories x = S1.x(j);
        if (x != null) {
            int i2 = 0;
            while (true) {
                int size = x.stories.size();
                arrayList = x.stories;
                if (i2 >= size) {
                    break;
                }
                if (epb.w(i, arrayList.get(i2))) {
                    x.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (arrayList.isEmpty() && !S1.K(j)) {
                S1.g.remove(x);
                S1.h.remove(x);
                q28.f(i).k(q28.E5, new Object[0]);
            }
        }
        K(context, null, arrayList2, 0, null, null, cvbVar, false);
    }

    public final void I(Context context, TL_stories.PeerStories peerStories, d79 d79Var) {
        ArrayList<TL_stories.StoryItem> arrayList;
        if (peerStories == null || (arrayList = peerStories.stories) == null || arrayList.isEmpty()) {
            this.B0.clear();
            return;
        }
        this.h = aee.w0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(cm3.n(peerStories.peer)));
        K(context, peerStories.stories.get(0), arrayList2, 0, null, peerStories, d79Var, false);
    }

    public final void J(Context context, TL_stories.StoryItem storyItem, vob vobVar) {
        E(aee.w0, context, storyItem, vobVar);
    }

    public final void K(Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i, gob gobVar, TL_stories.PeerStories peerStories, cvb cvbVar, boolean z) {
        F(aee.w0, context, storyItem, arrayList, i, gobVar, peerStories, cvbVar, z);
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
        this.I0 = null;
        O(false);
        c(true);
        fvb fvbVar = this.D0;
        if (fvbVar != null) {
            fvbVar.release(null);
            this.D0 = null;
        }
        xm6 xm6Var = this.H0;
        if (xm6Var != null) {
            xm6Var.e(0L, null);
        }
        wm6 wm6Var = this.E0;
        if (wm6Var != null && !an6.a(wm6Var)) {
            wm6 wm6Var2 = this.E0;
            if (wm6Var2.n) {
                wm6Var2.d();
            } else {
                wm6Var2.h();
            }
        }
        this.E0 = null;
        an6 an6Var = an6.H;
        if (an6Var != null && an6Var.c == this) {
            an6Var.c = null;
            ym6 ym6Var = an6Var.w;
            LaunchActivity launchActivity = an6Var.x;
            if (launchActivity != null) {
                if (launchActivity != null) {
                    launchActivity.d1.remove(ym6Var);
                }
                an6Var.x = null;
            }
            hu8 hu8Var = an6Var.a;
            if (hu8Var != null && hu8Var.f()) {
                hu8 hu8Var2 = an6Var.a;
                if (hu8Var2.c == 0) {
                    an6Var.a = null;
                    an6Var.d(null);
                    hu8Var2.h();
                }
            }
        }
        int i = 0;
        while (true) {
            arrayList = this.P0;
            if (i >= arrayList.size()) {
                break;
            }
            ((fvb) arrayList.get(i)).release(null);
            i++;
        }
        arrayList.clear();
        dv6 dv6Var = wp7.w1(this.h).S1().m;
        for (int i2 = 0; i2 < dv6Var.m(); i2++) {
            ((coe) dv6Var.n(i2)).b(false);
        }
        if (this.b) {
            D(false);
        }
        e eVar = this.f;
        if (eVar != null) {
            eVar.removeSheet(this);
        }
        B1.remove(this);
        this.B0.clear();
        this.i0 = 0.0f;
        C1 = null;
    }

    public final void O(boolean z) {
        this.u0 = z;
        if (z) {
            e2b e2bVar = this.g1.c;
            an.r(e2bVar);
            e2bVar.run();
        }
        U();
    }

    public final void P(boolean z) {
        fm8 currentPeerView;
        fm8 currentPeerView2;
        em8 em8Var;
        fvb fvbVar;
        s50 s50Var;
        if (this.d1 != z) {
            this.d1 = z;
            if (z && !this.i1 && (currentPeerView2 = this.r0.getCurrentPeerView()) != null && (em8Var = currentPeerView2.s1) != null && !em8Var.f && em8Var.b == null) {
                if (!this.o0 && !this.n0 && (s50Var = this.J0) != null && ((fvb) s50Var.c) != null) {
                    currentPeerView2.G0.invalidate();
                    oz0.e.a();
                }
                s50 s50Var2 = this.J0;
                if (s50Var2 != null && (fvbVar = (fvb) s50Var2.c) != null && !this.o0) {
                    fvbVar.setSeeking(true);
                }
                this.o0 = true;
            }
            U();
            wub wubVar = this.r0;
            if (wubVar == null || (currentPeerView = wubVar.getCurrentPeerView()) == null) {
                return;
            }
            currentPeerView.setLongpressed(this.d1);
        }
    }

    public final void Q(boolean z) {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (!this.b || launchActivity == null) {
            return;
        }
        if (z) {
            this.A0 = an.Q0(launchActivity.getWindow());
        }
        if (this.A0) {
            an.m3(launchActivity, !z);
        }
    }

    public final void R() {
        ac acVar;
        n04 editField;
        fm8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView == null || currentPeerView.F1 == null || (((acVar = currentPeerView.F2) != null && acVar.getVisibility() == 0) || (editField = currentPeerView.F1.getEditField()) == null)) {
            i();
            return;
        }
        editField.requestFocus();
        an.J3(editField);
        an.i3(new pl8(this, (byte) 6), 200L);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S() {
        e eVar;
        Activity X;
        s50 s50Var;
        if (this.E0 == null || (eVar = this.f) == null || this.H0 == null || (X = an.X(eVar.getContext())) == null) {
            return;
        }
        wm6 wm6Var = this.E0;
        Bitmap bitmap = this.H0.getBitmap();
        an6 an6Var = an6.H;
        if (an6Var == null) {
            an6Var = new an6();
            an6.H = an6Var;
        }
        hu8 hu8Var = an6Var.a;
        if (hu8Var != null && hu8Var.f()) {
            hu8 hu8Var2 = an6Var.a;
            if (hu8Var2.c != 0) {
                if (an6Var.b != wm6Var) {
                    hu8Var2.b();
                }
                this.E0 = null;
                s50Var = this.J0;
                if (s50Var != null) {
                    s50Var.b = null;
                }
                this.H0.e(0L, null);
                o(true);
            }
        }
        an6Var.c = this;
        an6Var.d(wm6Var);
        hu8 hu8Var3 = an6Var.a;
        if (hu8Var3 == null || !hu8Var3.f()) {
            an6Var.a = qh3.c().h(an6Var);
        }
        iu8 i = an6Var.a.i(X, bitmap, true);
        if (i != null) {
            if (wm6Var instanceof f7a) {
                cn6 cn6Var = new cn6(i);
                an6Var.f = cn6Var;
                ((f7a) wm6Var).L(cn6Var);
            } else {
                an6Var.e = new fu8(i);
                an6Var.f().a = an6Var.e;
                ((y6a) wm6Var).L(an6Var.f());
            }
            wm6Var.F(1.0f);
            String str = "floating, call " + wm6Var.j();
            if (z31.a) {
                lk4.b("live story pip: ".concat(str));
            }
            this.E0 = null;
            s50Var = this.J0;
            if (s50Var != null) {
            }
            this.H0.e(0L, null);
            o(true);
        }
    }

    public final void T() {
        boolean z = G1;
        G1 = !z;
        fvb fvbVar = this.D0;
        int i = 0;
        if (fvbVar != null) {
            fvbVar.setAudioEnabled(z, false);
        }
        while (true) {
            ArrayList arrayList = this.P0;
            if (i >= arrayList.size()) {
                break;
            }
            ((fvb) arrayList.get(i)).setAudioEnabled(!G1, true);
            i++;
        }
        fm8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.b1.a(G1, true);
        }
        if (G1) {
            return;
        }
        this.g1.b();
    }

    public final void U() {
        if (this.r0 == null) {
            return;
        }
        boolean A = A();
        if (this.b) {
            e eVar = this.f;
            if (eVar.isPaused() || !eVar.isLastFragment()) {
                A = true;
            }
        }
        if (o.u().Z) {
            A = true;
        }
        this.r0.setPaused(A);
        fvb fvbVar = this.D0;
        if (fvbVar != null) {
            if (A) {
                fvbVar.pause();
            } else {
                fvbVar.play(E1);
            }
        }
        this.r0.H0 = (this.y || this.K0 || this.L0 || this.d1 || this.i1 || this.i0 != 0.0f || this.m1) ? false : true;
    }

    public final void V() {
        float l = Utilities.l(Math.abs(Math.max(this.b0, this.a0) / an.M(80.0f)));
        if (this.Z != l) {
            this.Z = l;
            l();
            fm8 currentPeerView = this.r0.getCurrentPeerView();
            if (currentPeerView != null && currentPeerView.b2) {
                currentPeerView.invalidate();
            }
            wm6 wm6Var = this.E0;
            if (wm6Var != null) {
                wm6Var.F((1.0f - this.Z) * this.Y);
            }
        }
        uub uubVar = this.s;
        if (uubVar != null) {
            uubVar.invalidate();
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
        gob gobVar;
        long j;
        int i2;
        if (this.x0 == null) {
            this.Y0 = false;
            this.S = 0.0f;
            this.R = 0.0f;
            return;
        }
        dvb dvbVar = this.w0;
        ImageReceiver imageReceiver = dvbVar.b;
        if (imageReceiver != null) {
            imageReceiver.u0(true, true);
        }
        ImageReceiver imageReceiver2 = dvbVar.c;
        if (imageReceiver2 != null) {
            imageReceiver2.setAlpha(1.0f);
            dvbVar.c.u0(true, true);
        }
        fm8 currentPeerView = this.r0.getCurrentPeerView();
        int selectedPosition = currentPeerView == null ? 0 : currentPeerView.getSelectedPosition();
        if (currentPeerView != null) {
            ArrayList arrayList = currentPeerView.Z0;
            if (selectedPosition >= 0 && selectedPosition < arrayList.size()) {
                i = ((TL_stories.StoryItem) arrayList.get(selectedPosition)).id;
                if (currentPeerView != null) {
                    ArrayList arrayList2 = currentPeerView.Z0;
                    if (selectedPosition >= 0 && selectedPosition < arrayList2.size()) {
                        storyItem = (TL_stories.StoryItem) arrayList2.get(selectedPosition);
                        if (storyItem == null && this.Q0) {
                            storyItem = this.W0;
                        }
                        long currentDialogId = this.r0.getCurrentDialogId();
                        gobVar = this.R0;
                        if (!(gobVar instanceof bob) && storyItem != null) {
                            currentDialogId = storyItem.dialogId;
                            i = storyItem.messageId;
                        } else if (!(gobVar instanceof iob) && storyItem != null) {
                            currentDialogId = storyItem.dialogId;
                            i = storyItem.id;
                        } else if (gobVar != null) {
                            i = this.S0;
                        }
                        j = currentDialogId;
                        i2 = i;
                        dvbVar.a = null;
                        dvbVar.m = null;
                        dvbVar.b = null;
                        dvbVar.c = null;
                        dvbVar.e = null;
                        dvbVar.f = null;
                        dvbVar.g = null;
                        dvbVar.d = null;
                        dvbVar.l = null;
                        dvbVar.h = 0.0f;
                        dvbVar.i = 0.0f;
                        dvbVar.o = 0;
                        dvbVar.j = null;
                        dvbVar.k = 1.0f;
                        if (!this.x0.m(j, this.X0, i2, storyItem == null ? -1 : storyItem.messageType, dvbVar)) {
                            this.Y0 = false;
                            this.S = 0.0f;
                            this.R = 0.0f;
                            return;
                        }
                        dvbVar.o = i2;
                        View view = dvbVar.a;
                        if (view == null) {
                            this.Y0 = false;
                            this.S = 0.0f;
                            this.R = 0.0f;
                            return;
                        }
                        int[] iArr = new int[2];
                        view.getLocationOnScreen(iArr);
                        View view2 = dvbVar.a;
                        if (view2 instanceof vf2) {
                            iArr[1] = view2.getPaddingTop() + iArr[1];
                        }
                        float f = iArr[0];
                        this.O = f;
                        this.P = iArr[1];
                        KeyEvent.Callback callback = dvbVar.a;
                        if (callback instanceof sob) {
                            this.Q = (sob) callback;
                        } else {
                            this.Q = null;
                        }
                        this.Y0 = false;
                        ImageReceiver imageReceiver3 = dvbVar.b;
                        if (imageReceiver3 != null) {
                            this.R = imageReceiver3.q() + f;
                            this.S = dvbVar.b.r() + iArr[1];
                            ImageReceiver imageReceiver4 = dvbVar.b;
                            float f2 = imageReceiver4.Q0;
                            this.V = f2;
                            this.W = imageReceiver4.R0;
                            bpb bpbVar = dvbVar.m;
                            if (bpbVar != null) {
                                this.V = bpbVar.b() * f2;
                                this.W = dvbVar.m.b() * this.W;
                            }
                            if (dvbVar.a.getParent() instanceof View) {
                                View view3 = (View) dvbVar.a.getParent();
                                this.R = (view3.getScaleX() * dvbVar.b.q()) + iArr[0];
                                this.S = (view3.getScaleY() * dvbVar.b.r()) + iArr[1];
                                this.V = view3.getScaleX() * this.V;
                                this.W = view3.getScaleY() * this.W;
                            }
                            this.Y0 = true;
                        } else {
                            ImageReceiver imageReceiver5 = dvbVar.c;
                            if (imageReceiver5 != null) {
                                this.R = imageReceiver5.q() + f;
                                this.S = dvbVar.c.r() + iArr[1];
                                ImageReceiver imageReceiver6 = dvbVar.c;
                                this.V = imageReceiver6.Q0;
                                this.W = imageReceiver6.R0;
                                this.Z0 = imageReceiver6.a1;
                            }
                        }
                        dvbVar.g.getLocationOnScreen(iArr);
                        float f3 = dvbVar.h;
                        if (f3 == 0.0f && dvbVar.i == 0.0f) {
                            this.T = 0.0f;
                            this.U = 0.0f;
                            return;
                        } else {
                            float f4 = iArr[1];
                            this.T = f3 + f4;
                            this.U = f4 + dvbVar.i;
                            return;
                        }
                    }
                }
                storyItem = null;
                if (storyItem == null) {
                    storyItem = this.W0;
                }
                long currentDialogId2 = this.r0.getCurrentDialogId();
                gobVar = this.R0;
                if (!(gobVar instanceof bob)) {
                }
                if (!(gobVar instanceof iob)) {
                }
                if (gobVar != null) {
                }
                j = currentDialogId2;
                i2 = i;
                dvbVar.a = null;
                dvbVar.m = null;
                dvbVar.b = null;
                dvbVar.c = null;
                dvbVar.e = null;
                dvbVar.f = null;
                dvbVar.g = null;
                dvbVar.d = null;
                dvbVar.l = null;
                dvbVar.h = 0.0f;
                dvbVar.i = 0.0f;
                dvbVar.o = 0;
                dvbVar.j = null;
                dvbVar.k = 1.0f;
                if (!this.x0.m(j, this.X0, i2, storyItem == null ? -1 : storyItem.messageType, dvbVar)) {
                }
            }
        }
        i = 0;
        if (currentPeerView != null) {
        }
        storyItem = null;
        if (storyItem == null) {
        }
        long currentDialogId22 = this.r0.getCurrentDialogId();
        gobVar = this.R0;
        if (!(gobVar instanceof bob)) {
        }
        if (!(gobVar instanceof iob)) {
        }
        if (gobVar != null) {
        }
        j = currentDialogId22;
        i2 = i;
        dvbVar.a = null;
        dvbVar.m = null;
        dvbVar.b = null;
        dvbVar.c = null;
        dvbVar.e = null;
        dvbVar.f = null;
        dvbVar.g = null;
        dvbVar.d = null;
        dvbVar.l = null;
        dvbVar.h = 0.0f;
        dvbVar.i = 0.0f;
        dvbVar.o = 0;
        dvbVar.j = null;
        dvbVar.k = 1.0f;
        if (!this.x0.m(j, this.X0, i2, storyItem == null ? -1 : storyItem.messageType, dvbVar)) {
        }
    }

    @Override // si0
    public final void a(boolean z) {
        o(true);
    }

    public final void c(boolean z) {
        boolean z2 = z31.a;
        boolean z3 = !this.q0 || z;
        if (this.e != z3) {
            this.e = z3;
            SurfaceView surfaceView = this.G0;
            if (surfaceView != null) {
                surfaceView.setSecure(!z3);
            }
            xm6 xm6Var = this.H0;
            if (xm6Var != null) {
                xm6Var.setSecure(!z3);
            }
            if (this.b) {
                e eVar = this.f;
                if (eVar.getParentActivity() != null) {
                    if (z3) {
                        eVar.getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                        an.j2();
                        return;
                    } else {
                        eVar.getParentActivity().getWindow().addFlags(TLObject.FLAG_13);
                        an.j2();
                        return;
                    }
                }
                return;
            }
            WindowManager.LayoutParams layoutParams = this.r;
            if (z3) {
                layoutParams.flags &= -8193;
                an.j2();
            } else {
                layoutParams.flags |= TLObject.FLAG_13;
                an.j2();
            }
            try {
                this.n.updateViewLayout(this.s, this.r);
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }

    @Override // si0
    public final View d() {
        return this.s;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = 0;
        if (i == q28.G5) {
            if (this.R0 == ((gob) objArr[0])) {
                x();
                wub wubVar = this.r0;
                gob gobVar = this.R0;
                wubVar.D(this.h, gobVar.d, gobVar.h());
                lla llaVar = this.x;
                if (llaVar != null) {
                    TL_stories.StoryItem selectedStory = llaVar.getSelectedStory();
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (i3 < this.R0.i.size()) {
                        if (selectedStory != null && selectedStory.id == ((hh7) this.R0.i.get(i3)).l.id) {
                            i4 = i3;
                        }
                        arrayList.add(((hh7) this.R0.i.get(i3)).l);
                        i3++;
                    }
                    this.x.b(i4, this.R0.d, arrayList);
                    return;
                }
                return;
            }
            return;
        }
        if (i == q28.E5) {
            cvb cvbVar = this.x0;
            if (cvbVar instanceof vob) {
                vob vobVar = (vob) cvbVar;
                if (!vobVar.r || vobVar.n) {
                    return;
                }
                nob S1 = wp7.w1(this.h).S1();
                ArrayList arrayList2 = vobVar.f ? S1.h : S1.g;
                ArrayList<Long> dialogIds = this.r0.getDialogIds();
                boolean z = false;
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    long n = cm3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer);
                    if ((!vobVar.h || S1.K(n)) && !dialogIds.contains(Long.valueOf(n))) {
                        dialogIds.add(Long.valueOf(n));
                        z = true;
                    }
                }
                if (z) {
                    this.r0.getAdapter().g();
                }
            }
            lla llaVar2 = this.x;
            if (llaVar2 != null) {
                ArrayList arrayList3 = llaVar2.h.K;
                while (i3 < arrayList3.size()) {
                    ((lka) arrayList3.get(i3)).b();
                    i3++;
                }
                return;
            }
            return;
        }
        int i6 = q28.e1;
        if (i != i6 && i != q28.f1) {
            if (i == q28.F5) {
                long longValue = ((Long) objArr[0]).longValue();
                int intValue = ((Integer) objArr[1]).intValue();
                TL_stories.StoryItem storyItem = this.W0;
                if (storyItem != null && storyItem.dialogId == longValue && storyItem.id == intValue) {
                    this.V0 = true;
                    return;
                }
                return;
            }
            return;
        }
        U();
        if (i != i6) {
            if (this.v1 || x() == null) {
                return;
            }
            x().W0(false);
            return;
        }
        fvb fvbVar = this.D0;
        if (fvbVar == null) {
            this.w1 = 0L;
            return;
        }
        this.w1 = fvbVar.currentPosition;
        this.D0.release(null);
        this.D0 = null;
    }

    @Override // si0, android.content.DialogInterface
    public final void dismiss() {
        o(true);
    }

    @Override // si0
    public final int e(int i) {
        return fr2.f((((1.0f - this.Z) * 0.5f) + 0.5f) * this.Y, i, -16777216);
    }

    @Override // si0
    public final boolean f() {
        return false;
    }

    @Override // si0
    public final void g(int i) {
        if (this.t0 != i) {
            this.t0 = i;
            this.r0.setKeyboardHeight(i);
            this.r0.requestLayout();
            lla llaVar = this.x;
            if (llaVar != null) {
                llaVar.setKeyboardHeight(i);
            }
        }
    }

    @Override // si0
    public final boolean h() {
        return this.N0;
    }

    public final void i() {
        if (this.L == null) {
            this.n0 = false;
            this.p0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d0, 0.0f);
            this.L = ofFloat;
            ofFloat.addUpdateListener(new oub(this, (byte) 2));
            this.L.addListener(new pub(this, (byte) 1));
            this.L.setDuration(250L);
            this.L.setInterpolator(kb.w);
            this.L.start();
        }
    }

    @Override // si0
    public final w51 j() {
        return null;
    }

    public final void k(boolean z) {
        if (this.y1 == null) {
            if (this.t0 != 0) {
                an.x1(this.x);
                return;
            }
            if (this.g0 || this.i0 != 0.0f) {
                this.M0.d();
                if (!z) {
                    float f = this.i0;
                    lla llaVar = this.x;
                    float f2 = llaVar.c;
                    if (f == f2) {
                        float f3 = f2 - 1.0f;
                        this.i0 = f3;
                        llaVar.setOffset(f3);
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.i0, z ? this.x.c : 0.0f);
                this.y1 = ofFloat;
                ofFloat.addUpdateListener(new oub(this, (byte) 3));
                this.y1.addListener(new tya((byte) 4, this, z));
                ValueAnimator valueAnimator = this.y1;
                if (z) {
                    valueAnimator.setDuration(350L);
                    this.y1.setInterpolator(c93.h);
                } else {
                    valueAnimator.setDuration(350L);
                    this.y1.setInterpolator(c93.f);
                }
                this.y1.start();
            }
        }
    }

    public final void l() {
        LaunchActivity launchActivity;
        if (!this.b || (launchActivity = LaunchActivity.N1) == null) {
            return;
        }
        launchActivity.H(true, true, true);
    }

    public final void n() {
        if (this.x == null) {
            lla llaVar = new lla(this, this.w.getContext());
            this.x = llaVar;
            this.w.addView(llaVar, 0);
        }
        fm8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (this.R0 == null) {
                this.x.b(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer(), currentPeerView.getStoryItems());
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.R0.i.size(); i++) {
                arrayList.add(((hh7) this.R0.i.get(i)).l);
            }
            this.x.b(currentPeerView.getListPosition(), this.R0.d, arrayList);
        }
    }

    public final void o(boolean z) {
        an.x1(this.s);
        this.K0 = true;
        this.k1 = true;
        U();
        Q(false);
        W();
        this.M0.d();
        this.f0 = this.a0;
        this.I = false;
        byte b = 2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Y, 0.0f);
        this.J = ofFloat;
        ofFloat.addUpdateListener(new oub(this, (byte) 0));
        if (z) {
            C();
        } else {
            this.S = 0.0f;
            this.R = 0.0f;
            dvb dvbVar = this.w0;
            ImageReceiver imageReceiver = dvbVar.b;
            if (imageReceiver != null) {
                imageReceiver.u0(true, true);
            }
            ImageReceiver imageReceiver2 = dvbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.u0(true, true);
            }
            dvbVar.c = null;
            dvbVar.b = null;
        }
        an.i3(new pl8(this, b), 16L);
        if (this.f1) {
            this.f1 = false;
        }
    }

    @Override // si0
    public final void p() {
        fm8 currentPeerView;
        boolean z = false;
        if (this.i0 == 0.0f) {
            wub wubVar = this.r0;
            if (wubVar != null && (currentPeerView = wubVar.getCurrentPeerView()) != null) {
                z = currentPeerView.c0();
            }
            if (z) {
                return;
            }
            o(true);
            return;
        }
        lla llaVar = this.x;
        if (llaVar.y > 0) {
            an.x1(llaVar);
            return;
        }
        ela currentPage = llaVar.getCurrentPage();
        if (currentPage != null) {
            nka nkaVar = currentPage.r;
            vka vkaVar = currentPage.f;
            if (vkaVar != null && vkaVar.a) {
                vkaVar.a();
                return;
            } else if (Math.abs(currentPage.c.getTranslationY() - nkaVar.getPaddingTop()) > an.M(2.0f)) {
                nkaVar.dispatchTouchEvent(an.S());
                nkaVar.E0(0);
                return;
            }
        }
        k(false);
    }

    public final void q() {
        fm8 fm8Var;
        wub wubVar = this.r0;
        if (wubVar != null) {
            ArrayList arrayList = wubVar.T0;
            for (int i = 0; i < wubVar.getChildCount(); i++) {
                View childAt = wubVar.getChildAt(i);
                if ((childAt instanceof hpb) && (fm8Var = ((hpb) childAt).a) != null && !fm8Var.y3) {
                    fm8Var.y3 = true;
                    yk8 yk8Var = fm8Var.F1;
                    if (yk8Var != null) {
                        yk8Var.m1();
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                fm8 fm8Var2 = (fm8) arrayList.get(i2);
                if (!fm8Var2.y3) {
                    fm8Var2.y3 = true;
                    yk8 yk8Var2 = fm8Var2.F1;
                    if (yk8Var2 != null) {
                        yk8Var2.m1();
                    }
                }
            }
        }
    }

    public final void r(KeyEvent keyEvent) {
        if (G1) {
            T();
            return;
        }
        fm8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            em8 em8Var = currentPeerView.s1;
            if (!em8Var.h() && em8Var.e) {
                currentPeerView.R0(true);
                return;
            }
        }
        this.g1.onKeyDown(keyEvent.getKeyCode(), keyEvent);
    }

    @Override // si0
    public final boolean s() {
        return !this.K0;
    }

    @Override // si0
    public final boolean t(Dialog dialog) {
        try {
            this.y0 = dialog;
            dialog.setOnDismissListener(new aq8(this, (byte) 11));
            dialog.show();
            U();
            return true;
        } catch (Throwable th) {
            lk4.g(th, true);
            this.y0 = null;
            return false;
        }
    }

    public final void u(Runnable runnable) {
        if (runnable != null) {
            this.B0.add(runnable);
        }
    }

    public final boolean v(uub uubVar, float f, float f2, boolean z) {
        yk8 yk8Var;
        yk8 yk8Var2;
        if (uubVar == null) {
            return false;
        }
        if (this.a1) {
            return true;
        }
        if (this.x != null && this.i0 != 0.0f) {
            return true;
        }
        fm8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (currentPeerView.s0(currentPeerView, ((f - this.w.getX()) - this.r0.getX()) - currentPeerView.getX(), ((f2 - this.w.getY()) - this.r0.getY()) - currentPeerView.getY(), z)) {
                return true;
            }
            if (currentPeerView.Z1) {
                return false;
            }
        }
        if (z) {
            return false;
        }
        if (currentPeerView != null && (yk8Var2 = currentPeerView.F1) != null && yk8Var2.getVisibility() == 0) {
            if (f2 > currentPeerView.F1.getY() + currentPeerView.getY() + this.r0.getY() + this.w.getY()) {
                return true;
            }
        }
        if ((currentPeerView == null || (yk8Var = currentPeerView.F1) == null || !yk8Var.c1()) && this.x1 == null) {
            return an.Z(uubVar, f, f2, currentPeerView);
        }
        return true;
    }

    @Override // si0
    public final boolean w() {
        return this.b && this.s != null;
    }

    public final fm8 x() {
        wub wubVar = this.r0;
        if (wubVar == null) {
            return null;
        }
        return wubVar.getCurrentPeerView();
    }

    public final void z() {
        if (this.q0) {
            an.x1(this.s);
            this.K0 = true;
            this.N0 = false;
            this.Y = 0.0f;
            this.Z = 0.0f;
            U();
            this.S = 0.0f;
            this.R = 0.0f;
            dvb dvbVar = this.w0;
            ImageReceiver imageReceiver = dvbVar.b;
            if (imageReceiver != null) {
                imageReceiver.u0(true, true);
            }
            ImageReceiver imageReceiver2 = dvbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.u0(true, true);
            }
            dvbVar.c = null;
            dvbVar.b = null;
            vub vubVar = this.w;
            if (vubVar != null) {
                vubVar.a(true);
            }
            this.M0.e();
            s50 s50Var = this.J0;
            if (s50Var != null) {
                s50Var.m();
            }
            M();
            if (this.b) {
                an.F2(this.s);
            } else {
                this.n.removeView(this.s);
            }
            this.s = null;
            q();
            this.q0 = false;
            this.d = false;
            l();
            pl8 pl8Var = this.r1;
            if (pl8Var != null) {
                pl8Var.run();
                this.r1 = null;
            }
        }
    }

    @Override // si0
    public final void b(boolean z) {
    }

    @Override // si0
    public final void m(Runnable runnable) {
    }
}
