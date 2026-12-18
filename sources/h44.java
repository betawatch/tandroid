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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class h44 extends jz0 implements r18 {
    public static Pattern O1;
    public final boolean A1;
    public boolean B1;
    public float C1;
    public int D1;
    public int E1;
    public final hn F1;
    public final t34 G1;
    public int H1;
    public boolean I1;
    public long J1;
    public ValueAnimator K1;
    public boolean L1;
    public PorterDuffColorFilter M1;
    public int N1;
    public LongSparseArray k1;
    public final e l1;
    public final q92 m1;
    public final u34 n1;
    public final z34 o1;
    public final gx p1;
    public y34 q1;
    public final View r1;
    public final FrameLayout s1;
    public final TextView t1;
    public final TextView u1;
    public final d09 v1;
    public final tg5 w1;
    public final f87 x1;
    public final ql2 y1;
    public o8 z1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h44(e eVar, Context context, f6c f6cVar, ArrayList arrayList) {
        super(1, r4, context, false);
        f6c resourceProvider = (eVar == null || eVar.getResourceProvider() == null) ? f6cVar : eVar.getResourceProvider();
        byte b = 0;
        this.D1 = -1;
        this.E1 = -1;
        this.G1 = new t34(this);
        this.H1 = -1;
        this.I1 = false;
        this.L1 = true;
        this.l1 = eVar;
        D();
        if (arrayList != null) {
            this.A1 = arrayList.size() > 1;
        }
        this.n1 = new u34(this, this.a, arrayList);
        float M = cm.M(32.0f);
        float M2 = cm.M(3.5f);
        int i = j6c.xi;
        this.y1 = new ql2(M, M2, j6c.u0(i, this.K0));
        z34 z34Var = new z34(this, context);
        this.o1 = z34Var;
        this.b = z34Var;
        this.m1 = new q92(context, (byte) 8);
        gx gxVar = new gx(this, context, this.K0);
        this.p1 = gxVar;
        this.F1 = new hn(0.0f, gxVar, 0L, 1250L, i83.i);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, cm.m, i2, 0);
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        this.b.setWillNotDraw(false);
        gxVar.setWillNotDraw(false);
        gxVar.setSelectorRadius(cm.M(6.0f));
        m7c.l(gxVar, 20, j6c.c6, resourceProvider);
        gxVar.setPadding(cm.M(8.0f), 0, cm.M(8.0f), cm.M(this.A1 ? 8.0f : 68.0f));
        tg5 tg5Var = new tg5(8);
        this.w1 = tg5Var;
        gxVar.setLayoutManager(tg5Var);
        gxVar.i(new ls(this, (byte) 5));
        gxVar.l(new gs2(this, (byte) 9));
        e92 e92Var = new e92(this, arrayList, eVar, resourceProvider);
        gxVar.setOnItemClickListener(e92Var);
        gxVar.setOnItemLongClickListener(new p34(this, context, b));
        gxVar.setOnTouchListener(new h8(this, e92Var, (byte) 4));
        tg5Var.j1(false);
        tg5Var.O = new w34(this);
        this.x1 = new f87(gxVar, tg5Var);
        this.b.addView(gxVar, zdf.e(-1, -1, 51));
        View view = new View(context);
        this.r1 = view;
        m7c.h(j6c.P5, null, view);
        this.b.addView(view, zdf.a(-1.0f, 1.0f / cm.p, 80));
        view.setTranslationY(-cm.M(68.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s1 = frameLayout;
        m7c.h(j6c.b5, this.K0, frameLayout);
        this.b.addView(frameLayout, zdf.e(-1, 68, 87));
        TextView textView = new TextView(context);
        this.t1 = textView;
        textView.setVisibility(8);
        w2a e = b6c.e(j6c.u0(i, this.K0), 24.0f);
        i7c M3 = m7c.M(i);
        i7c e2 = m7c.e(i);
        f6c f6cVar2 = this.K0;
        textView.setBackground(e);
        m7c.j(textView, e, M3, e2, f6cVar2);
        m7c.X(textView, j6c.Bi, this.K0);
        textView.setTypeface(cm.o());
        textView.setGravity(17);
        nkf.b(textView, 0.02f, 1.2f);
        TextView l = wz8.l(frameLayout, textView, zdf.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f), context);
        this.u1 = l;
        l.setVisibility(8);
        int i3 = j6c.k7;
        w2a V = j6c.V(j6c.u0(i3, this.K0) & 268435455, 0, 0);
        i7c g = m7c.g(i3, 15);
        f6c f6cVar3 = this.K0;
        l.setBackground(V);
        m7c.j(l, V, null, g, f6cVar3);
        m7c.X(l, i3, this.K0);
        l.setTypeface(cm.o());
        l.setGravity(17);
        l.setClickable(true);
        frameLayout.addView(l, zdf.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 19.0f));
        d09 d09Var = new d09(this.K0, context, false);
        this.v1 = d09Var;
        d09Var.b(on6.M0(2131743387, null), new kk3(this, (byte) 6), false);
        d09Var.setIcon(R.raw.unlock_icon);
        d09Var.y.setClickable(true);
        frameLayout.addView(d09Var, zdf.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f));
    }

    public static void y0(final e eVar, TLObject tLObject, final boolean z, final ps2 ps2Var, final b24 b24Var) {
        int currentAccount;
        final View fragmentView;
        TLRPC.StickerSet stickerSet = null;
        if (eVar == null) {
            currentAccount = ztc.w0;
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
                Runnable runnable = (Runnable) l47.d0(i).X.f(stickerSet2.id);
                if (runnable != null) {
                    runnable.run();
                    if (ps2Var != null) {
                        ps2Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tL_messages_installStickerSet.stickerset = tL_inputStickerSetID;
                tL_inputStickerSetID.id = stickerSet2.id;
                tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_installStickerSet, new RequestDelegate() { // from class: r34
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                        final TLRPC.StickerSet stickerSet3 = TLRPC.StickerSet.this;
                        final boolean z2 = z;
                        final View view = fragmentView;
                        final e eVar2 = eVar;
                        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        final int i2 = i;
                        final ps2 ps2Var2 = ps2Var;
                        final b24 b24Var2 = b24Var;
                        cm.f3(new Runnable() { // from class: o34
                            @Override // java.lang.Runnable
                            public final void run() {
                                TLObject tLObject3 = tLObject2;
                                TLRPC.StickerSet stickerSet4 = TLRPC.StickerSet.this;
                                int i3 = stickerSet4.masks ? 1 : stickerSet4.emojis ? 5 : 0;
                                TLRPC.TL_error tL_error2 = tL_error;
                                View view2 = view;
                                e eVar3 = eVar2;
                                int i4 = i2;
                                ps2 ps2Var3 = ps2Var2;
                                try {
                                    if (tL_error2 == null) {
                                        if (z2 && view2 != null) {
                                            Context context = eVar3.getFragmentView().getContext();
                                            TLObject tLObject4 = tL_messages_stickerSet2;
                                            w41.g(eVar3, new elb(context, tLObject4 == null ? stickerSet4 : tLObject4, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject3 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                            l47.d0(i4).D1(eVar3, true, i3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject3);
                                        }
                                        if (ps2Var3 != null) {
                                            ps2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), on6.M0(2131751064, null), 0).show();
                                        if (ps2Var3 != null) {
                                            ps2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (ps2Var3 != null) {
                                        ps2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                }
                                l47.d0(i4).d1(i3, false, true, false, new gp3(b24Var2, (byte) 6));
                            }
                        });
                    }
                });
            }
        }
    }

    public final void C0() {
        e eVar = this.l1;
        if (eVar != null) {
            new m09(eVar, 11, false).show();
        } else if (getContext() instanceof LaunchActivity) {
            ((LaunchActivity) getContext()).t0(new PremiumPreviewFragment(0, null));
        }
    }

    public final void D0() {
        final byte b;
        TLRPC.StickerSet stickerSet;
        if (this.s1 == null) {
            return;
        }
        u34 u34Var = this.n1;
        ArrayList arrayList = u34Var.b == null ? new ArrayList() : new ArrayList(u34Var.b);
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
        l47 d0 = l47.d0(this.a);
        final ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i2);
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null) {
                if (d0.D0(stickerSet.id, true)) {
                    arrayList2.add(tL_messages_stickerSet);
                } else {
                    arrayList3.add(tL_messages_stickerSet);
                }
            }
        }
        final ArrayList arrayList4 = new ArrayList(arrayList3);
        boolean z = u34Var.a != null && arrayList.size() == u34Var.a.size();
        if (!this.L1 && z && this.K1 == null) {
            this.K1 = ValueAnimator.ofFloat(this.C1, 1.0f);
            this.b.getY();
            this.K1.addUpdateListener(new h12(this, (byte) 22));
            this.K1.setDuration(250L);
            this.K1.setInterpolator(i83.h);
            this.K1.start();
        }
        this.L1 = z;
        gx gxVar = this.p1;
        if (!z) {
            gxVar.setAlpha(0.0f);
        } else if (this.H1 >= 0) {
            int K0 = this.w1.K0();
            int E = this.q1.E(this.H1);
            if (Math.abs(K0 - E) > 54) {
                int i3 = K0 < E ? 0 : 1;
                f87 f87Var = this.x1;
                f87Var.b = i3;
                f87Var.d(E, (cm.q.y / 2) - cm.M(170.0f), false, false);
            } else {
                gxVar.E0(E);
            }
            this.D1 = this.q1.E(this.H1);
            y34 y34Var = this.q1;
            int i4 = this.H1;
            h44 h44Var = y34Var.c;
            boolean z2 = h44Var.B1;
            u34 u34Var2 = h44Var.n1;
            int i5 = z2 ? 2 : 1;
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = u34Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (u34Var2.c.length > 1) {
                    size = Math.min(h44Var.w1.J << 1, size);
                }
                if (i6 == i4) {
                    i5 = i5 + size + 1;
                    break;
                } else {
                    i5 += size + 2;
                    i6++;
                }
            }
            this.E1 = i5;
            this.F1.e(true, 1.0f);
            gxVar.invalidate();
            this.H1 = -1;
        }
        boolean z3 = this.L1;
        d09 d09Var = this.v1;
        TextView textView = this.t1;
        TextView textView2 = this.u1;
        if (!z3 || this.A1) {
            d09Var.setVisibility(8);
            textView.setVisibility(8);
            textView2.setVisibility(8);
            F0(false);
            return;
        }
        d09Var.setVisibility(4);
        if (arrayList4.size() > 0) {
            textView.setVisibility(0);
            textView2.setVisibility(8);
            if (arrayList4.size() == 1) {
                textView.setText(on6.G(((TLRPC.TL_messages_stickerSet) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
            } else {
                textView.setText(on6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
            }
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: q34
                public final /* synthetic */ h44 b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r15v3, types: [boolean[], java.io.Serializable] */
                /* JADX WARN: Type inference failed for: r7v8, types: [int[], java.io.Serializable] */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                    int i7;
                    boolean z4;
                    byte b3 = b2;
                    h44 h44Var2 = this.b;
                    int i8 = 0;
                    boolean z5 = true;
                    switch (b3) {
                        case 0:
                            ArrayList arrayList5 = arrayList4;
                            int size2 = arrayList5.size();
                            int[] iArr = new int[2];
                            while (i8 < arrayList5.size()) {
                                h44.y0(h44Var2.l1, (TLObject) arrayList5.get(i8), size2 == 1, size2 > 1 ? new ps2(h44Var2, iArr, size2, arrayList5) : null, null);
                                i8++;
                            }
                            h44Var2.A0(true);
                            if (size2 <= 1) {
                                h44Var2.dismiss();
                                break;
                            }
                            break;
                        default:
                            h44Var2.dismiss();
                            e eVar = h44Var2.l1;
                            ArrayList arrayList6 = arrayList4;
                            if (eVar != null) {
                                l47 d02 = l47.d0(eVar.getCurrentAccount());
                                Context context = eVar.getContext();
                                ArrayList[] arrayListArr2 = d02.K;
                                if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) y40.g(1, arrayList6)) != null) {
                                    TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                                    int i9 = stickerSet2.masks ? 1 : stickerSet2.emojis ? 5 : 0;
                                    for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                                        ((TLRPC.TL_messages_stickerSet) arrayList6.get(i10)).set.archived = false;
                                    }
                                    ?? r7 = new int[arrayList6.size()];
                                    int i11 = 0;
                                    while (i11 < arrayListArr2[i9].size()) {
                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayListArr2[i9].get(i11);
                                        int i12 = i8;
                                        while (true) {
                                            if (i12 < arrayList6.size()) {
                                                i7 = i8;
                                                z4 = z5;
                                                if (tL_messages_stickerSet3.set.id == ((TLRPC.TL_messages_stickerSet) arrayList6.get(i12)).set.id) {
                                                    r7[i12] = i11;
                                                    arrayListArr2[i9].remove(i11);
                                                    d02.M.l(tL_messages_stickerSet3.set.id);
                                                    d02.N.l(tL_messages_stickerSet3.set.id);
                                                    d02.R.remove(tL_messages_stickerSet3.set.short_name);
                                                } else {
                                                    i12++;
                                                    i8 = i7;
                                                    z5 = z4;
                                                }
                                            } else {
                                                i7 = i8;
                                                z4 = z5;
                                            }
                                        }
                                        i11++;
                                        i8 = i7;
                                        z5 = z4;
                                    }
                                    boolean z6 = i8;
                                    int i13 = z5;
                                    ArrayList arrayList7 = arrayListArr2[i9];
                                    int i14 = d02.c0[i9];
                                    long[] jArr = d02.b0;
                                    int i15 = i9;
                                    long s = l47.s(arrayList7);
                                    jArr[i15] = s;
                                    d02.N1(i15, i14, s, arrayList7);
                                    v18 notificationCenter = d02.getNotificationCenter();
                                    Object[] objArr = new Object[2];
                                    objArr[z6 ? 1 : 0] = Integer.valueOf(i15);
                                    objArr[i13] = Boolean.TRUE;
                                    notificationCenter.k(63, objArr);
                                    for (int i16 = z6 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                        d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                    }
                                    elb elbVar = new elb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                    ?? r15 = new boolean[i13];
                                    u41 u41Var = new u41(null, context, z6);
                                    u41Var.b = new gp6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                    u41Var.c = new sx2(d02, (boolean[]) r15, arrayList6, context, eVar, i15);
                                    elbVar.setButton(u41Var);
                                    for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                        d02.X.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new nd6(u41Var, (byte) 23));
                                    }
                                    w41.g(eVar, elbVar, 2750).j();
                                }
                            } else {
                                int i18 = 0;
                                while (i18 < arrayList6.size()) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                    Context context2 = h44Var2.getContext();
                                    boolean z7 = i18 == 0;
                                    if (tL_messages_stickerSet4 != null) {
                                        l47.d0(ztc.w0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                    }
                                    i18++;
                                }
                            }
                            h44Var2.A0(false);
                            break;
                    }
                }
            });
            F0(true);
            return;
        }
        if (arrayList2.size() <= 0) {
            textView.setVisibility(8);
            textView2.setVisibility(8);
            F0(false);
            return;
        }
        textView.setVisibility(8);
        textView2.setVisibility(0);
        if (arrayList2.size() == 1) {
            textView2.setText(on6.G(((TLRPC.TL_messages_stickerSet) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
        } else {
            textView2.setText(on6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
        }
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: q34
            public final /* synthetic */ h44 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r15v3, types: [boolean[], java.io.Serializable] */
            /* JADX WARN: Type inference failed for: r7v8, types: [int[], java.io.Serializable] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                int i7;
                boolean z4;
                byte b3 = b;
                h44 h44Var2 = this.b;
                int i8 = 0;
                boolean z5 = true;
                switch (b3) {
                    case 0:
                        ArrayList arrayList5 = arrayList2;
                        int size2 = arrayList5.size();
                        int[] iArr = new int[2];
                        while (i8 < arrayList5.size()) {
                            h44.y0(h44Var2.l1, (TLObject) arrayList5.get(i8), size2 == 1, size2 > 1 ? new ps2(h44Var2, iArr, size2, arrayList5) : null, null);
                            i8++;
                        }
                        h44Var2.A0(true);
                        if (size2 <= 1) {
                            h44Var2.dismiss();
                            break;
                        }
                        break;
                    default:
                        h44Var2.dismiss();
                        e eVar = h44Var2.l1;
                        ArrayList arrayList6 = arrayList2;
                        if (eVar != null) {
                            l47 d02 = l47.d0(eVar.getCurrentAccount());
                            Context context = eVar.getContext();
                            ArrayList[] arrayListArr2 = d02.K;
                            if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) y40.g(1, arrayList6)) != null) {
                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                                int i9 = stickerSet2.masks ? 1 : stickerSet2.emojis ? 5 : 0;
                                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                                    ((TLRPC.TL_messages_stickerSet) arrayList6.get(i10)).set.archived = false;
                                }
                                ?? r7 = new int[arrayList6.size()];
                                int i11 = 0;
                                while (i11 < arrayListArr2[i9].size()) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayListArr2[i9].get(i11);
                                    int i12 = i8;
                                    while (true) {
                                        if (i12 < arrayList6.size()) {
                                            i7 = i8;
                                            z4 = z5;
                                            if (tL_messages_stickerSet3.set.id == ((TLRPC.TL_messages_stickerSet) arrayList6.get(i12)).set.id) {
                                                r7[i12] = i11;
                                                arrayListArr2[i9].remove(i11);
                                                d02.M.l(tL_messages_stickerSet3.set.id);
                                                d02.N.l(tL_messages_stickerSet3.set.id);
                                                d02.R.remove(tL_messages_stickerSet3.set.short_name);
                                            } else {
                                                i12++;
                                                i8 = i7;
                                                z5 = z4;
                                            }
                                        } else {
                                            i7 = i8;
                                            z4 = z5;
                                        }
                                    }
                                    i11++;
                                    i8 = i7;
                                    z5 = z4;
                                }
                                boolean z6 = i8;
                                int i13 = z5;
                                ArrayList arrayList7 = arrayListArr2[i9];
                                int i14 = d02.c0[i9];
                                long[] jArr = d02.b0;
                                int i15 = i9;
                                long s = l47.s(arrayList7);
                                jArr[i15] = s;
                                d02.N1(i15, i14, s, arrayList7);
                                v18 notificationCenter = d02.getNotificationCenter();
                                Object[] objArr = new Object[2];
                                objArr[z6 ? 1 : 0] = Integer.valueOf(i15);
                                objArr[i13] = Boolean.TRUE;
                                notificationCenter.k(63, objArr);
                                for (int i16 = z6 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                    d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                }
                                elb elbVar = new elb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                ?? r15 = new boolean[i13];
                                u41 u41Var = new u41(null, context, z6);
                                u41Var.b = new gp6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                u41Var.c = new sx2(d02, (boolean[]) r15, arrayList6, context, eVar, i15);
                                elbVar.setButton(u41Var);
                                for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                    d02.X.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new nd6(u41Var, (byte) 23));
                                }
                                w41.g(eVar, elbVar, 2750).j();
                            }
                        } else {
                            int i18 = 0;
                            while (i18 < arrayList6.size()) {
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                Context context2 = h44Var2.getContext();
                                boolean z7 = i18 == 0;
                                if (tL_messages_stickerSet4 != null) {
                                    l47.d0(ztc.w0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                }
                                i18++;
                            }
                        }
                        h44Var2.A0(false);
                        break;
                }
            }
        });
        F0(true);
    }

    public final void E0(boolean z) {
        boolean z2 = cm.B(j6c.u0(j6c.b5, this.K0)) > 0.721f;
        boolean z3 = cm.B(j6c.s(j6c.u0(j6c.m8, this.K0), 855638016)) > 0.721f;
        if (!z) {
            z2 = z3;
        }
        cm.o3(this, z2);
    }

    public final void F0(boolean z) {
        boolean z2 = !this.I1 && z;
        float M = this.u1.getVisibility() == 0 ? cm.M(19.0f) : 0;
        boolean z3 = this.A1;
        gx gxVar = this.p1;
        FrameLayout frameLayout = this.s1;
        View view = this.r1;
        float f = 0.0f;
        if (z2) {
            ViewPropertyAnimator duration = frameLayout.animate().translationY(z ? M : cm.M(16.0f)).alpha(z ? 1.0f : 0.0f).setDuration(250L);
            i83 i83Var = i83.h;
            duration.setInterpolator(i83Var).start();
            view.animate().translationY(z ? -(cm.M(68.0f) - M) : 0.0f).alpha(z ? 1.0f : 0.0f).setDuration(250L).setInterpolator(i83Var).start();
            ViewPropertyAnimator animate = gxVar.animate();
            if (!z3 && !z) {
                f = cm.M(68.0f) - M;
            }
            animate.translationY(f).setDuration(250L).setInterpolator(i83Var).start();
        } else {
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setTranslationY(z ? M : cm.M(16.0f));
            view.setAlpha(z ? 1.0f : 0.0f);
            view.setTranslationY(z ? -(cm.M(68.0f) - M) : 0.0f);
            if (!z3 && !z) {
                f = cm.M(68.0f) - M;
            }
            gxVar.setTranslationY(f);
        }
        this.I1 = z;
    }

    @Override // jz0
    public final int J() {
        gx gxVar = this.p1;
        int measuredHeight = (gxVar == null ? 0 : gxVar.getMeasuredHeight()) - x0();
        ViewGroup viewGroup = this.b;
        return cm.M(8.0f) + measuredHeight + (viewGroup != null ? viewGroup.getPaddingTop() : 0) + cm.n;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        d44 d44Var;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        if (i != v18.z0) {
            return;
        }
        int i3 = 0;
        while (true) {
            gx gxVar = this.p1;
            if (i3 >= gxVar.getChildCount()) {
                D0();
                return;
            }
            View childAt = gxVar.getChildAt(i3);
            if ((childAt instanceof d44) && (tL_messages_stickerSet = (d44Var = (d44) childAt).r) != null && tL_messages_stickerSet.set != null) {
                d44Var.a(l47.d0(this.a).D0(d44Var.r.set.id, true), true);
            }
            i3++;
        }
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public void dismiss() {
        z34 z34Var = this.o1;
        if (z34Var != null && z34Var.s) {
            z34Var.s = false;
            z34Var.invalidate();
        }
        super.dismiss();
        u34 u34Var = this.n1;
        if (u34Var != null) {
            v18.f(u34Var.d).n(u34Var, v18.D0);
        }
        v18.e().k(v18.m1, 4);
    }

    @Override // jz0
    public final void k0() {
        Boolean bool;
        try {
            super.k0();
            ql2 ql2Var = this.y1;
            if (ql2Var != null) {
                ql2Var.b(j6c.u0(j6c.xi, this.K0));
            }
            z34 z34Var = this.o1;
            if (z34Var != null && (bool = z34Var.c) != null) {
                E0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.a).b(this, v18.z0);
    }

    @Override // jz0, android.app.Dialog
    public final void onBackPressed() {
        if (n03.e().E) {
            n03.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.a).n(this, v18.z0);
    }

    @Override // jz0, android.app.Dialog
    public final void show() {
        TLRPC.StickerSet stickerSet;
        super.show();
        y34 y34Var = new y34(this);
        this.q1 = y34Var;
        this.p1.setAdapter(y34Var);
        byte b = 0;
        v18.e().k(v18.l1, 4);
        u34 u34Var = this.n1;
        if (!u34Var.e) {
            u34Var.e = true;
            h44 h44Var = u34Var.f;
            int i = u34Var.d;
            u34Var.b = new ArrayList(u34Var.a.size());
            u34Var.c = new ArrayList[u34Var.a.size()];
            v18.f(i).b(u34Var, 67);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < u34Var.c.length) {
                    TLRPC.TL_messages_stickerSet m0 = l47.d0(i).m0((TLRPC.InputStickerSet) u34Var.a.get(i2), null, false, false, new py1((Object) u34Var, (Object) zArr, (byte) 17));
                    if (u34Var.c.length != 1 || m0 == null || (stickerSet = m0.set) == null || stickerSet.emojis) {
                        u34Var.b.add(m0);
                        u34Var.a(i2, m0);
                        i2++;
                    } else {
                        cm.f3(new e44(u34Var, b));
                        Context context = h44Var.getContext();
                        e eVar = h44Var.l1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) u34Var.a.get(i2);
                        e eVar2 = h44Var.l1;
                        new lmb(context, eVar, inputStickerSet, null, eVar2 instanceof zw1 ? ((zw1) eVar2).d0 : null, h44Var.K0).show();
                    }
                } else {
                    h44 h44Var2 = u34Var.h;
                    h44Var2.D0();
                    gx gxVar = h44Var2.p1;
                    if (gxVar != null && gxVar.getAdapter() != null) {
                        gxVar.getAdapter().f();
                    }
                }
            }
        }
        D0();
        e eVar3 = this.l1;
        l47.d0(eVar3 == null ? ztc.w0 : eVar3.getCurrentAccount()).D(5);
    }

    public final int x0() {
        if (this.b == null) {
            return 0;
        }
        gx gxVar = this.p1;
        if (gxVar == null || gxVar.getChildCount() < 1) {
            return this.b.getPaddingTop();
        }
        View childAt = gxVar.getChildAt(0);
        q92 q92Var = this.m1;
        return childAt != q92Var ? this.b.getPaddingTop() : q92Var.getBottom() + ((int) gxVar.getY());
    }

    @Override // jz0
    public final boolean z() {
        return false;
    }

    public void B0() {
    }

    public void A0(boolean z) {
    }
}
