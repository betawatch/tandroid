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
import org.telegram.ui.l;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class lmb implements ax7, zh0 {
    public static boolean A1;
    public static TL_stories.StoryItem C1;
    public static boolean D1;
    public static boolean G1;
    public boolean A0;
    public final ArrayList B0;
    public ry C0;
    public kmb D0;
    public wg6 E0;
    public dmb F0;
    public SurfaceView G0;
    public xg6 H0;
    public boolean I;
    public Uri I0;
    public ValueAnimator J;
    public d50 J0;
    public ValueAnimator K;
    public boolean K0;
    public ValueAnimator L;
    public boolean L0;
    public long M;
    public final cp M0;
    public int N;
    public boolean N0;
    public float O;
    public boolean O0;
    public float P;
    public final ArrayList P0;
    public cgb Q;
    public boolean Q0;
    public float R;
    public pfb R0;
    public float S;
    public int S0;
    public float T;
    public flc T0;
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
    public final dg8 e1;
    public final e f;
    public float f0;
    public boolean f1;
    public boolean g0;
    public rgb g1;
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
    public vib q1;
    public WindowManager.LayoutParams r;
    public bmb r0;
    public dg8 r1;
    public zlb s;
    public boolean s1;
    public int t0;
    public float t1;
    public boolean u0;
    public boolean u1;
    public float v0;
    public boolean v1;
    public amb w;
    public final imb w0;
    public long w1;
    public dea x;
    public hmb x0;
    public mo9 x1;
    public boolean y;
    public Dialog y0;
    public ValueAnimator y1;
    public zh0 z0;
    public boolean z1;
    public static final ArrayList B1 = new ArrayList();
    public static float E1 = 1.0f;
    public static boolean F1 = true;
    public static final LongSparseArray H1 = new LongSparseArray();
    public boolean a = apa.W;
    public boolean b = true;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public final y73 H = new y73();
    public final RectF X = new RectF();
    public final float[] s0 = new float[2];

    public lmb(e eVar) {
        imb imbVar = new imb();
        imbVar.k = 1.0f;
        this.w0 = imbVar;
        this.B0 = new ArrayList();
        this.K0 = true;
        this.M0 = new cp((int[]) null);
        this.P0 = new ArrayList();
        this.c1 = false;
        this.e1 = new dg8(this, (byte) 4);
        this.h1 = new LongSparseIntArray();
        new Paint(1);
        this.f = eVar;
    }

    public static boolean B(dc7 dc7Var) {
        if (C1 != null) {
            return (dc7Var.D == 23 || dc7Var.n5()) && !D1 && C1.messageId == dc7Var.j1() && C1.messageType != 3;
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
        tg8 currentPeerView;
        int selectedPosition;
        this.d = true;
        imb imbVar = this.w0;
        ImageReceiver imageReceiver = imbVar.b;
        if (imageReceiver != null) {
            imageReceiver.t0(true, true);
        }
        ImageReceiver imageReceiver2 = imbVar.c;
        if (imageReceiver2 != null) {
            imageReceiver2.setAlpha(1.0f);
            imbVar.c.t0(true, true);
        }
        if (this.R0 != null && (currentPeerView = this.r0.getCurrentPeerView()) != null && (selectedPosition = currentPeerView.getSelectedPosition()) >= 0 && selectedPosition < this.R0.i.size()) {
            this.X0 = ((dc7) this.R0.i.get(selectedPosition)).j1();
        }
        if (this.x0 != null) {
            long currentDialogId = this.r0.getCurrentDialogId();
            int i = this.X0;
            if (this.R0 instanceof rfb) {
                tg8 currentPeerView2 = this.r0.getCurrentPeerView();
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
            this.x0.s(currentDialogId, i, new dg8(this, (byte) 5));
        }
    }

    public final void D(boolean z) {
        Activity X = nm.X(this.f.getContext());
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

    public final void E(int i, Context context, TL_stories.StoryItem storyItem, fgb fgbVar) {
        if (storyItem != null) {
            this.h = i;
            if (storyItem.dialogId <= 0 || mk7.w1(i).b2(Long.valueOf(storyItem.dialogId)) != null) {
                if (storyItem.dialogId >= 0 || mk7.w1(this.h).O0(Long.valueOf(-storyItem.dialogId)) != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem.dialogId));
                    F(i, context, storyItem, arrayList, 0, null, null, fgbVar, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F(int i, Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i2, pfb pfbVar, flc flcVar, hmb hmbVar, boolean z) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        boolean G12 = nm.G1(context);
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
        kmb kmbVar = this.D0;
        if (kmbVar != null) {
            kmbVar.setSpeed(1.0f);
        }
        Object[] objArr = 0;
        boolean z2 = (nm.S1() || this.u1) ? false : true;
        this.b = z2;
        this.a = apa.W && z2;
        this.X0 = storyItem == null ? 0 : storyItem.messageId;
        this.Q0 = storyItem != null && pfbVar == null && flcVar == null;
        this.V0 = false;
        if (storyItem != null) {
            this.W0 = storyItem;
            C1 = storyItem;
        }
        this.R0 = pfbVar;
        this.T0 = flcVar;
        this.x0 = hmbVar;
        this.U0 = z;
        this.h = i;
        this.a0 = 0.0f;
        this.b0 = 0.0f;
        bmb bmbVar = this.r0;
        if (bmbVar != null) {
            bmbVar.setHorizontalProgressToDismiss(0.0f);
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
        nm.r(this.e1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.r = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        layoutParams.softInputMode = 16;
        nm.m(layoutParams);
        this.r.flags = -2147417728;
        this.K0 = false;
        this.f1 = false;
        e R = LaunchActivity.R();
        if (this.s == null) {
            this.m0 = new GestureDetector(new vlb(this));
            this.s = new zlb(this, context, R);
        }
        if (this.w == null) {
            this.w = new amb(this, context);
            bmb bmbVar2 = new bmb(this, this.h, context, this, this.H);
            this.r0 = bmbVar2;
            bmbVar2.setDelegate(new cmb(this, pfbVar, arrayList, context));
            this.w.addView(this.r0, euh.e(-1, -1, 1));
            this.C0 = new ry(context);
            if (this.a) {
                SurfaceView surfaceView = new SurfaceView(context);
                this.G0 = surfaceView;
                surfaceView.setZOrderMediaOverlay(false);
                this.G0.setZOrderOnTop(false);
                this.C0.addView(this.G0);
            } else {
                dmb dmbVar = new dmb(this, context);
                this.F0 = dmbVar;
                this.C0.addView(dmbVar);
            }
            xg6 xg6Var = new xg6(context, this.h);
            this.H0 = xg6Var;
            xg6Var.setVisibility(8);
            this.C0.addView(this.H0);
            rgb rgbVar = new rgb(context);
            Paint paint = new Paint(1);
            rgbVar.a = paint;
            rgbVar.c = new oca((Object) rgbVar, (byte) 10);
            rgbVar.d = new sn(rgbVar);
            rgbVar.e = new sn(rgbVar);
            paint.setColor(-1);
            this.g1 = rgbVar;
            this.w.addView(rgbVar, euh.d(-1, -1.0f, 0, 4.0f, 0.0f, 4.0f, 0.0f));
        }
        xg6 xg6Var2 = this.H0;
        if (xg6Var2 != null) {
            xg6Var2.setAccount(this.h);
        }
        nm.F2(this.C0);
        this.s.addView(this.C0);
        SurfaceView surfaceView2 = this.G0;
        byte b = 4;
        if (surfaceView2 != null) {
            surfaceView2.setVisibility(4);
        }
        nm.F2(this.w);
        this.s.addView(this.w);
        this.s.setClipChildren(false);
        if (this.Q0) {
            W();
        }
        bmb bmbVar3 = this.r0;
        if (pfbVar != null) {
            bmbVar3.D(this.h, pfbVar.d, pfbVar.h());
        } else {
            int i3 = this.h;
            bmbVar3.E0 = arrayList;
            bmbVar3.C0 = i3;
            bmbVar3.setAdapter(null);
            bmbVar3.setAdapter(bmbVar3.D0);
            bmbVar3.setCurrentItem(i2);
            bmbVar3.G0 = true;
        }
        this.n = (WindowManager) context.getSystemService("window");
        if (R == null || R.getLayoutContainer() == null || R.isSupportEdgeToEdge()) {
            this.b = false;
        }
        this.c = this.b && R != null && R.isSupportEdgeToEdge();
        amb ambVar = this.w;
        tlb tlbVar = new tlb((Object) this, (byte) (objArr == true ? 1 : 0));
        WeakHashMap weakHashMap = cif.a;
        uhf.i(ambVar, tlbVar);
        boolean z3 = this.b;
        zlb zlbVar = this.s;
        if (z3) {
            nm.F2(zlbVar);
            this.s.setTag(R.id.sheet_attached_to_fragment_tag, new Object());
            R.getLayoutContainer().addView(this.s);
            if (!this.c) {
                nm.a3(R.getParentActivity(), R.getClassGuid());
            }
        } else {
            zlbVar.setFocusable(false);
            this.w.setFocusable(false);
            this.w.setSystemUiVisibility(1792);
            nm.x3(this.n, this.s, this.r);
            this.n.addView(this.s, this.r);
            if (Build.VERSION.SDK_INT >= 33 && (findOnBackInvokedDispatcher = this.s.findOnBackInvokedDispatcher()) != null) {
                findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new gq(this, b));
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
            nm.x1(R.getFragmentView());
        }
    }

    public final void G(Context context, int i, pfb pfbVar, fgb fgbVar) {
        this.h = t9f.w0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(pfbVar.d));
        this.S0 = i;
        K(context, null, arrayList, 0, pfbVar, null, fgbVar, false);
    }

    public final void H(Context context, long j, hmb hmbVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        this.h = t9f.w0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j));
        xfb S1 = mk7.w1(this.h).S1();
        int i = S1.a;
        flc x = S1.x(j);
        if (x != null) {
            int i2 = 0;
            while (true) {
                int size = x.stories.size();
                arrayList = x.stories;
                if (i2 >= size) {
                    break;
                }
                if (mgb.w(i, arrayList.get(i2))) {
                    x.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (arrayList.isEmpty() && !S1.K(j)) {
                S1.g.remove(x);
                S1.h.remove(x);
                ex7.f(i).k(ex7.E5, new Object[0]);
            }
        }
        K(context, null, arrayList2, 0, null, null, hmbVar, false);
    }

    public final void I(Context context, flc flcVar, v87 v87Var) {
        ArrayList<TL_stories.StoryItem> arrayList;
        if (flcVar == null || (arrayList = flcVar.stories) == null || arrayList.isEmpty()) {
            this.B0.clear();
            return;
        }
        this.h = t9f.w0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(gj3.n(flcVar.peer)));
        K(context, flcVar.stories.get(0), arrayList2, 0, null, flcVar, v87Var, false);
    }

    public final void J(Context context, TL_stories.StoryItem storyItem, fgb fgbVar) {
        E(t9f.w0, context, storyItem, fgbVar);
    }

    public final void K(Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i, pfb pfbVar, flc flcVar, hmb hmbVar, boolean z) {
        F(t9f.w0, context, storyItem, arrayList, i, pfbVar, flcVar, hmbVar, z);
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
        kmb kmbVar = this.D0;
        if (kmbVar != null) {
            kmbVar.release(null);
            this.D0 = null;
        }
        xg6 xg6Var = this.H0;
        if (xg6Var != null) {
            xg6Var.e(0L, null);
        }
        wg6 wg6Var = this.E0;
        if (wg6Var != null && !ah6.a(wg6Var)) {
            wg6 wg6Var2 = this.E0;
            if (wg6Var2.n) {
                wg6Var2.d();
            } else {
                wg6Var2.h();
            }
        }
        this.E0 = null;
        ah6 ah6Var = ah6.H;
        if (ah6Var != null && ah6Var.c == this) {
            ah6Var.c = null;
            yg6 yg6Var = ah6Var.w;
            LaunchActivity launchActivity = ah6Var.x;
            if (launchActivity != null) {
                if (launchActivity != null) {
                    launchActivity.d1.remove(yg6Var);
                }
                ah6Var.x = null;
            }
            po8 po8Var = ah6Var.a;
            if (po8Var != null && po8Var.f()) {
                po8 po8Var2 = ah6Var.a;
                if (po8Var2.c == 0) {
                    ah6Var.a = null;
                    ah6Var.c(null);
                    po8Var2.h();
                }
            }
        }
        int i = 0;
        while (true) {
            arrayList = this.P0;
            if (i >= arrayList.size()) {
                break;
            }
            ((kmb) arrayList.get(i)).release(null);
            i++;
        }
        arrayList.clear();
        sp6 sp6Var = mk7.w1(this.h).S1().m;
        for (int i2 = 0; i2 < sp6Var.m(); i2++) {
            ((ckf) sp6Var.n(i2)).b(false);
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
            oca ocaVar = this.g1.c;
            nm.r(ocaVar);
            ocaVar.run();
        }
        U();
    }

    public final void P(boolean z) {
        tg8 currentPeerView;
        tg8 currentPeerView2;
        sg8 sg8Var;
        kmb kmbVar;
        d50 d50Var;
        if (this.d1 != z) {
            this.d1 = z;
            if (z && !this.i1 && (currentPeerView2 = this.r0.getCurrentPeerView()) != null && (sg8Var = currentPeerView2.s1) != null && !sg8Var.f && sg8Var.b == null) {
                if (!this.o0 && !this.n0 && (d50Var = this.J0) != null && ((kmb) d50Var.c) != null) {
                    currentPeerView2.G0.invalidate();
                    oy0.e.a();
                }
                d50 d50Var2 = this.J0;
                if (d50Var2 != null && (kmbVar = (kmb) d50Var2.c) != null && !this.o0) {
                    kmbVar.setSeeking(true);
                }
                this.o0 = true;
            }
            U();
            bmb bmbVar = this.r0;
            if (bmbVar == null || (currentPeerView = bmbVar.getCurrentPeerView()) == null) {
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
            this.A0 = nm.Q0(launchActivity.getWindow());
        }
        if (this.A0) {
            nm.m3(launchActivity, !z);
        }
    }

    public final void R() {
        r87 r87Var;
        ox3 editField;
        tg8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView == null || currentPeerView.F1 == null || (((r87Var = currentPeerView.F2) != null && r87Var.getVisibility() == 0) || (editField = currentPeerView.F1.getEditField()) == null)) {
            j();
            return;
        }
        editField.requestFocus();
        nm.J3(editField);
        nm.i3(new dg8(this, (byte) 6), 200L);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S() {
        e eVar;
        Activity X;
        d50 d50Var;
        if (this.E0 == null || (eVar = this.f) == null || this.H0 == null || (X = nm.X(eVar.getContext())) == null) {
            return;
        }
        wg6 wg6Var = this.E0;
        Bitmap bitmap = this.H0.getBitmap();
        ah6 ah6Var = ah6.H;
        if (ah6Var == null) {
            ah6Var = new ah6();
            ah6.H = ah6Var;
        }
        po8 po8Var = ah6Var.a;
        if (po8Var != null && po8Var.f()) {
            po8 po8Var2 = ah6Var.a;
            if (po8Var2.c != 0) {
                if (ah6Var.b != wg6Var) {
                    po8Var2.b();
                }
                this.E0 = null;
                d50Var = this.J0;
                if (d50Var != null) {
                    d50Var.b = null;
                }
                this.H0.e(0L, null);
                o(true);
            }
        }
        ah6Var.c = this;
        ah6Var.c(wg6Var);
        po8 po8Var3 = ah6Var.a;
        if (po8Var3 == null || !po8Var3.f()) {
            ah6Var.a = xe3.b().h(ah6Var);
        }
        qo8 i = ah6Var.a.i(X, bitmap, true);
        if (i != null) {
            if (wg6Var instanceof m0a) {
                ch6 ch6Var = new ch6(i);
                ah6Var.f = ch6Var;
                ((m0a) wg6Var).L(ch6Var);
            } else {
                ah6Var.e = new no8(i);
                ah6Var.f().a = ah6Var.e;
                ((g0a) wg6Var).L(ah6Var.f());
            }
            wg6Var.F(1.0f);
            String str = "floating, call " + wg6Var.j();
            if (z21.a) {
                ug4.b("live story pip: ".concat(str));
            }
            this.E0 = null;
            d50Var = this.J0;
            if (d50Var != null) {
            }
            this.H0.e(0L, null);
            o(true);
        }
    }

    public final void T() {
        boolean z = G1;
        G1 = !z;
        kmb kmbVar = this.D0;
        int i = 0;
        if (kmbVar != null) {
            kmbVar.setAudioEnabled(z, false);
        }
        while (true) {
            ArrayList arrayList = this.P0;
            if (i >= arrayList.size()) {
                break;
            }
            ((kmb) arrayList.get(i)).setAudioEnabled(!G1, true);
            i++;
        }
        tg8 currentPeerView = this.r0.getCurrentPeerView();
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
        if (l.u().Z) {
            A = true;
        }
        this.r0.setPaused(A);
        kmb kmbVar = this.D0;
        if (kmbVar != null) {
            if (A) {
                kmbVar.pause();
            } else {
                kmbVar.play(E1);
            }
        }
        this.r0.H0 = (this.y || this.K0 || this.L0 || this.d1 || this.i1 || this.i0 != 0.0f || this.m1) ? false : true;
    }

    public final void V() {
        float l = Utilities.l(Math.abs(Math.max(this.b0, this.a0) / nm.M(80.0f)));
        if (this.Z != l) {
            this.Z = l;
            l();
            tg8 currentPeerView = this.r0.getCurrentPeerView();
            if (currentPeerView != null && currentPeerView.b2) {
                currentPeerView.invalidate();
            }
            wg6 wg6Var = this.E0;
            if (wg6Var != null) {
                wg6Var.F((1.0f - this.Z) * this.Y);
            }
        }
        zlb zlbVar = this.s;
        if (zlbVar != null) {
            zlbVar.invalidate();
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
        pfb pfbVar;
        long j;
        int i2;
        if (this.x0 == null) {
            this.Y0 = false;
            this.S = 0.0f;
            this.R = 0.0f;
            return;
        }
        imb imbVar = this.w0;
        ImageReceiver imageReceiver = imbVar.b;
        if (imageReceiver != null) {
            imageReceiver.t0(true, true);
        }
        ImageReceiver imageReceiver2 = imbVar.c;
        if (imageReceiver2 != null) {
            imageReceiver2.setAlpha(1.0f);
            imbVar.c.t0(true, true);
        }
        tg8 currentPeerView = this.r0.getCurrentPeerView();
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
                        pfbVar = this.R0;
                        if (!(pfbVar instanceof kfb) && storyItem != null) {
                            currentDialogId = storyItem.dialogId;
                            i = storyItem.messageId;
                        } else if (!(pfbVar instanceof rfb) && storyItem != null) {
                            currentDialogId = storyItem.dialogId;
                            i = storyItem.id;
                        } else if (pfbVar != null) {
                            i = this.S0;
                        }
                        j = currentDialogId;
                        i2 = i;
                        imbVar.a = null;
                        imbVar.m = null;
                        imbVar.b = null;
                        imbVar.c = null;
                        imbVar.e = null;
                        imbVar.f = null;
                        imbVar.g = null;
                        imbVar.d = null;
                        imbVar.l = null;
                        imbVar.h = 0.0f;
                        imbVar.i = 0.0f;
                        imbVar.o = 0;
                        imbVar.j = null;
                        imbVar.k = 1.0f;
                        if (!this.x0.h(j, this.X0, i2, storyItem == null ? -1 : storyItem.messageType, imbVar)) {
                            this.Y0 = false;
                            this.S = 0.0f;
                            this.R = 0.0f;
                            return;
                        }
                        imbVar.o = i2;
                        View view = imbVar.a;
                        if (view == null) {
                            this.Y0 = false;
                            this.S = 0.0f;
                            this.R = 0.0f;
                            return;
                        }
                        int[] iArr = new int[2];
                        view.getLocationOnScreen(iArr);
                        View view2 = imbVar.a;
                        if (view2 instanceof pd2) {
                            iArr[1] = view2.getPaddingTop() + iArr[1];
                        }
                        float f = iArr[0];
                        this.O = f;
                        this.P = iArr[1];
                        KeyEvent.Callback callback = imbVar.a;
                        if (callback instanceof cgb) {
                            this.Q = (cgb) callback;
                        } else {
                            this.Q = null;
                        }
                        this.Y0 = false;
                        ImageReceiver imageReceiver3 = imbVar.b;
                        if (imageReceiver3 != null) {
                            this.R = imageReceiver3.q() + f;
                            this.S = imbVar.b.r() + iArr[1];
                            ImageReceiver imageReceiver4 = imbVar.b;
                            float f2 = imageReceiver4.Q0;
                            this.V = f2;
                            this.W = imageReceiver4.R0;
                            jgb jgbVar = imbVar.m;
                            if (jgbVar != null) {
                                this.V = jgbVar.b() * f2;
                                this.W = imbVar.m.b() * this.W;
                            }
                            if (imbVar.a.getParent() instanceof View) {
                                View view3 = (View) imbVar.a.getParent();
                                this.R = (view3.getScaleX() * imbVar.b.q()) + iArr[0];
                                this.S = (view3.getScaleY() * imbVar.b.r()) + iArr[1];
                                this.V = view3.getScaleX() * this.V;
                                this.W = view3.getScaleY() * this.W;
                            }
                            this.Y0 = true;
                        } else {
                            ImageReceiver imageReceiver5 = imbVar.c;
                            if (imageReceiver5 != null) {
                                this.R = imageReceiver5.q() + f;
                                this.S = imbVar.c.r() + iArr[1];
                                ImageReceiver imageReceiver6 = imbVar.c;
                                this.V = imageReceiver6.Q0;
                                this.W = imageReceiver6.R0;
                                this.Z0 = imageReceiver6.a1;
                            }
                        }
                        imbVar.g.getLocationOnScreen(iArr);
                        float f3 = imbVar.h;
                        if (f3 == 0.0f && imbVar.i == 0.0f) {
                            this.T = 0.0f;
                            this.U = 0.0f;
                            return;
                        } else {
                            float f4 = iArr[1];
                            this.T = f3 + f4;
                            this.U = f4 + imbVar.i;
                            return;
                        }
                    }
                }
                storyItem = null;
                if (storyItem == null) {
                    storyItem = this.W0;
                }
                long currentDialogId2 = this.r0.getCurrentDialogId();
                pfbVar = this.R0;
                if (!(pfbVar instanceof kfb)) {
                }
                if (!(pfbVar instanceof rfb)) {
                }
                if (pfbVar != null) {
                }
                j = currentDialogId2;
                i2 = i;
                imbVar.a = null;
                imbVar.m = null;
                imbVar.b = null;
                imbVar.c = null;
                imbVar.e = null;
                imbVar.f = null;
                imbVar.g = null;
                imbVar.d = null;
                imbVar.l = null;
                imbVar.h = 0.0f;
                imbVar.i = 0.0f;
                imbVar.o = 0;
                imbVar.j = null;
                imbVar.k = 1.0f;
                if (!this.x0.h(j, this.X0, i2, storyItem == null ? -1 : storyItem.messageType, imbVar)) {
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
        pfbVar = this.R0;
        if (!(pfbVar instanceof kfb)) {
        }
        if (!(pfbVar instanceof rfb)) {
        }
        if (pfbVar != null) {
        }
        j = currentDialogId22;
        i2 = i;
        imbVar.a = null;
        imbVar.m = null;
        imbVar.b = null;
        imbVar.c = null;
        imbVar.e = null;
        imbVar.f = null;
        imbVar.g = null;
        imbVar.d = null;
        imbVar.l = null;
        imbVar.h = 0.0f;
        imbVar.i = 0.0f;
        imbVar.o = 0;
        imbVar.j = null;
        imbVar.k = 1.0f;
        if (!this.x0.h(j, this.X0, i2, storyItem == null ? -1 : storyItem.messageType, imbVar)) {
        }
    }

    @Override // zh0, uz0
    public final void a(boolean z) {
        o(true);
    }

    public final void c(boolean z) {
        boolean z2 = z21.a;
        boolean z3 = !this.q0 || z;
        if (this.e != z3) {
            this.e = z3;
            SurfaceView surfaceView = this.G0;
            if (surfaceView != null) {
                surfaceView.setSecure(!z3);
            }
            xg6 xg6Var = this.H0;
            if (xg6Var != null) {
                xg6Var.setSecure(!z3);
            }
            if (this.b) {
                e eVar = this.f;
                if (eVar.getParentActivity() != null) {
                    if (z3) {
                        eVar.getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                        nm.j2();
                        return;
                    } else {
                        eVar.getParentActivity().getWindow().addFlags(TLObject.FLAG_13);
                        nm.j2();
                        return;
                    }
                }
                return;
            }
            WindowManager.LayoutParams layoutParams = this.r;
            if (z3) {
                layoutParams.flags &= -8193;
                nm.j2();
            } else {
                layoutParams.flags |= TLObject.FLAG_13;
                nm.j2();
            }
            try {
                this.n.updateViewLayout(this.s, this.r);
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override // zh0
    public final View d() {
        return this.s;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = 0;
        if (i == ex7.G5) {
            if (this.R0 == ((pfb) objArr[0])) {
                x();
                bmb bmbVar = this.r0;
                pfb pfbVar = this.R0;
                bmbVar.D(this.h, pfbVar.d, pfbVar.h());
                dea deaVar = this.x;
                if (deaVar != null) {
                    TL_stories.StoryItem selectedStory = deaVar.getSelectedStory();
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (i3 < this.R0.i.size()) {
                        if (selectedStory != null && selectedStory.id == ((dc7) this.R0.i.get(i3)).l.id) {
                            i4 = i3;
                        }
                        arrayList.add(((dc7) this.R0.i.get(i3)).l);
                        i3++;
                    }
                    this.x.b(i4, this.R0.d, arrayList);
                    return;
                }
                return;
            }
            return;
        }
        if (i == ex7.E5) {
            hmb hmbVar = this.x0;
            if (hmbVar instanceof fgb) {
                fgb fgbVar = (fgb) hmbVar;
                if (!fgbVar.r || fgbVar.n) {
                    return;
                }
                xfb S1 = mk7.w1(this.h).S1();
                ArrayList arrayList2 = fgbVar.f ? S1.h : S1.g;
                ArrayList<Long> dialogIds = this.r0.getDialogIds();
                boolean z = false;
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    long n = gj3.n(((flc) arrayList2.get(i5)).peer);
                    if ((!fgbVar.h || S1.K(n)) && !dialogIds.contains(Long.valueOf(n))) {
                        dialogIds.add(Long.valueOf(n));
                        z = true;
                    }
                }
                if (z) {
                    this.r0.getAdapter().g();
                }
            }
            dea deaVar2 = this.x;
            if (deaVar2 != null) {
                ArrayList arrayList3 = deaVar2.h.K;
                while (i3 < arrayList3.size()) {
                    ((dda) arrayList3.get(i3)).b();
                    i3++;
                }
                return;
            }
            return;
        }
        int i6 = ex7.e1;
        if (i != i6 && i != ex7.f1) {
            if (i == ex7.F5) {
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
        kmb kmbVar = this.D0;
        if (kmbVar == null) {
            this.w1 = 0L;
            return;
        }
        this.w1 = kmbVar.currentPosition;
        this.D0.release(null);
        this.D0 = null;
    }

    @Override // zh0, android.content.DialogInterface
    public final void dismiss() {
        o(true);
    }

    @Override // zh0, uz0
    public final int e(int i) {
        return so2.f((((1.0f - this.Z) * 0.5f) + 0.5f) * this.Y, i, -16777216);
    }

    @Override // zh0
    public final boolean f() {
        return false;
    }

    @Override // zh0
    public final void g(int i) {
        if (this.t0 != i) {
            this.t0 = i;
            this.r0.setKeyboardHeight(i);
            this.r0.requestLayout();
            dea deaVar = this.x;
            if (deaVar != null) {
                deaVar.setKeyboardHeight(i);
            }
        }
    }

    @Override // zh0
    public final boolean h() {
        return this.N0;
    }

    @Override // zh0
    public final v41 i() {
        return null;
    }

    public final void j() {
        if (this.L == null) {
            this.n0 = false;
            this.p0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d0, 0.0f);
            this.L = ofFloat;
            ofFloat.addUpdateListener(new slb(this, (byte) 2));
            this.L.addListener(new ulb(this, (byte) 1));
            this.L.setDuration(250L);
            this.L.setInterpolator(ib.w);
            this.L.start();
        }
    }

    public final void k(boolean z) {
        if (this.y1 == null) {
            if (this.t0 != 0) {
                nm.x1(this.x);
                return;
            }
            if (this.g0 || this.i0 != 0.0f) {
                this.M0.d();
                if (!z) {
                    float f = this.i0;
                    dea deaVar = this.x;
                    float f2 = deaVar.c;
                    if (f == f2) {
                        float f3 = f2 - 1.0f;
                        this.i0 = f3;
                        deaVar.setOffset(f3);
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.i0, z ? this.x.c : 0.0f);
                this.y1 = ofFloat;
                ofFloat.addUpdateListener(new slb(this, (byte) 3));
                this.y1.addListener(new uqa(this, z, (byte) 4));
                ValueAnimator valueAnimator = this.y1;
                if (z) {
                    valueAnimator.setDuration(350L);
                    this.y1.setInterpolator(i63.h);
                } else {
                    valueAnimator.setDuration(350L);
                    this.y1.setInterpolator(i63.f);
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
            dea deaVar = new dea(this, this.w.getContext());
            this.x = deaVar;
            this.w.addView(deaVar, 0);
        }
        tg8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (this.R0 == null) {
                this.x.b(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer(), currentPeerView.getStoryItems());
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.R0.i.size(); i++) {
                arrayList.add(((dc7) this.R0.i.get(i)).l);
            }
            this.x.b(currentPeerView.getListPosition(), this.R0.d, arrayList);
        }
    }

    public final void o(boolean z) {
        nm.x1(this.s);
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
        ofFloat.addUpdateListener(new slb(this, (byte) 0));
        if (z) {
            C();
        } else {
            this.S = 0.0f;
            this.R = 0.0f;
            imb imbVar = this.w0;
            ImageReceiver imageReceiver = imbVar.b;
            if (imageReceiver != null) {
                imageReceiver.t0(true, true);
            }
            ImageReceiver imageReceiver2 = imbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.t0(true, true);
            }
            imbVar.c = null;
            imbVar.b = null;
        }
        nm.i3(new dg8(this, b), 16L);
        if (this.f1) {
            this.f1 = false;
        }
    }

    @Override // zh0
    public final void p() {
        tg8 currentPeerView;
        boolean z = false;
        if (this.i0 == 0.0f) {
            bmb bmbVar = this.r0;
            if (bmbVar != null && (currentPeerView = bmbVar.getCurrentPeerView()) != null) {
                z = currentPeerView.c0();
            }
            if (z) {
                return;
            }
            o(true);
            return;
        }
        dea deaVar = this.x;
        if (deaVar.y > 0) {
            nm.x1(deaVar);
            return;
        }
        wda currentPage = deaVar.getCurrentPage();
        if (currentPage != null) {
            fda fdaVar = currentPage.r;
            nda ndaVar = currentPage.f;
            if (ndaVar != null && ndaVar.a) {
                ndaVar.a();
                return;
            } else if (Math.abs(currentPage.c.getTranslationY() - fdaVar.getPaddingTop()) > nm.M(2.0f)) {
                fdaVar.dispatchTouchEvent(nm.S());
                fdaVar.E0(0);
                return;
            }
        }
        k(false);
    }

    public final void q() {
        tg8 tg8Var;
        bmb bmbVar = this.r0;
        if (bmbVar != null) {
            ArrayList arrayList = bmbVar.T0;
            for (int i = 0; i < bmbVar.getChildCount(); i++) {
                View childAt = bmbVar.getChildAt(i);
                if ((childAt instanceof pgb) && (tg8Var = ((pgb) childAt).a) != null && !tg8Var.y3) {
                    tg8Var.y3 = true;
                    nf8 nf8Var = tg8Var.F1;
                    if (nf8Var != null) {
                        nf8Var.m1();
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                tg8 tg8Var2 = (tg8) arrayList.get(i2);
                if (!tg8Var2.y3) {
                    tg8Var2.y3 = true;
                    nf8 nf8Var2 = tg8Var2.F1;
                    if (nf8Var2 != null) {
                        nf8Var2.m1();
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
        tg8 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            sg8 sg8Var = currentPeerView.s1;
            if (!sg8Var.h() && sg8Var.e) {
                currentPeerView.R0(true);
                return;
            }
        }
        this.g1.onKeyDown(keyEvent.getKeyCode(), keyEvent);
    }

    @Override // zh0
    public final boolean s() {
        return !this.K0;
    }

    @Override // zh0
    public final boolean t(Dialog dialog) {
        try {
            this.y0 = dialog;
            dialog.setOnDismissListener(new jk8(this, (byte) 11));
            dialog.show();
            U();
            return true;
        } catch (Throwable th) {
            ug4.g(th, true);
            this.y0 = null;
            return false;
        }
    }

    public final void u(Runnable runnable) {
        if (runnable != null) {
            this.B0.add(runnable);
        }
    }

    public final boolean v(zlb zlbVar, float f, float f2, boolean z) {
        nf8 nf8Var;
        nf8 nf8Var2;
        if (zlbVar == null) {
            return false;
        }
        if (this.a1) {
            return true;
        }
        if (this.x != null && this.i0 != 0.0f) {
            return true;
        }
        tg8 currentPeerView = this.r0.getCurrentPeerView();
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
        if (currentPeerView != null && (nf8Var2 = currentPeerView.F1) != null && nf8Var2.getVisibility() == 0) {
            if (f2 > currentPeerView.F1.getY() + currentPeerView.getY() + this.r0.getY() + this.w.getY()) {
                return true;
            }
        }
        if ((currentPeerView == null || (nf8Var = currentPeerView.F1) == null || !nf8Var.c1()) && this.x1 == null) {
            return nm.Z(zlbVar, f, f2, currentPeerView);
        }
        return true;
    }

    @Override // zh0
    public final boolean w() {
        return this.b && this.s != null;
    }

    public final tg8 x() {
        bmb bmbVar = this.r0;
        if (bmbVar == null) {
            return null;
        }
        return bmbVar.getCurrentPeerView();
    }

    public final void z() {
        if (this.q0) {
            nm.x1(this.s);
            this.K0 = true;
            this.N0 = false;
            this.Y = 0.0f;
            this.Z = 0.0f;
            U();
            this.S = 0.0f;
            this.R = 0.0f;
            imb imbVar = this.w0;
            ImageReceiver imageReceiver = imbVar.b;
            if (imageReceiver != null) {
                imageReceiver.t0(true, true);
            }
            ImageReceiver imageReceiver2 = imbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.t0(true, true);
            }
            imbVar.c = null;
            imbVar.b = null;
            amb ambVar = this.w;
            if (ambVar != null) {
                ambVar.a(true);
            }
            this.M0.e();
            d50 d50Var = this.J0;
            if (d50Var != null) {
                d50Var.m();
            }
            M();
            if (this.b) {
                nm.F2(this.s);
            } else {
                this.n.removeView(this.s);
            }
            this.s = null;
            q();
            this.q0 = false;
            this.d = false;
            l();
            dg8 dg8Var = this.r1;
            if (dg8Var != null) {
                dg8Var.run();
                this.r1 = null;
            }
        }
    }

    @Override // zh0, uz0
    public final void b(boolean z) {
    }

    @Override // zh0
    public final void m(Runnable runnable) {
    }
}
