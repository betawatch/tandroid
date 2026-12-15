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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class gmb implements kv7, jh0 {
    public static boolean A1;
    public static boolean D1;
    public static boolean x1;
    public static TL_stories.StoryItem z1;
    public fmb A0;
    public ng6 B0;
    public ylb C0;
    public SurfaceView D0;
    public og6 E0;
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
    public dgb N;
    public boolean N0;
    public float O;
    public rfb O0;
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
    public final ke8 b1;
    public float c0;
    public boolean c1;
    public boolean d0;
    public tgb d1;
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
    public u8b n1;
    public wlb o0;
    public ke8 o1;
    public boolean p1;
    public int q0;
    public float q1;
    public WindowManager.LayoutParams r;
    public boolean r0;
    public boolean r1;
    public ulb s;
    public float s0;
    public boolean s1;
    public final dmb t0;
    public long t1;
    public cmb u0;
    public jn9 u1;
    public Dialog v0;
    public ValueAnimator v1;
    public vlb w;
    public jh0 w0;
    public boolean w1;
    public bda x;
    public boolean x0;
    public boolean y;
    public final ArrayList y0;
    public gy z0;
    public static final ArrayList y1 = new ArrayList();
    public static float B1 = 1.0f;
    public static boolean C1 = true;
    public static final LongSparseArray E1 = new LongSparseArray();
    public boolean a = doa.X;
    public boolean b = true;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public final s83 E = new s83();
    public final RectF U = new RectF();
    public final float[] p0 = new float[2];

    public gmb(e eVar) {
        dmb dmbVar = new dmb();
        dmbVar.k = 1.0f;
        this.t0 = dmbVar;
        this.y0 = new ArrayList();
        this.H0 = true;
        this.J0 = new qo((int[]) null);
        this.M0 = new ArrayList();
        this.Z0 = false;
        this.b1 = new ke8(this, (byte) 4);
        this.e1 = new LongSparseIntArray();
        new Paint(1);
        this.f = eVar;
    }

    public static boolean B(xa7 xa7Var) {
        if (z1 != null) {
            return (xa7Var.D == 23 || xa7Var.b5()) && !A1 && z1.messageId == xa7Var.f1() && z1.messageType != 3;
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
        bf8 currentPeerView;
        int selectedPosition;
        this.d = true;
        dmb dmbVar = this.t0;
        ImageReceiver imageReceiver = dmbVar.b;
        if (imageReceiver != null) {
            imageReceiver.v0(true, true);
        }
        ImageReceiver imageReceiver2 = dmbVar.c;
        if (imageReceiver2 != null) {
            imageReceiver2.setAlpha(1.0f);
            dmbVar.c.v0(true, true);
        }
        if (this.O0 != null && (currentPeerView = this.o0.getCurrentPeerView()) != null && (selectedPosition = currentPeerView.getSelectedPosition()) >= 0 && selectedPosition < this.O0.i.size()) {
            this.U0 = ((xa7) this.O0.i.get(selectedPosition)).f1();
        }
        if (this.u0 != null) {
            long currentDialogId = this.o0.getCurrentDialogId();
            int i = this.U0;
            if (this.O0 instanceof tfb) {
                bf8 currentPeerView2 = this.o0.getCurrentPeerView();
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
            this.u0.j0(currentDialogId, i, new ke8(this, (byte) 5));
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

    public final void E(int i, Context context, TL_stories.StoryItem storyItem, ggb ggbVar) {
        if (storyItem != null) {
            this.h = i;
            if (storyItem.dialogId <= 0 || ij7.s1(i).X1(Long.valueOf(storyItem.dialogId)) != null) {
                if (storyItem.dialogId >= 0 || ij7.s1(this.h).M0(Long.valueOf(-storyItem.dialogId)) != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem.dialogId));
                    F(i, context, storyItem, arrayList, 0, null, null, ggbVar, false);
                }
            }
        }
    }

    public final void F(int i, Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i2, rfb rfbVar, TL_stories.PeerStories peerStories, cmb cmbVar, boolean z) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        boolean F1 = bm.F1(context);
        ArrayList arrayList2 = this.y0;
        if (!F1) {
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
        fmb fmbVar = this.A0;
        if (fmbVar != null) {
            fmbVar.setSpeed(1.0f);
        }
        boolean z2 = (bm.R1() || this.r1) ? false : true;
        this.b = z2;
        this.a = doa.X && z2;
        this.U0 = storyItem == null ? 0 : storyItem.messageId;
        this.N0 = storyItem != null && rfbVar == null && peerStories == null;
        this.S0 = false;
        if (storyItem != null) {
            this.T0 = storyItem;
            z1 = storyItem;
        }
        this.O0 = rfbVar;
        this.Q0 = peerStories;
        this.u0 = cmbVar;
        this.R0 = z;
        this.h = i;
        this.X = 0.0f;
        this.Y = 0.0f;
        wlb wlbVar = this.o0;
        if (wlbVar != null) {
            wlbVar.setHorizontalProgressToDismiss(0.0f);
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
        e Q = LaunchActivity.Q();
        if (this.s == null) {
            this.j0 = new GestureDetector(new qlb(this));
            this.s = new ulb(this, context, Q);
        }
        if (this.w == null) {
            this.w = new vlb(this, context);
            wlb wlbVar2 = new wlb(this, this.h, context, this, this.E);
            this.o0 = wlbVar2;
            wlbVar2.setDelegate(new xlb(this, rfbVar, arrayList, context));
            this.w.addView(this.o0, x2f.e(-1, -1, 1));
            this.z0 = new gy(context);
            if (this.a) {
                SurfaceView surfaceView = new SurfaceView(context);
                this.D0 = surfaceView;
                surfaceView.setZOrderMediaOverlay(false);
                this.D0.setZOrderOnTop(false);
                this.z0.addView(this.D0);
            } else {
                ylb ylbVar = new ylb(this, context);
                this.C0 = ylbVar;
                this.z0.addView(ylbVar);
            }
            og6 og6Var = new og6(context, this.h);
            this.E0 = og6Var;
            og6Var.setVisibility(8);
            this.z0.addView(this.E0);
            tgb tgbVar = new tgb(context);
            Paint paint = new Paint(1);
            tgbVar.a = paint;
            tgbVar.c = new xta((Object) tgbVar, (byte) 6);
            tgbVar.d = new gn(tgbVar);
            tgbVar.e = new gn(tgbVar);
            paint.setColor(-1);
            this.d1 = tgbVar;
            this.w.addView(tgbVar, x2f.d(-1, -1.0f, 0, 4.0f, 0.0f, 4.0f, 0.0f));
        }
        og6 og6Var2 = this.E0;
        if (og6Var2 != null) {
            og6Var2.setAccount(this.h);
        }
        bm.E2(this.z0);
        this.s.addView(this.z0);
        SurfaceView surfaceView2 = this.D0;
        byte b = 4;
        if (surfaceView2 != null) {
            surfaceView2.setVisibility(4);
        }
        bm.E2(this.w);
        this.s.addView(this.w);
        this.s.setClipChildren(false);
        if (this.N0) {
            W();
        }
        wlb wlbVar3 = this.o0;
        if (rfbVar != null) {
            wlbVar3.D(this.h, rfbVar.d, rfbVar.h());
        } else {
            int i3 = this.h;
            wlbVar3.B0 = arrayList;
            wlbVar3.z0 = i3;
            wlbVar3.setAdapter(null);
            wlbVar3.setAdapter(wlbVar3.A0);
            wlbVar3.setCurrentItem(i2);
            wlbVar3.D0 = true;
        }
        this.n = (WindowManager) context.getSystemService("window");
        if (Q == null || Q.getLayoutContainer() == null || Q.isSupportEdgeToEdge()) {
            this.b = false;
        }
        this.c = this.b && Q != null && Q.isSupportEdgeToEdge();
        vlb vlbVar = this.w;
        jpa jpaVar = new jpa(this, (byte) 22);
        WeakHashMap weakHashMap = jrc.a;
        brc.i(vlbVar, jpaVar);
        boolean z3 = this.b;
        ulb ulbVar = this.s;
        if (z3) {
            bm.E2(ulbVar);
            this.s.setTag(R.id.sheet_attached_to_fragment_tag, new Object());
            Q.getLayoutContainer().addView(this.s);
            if (!this.c) {
                bm.Y2(Q.getParentActivity(), Q.getClassGuid());
            }
        } else {
            ulbVar.setFocusable(false);
            this.w.setFocusable(false);
            this.w.setSystemUiVisibility(1792);
            bm.v3(this.n, this.s, this.r);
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
        if (Q != null) {
            bm.w1(Q.getFragmentView());
        }
    }

    public final void G(Context context, int i, rfb rfbVar, ggb ggbVar) {
        this.h = wkc.t0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(rfbVar.d));
        this.P0 = i;
        K(context, null, arrayList, 0, rfbVar, null, ggbVar, false);
    }

    public final void H(Context context, long j, cmb cmbVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        this.h = wkc.t0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j));
        yfb O1 = ij7.s1(this.h).O1();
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
                if (ogb.w(i, arrayList.get(i2))) {
                    x.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (arrayList.isEmpty() && !O1.K(j)) {
                O1.g.remove(x);
                O1.h.remove(x);
                ov7.f(i).k(ov7.A5, new Object[0]);
            }
        }
        K(context, null, arrayList2, 0, null, null, cmbVar, false);
    }

    public final void I(Context context, TL_stories.PeerStories peerStories, fv8 fv8Var) {
        ArrayList<TL_stories.StoryItem> arrayList;
        if (peerStories == null || (arrayList = peerStories.stories) == null || arrayList.isEmpty()) {
            this.y0.clear();
            return;
        }
        this.h = wkc.t0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(ri3.n(peerStories.peer)));
        K(context, peerStories.stories.get(0), arrayList2, 0, null, peerStories, fv8Var, false);
    }

    public final void J(Context context, TL_stories.StoryItem storyItem, ggb ggbVar) {
        E(wkc.t0, context, storyItem, ggbVar);
    }

    public final void K(Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i, rfb rfbVar, TL_stories.PeerStories peerStories, cmb cmbVar, boolean z) {
        F(wkc.t0, context, storyItem, arrayList, i, rfbVar, peerStories, cmbVar, z);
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
        fmb fmbVar = this.A0;
        if (fmbVar != null) {
            fmbVar.release(null);
            this.A0 = null;
        }
        og6 og6Var = this.E0;
        if (og6Var != null) {
            og6Var.e(0L, null);
        }
        ng6 ng6Var = this.B0;
        if (ng6Var != null && !rg6.a(ng6Var)) {
            ng6 ng6Var2 = this.B0;
            if (ng6Var2.n) {
                ng6Var2.d();
            } else {
                ng6Var2.h();
            }
        }
        this.B0 = null;
        rg6 rg6Var = rg6.E;
        if (rg6Var != null && rg6Var.c == this) {
            rg6Var.c = null;
            pg6 pg6Var = rg6Var.w;
            LaunchActivity launchActivity = rg6Var.x;
            if (launchActivity != null) {
                if (launchActivity != null) {
                    launchActivity.a1.remove(pg6Var);
                }
                rg6Var.x = null;
            }
            dn8 dn8Var = rg6Var.a;
            if (dn8Var != null && dn8Var.f()) {
                dn8 dn8Var2 = rg6Var.a;
                if (dn8Var2.c == 0) {
                    rg6Var.a = null;
                    rg6Var.b(null);
                    dn8Var2.h();
                }
            }
        }
        int i = 0;
        while (true) {
            arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((fmb) arrayList.get(i)).release(null);
            i++;
        }
        arrayList.clear();
        ro6 ro6Var = ij7.s1(this.h).O1().m;
        for (int i2 = 0; i2 < ro6Var.m(); i2++) {
            ((htc) ro6Var.n(i2)).b(false);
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
            xta xtaVar = this.d1.c;
            bm.r(xtaVar);
            xtaVar.run();
        }
        U();
    }

    public final void P(boolean z) {
        bf8 currentPeerView;
        bf8 currentPeerView2;
        af8 af8Var;
        fmb fmbVar;
        k40 k40Var;
        if (this.a1 != z) {
            this.a1 = z;
            if (z && !this.f1 && (currentPeerView2 = this.o0.getCurrentPeerView()) != null && (af8Var = currentPeerView2.p1) != null && !af8Var.f && af8Var.b == null) {
                if (!this.l0 && !this.k0 && (k40Var = this.G0) != null && ((fmb) k40Var.c) != null) {
                    currentPeerView2.D0.invalidate();
                    gy0.e.a();
                }
                k40 k40Var2 = this.G0;
                if (k40Var2 != null && (fmbVar = (fmb) k40Var2.c) != null && !this.l0) {
                    fmbVar.setSeeking(true);
                }
                this.l0 = true;
            }
            U();
            wlb wlbVar = this.o0;
            if (wlbVar == null || (currentPeerView = wlbVar.getCurrentPeerView()) == null) {
                return;
            }
            currentPeerView.setLongpressed(this.a1);
        }
    }

    public final void Q(boolean z) {
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (!this.b || launchActivity == null) {
            return;
        }
        if (z) {
            this.x0 = bm.P0(launchActivity.getWindow());
        }
        if (this.x0) {
            bm.k3(launchActivity, !z);
        }
    }

    public final void R() {
        ac acVar;
        vw3 editField;
        bf8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView == null || currentPeerView.C1 == null || (((acVar = currentPeerView.C2) != null && acVar.getVisibility() == 0) || (editField = currentPeerView.C1.getEditField()) == null)) {
            i();
            return;
        }
        editField.requestFocus();
        bm.H3(editField);
        bm.g3(new ke8(this, (byte) 6), 200L);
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
        ng6 ng6Var = this.B0;
        Bitmap bitmap = this.E0.getBitmap();
        rg6 rg6Var = rg6.E;
        if (rg6Var == null) {
            rg6Var = new rg6();
            rg6.E = rg6Var;
        }
        dn8 dn8Var = rg6Var.a;
        if (dn8Var != null && dn8Var.f()) {
            dn8 dn8Var2 = rg6Var.a;
            if (dn8Var2.c != 0) {
                if (rg6Var.b != ng6Var) {
                    dn8Var2.b();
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
        rg6Var.c = this;
        rg6Var.b(ng6Var);
        dn8 dn8Var3 = rg6Var.a;
        if (dn8Var3 == null || !dn8Var3.f()) {
            rg6Var.a = bf3.c().k(rg6Var);
        }
        en8 i = rg6Var.a.i(X, bitmap, true);
        if (i != null) {
            if (ng6Var instanceof fz9) {
                tg6 tg6Var = new tg6(i);
                rg6Var.f = tg6Var;
                ((fz9) ng6Var).L(tg6Var);
            } else {
                rg6Var.e = new bn8(i);
                rg6Var.d().a = rg6Var.e;
                ((yy9) ng6Var).L(rg6Var.d());
            }
            ng6Var.F(1.0f);
            String str = "floating, call " + ng6Var.j();
            if (o21.a) {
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
        fmb fmbVar = this.A0;
        int i = 0;
        if (fmbVar != null) {
            fmbVar.setAudioEnabled(z, false);
        }
        while (true) {
            ArrayList arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((fmb) arrayList.get(i)).setAudioEnabled(!D1, true);
            i++;
        }
        bf8 currentPeerView = this.o0.getCurrentPeerView();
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
        fmb fmbVar = this.A0;
        if (fmbVar != null) {
            if (A) {
                fmbVar.pause();
            } else {
                fmbVar.play(B1);
            }
        }
        this.o0.E0 = (this.y || this.H0 || this.I0 || this.a1 || this.f1 || this.f0 != 0.0f || this.j1) ? false : true;
    }

    public final void V() {
        float l = Utilities.l(Math.abs(Math.max(this.Y, this.X) / bm.M(80.0f)));
        if (this.W != l) {
            this.W = l;
            l();
            bf8 currentPeerView = this.o0.getCurrentPeerView();
            if (currentPeerView != null && currentPeerView.Y1) {
                currentPeerView.invalidate();
            }
            ng6 ng6Var = this.B0;
            if (ng6Var != null) {
                ng6Var.F((1.0f - this.W) * this.V);
            }
        }
        ulb ulbVar = this.s;
        if (ulbVar != null) {
            ulbVar.invalidate();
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
        rfb rfbVar;
        long j;
        int i2;
        if (this.u0 == null) {
            this.V0 = false;
            this.P = 0.0f;
            this.O = 0.0f;
            return;
        }
        dmb dmbVar = this.t0;
        ImageReceiver imageReceiver = dmbVar.b;
        if (imageReceiver != null) {
            imageReceiver.v0(true, true);
        }
        ImageReceiver imageReceiver2 = dmbVar.c;
        if (imageReceiver2 != null) {
            imageReceiver2.setAlpha(1.0f);
            dmbVar.c.v0(true, true);
        }
        bf8 currentPeerView = this.o0.getCurrentPeerView();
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
                        rfbVar = this.O0;
                        if (!(rfbVar instanceof mfb) && storyItem != null) {
                            currentDialogId = storyItem.dialogId;
                            i = storyItem.messageId;
                        } else if (!(rfbVar instanceof tfb) && storyItem != null) {
                            currentDialogId = storyItem.dialogId;
                            i = storyItem.id;
                        } else if (rfbVar != null) {
                            i = this.P0;
                        }
                        j = currentDialogId;
                        i2 = i;
                        dmbVar.a = null;
                        dmbVar.m = null;
                        dmbVar.b = null;
                        dmbVar.c = null;
                        dmbVar.e = null;
                        dmbVar.f = null;
                        dmbVar.g = null;
                        dmbVar.d = null;
                        dmbVar.l = null;
                        dmbVar.h = 0.0f;
                        dmbVar.i = 0.0f;
                        dmbVar.o = 0;
                        dmbVar.j = null;
                        dmbVar.k = 1.0f;
                        if (!this.u0.w(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, dmbVar)) {
                            this.V0 = false;
                            this.P = 0.0f;
                            this.O = 0.0f;
                            return;
                        }
                        dmbVar.o = i2;
                        View view = dmbVar.a;
                        if (view == null) {
                            this.V0 = false;
                            this.P = 0.0f;
                            this.O = 0.0f;
                            return;
                        }
                        int[] iArr = new int[2];
                        view.getLocationOnScreen(iArr);
                        View view2 = dmbVar.a;
                        if (view2 instanceof yd2) {
                            iArr[1] = view2.getPaddingTop() + iArr[1];
                        }
                        float f = iArr[0];
                        this.L = f;
                        this.M = iArr[1];
                        KeyEvent.Callback callback = dmbVar.a;
                        if (callback instanceof dgb) {
                            this.N = (dgb) callback;
                        } else {
                            this.N = null;
                        }
                        this.V0 = false;
                        ImageReceiver imageReceiver3 = dmbVar.b;
                        if (imageReceiver3 != null) {
                            this.O = imageReceiver3.r() + f;
                            this.P = dmbVar.b.s() + iArr[1];
                            ImageReceiver imageReceiver4 = dmbVar.b;
                            float f2 = imageReceiver4.N0;
                            this.S = f2;
                            this.T = imageReceiver4.O0;
                            lgb lgbVar = dmbVar.m;
                            if (lgbVar != null) {
                                this.S = lgbVar.b() * f2;
                                this.T = dmbVar.m.b() * this.T;
                            }
                            if (dmbVar.a.getParent() instanceof View) {
                                View view3 = (View) dmbVar.a.getParent();
                                this.O = (view3.getScaleX() * dmbVar.b.r()) + iArr[0];
                                this.P = (view3.getScaleY() * dmbVar.b.s()) + iArr[1];
                                this.S = view3.getScaleX() * this.S;
                                this.T = view3.getScaleY() * this.T;
                            }
                            this.V0 = true;
                        } else {
                            ImageReceiver imageReceiver5 = dmbVar.c;
                            if (imageReceiver5 != null) {
                                this.O = imageReceiver5.r() + f;
                                this.P = dmbVar.c.s() + iArr[1];
                                ImageReceiver imageReceiver6 = dmbVar.c;
                                this.S = imageReceiver6.N0;
                                this.T = imageReceiver6.O0;
                                this.W0 = imageReceiver6.X0;
                            }
                        }
                        dmbVar.g.getLocationOnScreen(iArr);
                        float f3 = dmbVar.h;
                        if (f3 == 0.0f && dmbVar.i == 0.0f) {
                            this.Q = 0.0f;
                            this.R = 0.0f;
                            return;
                        } else {
                            float f4 = iArr[1];
                            this.Q = f3 + f4;
                            this.R = f4 + dmbVar.i;
                            return;
                        }
                    }
                }
                storyItem = null;
                if (storyItem == null) {
                    storyItem = this.T0;
                }
                long currentDialogId2 = this.o0.getCurrentDialogId();
                rfbVar = this.O0;
                if (!(rfbVar instanceof mfb)) {
                }
                if (!(rfbVar instanceof tfb)) {
                }
                if (rfbVar != null) {
                }
                j = currentDialogId2;
                i2 = i;
                dmbVar.a = null;
                dmbVar.m = null;
                dmbVar.b = null;
                dmbVar.c = null;
                dmbVar.e = null;
                dmbVar.f = null;
                dmbVar.g = null;
                dmbVar.d = null;
                dmbVar.l = null;
                dmbVar.h = 0.0f;
                dmbVar.i = 0.0f;
                dmbVar.o = 0;
                dmbVar.j = null;
                dmbVar.k = 1.0f;
                if (!this.u0.w(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, dmbVar)) {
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
        rfbVar = this.O0;
        if (!(rfbVar instanceof mfb)) {
        }
        if (!(rfbVar instanceof tfb)) {
        }
        if (rfbVar != null) {
        }
        j = currentDialogId22;
        i2 = i;
        dmbVar.a = null;
        dmbVar.m = null;
        dmbVar.b = null;
        dmbVar.c = null;
        dmbVar.e = null;
        dmbVar.f = null;
        dmbVar.g = null;
        dmbVar.d = null;
        dmbVar.l = null;
        dmbVar.h = 0.0f;
        dmbVar.i = 0.0f;
        dmbVar.o = 0;
        dmbVar.j = null;
        dmbVar.k = 1.0f;
        if (!this.u0.w(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, dmbVar)) {
        }
    }

    @Override // jh0
    public final void a(boolean z) {
        o(true);
    }

    public final void c(boolean z) {
        boolean z2 = o21.a;
        boolean z3 = !this.n0 || z;
        if (this.e != z3) {
            this.e = z3;
            SurfaceView surfaceView = this.D0;
            if (surfaceView != null) {
                surfaceView.setSecure(!z3);
            }
            og6 og6Var = this.E0;
            if (og6Var != null) {
                og6Var.setSecure(!z3);
            }
            if (this.b) {
                e eVar = this.f;
                if (eVar.getParentActivity() != null) {
                    if (z3) {
                        eVar.getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                        bm.i2();
                        return;
                    } else {
                        eVar.getParentActivity().getWindow().addFlags(TLObject.FLAG_13);
                        bm.i2();
                        return;
                    }
                }
                return;
            }
            WindowManager.LayoutParams layoutParams = this.r;
            if (z3) {
                layoutParams.flags &= -8193;
                bm.i2();
            } else {
                layoutParams.flags |= TLObject.FLAG_13;
                bm.i2();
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

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = 0;
        if (i == ov7.C5) {
            if (this.O0 == ((rfb) objArr[0])) {
                w();
                wlb wlbVar = this.o0;
                rfb rfbVar = this.O0;
                wlbVar.D(this.h, rfbVar.d, rfbVar.h());
                bda bdaVar = this.x;
                if (bdaVar != null) {
                    TL_stories.StoryItem selectedStory = bdaVar.getSelectedStory();
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (i3 < this.O0.i.size()) {
                        if (selectedStory != null && selectedStory.id == ((xa7) this.O0.i.get(i3)).l.id) {
                            i4 = i3;
                        }
                        arrayList.add(((xa7) this.O0.i.get(i3)).l);
                        i3++;
                    }
                    this.x.b(i4, this.O0.d, arrayList);
                    return;
                }
                return;
            }
            return;
        }
        if (i == ov7.A5) {
            cmb cmbVar = this.u0;
            if (cmbVar instanceof ggb) {
                ggb ggbVar = (ggb) cmbVar;
                if (!ggbVar.r || ggbVar.n) {
                    return;
                }
                yfb O1 = ij7.s1(this.h).O1();
                ArrayList arrayList2 = ggbVar.f ? O1.h : O1.g;
                ArrayList<Long> dialogIds = this.o0.getDialogIds();
                boolean z = false;
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    long n = ri3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer);
                    if ((!ggbVar.h || O1.K(n)) && !dialogIds.contains(Long.valueOf(n))) {
                        dialogIds.add(Long.valueOf(n));
                        z = true;
                    }
                }
                if (z) {
                    this.o0.getAdapter().g();
                }
            }
            bda bdaVar2 = this.x;
            if (bdaVar2 != null) {
                ArrayList arrayList3 = bdaVar2.h.H;
                while (i3 < arrayList3.size()) {
                    ((bca) arrayList3.get(i3)).b();
                    i3++;
                }
                return;
            }
            return;
        }
        int i6 = ov7.e1;
        if (i != i6 && i != ov7.f1) {
            if (i == ov7.B5) {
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
            w().W0(false);
            return;
        }
        fmb fmbVar = this.A0;
        if (fmbVar == null) {
            this.t1 = 0L;
            return;
        }
        this.t1 = fmbVar.currentPosition;
        this.A0.release(null);
        this.A0 = null;
    }

    @Override // jh0, android.content.DialogInterface
    public final void dismiss() {
        o(true);
    }

    @Override // jh0
    public final int e(int i) {
        return hp2.f((((1.0f - this.W) * 0.5f) + 0.5f) * this.V, i, -16777216);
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
            bda bdaVar = this.x;
            if (bdaVar != null) {
                bdaVar.setKeyboardHeight(i);
            }
        }
    }

    @Override // jh0
    public final boolean h() {
        return this.K0;
    }

    public final void i() {
        if (this.I == null) {
            this.k0 = false;
            this.m0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, 0.0f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new olb(this, (byte) 2));
            this.I.addListener(new plb(this, (byte) 1));
            this.I.setDuration(250L);
            this.I.setInterpolator(kb.w);
            this.I.start();
        }
    }

    @Override // jh0
    public final m41 j() {
        return null;
    }

    public final void k(boolean z) {
        if (this.v1 == null) {
            if (this.q0 != 0) {
                bm.w1(this.x);
                return;
            }
            if (this.d0 || this.f0 != 0.0f) {
                this.J0.d();
                if (!z) {
                    float f = this.f0;
                    bda bdaVar = this.x;
                    float f2 = bdaVar.c;
                    if (f == f2) {
                        float f3 = f2 - 1.0f;
                        this.f0 = f3;
                        bdaVar.setOffset(f3);
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f0, z ? this.x.c : 0.0f);
                this.v1 = ofFloat;
                ofFloat.addUpdateListener(new olb(this, (byte) 3));
                this.v1.addListener(new eaa((byte) 6, this, z));
                ValueAnimator valueAnimator = this.v1;
                if (z) {
                    valueAnimator.setDuration(350L);
                    this.v1.setInterpolator(f73.h);
                } else {
                    valueAnimator.setDuration(350L);
                    this.v1.setInterpolator(f73.f);
                }
                this.v1.start();
            }
        }
    }

    public final void l() {
        LaunchActivity launchActivity;
        if (!this.b || (launchActivity = LaunchActivity.I1) == null) {
            return;
        }
        launchActivity.H(true, true, true);
    }

    public final void m() {
        if (this.x == null) {
            bda bdaVar = new bda(this, this.w.getContext());
            this.x = bdaVar;
            this.w.addView(bdaVar, 0);
        }
        bf8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (this.O0 == null) {
                this.x.b(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer(), currentPeerView.getStoryItems());
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.O0.i.size(); i++) {
                arrayList.add(((xa7) this.O0.i.get(i)).l);
            }
            this.x.b(currentPeerView.getListPosition(), this.O0.d, arrayList);
        }
    }

    public final void o(boolean z) {
        bm.w1(this.s);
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
        ofFloat.addUpdateListener(new olb(this, (byte) 0));
        if (z) {
            C();
        } else {
            this.P = 0.0f;
            this.O = 0.0f;
            dmb dmbVar = this.t0;
            ImageReceiver imageReceiver = dmbVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = dmbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            dmbVar.c = null;
            dmbVar.b = null;
        }
        bm.g3(new ke8(this, b), 16L);
        if (this.c1) {
            this.c1 = false;
        }
    }

    @Override // jh0
    public final void p() {
        bf8 currentPeerView;
        boolean z = false;
        if (this.f0 == 0.0f) {
            wlb wlbVar = this.o0;
            if (wlbVar != null && (currentPeerView = wlbVar.getCurrentPeerView()) != null) {
                z = currentPeerView.c0();
            }
            if (z) {
                return;
            }
            o(true);
            return;
        }
        bda bdaVar = this.x;
        if (bdaVar.y > 0) {
            bm.w1(bdaVar);
            return;
        }
        uca currentPage = bdaVar.getCurrentPage();
        if (currentPage != null) {
            dca dcaVar = currentPage.r;
            lca lcaVar = currentPage.f;
            if (lcaVar != null && lcaVar.a) {
                lcaVar.a();
                return;
            } else if (Math.abs(currentPage.c.getTranslationY() - dcaVar.getPaddingTop()) > bm.M(2.0f)) {
                dcaVar.dispatchTouchEvent(bm.S());
                dcaVar.D0(0);
                return;
            }
        }
        k(false);
    }

    public final void q() {
        bf8 bf8Var;
        wlb wlbVar = this.o0;
        if (wlbVar != null) {
            ArrayList arrayList = wlbVar.Q0;
            for (int i = 0; i < wlbVar.getChildCount(); i++) {
                View childAt = wlbVar.getChildAt(i);
                if ((childAt instanceof rgb) && (bf8Var = ((rgb) childAt).a) != null && !bf8Var.v3) {
                    bf8Var.v3 = true;
                    ud8 ud8Var = bf8Var.C1;
                    if (ud8Var != null) {
                        ud8Var.f1();
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                bf8 bf8Var2 = (bf8) arrayList.get(i2);
                if (!bf8Var2.v3) {
                    bf8Var2.v3 = true;
                    ud8 ud8Var2 = bf8Var2.C1;
                    if (ud8Var2 != null) {
                        ud8Var2.f1();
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
        bf8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            af8 af8Var = currentPeerView.p1;
            if (!af8Var.h() && af8Var.e) {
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
            dialog.setOnDismissListener(new vi8(this, (byte) 11));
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

    public final boolean v(ulb ulbVar, float f, float f2, boolean z) {
        ud8 ud8Var;
        ud8 ud8Var2;
        if (ulbVar == null) {
            return false;
        }
        if (this.X0) {
            return true;
        }
        if (this.x != null && this.f0 != 0.0f) {
            return true;
        }
        bf8 currentPeerView = this.o0.getCurrentPeerView();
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
        if (currentPeerView != null && (ud8Var2 = currentPeerView.C1) != null && ud8Var2.getVisibility() == 0) {
            if (f2 > currentPeerView.C1.getY() + currentPeerView.getY() + this.o0.getY() + this.w.getY()) {
                return true;
            }
        }
        if ((currentPeerView == null || (ud8Var = currentPeerView.C1) == null || !ud8Var.W0()) && this.u1 == null) {
            return bm.Z(ulbVar, f, f2, currentPeerView);
        }
        return true;
    }

    public final bf8 w() {
        wlb wlbVar = this.o0;
        if (wlbVar == null) {
            return null;
        }
        return wlbVar.getCurrentPeerView();
    }

    @Override // jh0
    public final boolean x() {
        return this.b && this.s != null;
    }

    public final void z() {
        if (this.n0) {
            bm.w1(this.s);
            this.H0 = true;
            this.K0 = false;
            this.V = 0.0f;
            this.W = 0.0f;
            U();
            this.P = 0.0f;
            this.O = 0.0f;
            dmb dmbVar = this.t0;
            ImageReceiver imageReceiver = dmbVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = dmbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            dmbVar.c = null;
            dmbVar.b = null;
            vlb vlbVar = this.w;
            if (vlbVar != null) {
                vlbVar.a(true);
            }
            this.J0.e();
            k40 k40Var = this.G0;
            if (k40Var != null) {
                k40Var.m();
            }
            M();
            if (this.b) {
                bm.E2(this.s);
            } else {
                this.n.removeView(this.s);
            }
            this.s = null;
            q();
            this.n0 = false;
            this.d = false;
            l();
            ke8 ke8Var = this.o1;
            if (ke8Var != null) {
                ke8Var.run();
                this.o1 = null;
            }
        }
    }

    @Override // jh0
    public final void b(boolean z) {
    }

    @Override // jh0
    public final void n(Runnable runnable) {
    }
}
