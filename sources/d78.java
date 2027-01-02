// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d78 extends e implements fq7 {
    public final k25 H;
    public final bn0 I;
    public final k25 J;
    public final bn0 K;
    public e L;
    public lr1 M;
    public ImageView N;
    public ImageView O;
    public FrameLayout P;
    public re4 Q;
    public nka R;
    public FrameLayout S;
    public FrameLayout T;
    public e61 U;
    public v68 V;
    public boolean W;
    public n39 X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public boolean a0;
    public final eva b;
    public yh1 b0;
    public final eva c;
    public float c0;
    public ks5 d;
    public ValueAnimator d0;
    public j68 e;
    public boolean e0;
    public final int f;
    public wr5 f0;
    public final l99 g0;
    public v68 h;
    public final l99 h0;
    public v68 n;
    public boolean r;
    public ave s;
    public final SparseIntArray w;
    public final q47 x;
    public final q47 y;

    public d78() {
        super(null);
        this.f = pm.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = eve.I.o();
        this.W = o;
        this.e0 = o;
        this.f0 = wr5.e;
        l99 l99Var = new l99(0, false);
        this.g0 = l99Var;
        l99 l99Var2 = new l99(0, false);
        this.h0 = l99Var2;
        k25 k25Var = new k25();
        this.H = k25Var;
        bn0 bn0Var = new bn0(k25Var, k25Var, k25Var);
        this.I = bn0Var;
        k25 k25Var2 = new k25();
        this.J = k25Var2;
        bn0 bn0Var2 = new bn0(k25Var2, k25Var2, k25Var2);
        this.K = bn0Var2;
        bn0Var.g = l99Var;
        bn0Var.f = l99Var2;
        bn0Var2.g = l99Var;
        bn0Var2.f = l99Var2;
        this.a = false;
        nva.v(this.currentAccount, false).U();
        eva evaVar = new eva(this.currentAccount, 0L, false);
        this.b = evaVar;
        evaVar.g(8, false);
        evaVar.a();
        eva evaVar2 = new eva(this.currentAccount, 0L, false);
        this.c = evaVar2;
        evaVar2.g(8, false);
        evaVar2.f = true;
        evaVar2.a();
        this.resourceProvider = new xe(this, (byte) 3);
        this.x = new q47(0, false, false, this.resourceProvider);
        this.y = new q47(0, false, true, this.resourceProvider);
    }

    public static int H0(int i) {
        return eve.a(0.5f, (pm.B(i) > 0.2f ? 1 : (pm.B(i) == 0.2f ? 0 : -1)) < 0 ? 0.28f : -0.28f, i);
    }

    public static boolean M0(xtb xtbVar, ztb ztbVar) {
        if (ztbVar == xtbVar) {
            return true;
        }
        boolean z = xtbVar instanceof ztb;
        return (ztbVar != null) == z && ztbVar != null && z && ((ztb) xtbVar).collectible_id == ztbVar.collectible_id;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006a, code lost:
    
        if (r6 != (r10 instanceof dmc ? r10.collectible_id : 0)) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0104, code lost:
    
        if (r6 != (r10 instanceof ztb ? ((ztb) r10).collectible_id : 0)) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v14, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v17, types: [cub, org.telegram.tgnet.TLObject] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I0() {
        amc amcVar;
        kxc kxcVar;
        if (this.a0) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else {
            if (!getUserConfig().p()) {
                return;
            }
            w8d f = getUserConfig().f();
            ArrayList arrayList = new ArrayList();
            if (f.color == null) {
                cmc cmcVar = new cmc();
                f.color = cmcVar;
                cmcVar.flags |= 1;
                cmcVar.color = (int) (f.id % 7);
            }
            if (this.h.h == hif.f(f) && this.h.n == hif.g(f)) {
                dmc dmcVar = this.h.s;
                long j = dmcVar == null ? 0L : dmcVar.collectible_id;
                amc amcVar2 = f.color;
            }
            this.Y = true;
            gzd gzdVar = new gzd();
            f.flags2 |= 256;
            f.color.flags |= 1;
            if (this.h.s != null) {
                bmc bmcVar = new bmc();
                gzdVar.color = bmcVar;
                dmc dmcVar2 = this.h.s;
                bmcVar.collectible_id = dmcVar2.collectible_id;
                f.color = dmcVar2;
            } else {
                cmc cmcVar2 = new cmc();
                gzdVar.color = cmcVar2;
                cmcVar2.flags |= 1;
                v68 v68Var = this.h;
                int i = v68Var.h;
                cmcVar2.color = i;
                amc amcVar3 = f.color;
                int i2 = amcVar3.flags;
                int i3 = i2 | 1;
                amcVar3.flags = i3;
                amcVar3.color = i;
                long j2 = v68Var.n;
                if (j2 != 0) {
                    gzdVar.flags |= 1;
                    amcVar3.flags = i2 | 3;
                    cmcVar2.flags |= 2;
                    amcVar3.background_emoji_id = j2;
                    cmcVar2.background_emoji_id = j2;
                } else {
                    amcVar3.flags = i3 & (-3);
                    amcVar3.background_emoji_id = 0L;
                }
            }
            arrayList.add(gzdVar);
            if (this.n.h == hif.n(f) && this.n.n == hif.m(f)) {
                ztb ztbVar = this.n.r;
                long j3 = ztbVar == null ? 0L : ztbVar.collectible_id;
                xtb xtbVar = f.emoji_status;
            }
            this.Z = true;
            if (f.profile_color == null) {
                f.profile_color = new cmc();
            }
            gzd gzdVar2 = new gzd();
            gzdVar2.for_profile = true;
            f.flags2 |= 512;
            v68 v68Var2 = this.n;
            if (v68Var2.h < 0) {
                amcVar = f.profile_color;
                amcVar.flags &= -2;
            } else {
                amc amcVar4 = gzdVar2.color;
                if (amcVar4 == null) {
                    amcVar4 = new cmc();
                    gzdVar2.color = amcVar4;
                }
                amcVar4.flags |= 1;
                v68 v68Var3 = this.n;
                int i4 = v68Var3.h;
                amcVar4.color = i4;
                amc amcVar5 = f.profile_color;
                amcVar5.flags |= 1;
                amcVar5.color = i4;
                amcVar = amcVar5;
                v68Var2 = v68Var3;
            }
            if (v68Var2.n != 0) {
                gzdVar2.flags |= 1;
                amcVar.flags |= 2;
                amc amcVar6 = gzdVar2.color;
                if (amcVar6 == null) {
                    amcVar6 = new cmc();
                    gzdVar2.color = amcVar6;
                }
                amcVar6.flags |= 2;
                amc amcVar7 = f.profile_color;
                long j4 = this.n.n;
                amcVar7.background_emoji_id = j4;
                amcVar6.background_emoji_id = j4;
            } else {
                amcVar.flags &= -3;
                amcVar.background_emoji_id = 0L;
            }
            arrayList.add(gzdVar2);
            if (!M0(f.emoji_status, this.n.r) && (this.n.r != null || pth.A(f.emoji_status))) {
                ?? aubVar = new aub();
                ztb ztbVar2 = this.n.r;
                if (ztbVar2 != null) {
                    long j5 = ztbVar2.collectible_id;
                    for (int i5 = 0; i5 < this.n.p0.size(); i5++) {
                        kxc kxcVar2 = (kxc) this.n.p0.get(i5);
                        if (kxcVar2.id == j5) {
                            kxcVar = kxcVar2;
                            break;
                        }
                    }
                }
                kxcVar = null;
                if (kxcVar != null) {
                    aubVar = new cub();
                    aubVar.collectible_id = kxcVar.id;
                }
                xtb xtbVar2 = aubVar;
                ArrayList arrayList2 = new ArrayList(arrayList);
                arrayList.clear();
                getMessagesController().z5(0L, xtbVar2, kxcVar, arrayList2.isEmpty() ? null : new j58(this, arrayList2, (byte) 4));
            }
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                rd7 messagesController = getMessagesController();
                messagesController.D4++;
                messagesController.E4++;
                getConnectionsManager().sendRequest((gzd) obj, new w77(messagesController, (byte) 27));
            }
            getMessagesController().n4(f, false, false);
            getUserConfig().u(true);
            finishFragment();
            Q0();
        }
        this.a0 = true;
        jq7 notificationCenter = getNotificationCenter();
        int i7 = rd7.A5;
        notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_19));
    }

    public final void J0() {
        if (this.r) {
            return;
        }
        byte b = 1;
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new gn8((e) this, 23, true));
            return;
        }
        v68 N0 = N0();
        kxc kxcVar = N0.M;
        v68 v68Var = this.h;
        if (kxcVar == null) {
            if (N0 == v68Var) {
                v68Var = this.n;
            }
            if (v68Var.M != null) {
                v68Var.c();
            }
            I0();
            finishFragment();
            Q0();
            return;
        }
        if (N0 == v68Var) {
            v68Var = this.n;
        }
        v68Var.c();
        this.r = true;
        this.U.setLoading(true);
        kxc kxcVar2 = N0.M;
        e68 e68Var = new e68(this, b);
        long e = yhf.h(this.currentAccount).e();
        xk xkVar = kxcVar2.resale_ton_only ? xk.b : xk.a;
        nva.u(this.currentAccount, xkVar).E(kxcVar2, e, null, true, new g68(this, xkVar, kxcVar2, e, e68Var));
    }

    public final void K0() {
        this.H.a(getThemedColor(eve.X5));
        this.S.invalidate();
        this.T.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((zm0) this.S.getBackground()).updateColors();
        L0();
        Iterator it = this.h0.iterator();
        while (it.hasNext()) {
            ((zm0) it.next()).updateColors();
        }
    }

    public final void L0() {
        int f = ((double) pm.B(getThemedColor(eve.X5))) > 0.72d ? im2.f(0.085f, getThemedColor(eve.U6), this.e.getColor()) : getThemedColor(eve.U6);
        this.d.setBackgroundColor(f);
        k25 k25Var = this.J;
        if (k25Var.b != f) {
            k25Var.a(f);
            Iterator it = this.h0.iterator();
            while (it.hasNext()) {
                ((zm0) it.next()).updateColors();
            }
            Iterator it2 = this.g0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final v68 N0() {
        lr1 lr1Var = this.M;
        return (lr1Var == null || lr1Var.getPositionAnimated() < 0.5f) ? this.n : this.h;
    }

    public final void O0(xk xkVar, kxc kxcVar, long j, e68 e68Var, oqd oqdVar) {
        if (oqdVar == null) {
            return;
        }
        gsa gsaVar = new gsa(xkVar, oqdVar);
        StringBuilder sb = new StringBuilder();
        sb.append(kxcVar.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        hsa hsaVar = new hsa(getParentActivity(), this.resourceProvider, kxcVar, gsaVar, this.currentAccount, j, tm6.n(kxcVar.num, ',', sb), false, new h68(this, zArr, kxcVar, j, e68Var, (byte) 0));
        hsaVar.h.setOnDismissListener(new ch(zArr, e68Var, (byte) 13));
        hsaVar.b();
    }

    public final void P0(boolean[] zArr, kxc kxcVar, long j, e68 e68Var, gsa gsaVar, o11 o11Var) {
        zArr[0] = true;
        o11Var.d();
        nva.u(this.currentAccount, gsaVar.a).f(gsaVar.b, kxcVar, j, null, true, new pa7(o11Var, e68Var, (byte) 9));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if ((r18.M.getCurrentPosition() == 0 ? r18.n : r18.h) == r18.h) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e0, code lost:
    
        if ((r18.M.getCurrentPosition() == 0 ? r18.n : r18.h) == r18.n) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q0() {
        ArrayList<Integer> arrayList;
        w68 w68Var;
        if (this.L != null) {
            boolean z = this.Y;
            boolean z2 = this.a;
            if (z) {
                if (this.Z) {
                }
                v68 v68Var = this.h;
                if (v68Var.h >= 0) {
                    d41.b0(this.L).N(w68.a(this.currentAccount, this.h.h), md6.M0(z2 ? 2131752369 : 2131743107, null)).j();
                } else {
                    if (v68Var.s == null) {
                        return;
                    }
                    d41 b0 = d41.b0(this.L);
                    dmc dmcVar = this.h.s;
                    int i = w68.j;
                    if (!eve.I.o() || (arrayList = dmcVar.dark_colors) == null) {
                        arrayList = dmcVar.colors;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        w68Var = null;
                    } else {
                        int intValue = arrayList.get(0).intValue() | (-16777216);
                        w68Var = new w68(intValue, arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue, arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue, dmcVar.gift_emoji_id);
                    }
                    b0.N(w68Var, md6.M0(z2 ? 2131752369 : 2131743107, null)).j();
                }
                this.L = null;
            }
            if (this.Z) {
                if (this.Y) {
                }
                v68 v68Var2 = this.n;
                if (v68Var2.h < 0) {
                    long j = v68Var2.n;
                    e eVar = this.L;
                    if (j != 0) {
                        d41 b02 = d41.b0(eVar);
                        dsb e = en.e(this.currentAccount, this.n.n);
                        String M0 = md6.M0(z2 ? 2131752254 : 2131743089, null);
                        b02.getClass();
                        e31 e31Var = new e31(b02.X(), b02.c);
                        boolean P4 = n57.P4(e);
                        p39 p39Var = e31Var.a;
                        if (P4) {
                            fwe.s(p39Var, eve.qj, null, PorterDuff.Mode.SRC_IN);
                        }
                        e31Var.i(e, new String[0]);
                        p39Var.i();
                        e31Var.b.setText(M0);
                        e31Var.b.setTextSize(1, 14.0f);
                        e31Var.b.setSingleLine(false);
                        e31Var.b.setMaxLines(3);
                        b02.b(e31Var, 2750).j();
                    } else {
                        sr2.u(null, z2 ? 2131752252 : 2131743087, d41.b0(eVar), R.raw.contact_check, 36);
                    }
                } else {
                    d41.b0(this.L).N(w68.c(this.currentAccount, this.n.h), md6.M0(z2 ? 2131752255 : 2131743090, null)).j();
                }
            }
            this.L = null;
        }
    }

    public final void R0() {
        nka nkaVar = this.R;
        if (nkaVar != null) {
            nkaVar.setTextColor(getThemedColor(eve.u8));
        }
        this.h.g();
        this.n.g();
        j68 j68Var = this.e;
        if (j68Var != null) {
            j68Var.a = eve.u0(eve.U6, j68Var.b);
            j68Var.a();
            j68Var.invalidate();
        }
        S0();
        K0();
        setNavigationBarColor(getNavigationBarColor());
    }

    public final void S0() {
        if (this.e != null) {
            L0();
            int tabsViewBackgroundColor = this.e.getTabsViewBackgroundColor();
            if (this.Q != null) {
                lr1 lr1Var = this.M;
                float a = s3i.a(((lr1Var == null ? 0.0f : lr1Var.getPositionAnimated()) - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                re4 re4Var = this.Q;
                int f = im2.f(a, tabsViewBackgroundColor, getThemedColor(eve.X5));
                int f2 = im2.f(a, -1, getThemedColor(eve.U6));
                int f3 = im2.f(a, -1, getThemedColor(eve.t6));
                int f4 = im2.f(a, tabsViewBackgroundColor, getThemedColor(eve.A6));
                re4Var.a.setColor(f);
                re4Var.b.setColor(f2);
                re4Var.d = f3;
                re4Var.e = f4;
                re4Var.invalidate();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        final byte b2 = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setVisibility(8);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        ks5 ks5Var = new ks5((byte) 9, context, this);
        this.d = ks5Var;
        this.fragmentView = ks5Var;
        this.h = new v68(this, context, 1);
        this.n = new v68(this, context, 0);
        j68 j68Var = new j68(this, context, this.resourceProvider);
        this.e = j68Var;
        j68Var.I = true;
        this.n.j(false);
        final byte b3 = 2;
        this.n.addView(this.e, 2, f2i.e(-1, -2, 55));
        lr1 lr1Var = new lr1((byte) 6, context, this);
        this.M = lr1Var;
        lr1Var.setAdapter(new zl2(this, (byte) 4));
        ks5Var.addView(this.M, f2i.e(-1, -1, jq7.D1));
        e61 e61Var = new e61(getResourceProvider(), context, true);
        this.U = e61Var;
        e61Var.setStateListAnimator(null);
        this.U.f();
        this.U.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: f68
            public final /* synthetic */ d78 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                d78 d78Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        d78Var.J0();
                        break;
                    case 1:
                        if (d78Var.onBackPressed(true)) {
                            d78Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        d78 d78Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) d78Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        d78Var2.O.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        d78Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        d78Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + pm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        yh1 yh1Var = new yh1(d78Var2, d78Var2.getParentActivity(), canvas, (d78Var2.O.getMeasuredWidth() / 2.0f) + f, (d78Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        d78Var2.b0 = yh1Var;
                        yh1Var.setOnTouchListener(new a42((byte) 13));
                        d78Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        d78Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new zh1(d78Var2, b5));
                        d78Var2.d0.addListener(new rr7(d78Var2, (byte) 8));
                        d78Var2.d0.setDuration(400L);
                        d78Var2.d0.setInterpolator(tt3.e);
                        d78Var2.d0.start();
                        frameLayout2.addView(d78Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        pm.h3(new xp7(d78Var2, (byte) 21));
                        break;
                }
            }
        });
        this.S.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        this.S.addView(this.U, f2i.c(-1.0f, -1));
        View view = this.S;
        zm0 c = this.I.c(view, null, false);
        c.q(n3h.j(this.resourceProvider));
        c.s(pm.M(28.0f));
        c.r(pm.M(5.0f));
        view.setBackground(c);
        bai.b(this.S, 0.02f, 1.5f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.T = frameLayout2;
        frameLayout2.addView(this.S, f2i.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        in0 in0Var = new in0(this.K.c(this.T, null, false));
        in0Var.b(pm.M(40.0f), true);
        in0Var.K = jq7.w3;
        this.T.setBackground(in0Var);
        v68 N0 = N0();
        e61 e61Var2 = this.U;
        if (e61Var2 != null && N0 != null && N0 != this.V) {
            this.V = N0;
            u38 u38Var = N0.e;
            e61Var2.i((CharSequence) u38Var.b, false, true);
            this.U.g((SpannableStringBuilder) u38Var.c, false);
        }
        ks5Var.addView(this.T, f2i.e(-1, -2, 80));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.P = frameLayout3;
        ks5Var.addView(frameLayout3, f2i.e(-1, -2, 55));
        boolean z = this.a;
        if (z) {
            nka nkaVar = new nka(context);
            this.R = nkaVar;
            nkaVar.l(md6.M0(2131752360, null), false);
            this.R.setEllipsizeByGradient(true);
            this.R.setTextSize(20);
            fwe.W(this.R, eve.u8, getResourceProvider());
            this.R.setTypeface(pm.o());
            this.P.addView(this.R, f2i.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        } else {
            re4 re4Var = new re4(context);
            this.Q = re4Var;
            re4Var.setTabs(md6.M0(z ? 2131752361 : 2131743097, null), md6.M0(z ? 2131752362 : 2131743098, null));
            this.Q.r = new e68(this, b2);
            S0();
            this.P.addView(this.Q, f2i.e(-1, 40, 17));
        }
        j68 j68Var2 = this.e;
        if (j68Var2 != null) {
            j68Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                pm.p3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.N;
        int i = eve.o8;
        fwe.R(imageView2, eve.d0(getThemedColor(i), 1, -1), null, fwe.M(i), getResourceProvider());
        this.N.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView3 = this.N;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.N.setOnClickListener(new View.OnClickListener(this) { // from class: f68
            public final /* synthetic */ d78 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                d78 d78Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        d78Var.J0();
                        break;
                    case 1:
                        if (d78Var.onBackPressed(true)) {
                            d78Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        d78 d78Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) d78Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        d78Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        d78Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        d78Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + pm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        yh1 yh1Var = new yh1(d78Var2, d78Var2.getParentActivity(), canvas, (d78Var2.O.getMeasuredWidth() / 2.0f) + f, (d78Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        d78Var2.b0 = yh1Var;
                        yh1Var.setOnTouchListener(new a42((byte) 13));
                        d78Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        d78Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new zh1(d78Var2, b5));
                        d78Var2.d0.addListener(new rr7(d78Var2, (byte) 8));
                        d78Var2.d0.setDuration(400L);
                        d78Var2.d0.setInterpolator(tt3.e);
                        d78Var2.d0.start();
                        frameLayout22.addView(d78Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        pm.h3(new xp7(d78Var2, (byte) 21));
                        break;
                }
            }
        });
        bai.a(this.N);
        this.P.addView(this.N, f2i.e(54, 54, 19));
        n39 n39Var = new n39(R.raw.sun_outline, pm.M(28.0f), pm.M(28.0f), true, null);
        this.X = n39Var;
        n39Var.h = true;
        if (this.W) {
            n39Var.I(35);
            this.X.L(36);
        } else {
            n39Var.L(0);
            this.X.I(0);
        }
        this.X.d0 = true;
        int v0 = eve.v0(null, eve.D9, false);
        this.X.M(v0, "Sunny");
        this.X.M(v0, "Path 6");
        this.X.M(v0, "Path");
        this.X.M(v0, "Path 5");
        this.X.j();
        ImageView imageView4 = new ImageView(context);
        this.O = imageView4;
        imageView4.setScaleType(scaleType);
        fwe.R(this.O, eve.d0(getThemedColor(i), 1, -1), null, fwe.M(i), getResourceProvider());
        this.O.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.O.setOnClickListener(new View.OnClickListener(this) { // from class: f68
            public final /* synthetic */ d78 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                d78 d78Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        d78Var.J0();
                        break;
                    case 1:
                        if (d78Var.onBackPressed(true)) {
                            d78Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        d78 d78Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) d78Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        d78Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        d78Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        d78Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + pm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        yh1 yh1Var = new yh1(d78Var2, d78Var2.getParentActivity(), canvas, (d78Var2.O.getMeasuredWidth() / 2.0f) + f, (d78Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        d78Var2.b0 = yh1Var;
                        yh1Var.setOnTouchListener(new a42((byte) 13));
                        d78Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        d78Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new zh1(d78Var2, b5));
                        d78Var2.d0.addListener(new rr7(d78Var2, (byte) 8));
                        d78Var2.d0.setDuration(400L);
                        d78Var2.d0.setInterpolator(tt3.e);
                        d78Var2.d0.start();
                        frameLayout22.addView(d78Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        pm.h3(new xp7(d78Var2, (byte) 21));
                        break;
                }
            }
        });
        this.P.addView(this.O, f2i.e(54, 54, 21));
        this.O.setImageDrawable(this.X);
        j68 j68Var3 = this.e;
        j68Var3.getClass();
        j68Var3.a = eve.u0(eve.U6, j68Var3.b);
        j68Var3.a();
        j68Var3.invalidate();
        K0();
        L0();
        View view2 = this.fragmentView;
        i68 i68Var = new i68(this, b2);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(view2, i68Var);
        return this.d;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == jq7.o5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == jq7.M3) {
                this.h.d();
                this.n.d();
            } else if (i == jq7.L3) {
                this.h.d();
                this.n.d();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final zt3 getEdgeToEdgeSupportMode() {
        return zt3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return dbi.a(new p20(this, (byte) 12), eve.X5, eve.A6, eve.t6, eve.c6, eve.U6, eve.v6, eve.j7, eve.Z5, eve.a6, eve.I6, eve.J6, eve.K6, eve.L6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        j68 j68Var = this.e;
        return j68Var == null ? super.isLightStatusBar() : im2.h(j68Var.getColor()) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.a || !((this.h.a() || this.n.a()) && getUserConfig().p())) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        boolean z2 = this.a;
        if (z2 || !((this.h.a() || this.n.a()) && getUserConfig().p())) {
            return super.onBackPressed(z);
        }
        if (z && getVisibleDialog() == null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = md6.M0(z2 ? 2131752359 : 2131743096, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(z2 ? 2131752358 : 2131743095, null);
            alertDialog$Builder.g(md6.M0(2131751292, null), new i68(this, (byte) 1));
            alertDialog$Builder.j(md6.M0(2131754169, null), new i68(this, (byte) 2));
            showDialog(bfVar);
            fwe.X((TextView) bfVar.d(-2), eve.k7, getResourceProvider());
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        setBulletinDelegate(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0087  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        vtb vtbVar;
        Throwable th;
        getNotificationCenter().b(this, jq7.o5);
        getNotificationCenter().b(this, jq7.M3);
        getNotificationCenter().b(this, jq7.L3);
        setBulletinDelegate(new j00((byte) 9));
        ut6 mediaDataController = getMediaDataController();
        mediaDataController.getClass();
        SharedPreferences l = op1.l(new StringBuilder("replyicons_"), mediaDataController.currentAccount, a.b, 0);
        vtb vtbVar2 = null;
        String string = l.getString("replyicons", null);
        long j = l.getLong("replyicons_last_check", 0L);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            try {
                vtbVar = (vtb) utb.a(serializedData, serializedData.readInt32(true), true);
                try {
                    mediaDataController.R1 = vtbVar;
                } catch (Throwable th2) {
                    th = th2;
                    xc4.g(th, true);
                    vtbVar2 = vtbVar;
                    if (vtbVar2 != null) {
                    }
                    swd swdVar = new swd();
                    if (vtbVar2 != null) {
                    }
                    mediaDataController.getConnectionsManager().sendRequest(swdVar, new uq6(mediaDataController, l, (byte) 2));
                    if (rd7.w1(this.currentAccount).K3 == null) {
                    }
                    return super.onFragmentCreate();
                }
            } catch (Throwable th3) {
                vtbVar = null;
                th = th3;
            }
            vtbVar2 = vtbVar;
        }
        if (vtbVar2 != null || System.currentTimeMillis() - j > 86400000) {
            swd swdVar2 = new swd();
            if (vtbVar2 != null) {
                swdVar2.hash = vtbVar2.hash;
            }
            mediaDataController.getConnectionsManager().sendRequest(swdVar2, new uq6(mediaDataController, l, (byte) 2));
        } else {
            boolean z = i21.a;
        }
        if (rd7.w1(this.currentAccount).K3 == null) {
            boolean z2 = i21.a;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, jq7.o5);
        getNotificationCenter().n(this, jq7.M3);
        getNotificationCenter().n(this, jq7.L3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.h == null || this.n == null) {
                return;
            }
            R0();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(ave aveVar) {
        this.s = aveVar;
    }
}
