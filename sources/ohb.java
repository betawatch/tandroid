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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class ohb implements kr7, kg0 {
    public static boolean A1;
    public static boolean D1;
    public static boolean x1;
    public static TL_stories.StoryItem z1;
    public nhb A0;
    public cd6 B0;
    public ghb C0;
    public SurfaceView D0;
    public dd6 E0;
    public boolean F;
    public Uri F0;
    public ValueAnimator G;
    public m30 G0;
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
    public jbb N;
    public boolean N0;
    public float O;
    public xab O0;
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
    public final ga8 b1;
    public float c0;
    public boolean c1;
    public boolean d0;
    public acb d1;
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
    public pbb n1;
    public ehb o0;
    public ga8 o1;
    public boolean p1;
    public int q0;
    public float q1;
    public WindowManager.LayoutParams r;
    public boolean r0;
    public boolean r1;
    public chb s;
    public float s0;
    public boolean s1;
    public final lhb t0;
    public long t1;
    public khb u0;
    public mj9 u1;
    public Dialog v0;
    public ValueAnimator v1;
    public dhb w;
    public kg0 w0;
    public boolean w1;
    public c9a x;
    public boolean x0;
    public boolean y;
    public final ArrayList y0;
    public hx z0;
    public static final ArrayList y1 = new ArrayList();
    public static float B1 = 1.0f;
    public static boolean C1 = true;
    public static final LongSparseArray E1 = new LongSparseArray();
    public boolean a = wja.Y;
    public boolean b = true;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public final d73 E = new d73();
    public final RectF U = new RectF();
    public final float[] p0 = new float[2];

    public ohb(e eVar) {
        lhb lhbVar = new lhb();
        lhbVar.k = 1.0f;
        this.t0 = lhbVar;
        this.y0 = new ArrayList();
        this.H0 = true;
        this.J0 = new on((int[]) null);
        this.M0 = new ArrayList();
        this.Z0 = false;
        this.b1 = new ga8(this, (byte) 4);
        this.e1 = new LongSparseIntArray();
        new Paint(1);
        this.f = eVar;
    }

    public static boolean B(z77 z77Var) {
        if (z1 != null) {
            return (z77Var.D == 23 || z77Var.Y4()) && !A1 && z1.messageId == z77Var.e1() && z1.messageType != 3;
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
        ya8 currentPeerView;
        int selectedPosition;
        this.d = true;
        lhb lhbVar = this.t0;
        ImageReceiver imageReceiver = lhbVar.b;
        if (imageReceiver != null) {
            imageReceiver.v0(true, true);
        }
        ImageReceiver imageReceiver2 = lhbVar.c;
        if (imageReceiver2 != null) {
            imageReceiver2.setAlpha(1.0f);
            lhbVar.c.v0(true, true);
        }
        if (this.O0 != null && (currentPeerView = this.o0.getCurrentPeerView()) != null && (selectedPosition = currentPeerView.getSelectedPosition()) >= 0 && selectedPosition < this.O0.i.size()) {
            this.U0 = ((z77) this.O0.i.get(selectedPosition)).e1();
        }
        if (this.u0 != null) {
            long currentDialogId = this.o0.getCurrentDialogId();
            int i = this.U0;
            if (this.O0 instanceof zab) {
                ya8 currentPeerView2 = this.o0.getCurrentPeerView();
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
            this.u0.C(currentDialogId, i, new ga8(this, (byte) 5));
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

    public final void E(int i, Context context, TL_stories.StoryItem storyItem, mbb mbbVar) {
        if (storyItem != null) {
            this.h = i;
            if (storyItem.dialogId <= 0 || fg7.s1(i).X1(Long.valueOf(storyItem.dialogId)) != null) {
                if (storyItem.dialogId >= 0 || fg7.s1(this.h).M0(Long.valueOf(-storyItem.dialogId)) != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(storyItem.dialogId));
                    F(i, context, storyItem, arrayList, 0, null, null, mbbVar, false);
                }
            }
        }
    }

    public final void F(int i, Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i2, xab xabVar, TL_stories.PeerStories peerStories, khb khbVar, boolean z) {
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
        nhb nhbVar = this.A0;
        if (nhbVar != null) {
            nhbVar.setSpeed(1.0f);
        }
        boolean z2 = (gl.P1() || this.r1) ? false : true;
        this.b = z2;
        this.a = wja.Y && z2;
        this.U0 = storyItem == null ? 0 : storyItem.messageId;
        this.N0 = storyItem != null && xabVar == null && peerStories == null;
        this.S0 = false;
        if (storyItem != null) {
            this.T0 = storyItem;
            z1 = storyItem;
        }
        this.O0 = xabVar;
        this.Q0 = peerStories;
        this.u0 = khbVar;
        this.R0 = z;
        this.h = i;
        this.X = 0.0f;
        this.Y = 0.0f;
        ehb ehbVar = this.o0;
        if (ehbVar != null) {
            ehbVar.setHorizontalProgressToDismiss(0.0f);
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
            this.j0 = new GestureDetector(new ygb(this));
            this.s = new chb(this, context, Q);
        }
        if (this.w == null) {
            this.w = new dhb(this, context);
            ehb ehbVar2 = new ehb(this, this.h, context, this, this.E);
            this.o0 = ehbVar2;
            ehbVar2.setDelegate(new fhb(this, xabVar, arrayList, context));
            this.w.addView(this.o0, vxe.e(-1, -1, 1));
            this.z0 = new hx(context);
            if (this.a) {
                SurfaceView surfaceView = new SurfaceView(context);
                this.D0 = surfaceView;
                surfaceView.setZOrderMediaOverlay(false);
                this.D0.setZOrderOnTop(false);
                this.z0.addView(this.D0);
            } else {
                ghb ghbVar = new ghb(this, context);
                this.C0 = ghbVar;
                this.z0.addView(ghbVar);
            }
            dd6 dd6Var = new dd6(context, this.h);
            this.E0 = dd6Var;
            dd6Var.setVisibility(8);
            this.z0.addView(this.E0);
            acb acbVar = new acb(context);
            Paint paint = new Paint(1);
            acbVar.a = paint;
            acbVar.c = new apa((Object) acbVar, (byte) 8);
            acbVar.d = new lm(acbVar);
            acbVar.e = new lm(acbVar);
            paint.setColor(-1);
            this.d1 = acbVar;
            this.w.addView(acbVar, vxe.d(-1, -1.0f, 0, 4.0f, 0.0f, 4.0f, 0.0f));
        }
        dd6 dd6Var2 = this.E0;
        if (dd6Var2 != null) {
            dd6Var2.setAccount(this.h);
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
        ehb ehbVar3 = this.o0;
        if (xabVar != null) {
            ehbVar3.D(this.h, xabVar.d, xabVar.h());
        } else {
            int i3 = this.h;
            ehbVar3.B0 = arrayList;
            ehbVar3.z0 = i3;
            ehbVar3.setAdapter(null);
            ehbVar3.setAdapter(ehbVar3.A0);
            ehbVar3.setCurrentItem(i2);
            ehbVar3.D0 = true;
        }
        this.n = (WindowManager) context.getSystemService("window");
        if (Q == null || Q.getLayoutContainer() == null || Q.isSupportEdgeToEdge()) {
            this.b = false;
        }
        this.c = this.b && Q != null && Q.isSupportEdgeToEdge();
        dhb dhbVar = this.w;
        ioa ioaVar = new ioa(this, (byte) 21);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(dhbVar, ioaVar);
        boolean z3 = this.b;
        chb chbVar = this.s;
        if (z3) {
            gl.C2(chbVar);
            this.s.setTag(R.id.sheet_attached_to_fragment_tag, new Object());
            Q.getLayoutContainer().addView(this.s);
            if (!this.c) {
                gl.W2(Q.getParentActivity(), Q.getClassGuid());
            }
        } else {
            chbVar.setFocusable(false);
            this.w.setFocusable(false);
            this.w.setSystemUiVisibility(1792);
            gl.t3(this.n, this.s, this.r);
            this.n.addView(this.s, this.r);
            if (Build.VERSION.SDK_INT >= 33 && (findOnBackInvokedDispatcher = this.s.findOnBackInvokedDispatcher()) != null) {
                findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new to(this, b));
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

    public final void G(Context context, int i, xab xabVar, mbb mbbVar) {
        this.h = dgc.t0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(xabVar.d));
        this.P0 = i;
        K(context, null, arrayList, 0, xabVar, null, mbbVar, false);
    }

    public final void H(Context context, long j, khb khbVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        this.h = dgc.t0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j));
        ebb O1 = fg7.s1(this.h).O1();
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
                if (vbb.w(i, arrayList.get(i2))) {
                    x.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (arrayList.isEmpty() && !O1.K(j)) {
                O1.g.remove(x);
                O1.h.remove(x);
                or7.f(i).k(or7.y5, new Object[0]);
            }
        }
        K(context, null, arrayList2, 0, null, null, khbVar, false);
    }

    public final void I(Context context, TL_stories.PeerStories peerStories, li4 li4Var) {
        ArrayList<TL_stories.StoryItem> arrayList;
        if (peerStories == null || (arrayList = peerStories.stories) == null || arrayList.isEmpty()) {
            this.y0.clear();
            return;
        }
        this.h = dgc.t0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(bh3.n(peerStories.peer)));
        K(context, peerStories.stories.get(0), arrayList2, 0, null, peerStories, li4Var, false);
    }

    public final void J(Context context, TL_stories.StoryItem storyItem, mbb mbbVar) {
        E(dgc.t0, context, storyItem, mbbVar);
    }

    public final void K(Context context, TL_stories.StoryItem storyItem, ArrayList arrayList, int i, xab xabVar, TL_stories.PeerStories peerStories, khb khbVar, boolean z) {
        F(dgc.t0, context, storyItem, arrayList, i, xabVar, peerStories, khbVar, z);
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
        nhb nhbVar = this.A0;
        if (nhbVar != null) {
            nhbVar.release(null);
            this.A0 = null;
        }
        dd6 dd6Var = this.E0;
        if (dd6Var != null) {
            dd6Var.e(0L, null);
        }
        cd6 cd6Var = this.B0;
        if (cd6Var != null && !gd6.a(cd6Var)) {
            cd6 cd6Var2 = this.B0;
            if (cd6Var2.n) {
                cd6Var2.d();
            } else {
                cd6Var2.h();
            }
        }
        this.B0 = null;
        gd6 gd6Var = gd6.E;
        if (gd6Var != null && gd6Var.c == this) {
            gd6Var.c = null;
            ed6 ed6Var = gd6Var.w;
            LaunchActivity launchActivity = gd6Var.x;
            if (launchActivity != null) {
                if (launchActivity != null) {
                    launchActivity.a1.remove(ed6Var);
                }
                gd6Var.x = null;
            }
            cj8 cj8Var = gd6Var.a;
            if (cj8Var != null && cj8Var.f()) {
                cj8 cj8Var2 = gd6Var.a;
                if (cj8Var2.c == 0) {
                    gd6Var.a = null;
                    gd6Var.c(null);
                    cj8Var2.h();
                }
            }
        }
        int i = 0;
        while (true) {
            arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((nhb) arrayList.get(i)).release(null);
            i++;
        }
        arrayList.clear();
        fl6 fl6Var = fg7.s1(this.h).O1().m;
        for (int i2 = 0; i2 < fl6Var.m(); i2++) {
            ((ooc) fl6Var.n(i2)).b(false);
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
            apa apaVar = this.d1.c;
            gl.r(apaVar);
            apaVar.run();
        }
        U();
    }

    public final void P(boolean z) {
        ya8 currentPeerView;
        ya8 currentPeerView2;
        xa8 xa8Var;
        nhb nhbVar;
        m30 m30Var;
        if (this.a1 != z) {
            this.a1 = z;
            if (z && !this.f1 && (currentPeerView2 = this.o0.getCurrentPeerView()) != null && (xa8Var = currentPeerView2.E1) != null && !xa8Var.f && xa8Var.b == null) {
                if (!this.l0 && !this.k0 && (m30Var = this.G0) != null && ((nhb) m30Var.c) != null) {
                    currentPeerView2.S0.invalidate();
                    jx0.e.a();
                }
                m30 m30Var2 = this.G0;
                if (m30Var2 != null && (nhbVar = (nhb) m30Var2.c) != null && !this.l0) {
                    nhbVar.setSeeking(true);
                }
                this.l0 = true;
            }
            U();
            ehb ehbVar = this.o0;
            if (ehbVar == null || (currentPeerView = ehbVar.getCurrentPeerView()) == null) {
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
            this.x0 = Build.VERSION.SDK_INT >= 26 ? bzd.a(window.getDecorView().getSystemUiVisibility(), 16) : false;
        }
        if (this.x0) {
            gl.i3(launchActivity, !z);
        }
    }

    public final void R() {
        wb wbVar;
        fv3 editField;
        ya8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView == null || currentPeerView.R1 == null || (((wbVar = currentPeerView.R2) != null && wbVar.getVisibility() == 0) || (editField = currentPeerView.R1.getEditField()) == null)) {
            h();
            return;
        }
        editField.requestFocus();
        gl.F3(editField);
        gl.e3(new ga8(this, (byte) 6), 200L);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S() {
        e eVar;
        Activity X;
        m30 m30Var;
        if (this.B0 == null || (eVar = this.f) == null || this.E0 == null || (X = gl.X(eVar.getContext())) == null) {
            return;
        }
        cd6 cd6Var = this.B0;
        Bitmap bitmap = this.E0.getBitmap();
        gd6 gd6Var = gd6.E;
        if (gd6Var == null) {
            gd6Var = new gd6();
            gd6.E = gd6Var;
        }
        cj8 cj8Var = gd6Var.a;
        if (cj8Var != null && cj8Var.f()) {
            cj8 cj8Var2 = gd6Var.a;
            if (cj8Var2.c != 0) {
                if (gd6Var.b != cd6Var) {
                    cj8Var2.b();
                }
                this.B0 = null;
                m30Var = this.G0;
                if (m30Var != null) {
                    m30Var.b = null;
                }
                this.E0.e(0L, null);
                o(true);
            }
        }
        gd6Var.c = this;
        gd6Var.c(cd6Var);
        cj8 cj8Var3 = gd6Var.a;
        if (cj8Var3 == null || !cj8Var3.f()) {
            gd6Var.a = ld3.b().h(gd6Var);
        }
        dj8 i = gd6Var.a.i(X, bitmap, true);
        if (i != null) {
            if (cd6Var instanceof ev9) {
                id6 id6Var = new id6(i);
                gd6Var.f = id6Var;
                ((ev9) cd6Var).L(id6Var);
            } else {
                gd6Var.e = new zi8(i);
                gd6Var.f().a = gd6Var.e;
                ((xu9) cd6Var).L(gd6Var.f());
            }
            cd6Var.F(1.0f);
            String str = "floating, call " + cd6Var.j();
            if (r11.a) {
                zd4.b("live story pip: ".concat(str));
            }
            this.B0 = null;
            m30Var = this.G0;
            if (m30Var != null) {
            }
            this.E0.e(0L, null);
            o(true);
        }
    }

    public final void T() {
        boolean z = D1;
        D1 = !z;
        nhb nhbVar = this.A0;
        int i = 0;
        if (nhbVar != null) {
            nhbVar.setAudioEnabled(z, false);
        }
        while (true) {
            ArrayList arrayList = this.M0;
            if (i >= arrayList.size()) {
                break;
            }
            ((nhb) arrayList.get(i)).setAudioEnabled(!D1, true);
            i++;
        }
        ya8 currentPeerView = this.o0.getCurrentPeerView();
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
        nhb nhbVar = this.A0;
        if (nhbVar != null) {
            if (A) {
                nhbVar.pause();
            } else {
                nhbVar.play(B1);
            }
        }
        this.o0.E0 = (this.y || this.H0 || this.I0 || this.a1 || this.f1 || this.f0 != 0.0f || this.j1) ? false : true;
    }

    public final void V() {
        float l = Utilities.l(Math.abs(Math.max(this.Y, this.X) / gl.M(80.0f)));
        if (this.W != l) {
            this.W = l;
            l();
            ya8 currentPeerView = this.o0.getCurrentPeerView();
            if (currentPeerView != null && currentPeerView.n2) {
                currentPeerView.invalidate();
            }
            cd6 cd6Var = this.B0;
            if (cd6Var != null) {
                cd6Var.F((1.0f - this.W) * this.V);
            }
        }
        chb chbVar = this.s;
        if (chbVar != null) {
            chbVar.invalidate();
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
        xab xabVar;
        long j;
        int i2;
        if (this.u0 == null) {
            this.V0 = false;
            this.P = 0.0f;
            this.O = 0.0f;
            return;
        }
        lhb lhbVar = this.t0;
        ImageReceiver imageReceiver = lhbVar.b;
        if (imageReceiver != null) {
            imageReceiver.v0(true, true);
        }
        ImageReceiver imageReceiver2 = lhbVar.c;
        if (imageReceiver2 != null) {
            imageReceiver2.setAlpha(1.0f);
            lhbVar.c.v0(true, true);
        }
        ya8 currentPeerView = this.o0.getCurrentPeerView();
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
                        xabVar = this.O0;
                        if (!(xabVar instanceof sab) && storyItem != null) {
                            currentDialogId = storyItem.dialogId;
                            i = storyItem.messageId;
                        } else if (!(xabVar instanceof zab) && storyItem != null) {
                            currentDialogId = storyItem.dialogId;
                            i = storyItem.id;
                        } else if (xabVar != null) {
                            i = this.P0;
                        }
                        j = currentDialogId;
                        i2 = i;
                        lhbVar.a = null;
                        lhbVar.m = null;
                        lhbVar.b = null;
                        lhbVar.c = null;
                        lhbVar.e = null;
                        lhbVar.f = null;
                        lhbVar.g = null;
                        lhbVar.d = null;
                        lhbVar.l = null;
                        lhbVar.h = 0.0f;
                        lhbVar.i = 0.0f;
                        lhbVar.o = 0;
                        lhbVar.j = null;
                        lhbVar.k = 1.0f;
                        if (!this.u0.n(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, lhbVar)) {
                            this.V0 = false;
                            this.P = 0.0f;
                            this.O = 0.0f;
                            return;
                        }
                        lhbVar.o = i2;
                        View view = lhbVar.a;
                        if (view == null) {
                            this.V0 = false;
                            this.P = 0.0f;
                            this.O = 0.0f;
                            return;
                        }
                        int[] iArr = new int[2];
                        view.getLocationOnScreen(iArr);
                        View view2 = lhbVar.a;
                        if (view2 instanceof yc2) {
                            iArr[1] = view2.getPaddingTop() + iArr[1];
                        }
                        float f = iArr[0];
                        this.L = f;
                        this.M = iArr[1];
                        KeyEvent.Callback callback = lhbVar.a;
                        if (callback instanceof jbb) {
                            this.N = (jbb) callback;
                        } else {
                            this.N = null;
                        }
                        this.V0 = false;
                        ImageReceiver imageReceiver3 = lhbVar.b;
                        if (imageReceiver3 != null) {
                            this.O = imageReceiver3.r() + f;
                            this.P = lhbVar.b.s() + iArr[1];
                            ImageReceiver imageReceiver4 = lhbVar.b;
                            float f2 = imageReceiver4.N0;
                            this.S = f2;
                            this.T = imageReceiver4.O0;
                            sbb sbbVar = lhbVar.m;
                            if (sbbVar != null) {
                                this.S = sbbVar.b() * f2;
                                this.T = lhbVar.m.b() * this.T;
                            }
                            if (lhbVar.a.getParent() instanceof View) {
                                View view3 = (View) lhbVar.a.getParent();
                                this.O = (view3.getScaleX() * lhbVar.b.r()) + iArr[0];
                                this.P = (view3.getScaleY() * lhbVar.b.s()) + iArr[1];
                                this.S = view3.getScaleX() * this.S;
                                this.T = view3.getScaleY() * this.T;
                            }
                            this.V0 = true;
                        } else {
                            ImageReceiver imageReceiver5 = lhbVar.c;
                            if (imageReceiver5 != null) {
                                this.O = imageReceiver5.r() + f;
                                this.P = lhbVar.c.s() + iArr[1];
                                ImageReceiver imageReceiver6 = lhbVar.c;
                                this.S = imageReceiver6.N0;
                                this.T = imageReceiver6.O0;
                                this.W0 = imageReceiver6.X0;
                            }
                        }
                        lhbVar.g.getLocationOnScreen(iArr);
                        float f3 = lhbVar.h;
                        if (f3 == 0.0f && lhbVar.i == 0.0f) {
                            this.Q = 0.0f;
                            this.R = 0.0f;
                            return;
                        } else {
                            float f4 = iArr[1];
                            this.Q = f3 + f4;
                            this.R = f4 + lhbVar.i;
                            return;
                        }
                    }
                }
                storyItem = null;
                if (storyItem == null) {
                    storyItem = this.T0;
                }
                long currentDialogId2 = this.o0.getCurrentDialogId();
                xabVar = this.O0;
                if (!(xabVar instanceof sab)) {
                }
                if (!(xabVar instanceof zab)) {
                }
                if (xabVar != null) {
                }
                j = currentDialogId2;
                i2 = i;
                lhbVar.a = null;
                lhbVar.m = null;
                lhbVar.b = null;
                lhbVar.c = null;
                lhbVar.e = null;
                lhbVar.f = null;
                lhbVar.g = null;
                lhbVar.d = null;
                lhbVar.l = null;
                lhbVar.h = 0.0f;
                lhbVar.i = 0.0f;
                lhbVar.o = 0;
                lhbVar.j = null;
                lhbVar.k = 1.0f;
                if (!this.u0.n(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, lhbVar)) {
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
        xabVar = this.O0;
        if (!(xabVar instanceof sab)) {
        }
        if (!(xabVar instanceof zab)) {
        }
        if (xabVar != null) {
        }
        j = currentDialogId22;
        i2 = i;
        lhbVar.a = null;
        lhbVar.m = null;
        lhbVar.b = null;
        lhbVar.c = null;
        lhbVar.e = null;
        lhbVar.f = null;
        lhbVar.g = null;
        lhbVar.d = null;
        lhbVar.l = null;
        lhbVar.h = 0.0f;
        lhbVar.i = 0.0f;
        lhbVar.o = 0;
        lhbVar.j = null;
        lhbVar.k = 1.0f;
        if (!this.u0.n(j, this.U0, i2, storyItem == null ? -1 : storyItem.messageType, lhbVar)) {
        }
    }

    @Override // kg0
    public final void a(boolean z) {
        o(true);
    }

    public final void c(boolean z) {
        boolean z2 = r11.a;
        boolean z3 = !this.n0 || z;
        if (this.e != z3) {
            this.e = z3;
            SurfaceView surfaceView = this.D0;
            if (surfaceView != null) {
                surfaceView.setSecure(!z3);
            }
            dd6 dd6Var = this.E0;
            if (dd6Var != null) {
                dd6Var.setSecure(!z3);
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
                zd4.g(e, true);
            }
        }
    }

    @Override // kg0
    public final View d() {
        return this.s;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = 0;
        if (i == or7.A5) {
            if (this.O0 == ((xab) objArr[0])) {
                w();
                ehb ehbVar = this.o0;
                xab xabVar = this.O0;
                ehbVar.D(this.h, xabVar.d, xabVar.h());
                c9a c9aVar = this.x;
                if (c9aVar != null) {
                    TL_stories.StoryItem selectedStory = c9aVar.getSelectedStory();
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (i3 < this.O0.i.size()) {
                        if (selectedStory != null && selectedStory.id == ((z77) this.O0.i.get(i3)).l.id) {
                            i4 = i3;
                        }
                        arrayList.add(((z77) this.O0.i.get(i3)).l);
                        i3++;
                    }
                    this.x.b(i4, this.O0.d, arrayList);
                    return;
                }
                return;
            }
            return;
        }
        if (i == or7.y5) {
            khb khbVar = this.u0;
            if (khbVar instanceof mbb) {
                mbb mbbVar = (mbb) khbVar;
                if (!mbbVar.r || mbbVar.n) {
                    return;
                }
                ebb O1 = fg7.s1(this.h).O1();
                ArrayList arrayList2 = mbbVar.f ? O1.h : O1.g;
                ArrayList<Long> dialogIds = this.o0.getDialogIds();
                boolean z = false;
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    long n = bh3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer);
                    if ((!mbbVar.h || O1.K(n)) && !dialogIds.contains(Long.valueOf(n))) {
                        dialogIds.add(Long.valueOf(n));
                        z = true;
                    }
                }
                if (z) {
                    this.o0.getAdapter().g();
                }
            }
            c9a c9aVar2 = this.x;
            if (c9aVar2 != null) {
                ArrayList arrayList3 = c9aVar2.h.H;
                while (i3 < arrayList3.size()) {
                    ((c8a) arrayList3.get(i3)).b();
                    i3++;
                }
                return;
            }
            return;
        }
        int i6 = or7.c1;
        if (i != i6 && i != or7.d1) {
            if (i == or7.z5) {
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
        nhb nhbVar = this.A0;
        if (nhbVar == null) {
            this.t1 = 0L;
            return;
        }
        this.t1 = nhbVar.currentPosition;
        this.A0.release(null);
        this.A0 = null;
    }

    @Override // kg0, android.content.DialogInterface
    public final void dismiss() {
        o(true);
    }

    @Override // kg0
    public final int e(int i) {
        return yn2.f((((1.0f - this.W) * 0.5f) + 0.5f) * this.V, i, -16777216);
    }

    @Override // kg0
    public final boolean f() {
        return false;
    }

    @Override // kg0
    public final void g(int i) {
        if (this.q0 != i) {
            this.q0 = i;
            this.o0.setKeyboardHeight(i);
            this.o0.requestLayout();
            c9a c9aVar = this.x;
            if (c9aVar != null) {
                c9aVar.setKeyboardHeight(i);
            }
        }
    }

    public final void h() {
        if (this.I == null) {
            this.k0 = false;
            this.m0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, 0.0f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new wgb(this, (byte) 2));
            this.I.addListener(new xgb(this, (byte) 1));
            this.I.setDuration(250L);
            this.I.setInterpolator(gb.w);
            this.I.start();
        }
    }

    @Override // kg0
    public final boolean i() {
        return this.K0;
    }

    @Override // kg0
    public final p31 j() {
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
                    c9a c9aVar = this.x;
                    float f2 = c9aVar.c;
                    if (f == f2) {
                        float f3 = f2 - 1.0f;
                        this.f0 = f3;
                        c9aVar.setOffset(f3);
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f0, z ? this.x.c : 0.0f);
                this.v1 = ofFloat;
                ofFloat.addUpdateListener(new wgb(this, (byte) 3));
                this.v1.addListener(new d6a((byte) 6, this, z));
                ValueAnimator valueAnimator = this.v1;
                if (z) {
                    valueAnimator.setDuration(350L);
                    this.v1.setInterpolator(q53.h);
                } else {
                    valueAnimator.setDuration(350L);
                    this.v1.setInterpolator(q53.f);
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
            c9a c9aVar = new c9a(this, this.w.getContext());
            this.x = c9aVar;
            this.w.addView(c9aVar, 0);
        }
        ya8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (this.O0 == null) {
                this.x.b(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer(), currentPeerView.getStoryItems());
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.O0.i.size(); i++) {
                arrayList.add(((z77) this.O0.i.get(i)).l);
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
        ofFloat.addUpdateListener(new wgb(this, (byte) 0));
        if (z) {
            C();
        } else {
            this.P = 0.0f;
            this.O = 0.0f;
            lhb lhbVar = this.t0;
            ImageReceiver imageReceiver = lhbVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = lhbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            lhbVar.c = null;
            lhbVar.b = null;
        }
        gl.e3(new ga8(this, b), 16L);
        if (this.c1) {
            this.c1 = false;
        }
    }

    @Override // kg0
    public final void p() {
        ya8 currentPeerView;
        boolean z = false;
        if (this.f0 == 0.0f) {
            ehb ehbVar = this.o0;
            if (ehbVar != null && (currentPeerView = ehbVar.getCurrentPeerView()) != null) {
                z = currentPeerView.i0();
            }
            if (z) {
                return;
            }
            o(true);
            return;
        }
        c9a c9aVar = this.x;
        if (c9aVar.y > 0) {
            gl.u1(c9aVar);
            return;
        }
        v8a currentPage = c9aVar.getCurrentPage();
        if (currentPage != null) {
            e8a e8aVar = currentPage.r;
            m8a m8aVar = currentPage.f;
            if (m8aVar != null && m8aVar.a) {
                m8aVar.a();
                return;
            } else if (Math.abs(currentPage.c.getTranslationY() - e8aVar.getPaddingTop()) > gl.M(2.0f)) {
                e8aVar.dispatchTouchEvent(gl.S());
                e8aVar.C0(0);
                return;
            }
        }
        k(false);
    }

    public final void q() {
        ya8 ya8Var;
        ehb ehbVar = this.o0;
        if (ehbVar != null) {
            ArrayList arrayList = ehbVar.Q0;
            for (int i = 0; i < ehbVar.getChildCount(); i++) {
                View childAt = ehbVar.getChildAt(i);
                if ((childAt instanceof ybb) && (ya8Var = ((ybb) childAt).a) != null && !ya8Var.K3) {
                    ya8Var.K3 = true;
                    q98 q98Var = ya8Var.R1;
                    if (q98Var != null) {
                        q98Var.g1();
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ya8 ya8Var2 = (ya8) arrayList.get(i2);
                if (!ya8Var2.K3) {
                    ya8Var2.K3 = true;
                    q98 q98Var2 = ya8Var2.R1;
                    if (q98Var2 != null) {
                        q98Var2.g1();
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
        ya8 currentPeerView = this.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            xa8 xa8Var = currentPeerView.E1;
            if (!xa8Var.h() && xa8Var.e) {
                currentPeerView.X0(true);
                return;
            }
        }
        this.d1.onKeyDown(keyEvent.getKeyCode(), keyEvent);
    }

    @Override // kg0
    public final boolean s() {
        return !this.H0;
    }

    @Override // kg0
    public final boolean t(Dialog dialog) {
        try {
            this.v0 = dialog;
            dialog.setOnDismissListener(new te8(this, (byte) 11));
            dialog.show();
            U();
            return true;
        } catch (Throwable th) {
            zd4.g(th, true);
            this.v0 = null;
            return false;
        }
    }

    public final void u(Runnable runnable) {
        if (runnable != null) {
            this.y0.add(runnable);
        }
    }

    public final boolean v(chb chbVar, float f, float f2, boolean z) {
        q98 q98Var;
        q98 q98Var2;
        if (chbVar == null) {
            return false;
        }
        if (this.X0) {
            return true;
        }
        if (this.x != null && this.f0 != 0.0f) {
            return true;
        }
        ya8 currentPeerView = this.o0.getCurrentPeerView();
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
        if (currentPeerView != null && (q98Var2 = currentPeerView.R1) != null && q98Var2.getVisibility() == 0) {
            if (f2 > currentPeerView.R1.getY() + currentPeerView.getY() + this.o0.getY() + this.w.getY()) {
                return true;
            }
        }
        if ((currentPeerView == null || (q98Var = currentPeerView.R1) == null || !q98Var.X0()) && this.u1 == null) {
            return gl.Z(chbVar, f, f2, currentPeerView);
        }
        return true;
    }

    public final ya8 w() {
        ehb ehbVar = this.o0;
        if (ehbVar == null) {
            return null;
        }
        return ehbVar.getCurrentPeerView();
    }

    @Override // kg0
    public final boolean x() {
        return this.b && this.s != null;
    }

    public final void z() {
        if (this.n0) {
            gl.u1(this.s);
            this.H0 = true;
            this.K0 = false;
            this.V = 0.0f;
            this.W = 0.0f;
            U();
            this.P = 0.0f;
            this.O = 0.0f;
            lhb lhbVar = this.t0;
            ImageReceiver imageReceiver = lhbVar.b;
            if (imageReceiver != null) {
                imageReceiver.v0(true, true);
            }
            ImageReceiver imageReceiver2 = lhbVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.v0(true, true);
            }
            lhbVar.c = null;
            lhbVar.b = null;
            dhb dhbVar = this.w;
            if (dhbVar != null) {
                dhbVar.a(true);
            }
            this.J0.e();
            m30 m30Var = this.G0;
            if (m30Var != null) {
                m30Var.m();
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
            ga8 ga8Var = this.o1;
            if (ga8Var != null) {
                ga8Var.run();
                this.o1 = null;
            }
        }
    }

    @Override // kg0
    public final void b(boolean z) {
    }

    @Override // kg0
    public final void n(Runnable runnable) {
    }
}
