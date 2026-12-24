// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuffColorFilter;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_installStickerSet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class l14 extends ry0 implements tw7 {
    public static Pattern L1;
    public int A1;
    public int B1;
    public final gn C1;
    public final x04 D1;
    public int E1;
    public boolean F1;
    public long G1;
    public ValueAnimator H1;
    public boolean I1;
    public PorterDuffColorFilter J1;
    public int K1;
    public LongSparseArray h1;
    public final e i1;
    public final i82 j1;
    public final y04 k1;
    public final d14 l1;
    public final ex m1;
    public c14 n1;
    public final View o1;
    public final FrameLayout p1;
    public final TextView q1;
    public final TextView r1;
    public final cv8 s1;
    public final jc5 t1;
    public final q37 u1;
    public final nk2 v1;
    public o8 w1;
    public final boolean x1;
    public boolean y1;
    public float z1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l14(e eVar, Context context, k0c k0cVar, ArrayList arrayList) {
        super(1, r4, context, false);
        k0c resourceProvider = (eVar == null || eVar.getResourceProvider() == null) ? k0cVar : eVar.getResourceProvider();
        this.A1 = -1;
        this.B1 = -1;
        this.D1 = new x04(this);
        this.E1 = -1;
        this.F1 = false;
        this.I1 = true;
        this.i1 = eVar;
        F();
        if (arrayList != null) {
            this.x1 = arrayList.size() > 1;
        }
        this.k1 = new y04(this, this.a, arrayList);
        float M = bm.M(32.0f);
        float M2 = bm.M(3.5f);
        int i = p0c.xi;
        this.v1 = new nk2(M, M2, p0c.u0(i, this.H0));
        d14 d14Var = new d14(this, context);
        this.l1 = d14Var;
        this.b = d14Var;
        this.j1 = new i82(context, (byte) 8);
        ex exVar = new ex(this, context, this.H0);
        this.m1 = exVar;
        this.C1 = new gn(0.0f, exVar, 0L, 1250L, a73.i);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, bm.m, i2, 0);
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        this.b.setWillNotDraw(false);
        exVar.setWillNotDraw(false);
        exVar.setSelectorRadius(bm.M(6.0f));
        r1c.l(exVar, 20, p0c.c6, resourceProvider);
        exVar.setPadding(bm.M(8.0f), 0, bm.M(8.0f), bm.M(this.x1 ? 8.0f : 68.0f));
        jc5 jc5Var = new jc5(8);
        this.t1 = jc5Var;
        exVar.setLayoutManager(jc5Var);
        exVar.i(new ks(this, (byte) 5));
        exVar.l(new zq2(this, (byte) 9));
        w72 w72Var = new w72(this, arrayList, eVar, resourceProvider);
        exVar.setOnItemClickListener(w72Var);
        exVar.setOnItemLongClickListener(new g92((Object) this, (Object) context, (byte) 29));
        exVar.setOnTouchListener(new h8(this, w72Var, (byte) 4));
        jc5Var.j1(false);
        jc5Var.O = new a14(this);
        this.u1 = new q37(exVar, jc5Var);
        this.b.addView(exVar, n6f.e(-1, -1, 51));
        View view = new View(context);
        this.o1 = view;
        r1c.h(p0c.P5, null, view);
        this.b.addView(view, n6f.a(-1.0f, 1.0f / bm.p, 80));
        view.setTranslationY(-bm.M(68.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.p1 = frameLayout;
        r1c.h(p0c.b5, this.H0, frameLayout);
        this.b.addView(frameLayout, n6f.e(-1, 68, 87));
        TextView textView = new TextView(context);
        this.q1 = textView;
        textView.setVisibility(8);
        tx9 e = g0c.e(p0c.u0(i, this.H0), 24.0f);
        n1c M3 = r1c.M(i);
        n1c e2 = r1c.e(i);
        k0c k0cVar2 = this.H0;
        textView.setBackground(e);
        r1c.j(textView, e, M3, e2, k0cVar2);
        r1c.X(textView, p0c.Bi, this.H0);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        bdf.b(textView, 0.02f, 1.2f);
        TextView m = vu8.m(frameLayout, textView, n6f.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f), context);
        this.r1 = m;
        m.setVisibility(8);
        int i3 = p0c.k7;
        tx9 W = p0c.W(p0c.u0(i3, this.H0) & 268435455, 0, 0);
        n1c g = r1c.g(i3, 15);
        k0c k0cVar3 = this.H0;
        m.setBackground(W);
        r1c.j(m, W, null, g, k0cVar3);
        r1c.X(m, i3, this.H0);
        m.setTypeface(bm.o());
        m.setGravity(17);
        m.setClickable(true);
        frameLayout.addView(m, n6f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 19.0f));
        cv8 cv8Var = new cv8(this.H0, context, false);
        this.s1 = cv8Var;
        cv8Var.b(wi6.M0(2131743342, null), new th3(this, (byte) 6), false);
        cv8Var.setIcon(R.raw.unlock_icon);
        cv8Var.y.setClickable(true);
        frameLayout.addView(cv8Var, n6f.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f));
    }

    public static void A0(final e eVar, TLObject tLObject, final boolean z, final ir2 ir2Var, final nz3 nz3Var) {
        int currentAccount;
        final View fragmentView;
        TLRPC.StickerSet stickerSet = null;
        if (eVar == null) {
            currentAccount = znc.t0;
            fragmentView = null;
        } else {
            currentAccount = eVar.getCurrentAccount();
            fragmentView = eVar.getFragmentView();
        }
        final int i = currentAccount;
        if (tLObject != null) {
            final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = tLObject instanceof TLRPC.TL_messages_stickerSet ? (TLRPC.TL_messages_stickerSet) tLObject : null;
            if (tL_messages_stickerSet != null) {
                stickerSet = tL_messages_stickerSet.set;
            } else if (tLObject instanceof TLRPC.StickerSet) {
                stickerSet = (TLRPC.StickerSet) tLObject;
            }
            final TLRPC.StickerSet stickerSet2 = stickerSet;
            if (stickerSet2 != null) {
                Runnable runnable = (Runnable) uz6.e0(i).U.f(stickerSet2.id);
                if (runnable != null) {
                    runnable.run();
                    if (ir2Var != null) {
                        ir2Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                TLMethod_messages_installStickerSet tLMethod_messages_installStickerSet = new TLMethod_messages_installStickerSet();
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tLMethod_messages_installStickerSet.stickerset = tL_inputStickerSetID;
                tL_inputStickerSetID.id = stickerSet2.id;
                tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_installStickerSet, new RequestDelegate() { // from class: w04
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                        final TLRPC.StickerSet stickerSet3 = TLRPC.StickerSet.this;
                        final boolean z2 = z;
                        final View view = fragmentView;
                        final e eVar2 = eVar;
                        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        final int i2 = i;
                        final ir2 ir2Var2 = ir2Var;
                        final nz3 nz3Var2 = nz3Var;
                        bm.g3(new Runnable() { // from class: u04
                            @Override // java.lang.Runnable
                            public final void run() {
                                TLObject tLObject3 = tLObject2;
                                TLRPC.StickerSet stickerSet4 = TLRPC.StickerSet.this;
                                int i3 = stickerSet4.masks ? 1 : stickerSet4.emojis ? 5 : 0;
                                TLRPC.TL_error tL_error2 = tL_error;
                                View view2 = view;
                                e eVar3 = eVar2;
                                int i4 = i2;
                                ir2 ir2Var3 = ir2Var2;
                                try {
                                    if (tL_error2 == null) {
                                        if (z2 && view2 != null) {
                                            Context context = eVar3.getFragmentView().getContext();
                                            TLObject tLObject4 = tL_messages_stickerSet2;
                                            b41.g(eVar3, new hfb(context, tLObject4 == null ? stickerSet4 : tLObject4, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject3 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                            uz6.e0(i4).E1(eVar3, true, i3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject3);
                                        }
                                        if (ir2Var3 != null) {
                                            ir2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), wi6.M0(2131751061, null), 0).show();
                                        if (ir2Var3 != null) {
                                            ir2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (ir2Var3 != null) {
                                        ir2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                }
                                uz6.e0(i4).e1(i3, false, true, false, new zh3(nz3Var2, (byte) 7));
                            }
                        });
                    }
                });
            }
        }
    }

    @Override // ry0
    public final boolean A() {
        return false;
    }

    public final void D0() {
        e eVar = this.i1;
        if (eVar != null) {
            new lv8(eVar, 11, false).show();
        } else if (getContext() instanceof LaunchActivity) {
            ((LaunchActivity) getContext()).u0(new PremiumPreviewFragment(0, null));
        }
    }

    public final void E0() {
        final byte b;
        TLRPC.StickerSet stickerSet;
        if (this.p1 == null) {
            return;
        }
        y04 y04Var = this.k1;
        ArrayList arrayList = y04Var.b == null ? new ArrayList() : new ArrayList(y04Var.b);
        final byte b2 = 0;
        int i = 0;
        while (true) {
            b = 1;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == null) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        uz6 e0 = uz6.e0(this.a);
        final ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i2);
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null) {
                if (e0.E0(stickerSet.id, true)) {
                    arrayList2.add(tL_messages_stickerSet);
                } else {
                    arrayList3.add(tL_messages_stickerSet);
                }
            }
        }
        final ArrayList arrayList4 = new ArrayList(arrayList3);
        boolean z = y04Var.a != null && arrayList.size() == y04Var.a.size();
        if (!this.I1 && z && this.H1 == null) {
            this.H1 = ValueAnimator.ofFloat(this.z1, 1.0f);
            this.b.getY();
            this.H1.addUpdateListener(new a02(this, (byte) 21));
            this.H1.setDuration(250L);
            this.H1.setInterpolator(a73.h);
            this.H1.start();
        }
        this.I1 = z;
        ex exVar = this.m1;
        if (!z) {
            exVar.setAlpha(0.0f);
        } else if (this.E1 >= 0) {
            int K0 = this.t1.K0();
            int E = this.n1.E(this.E1);
            if (Math.abs(K0 - E) > 54) {
                int i3 = K0 < E ? 0 : 1;
                q37 q37Var = this.u1;
                q37Var.b = i3;
                q37Var.d(E, (bm.q.y / 2) - bm.M(170.0f), false, false);
            } else {
                exVar.E0(E);
            }
            this.A1 = this.n1.E(this.E1);
            c14 c14Var = this.n1;
            int i4 = this.E1;
            l14 l14Var = c14Var.c;
            boolean z2 = l14Var.y1;
            y04 y04Var2 = l14Var.k1;
            int i5 = z2 ? 2 : 1;
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = y04Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (y04Var2.c.length > 1) {
                    size = Math.min(l14Var.t1.J << 1, size);
                }
                if (i6 == i4) {
                    i5 = i5 + size + 1;
                    break;
                } else {
                    i5 += size + 2;
                    i6++;
                }
            }
            this.B1 = i5;
            this.C1.f(true, 1.0f);
            exVar.invalidate();
            this.E1 = -1;
        }
        boolean z3 = this.I1;
        cv8 cv8Var = this.s1;
        TextView textView = this.q1;
        TextView textView2 = this.r1;
        if (!z3 || this.x1) {
            cv8Var.setVisibility(8);
            textView.setVisibility(8);
            textView2.setVisibility(8);
            G0(false);
            return;
        }
        cv8Var.setVisibility(4);
        if (arrayList4.size() > 0) {
            textView.setVisibility(0);
            textView2.setVisibility(8);
            if (arrayList4.size() == 1) {
                textView.setText(wi6.G(((TLRPC.TL_messages_stickerSet) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
            } else {
                textView.setText(wi6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
            }
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: v04
                public final /* synthetic */ l14 b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r14v0, types: [boolean[], java.io.Serializable] */
                /* JADX WARN: Type inference failed for: r8v7, types: [int[], java.io.Serializable] */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                    int i7;
                    boolean z4;
                    int i8 = 0;
                    boolean z5 = true;
                    switch (b2) {
                        case 0:
                            ArrayList arrayList5 = arrayList4;
                            int size2 = arrayList5.size();
                            int[] iArr = new int[2];
                            int i9 = 0;
                            while (true) {
                                int size3 = arrayList5.size();
                                l14 l14Var2 = this.b;
                                if (i9 >= size3) {
                                    l14Var2.B0(true);
                                    if (size2 <= 1) {
                                        l14Var2.dismiss();
                                        break;
                                    }
                                } else {
                                    l14.A0(l14Var2.i1, (TLObject) arrayList5.get(i9), size2 == 1, size2 > 1 ? new ir2(l14Var2, iArr, size2, arrayList5, (byte) 1) : null, null);
                                    i9++;
                                }
                            }
                            break;
                        default:
                            l14 l14Var3 = this.b;
                            l14Var3.dismiss();
                            e eVar = l14Var3.i1;
                            ArrayList arrayList6 = arrayList4;
                            if (eVar != null) {
                                uz6 e02 = uz6.e0(eVar.getCurrentAccount());
                                Context context = eVar.getContext();
                                ArrayList[] arrayListArr2 = e02.H;
                                if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) o40.h(1, arrayList6)) != null) {
                                    TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                                    int i10 = stickerSet2.masks ? 1 : stickerSet2.emojis ? 5 : 0;
                                    for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                        ((TLRPC.TL_messages_stickerSet) arrayList6.get(i11)).set.archived = false;
                                    }
                                    ?? r8 = new int[arrayList6.size()];
                                    int i12 = 0;
                                    while (i12 < arrayListArr2[i10].size()) {
                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayListArr2[i10].get(i12);
                                        int i13 = i8;
                                        while (true) {
                                            if (i13 < arrayList6.size()) {
                                                i7 = i8;
                                                z4 = z5;
                                                if (tL_messages_stickerSet3.set.id == ((TLRPC.TL_messages_stickerSet) arrayList6.get(i13)).set.id) {
                                                    r8[i13] = i12;
                                                    arrayListArr2[i10].remove(i12);
                                                    e02.J.l(tL_messages_stickerSet3.set.id);
                                                    e02.K.l(tL_messages_stickerSet3.set.id);
                                                    e02.O.remove(tL_messages_stickerSet3.set.short_name);
                                                } else {
                                                    i13++;
                                                    i8 = i7;
                                                    z5 = z4;
                                                }
                                            } else {
                                                i7 = i8;
                                                z4 = z5;
                                            }
                                        }
                                        i12++;
                                        i8 = i7;
                                        z5 = z4;
                                    }
                                    boolean z6 = i8;
                                    int i14 = z5;
                                    ArrayList arrayList7 = arrayListArr2[i10];
                                    int i15 = e02.Z[i10];
                                    long[] jArr = e02.Y;
                                    long t = uz6.t(arrayList7);
                                    jArr[i10] = t;
                                    int i16 = i10;
                                    e02.O1(i16, i15, t, arrayList7);
                                    xw7 notificationCenter = e02.getNotificationCenter();
                                    Object[] objArr = new Object[2];
                                    objArr[z6 ? 1 : 0] = Integer.valueOf(i16);
                                    objArr[i14] = Boolean.TRUE;
                                    notificationCenter.k(63, objArr);
                                    for (int i17 = z6 ? 1 : 0; i17 < arrayList6.size(); i17++) {
                                        e02.j1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, i14);
                                    }
                                    hfb hfbVar = new hfb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                    ?? r14 = new boolean[i14];
                                    z31 z31Var = new z31(null, context, z6);
                                    z31Var.b = new nk6(e02, r14, arrayList6, i16, r8, (byte) 1);
                                    z31Var.c = new kw2(e02, (boolean[]) r14, arrayList6, context, eVar, i16);
                                    hfbVar.setButton(z31Var);
                                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                        e02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i18)).set.id, new v86(z31Var, (byte) 23));
                                    }
                                    b41.g(eVar, hfbVar, 2750).j();
                                }
                            } else {
                                int i19 = 0;
                                while (i19 < arrayList6.size()) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i19);
                                    Context context2 = l14Var3.getContext();
                                    boolean z7 = i19 == 0;
                                    if (tL_messages_stickerSet4 != null) {
                                        uz6.e0(znc.t0).k2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                    }
                                    i19++;
                                }
                            }
                            l14Var3.B0(false);
                            break;
                    }
                }
            });
            G0(true);
            return;
        }
        if (arrayList2.size() <= 0) {
            textView.setVisibility(8);
            textView2.setVisibility(8);
            G0(false);
            return;
        }
        textView.setVisibility(8);
        textView2.setVisibility(0);
        if (arrayList2.size() == 1) {
            textView2.setText(wi6.G(((TLRPC.TL_messages_stickerSet) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
        } else {
            textView2.setText(wi6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
        }
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: v04
            public final /* synthetic */ l14 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r14v0, types: [boolean[], java.io.Serializable] */
            /* JADX WARN: Type inference failed for: r8v7, types: [int[], java.io.Serializable] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                int i7;
                boolean z4;
                int i8 = 0;
                boolean z5 = true;
                switch (b) {
                    case 0:
                        ArrayList arrayList5 = arrayList2;
                        int size2 = arrayList5.size();
                        int[] iArr = new int[2];
                        int i9 = 0;
                        while (true) {
                            int size3 = arrayList5.size();
                            l14 l14Var2 = this.b;
                            if (i9 >= size3) {
                                l14Var2.B0(true);
                                if (size2 <= 1) {
                                    l14Var2.dismiss();
                                    break;
                                }
                            } else {
                                l14.A0(l14Var2.i1, (TLObject) arrayList5.get(i9), size2 == 1, size2 > 1 ? new ir2(l14Var2, iArr, size2, arrayList5, (byte) 1) : null, null);
                                i9++;
                            }
                        }
                        break;
                    default:
                        l14 l14Var3 = this.b;
                        l14Var3.dismiss();
                        e eVar = l14Var3.i1;
                        ArrayList arrayList6 = arrayList2;
                        if (eVar != null) {
                            uz6 e02 = uz6.e0(eVar.getCurrentAccount());
                            Context context = eVar.getContext();
                            ArrayList[] arrayListArr2 = e02.H;
                            if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) o40.h(1, arrayList6)) != null) {
                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                                int i10 = stickerSet2.masks ? 1 : stickerSet2.emojis ? 5 : 0;
                                for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                    ((TLRPC.TL_messages_stickerSet) arrayList6.get(i11)).set.archived = false;
                                }
                                ?? r8 = new int[arrayList6.size()];
                                int i12 = 0;
                                while (i12 < arrayListArr2[i10].size()) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayListArr2[i10].get(i12);
                                    int i13 = i8;
                                    while (true) {
                                        if (i13 < arrayList6.size()) {
                                            i7 = i8;
                                            z4 = z5;
                                            if (tL_messages_stickerSet3.set.id == ((TLRPC.TL_messages_stickerSet) arrayList6.get(i13)).set.id) {
                                                r8[i13] = i12;
                                                arrayListArr2[i10].remove(i12);
                                                e02.J.l(tL_messages_stickerSet3.set.id);
                                                e02.K.l(tL_messages_stickerSet3.set.id);
                                                e02.O.remove(tL_messages_stickerSet3.set.short_name);
                                            } else {
                                                i13++;
                                                i8 = i7;
                                                z5 = z4;
                                            }
                                        } else {
                                            i7 = i8;
                                            z4 = z5;
                                        }
                                    }
                                    i12++;
                                    i8 = i7;
                                    z5 = z4;
                                }
                                boolean z6 = i8;
                                int i14 = z5;
                                ArrayList arrayList7 = arrayListArr2[i10];
                                int i15 = e02.Z[i10];
                                long[] jArr = e02.Y;
                                long t = uz6.t(arrayList7);
                                jArr[i10] = t;
                                int i16 = i10;
                                e02.O1(i16, i15, t, arrayList7);
                                xw7 notificationCenter = e02.getNotificationCenter();
                                Object[] objArr = new Object[2];
                                objArr[z6 ? 1 : 0] = Integer.valueOf(i16);
                                objArr[i14] = Boolean.TRUE;
                                notificationCenter.k(63, objArr);
                                for (int i17 = z6 ? 1 : 0; i17 < arrayList6.size(); i17++) {
                                    e02.j1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, i14);
                                }
                                hfb hfbVar = new hfb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                ?? r14 = new boolean[i14];
                                z31 z31Var = new z31(null, context, z6);
                                z31Var.b = new nk6(e02, r14, arrayList6, i16, r8, (byte) 1);
                                z31Var.c = new kw2(e02, (boolean[]) r14, arrayList6, context, eVar, i16);
                                hfbVar.setButton(z31Var);
                                for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                    e02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i18)).set.id, new v86(z31Var, (byte) 23));
                                }
                                b41.g(eVar, hfbVar, 2750).j();
                            }
                        } else {
                            int i19 = 0;
                            while (i19 < arrayList6.size()) {
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i19);
                                Context context2 = l14Var3.getContext();
                                boolean z7 = i19 == 0;
                                if (tL_messages_stickerSet4 != null) {
                                    uz6.e0(znc.t0).k2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                }
                                i19++;
                            }
                        }
                        l14Var3.B0(false);
                        break;
                }
            }
        });
        G0(true);
    }

    public final void F0(boolean z) {
        boolean z2 = bm.B(p0c.u0(p0c.b5, this.H0)) > 0.721f;
        boolean z3 = bm.B(p0c.s(p0c.u0(p0c.m8, this.H0), 855638016)) > 0.721f;
        if (!z) {
            z2 = z3;
        }
        bm.p3(this, z2);
    }

    public final void G0(boolean z) {
        boolean z2 = !this.F1 && z;
        float M = this.r1.getVisibility() == 0 ? bm.M(19.0f) : 0;
        boolean z3 = this.x1;
        ex exVar = this.m1;
        FrameLayout frameLayout = this.p1;
        View view = this.o1;
        float f = 0.0f;
        if (z2) {
            ViewPropertyAnimator duration = frameLayout.animate().translationY(z ? M : bm.M(16.0f)).alpha(z ? 1.0f : 0.0f).setDuration(250L);
            a73 a73Var = a73.h;
            duration.setInterpolator(a73Var).start();
            view.animate().translationY(z ? -(bm.M(68.0f) - M) : 0.0f).alpha(z ? 1.0f : 0.0f).setDuration(250L).setInterpolator(a73Var).start();
            ViewPropertyAnimator animate = exVar.animate();
            if (!z3 && !z) {
                f = bm.M(68.0f) - M;
            }
            animate.translationY(f).setDuration(250L).setInterpolator(a73Var).start();
        } else {
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setTranslationY(z ? M : bm.M(16.0f));
            view.setAlpha(z ? 1.0f : 0.0f);
            view.setTranslationY(z ? -(bm.M(68.0f) - M) : 0.0f);
            if (!z3 && !z) {
                f = bm.M(68.0f) - M;
            }
            exVar.setTranslationY(f);
        }
        this.F1 = z;
    }

    @Override // ry0
    public final int L() {
        ex exVar = this.m1;
        int measuredHeight = (exVar == null ? 0 : exVar.getMeasuredHeight()) - z0();
        ViewGroup viewGroup = this.b;
        return bm.M(8.0f) + measuredHeight + (viewGroup != null ? viewGroup.getPaddingTop() : 0) + bm.n;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        h14 h14Var;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        if (i != xw7.z0) {
            return;
        }
        int i3 = 0;
        while (true) {
            ex exVar = this.m1;
            if (i3 >= exVar.getChildCount()) {
                E0();
                return;
            }
            View childAt = exVar.getChildAt(i3);
            if ((childAt instanceof h14) && (tL_messages_stickerSet = (h14Var = (h14) childAt).r) != null && tL_messages_stickerSet.set != null) {
                h14Var.a(uz6.e0(this.a).E0(h14Var.r.set.id, true), true);
            }
            i3++;
        }
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public void dismiss() {
        d14 d14Var = this.l1;
        if (d14Var != null && d14Var.s) {
            d14Var.s = false;
            d14Var.invalidate();
        }
        super.dismiss();
        y04 y04Var = this.k1;
        if (y04Var != null) {
            xw7.f(y04Var.d).n(y04Var, xw7.D0);
        }
        xw7.e().k(xw7.m1, 4);
    }

    @Override // ry0
    public final void l0() {
        Boolean bool;
        try {
            super.l0();
            nk2 nk2Var = this.v1;
            if (nk2Var != null) {
                nk2Var.b(p0c.u0(p0c.xi, this.H0));
            }
            d14 d14Var = this.l1;
            if (d14Var != null && (bool = d14Var.c) != null) {
                F0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(this.a).b(this, xw7.z0);
    }

    @Override // ry0, android.app.Dialog
    public final void onBackPressed() {
        if (fz2.e().E) {
            fz2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.a).n(this, xw7.z0);
    }

    @Override // ry0, android.app.Dialog
    public final void show() {
        TLRPC.StickerSet stickerSet;
        super.show();
        c14 c14Var = new c14(this);
        this.n1 = c14Var;
        this.m1.setAdapter(c14Var);
        byte b = 0;
        xw7.e().k(xw7.l1, 4);
        y04 y04Var = this.k1;
        if (!y04Var.e) {
            y04Var.e = true;
            l14 l14Var = y04Var.f;
            int i = y04Var.d;
            y04Var.b = new ArrayList(y04Var.a.size());
            y04Var.c = new ArrayList[y04Var.a.size()];
            xw7.f(i).b(y04Var, 67);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < y04Var.c.length) {
                    TLRPC.TL_messages_stickerSet n0 = uz6.e0(i).n0((TLRPC.InputStickerSet) y04Var.a.get(i2), null, false, false, new nx1(y04Var, zArr, (byte) 18));
                    if (y04Var.c.length != 1 || n0 == null || (stickerSet = n0.set) == null || stickerSet.emojis) {
                        y04Var.b.add(n0);
                        y04Var.a(i2, n0);
                        i2++;
                    } else {
                        bm.g3(new i14(y04Var, b));
                        Context context = l14Var.getContext();
                        e eVar = l14Var.i1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) y04Var.a.get(i2);
                        e eVar2 = l14Var.i1;
                        new ngb(context, eVar, inputStickerSet, null, eVar2 instanceof zv1 ? ((zv1) eVar2).b0 : null, l14Var.H0).show();
                    }
                } else {
                    l14 l14Var2 = y04Var.h;
                    l14Var2.E0();
                    ex exVar = l14Var2.m1;
                    if (exVar != null && exVar.getAdapter() != null) {
                        exVar.getAdapter().f();
                    }
                }
            }
        }
        E0();
        e eVar3 = this.i1;
        uz6.e0(eVar3 == null ? znc.t0 : eVar3.getCurrentAccount()).E(5);
    }

    public final int z0() {
        if (this.b == null) {
            return 0;
        }
        ex exVar = this.m1;
        if (exVar == null || exVar.getChildCount() < 1) {
            return this.b.getPaddingTop();
        }
        View childAt = exVar.getChildAt(0);
        i82 i82Var = this.j1;
        return childAt != i82Var ? this.b.getPaddingTop() : i82Var.getBottom() + ((int) exVar.getY());
    }

    public void C0() {
    }

    public void B0(boolean z) {
    }
}
