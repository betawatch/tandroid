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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class o04 extends ky0 implements as7 {
    public static Pattern L1;
    public int A1;
    public int B1;
    public final tm C1;
    public final zz3 D1;
    public int E1;
    public boolean F1;
    public long G1;
    public ValueAnimator H1;
    public boolean I1;
    public PorterDuffColorFilter J1;
    public int K1;
    public LongSparseArray h1;
    public final e i1;
    public final h82 j1;
    public final a04 k1;
    public final g04 l1;
    public final tw m1;
    public e04 n1;
    public final View o1;
    public final FrameLayout p1;
    public final TextView q1;
    public final TextView r1;
    public final up8 s1;
    public final m95 t1;
    public final e07 u1;
    public final sj2 v1;
    public m8 w1;
    public final boolean x1;
    public boolean y1;
    public float z1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o04(e eVar, Context context, stb stbVar, ArrayList arrayList) {
        super(1, r4, context, false);
        stb resourceProvider = (eVar == null || eVar.getResourceProvider() == null) ? stbVar : eVar.getResourceProvider();
        this.A1 = -1;
        this.B1 = -1;
        this.D1 = new zz3(this);
        this.E1 = -1;
        this.F1 = false;
        this.I1 = true;
        this.i1 = eVar;
        F();
        if (arrayList != null) {
            this.x1 = arrayList.size() > 1;
        }
        this.k1 = new a04(this, this.a, arrayList);
        float M = ol.M(32.0f);
        float M2 = ol.M(3.5f);
        int i = xtb.Fi;
        this.v1 = new sj2(M, M2, xtb.v0(i, this.H0));
        g04 g04Var = new g04(this, context);
        this.l1 = g04Var;
        this.b = g04Var;
        this.j1 = new h82(context, (byte) 8);
        tw twVar = new tw(this, context, this.H0);
        this.m1 = twVar;
        this.C1 = new tm(0.0f, twVar, 0L, 1250L, j63.i);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, ol.m, i2, 0);
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        this.b.setWillNotDraw(false);
        twVar.setWillNotDraw(false);
        twVar.setSelectorRadius(ol.M(6.0f));
        vub.l(twVar, 20, xtb.i6, resourceProvider);
        twVar.setPadding(ol.M(8.0f), 0, ol.M(8.0f), ol.M(this.x1 ? 8.0f : 68.0f));
        m95 m95Var = new m95(8);
        this.t1 = m95Var;
        twVar.setLayoutManager(m95Var);
        byte b = 4;
        twVar.i(new wr(this, b));
        twVar.j(new gq2(this, (byte) 9));
        v72 v72Var = new v72(this, arrayList, eVar, resourceProvider);
        twVar.setOnItemClickListener(v72Var);
        twVar.setOnItemLongClickListener(new e92((Object) this, (Object) context, (byte) 29));
        twVar.setOnTouchListener(new f8(this, v72Var, b));
        m95Var.j1(false);
        m95Var.O = new c04(this);
        this.u1 = new e07(twVar, m95Var);
        this.b.addView(twVar, tye.e(-1, -1, 51));
        View view = new View(context);
        this.o1 = view;
        vub.h(xtb.V5, null, view);
        this.b.addView(view, tye.a(-1.0f, 1.0f / ol.p, 80));
        view.setTranslationY(-ol.M(68.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.p1 = frameLayout;
        vub.h(xtb.h5, this.H0, frameLayout);
        this.b.addView(frameLayout, tye.e(-1, 68, 87));
        TextView textView = new TextView(context);
        this.q1 = textView;
        textView.setVisibility(8);
        eg0 e = otb.e(xtb.v0(i, this.H0), 24.0f);
        rub M3 = vub.M(i);
        rub e2 = vub.e(i);
        stb stbVar2 = this.H0;
        textView.setBackground(e);
        vub.j(textView, e, M3, e2, stbVar2);
        vub.X(textView, xtb.Ji, this.H0);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        e5f.b(textView, 0.02f, 1.2f);
        TextView l = op8.l(frameLayout, textView, tye.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f), context);
        this.r1 = l;
        l.setVisibility(8);
        int i3 = xtb.q7;
        eg0 Y = xtb.Y(xtb.v0(i3, this.H0) & 268435455, 0, 0);
        rub g = vub.g(i3, 15);
        stb stbVar3 = this.H0;
        l.setBackground(Y);
        vub.j(l, Y, null, g, stbVar3);
        vub.X(l, i3, this.H0);
        l.setTypeface(ol.o());
        l.setGravity(17);
        l.setClickable(true);
        frameLayout.addView(l, tye.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 19.0f));
        up8 up8Var = new up8(this.H0, context, false);
        this.s1 = up8Var;
        up8Var.b(pf6.M0(2131743506, null), new kj3(this, (byte) 5), false);
        up8Var.setIcon(R.raw.unlock_icon);
        up8Var.w.setClickable(true);
        frameLayout.addView(up8Var, tye.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f));
    }

    public static void z0(final e eVar, TLObject tLObject, final boolean z, final pq2 pq2Var, final xx3 xx3Var) {
        int currentAccount;
        final View fragmentView;
        TLRPC.StickerSet stickerSet = null;
        if (eVar == null) {
            currentAccount = ygc.t0;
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
                Runnable runnable = (Runnable) hw6.d0(i).U.f(stickerSet2.id);
                if (runnable != null) {
                    runnable.run();
                    if (pq2Var != null) {
                        pq2Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tL_messages_installStickerSet.stickerset = tL_inputStickerSetID;
                tL_inputStickerSetID.id = stickerSet2.id;
                tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_installStickerSet, new RequestDelegate() { // from class: yz3
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                        final TLRPC.StickerSet stickerSet3 = TLRPC.StickerSet.this;
                        final boolean z2 = z;
                        final View view = fragmentView;
                        final e eVar2 = eVar;
                        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        final int i2 = i;
                        final pq2 pq2Var2 = pq2Var;
                        final xx3 xx3Var2 = xx3Var;
                        ol.d3(new Runnable() { // from class: wz3
                            @Override // java.lang.Runnable
                            public final void run() {
                                TLObject tLObject3 = tLObject2;
                                TLRPC.StickerSet stickerSet4 = TLRPC.StickerSet.this;
                                int i3 = stickerSet4.masks ? 1 : stickerSet4.emojis ? 5 : 0;
                                TLRPC.TL_error tL_error2 = tL_error;
                                View view2 = view;
                                e eVar3 = eVar2;
                                int i4 = i2;
                                pq2 pq2Var3 = pq2Var2;
                                try {
                                    if (tL_error2 == null) {
                                        if (z2 && view2 != null) {
                                            Context context = eVar3.getFragmentView().getContext();
                                            TLObject tLObject4 = tL_messages_stickerSet2;
                                            t31.g(eVar3, new g9b(context, tLObject4 == null ? stickerSet4 : tLObject4, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject3 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                            hw6.d0(i4).D1(eVar3, true, i3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject3);
                                        }
                                        if (pq2Var3 != null) {
                                            pq2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), pf6.M0(2131751062, null), 0).show();
                                        if (pq2Var3 != null) {
                                            pq2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (pq2Var3 != null) {
                                        pq2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    ve4.g(e, true);
                                }
                                hw6.d0(i4).d1(i3, false, true, false, new wl3(xx3Var2, (byte) 6));
                            }
                        });
                    }
                });
            }
        }
    }

    public final void C0() {
        e eVar = this.i1;
        if (eVar != null) {
            new dq8(eVar, 11, false).show();
        } else if (getContext() instanceof LaunchActivity) {
            ((LaunchActivity) getContext()).t0(new PremiumPreviewFragment(0, null));
        }
    }

    public final void D0() {
        final byte b;
        TLRPC.StickerSet stickerSet;
        if (this.p1 == null) {
            return;
        }
        a04 a04Var = this.k1;
        ArrayList arrayList = a04Var.b == null ? new ArrayList() : new ArrayList(a04Var.b);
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
        hw6 d0 = hw6.d0(this.a);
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
        boolean z = a04Var.a != null && arrayList.size() == a04Var.a.size();
        if (!this.I1 && z && this.H1 == null) {
            this.H1 = ValueAnimator.ofFloat(this.z1, 1.0f);
            this.b.getY();
            this.H1.addUpdateListener(new gt1(this, (byte) 22));
            this.H1.setDuration(250L);
            this.H1.setInterpolator(j63.h);
            this.H1.start();
        }
        this.I1 = z;
        tw twVar = this.m1;
        if (!z) {
            twVar.setAlpha(0.0f);
        } else if (this.E1 >= 0) {
            int K0 = this.t1.K0();
            int E = this.n1.E(this.E1);
            if (Math.abs(K0 - E) > 54) {
                int i3 = K0 < E ? 0 : 1;
                e07 e07Var = this.u1;
                e07Var.b = i3;
                e07Var.o(E, (ol.q.y / 2) - ol.M(170.0f), false, false);
            } else {
                twVar.C0(E);
            }
            this.A1 = this.n1.E(this.E1);
            e04 e04Var = this.n1;
            int i4 = this.E1;
            o04 o04Var = e04Var.c;
            boolean z2 = o04Var.y1;
            a04 a04Var2 = o04Var.k1;
            int i5 = z2 ? 2 : 1;
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = a04Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (a04Var2.c.length > 1) {
                    size = Math.min(o04Var.t1.J << 1, size);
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
            this.C1.e(true, 1.0f);
            twVar.invalidate();
            this.E1 = -1;
        }
        boolean z3 = this.I1;
        up8 up8Var = this.s1;
        TextView textView = this.q1;
        TextView textView2 = this.r1;
        if (!z3 || this.x1) {
            up8Var.setVisibility(8);
            textView.setVisibility(8);
            textView2.setVisibility(8);
            F0(false);
            return;
        }
        up8Var.setVisibility(4);
        if (arrayList4.size() > 0) {
            textView.setVisibility(0);
            textView2.setVisibility(8);
            if (arrayList4.size() == 1) {
                textView.setText(pf6.G(((TLRPC.TL_messages_stickerSet) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
            } else {
                textView.setText(pf6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
            }
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: xz3
                public final /* synthetic */ o04 b;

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
                    o04 o04Var2 = this.b;
                    int i8 = 0;
                    boolean z5 = true;
                    switch (b3) {
                        case 0:
                            ArrayList arrayList5 = arrayList4;
                            int size2 = arrayList5.size();
                            int[] iArr = new int[2];
                            while (i8 < arrayList5.size()) {
                                o04.z0(o04Var2.i1, (TLObject) arrayList5.get(i8), size2 == 1, size2 > 1 ? new pq2(o04Var2, iArr, size2, arrayList5) : null, null);
                                i8++;
                            }
                            o04Var2.A0(true);
                            if (size2 <= 1) {
                                o04Var2.dismiss();
                                break;
                            }
                            break;
                        default:
                            o04Var2.dismiss();
                            e eVar = o04Var2.i1;
                            ArrayList arrayList6 = arrayList4;
                            if (eVar != null) {
                                hw6 d02 = hw6.d0(eVar.getCurrentAccount());
                                Context context = eVar.getContext();
                                ArrayList[] arrayListArr2 = d02.H;
                                if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) z00.g(1, arrayList6)) != null) {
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
                                                    d02.J.l(tL_messages_stickerSet3.set.id);
                                                    d02.K.l(tL_messages_stickerSet3.set.id);
                                                    d02.O.remove(tL_messages_stickerSet3.set.short_name);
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
                                    int i14 = d02.Z[i9];
                                    long[] jArr = d02.Y;
                                    int i15 = i9;
                                    long s = hw6.s(arrayList7);
                                    jArr[i15] = s;
                                    d02.N1(i15, i14, s, arrayList7);
                                    es7 notificationCenter = d02.getNotificationCenter();
                                    Object[] objArr = new Object[2];
                                    objArr[z6 ? 1 : 0] = Integer.valueOf(i15);
                                    objArr[i13] = Boolean.TRUE;
                                    notificationCenter.k(61, objArr);
                                    for (int i16 = z6 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                        d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                    }
                                    g9b g9bVar = new g9b(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                    ?? r15 = new boolean[i13];
                                    r31 r31Var = new r31(null, context, z6);
                                    r31Var.b = new gh6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                    r31Var.c = new sv2(d02, (boolean[]) r15, arrayList6, context, eVar, i15);
                                    g9bVar.setButton(r31Var);
                                    for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                        d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new qc6(r31Var, (byte) 19));
                                    }
                                    t31.g(eVar, g9bVar, 2750).j();
                                }
                            } else {
                                int i18 = 0;
                                while (i18 < arrayList6.size()) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                    Context context2 = o04Var2.getContext();
                                    boolean z7 = i18 == 0;
                                    if (tL_messages_stickerSet4 != null) {
                                        hw6.d0(ygc.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                    }
                                    i18++;
                                }
                            }
                            o04Var2.A0(false);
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
            textView2.setText(pf6.G(((TLRPC.TL_messages_stickerSet) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
        } else {
            textView2.setText(pf6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
        }
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: xz3
            public final /* synthetic */ o04 b;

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
                o04 o04Var2 = this.b;
                int i8 = 0;
                boolean z5 = true;
                switch (b3) {
                    case 0:
                        ArrayList arrayList5 = arrayList2;
                        int size2 = arrayList5.size();
                        int[] iArr = new int[2];
                        while (i8 < arrayList5.size()) {
                            o04.z0(o04Var2.i1, (TLObject) arrayList5.get(i8), size2 == 1, size2 > 1 ? new pq2(o04Var2, iArr, size2, arrayList5) : null, null);
                            i8++;
                        }
                        o04Var2.A0(true);
                        if (size2 <= 1) {
                            o04Var2.dismiss();
                            break;
                        }
                        break;
                    default:
                        o04Var2.dismiss();
                        e eVar = o04Var2.i1;
                        ArrayList arrayList6 = arrayList2;
                        if (eVar != null) {
                            hw6 d02 = hw6.d0(eVar.getCurrentAccount());
                            Context context = eVar.getContext();
                            ArrayList[] arrayListArr2 = d02.H;
                            if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) z00.g(1, arrayList6)) != null) {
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
                                                d02.J.l(tL_messages_stickerSet3.set.id);
                                                d02.K.l(tL_messages_stickerSet3.set.id);
                                                d02.O.remove(tL_messages_stickerSet3.set.short_name);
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
                                int i14 = d02.Z[i9];
                                long[] jArr = d02.Y;
                                int i15 = i9;
                                long s = hw6.s(arrayList7);
                                jArr[i15] = s;
                                d02.N1(i15, i14, s, arrayList7);
                                es7 notificationCenter = d02.getNotificationCenter();
                                Object[] objArr = new Object[2];
                                objArr[z6 ? 1 : 0] = Integer.valueOf(i15);
                                objArr[i13] = Boolean.TRUE;
                                notificationCenter.k(61, objArr);
                                for (int i16 = z6 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                    d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                }
                                g9b g9bVar = new g9b(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                ?? r15 = new boolean[i13];
                                r31 r31Var = new r31(null, context, z6);
                                r31Var.b = new gh6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                r31Var.c = new sv2(d02, (boolean[]) r15, arrayList6, context, eVar, i15);
                                g9bVar.setButton(r31Var);
                                for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                    d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new qc6(r31Var, (byte) 19));
                                }
                                t31.g(eVar, g9bVar, 2750).j();
                            }
                        } else {
                            int i18 = 0;
                            while (i18 < arrayList6.size()) {
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                Context context2 = o04Var2.getContext();
                                boolean z7 = i18 == 0;
                                if (tL_messages_stickerSet4 != null) {
                                    hw6.d0(ygc.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                }
                                i18++;
                            }
                        }
                        o04Var2.A0(false);
                        break;
                }
            }
        });
        F0(true);
    }

    public final void E0(boolean z) {
        boolean z2 = ol.B(xtb.v0(xtb.h5, this.H0)) > 0.721f;
        boolean z3 = ol.B(xtb.v(xtb.v0(xtb.s8, this.H0), 855638016)) > 0.721f;
        if (!z) {
            z2 = z3;
        }
        ol.m3(this, z2);
    }

    public final void F0(boolean z) {
        boolean z2 = !this.F1 && z;
        float M = this.r1.getVisibility() == 0 ? ol.M(19.0f) : 0;
        boolean z3 = this.x1;
        tw twVar = this.m1;
        FrameLayout frameLayout = this.p1;
        View view = this.o1;
        float f = 0.0f;
        if (z2) {
            ViewPropertyAnimator duration = frameLayout.animate().translationY(z ? M : ol.M(16.0f)).alpha(z ? 1.0f : 0.0f).setDuration(250L);
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).start();
            view.animate().translationY(z ? -(ol.M(68.0f) - M) : 0.0f).alpha(z ? 1.0f : 0.0f).setDuration(250L).setInterpolator(j63Var).start();
            ViewPropertyAnimator animate = twVar.animate();
            if (!z3 && !z) {
                f = ol.M(68.0f) - M;
            }
            animate.translationY(f).setDuration(250L).setInterpolator(j63Var).start();
        } else {
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setTranslationY(z ? M : ol.M(16.0f));
            view.setAlpha(z ? 1.0f : 0.0f);
            view.setTranslationY(z ? -(ol.M(68.0f) - M) : 0.0f);
            if (!z3 && !z) {
                f = ol.M(68.0f) - M;
            }
            twVar.setTranslationY(f);
        }
        this.F1 = z;
    }

    @Override // ky0
    public final int L() {
        tw twVar = this.m1;
        int measuredHeight = (twVar == null ? 0 : twVar.getMeasuredHeight()) - y0();
        ViewGroup viewGroup = this.b;
        return ol.M(8.0f) + measuredHeight + (viewGroup != null ? viewGroup.getPaddingTop() : 0) + ol.n;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        k04 k04Var;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        if (i != es7.x0) {
            return;
        }
        int i3 = 0;
        while (true) {
            tw twVar = this.m1;
            if (i3 >= twVar.getChildCount()) {
                D0();
                return;
            }
            View childAt = twVar.getChildAt(i3);
            if ((childAt instanceof k04) && (tL_messages_stickerSet = (k04Var = (k04) childAt).r) != null && tL_messages_stickerSet.set != null) {
                k04Var.a(hw6.d0(this.a).D0(k04Var.r.set.id, true), true);
            }
            i3++;
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public void dismiss() {
        g04 g04Var = this.l1;
        if (g04Var != null && g04Var.x) {
            g04Var.x = false;
            g04Var.invalidate();
        }
        super.dismiss();
        a04 a04Var = this.k1;
        if (a04Var != null) {
            es7.f(a04Var.d).n(a04Var, es7.B0);
        }
        es7.e().k(es7.k1, 4);
    }

    @Override // ky0
    public final void l0() {
        Boolean bool;
        try {
            super.l0();
            sj2 sj2Var = this.v1;
            if (sj2Var != null) {
                sj2Var.b(xtb.v0(xtb.Fi, this.H0));
            }
            g04 g04Var = this.l1;
            if (g04Var != null && (bool = g04Var.c) != null) {
                E0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.a).b(this, es7.x0);
    }

    @Override // ky0, android.app.Dialog
    public final void onBackPressed() {
        if (oy2.e().E) {
            oy2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.a).n(this, es7.x0);
    }

    @Override // ky0, android.app.Dialog
    public final void show() {
        TLRPC.StickerSet stickerSet;
        super.show();
        e04 e04Var = new e04(this);
        this.n1 = e04Var;
        this.m1.setAdapter(e04Var);
        byte b = 0;
        es7.e().k(es7.j1, 4);
        a04 a04Var = this.k1;
        if (!a04Var.e) {
            a04Var.e = true;
            o04 o04Var = a04Var.f;
            int i = a04Var.d;
            a04Var.b = new ArrayList(a04Var.a.size());
            a04Var.c = new ArrayList[a04Var.a.size()];
            es7.f(i).b(a04Var, 65);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < a04Var.c.length) {
                    TLRPC.TL_messages_stickerSet m0 = hw6.d0(i).m0((TLRPC.InputStickerSet) a04Var.a.get(i2), null, false, false, new ty1((Object) a04Var, (Object) zArr, (byte) 16));
                    if (a04Var.c.length != 1 || m0 == null || (stickerSet = m0.set) == null || stickerSet.emojis) {
                        a04Var.b.add(m0);
                        a04Var.a(i2, m0);
                        i2++;
                    } else {
                        ol.d3(new l04(a04Var, b));
                        Context context = o04Var.getContext();
                        e eVar = o04Var.i1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) a04Var.a.get(i2);
                        e eVar2 = o04Var.i1;
                        new nab(context, eVar, inputStickerSet, null, eVar2 instanceof bw1 ? ((bw1) eVar2).a0 : null, o04Var.H0).show();
                    }
                } else {
                    o04 o04Var2 = a04Var.h;
                    o04Var2.D0();
                    tw twVar = o04Var2.m1;
                    if (twVar != null && twVar.getAdapter() != null) {
                        twVar.getAdapter().f();
                    }
                }
            }
        }
        D0();
        e eVar3 = this.i1;
        hw6.d0(eVar3 == null ? ygc.t0 : eVar3.getCurrentAccount()).D(5);
    }

    public final int y0() {
        if (this.b == null) {
            return 0;
        }
        tw twVar = this.m1;
        if (twVar == null || twVar.getChildCount() < 1) {
            return this.b.getPaddingTop();
        }
        View childAt = twVar.getChildAt(0);
        h82 h82Var = this.j1;
        return childAt != h82Var ? this.b.getPaddingTop() : h82Var.getBottom() + ((int) twVar.getY());
    }

    @Override // ky0
    public final boolean z() {
        return false;
    }

    public void A0(boolean z) {
    }

    public void B0() {
    }
}
