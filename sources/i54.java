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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class i54 extends d01 implements a38 {
    public static Pattern O1;
    public final boolean A1;
    public boolean B1;
    public float C1;
    public int D1;
    public int E1;
    public final go F1;
    public final u44 G1;
    public int H1;
    public boolean I1;
    public long J1;
    public ValueAnimator K1;
    public boolean L1;
    public PorterDuffColorFilter M1;
    public int N1;
    public LongSparseArray k1;
    public final e l1;
    public final ga2 m1;
    public final v44 n1;
    public final a54 o1;
    public final fy p1;
    public z44 q1;
    public final View r1;
    public final FrameLayout s1;
    public final TextView t1;
    public final TextView u1;
    public final n19 v1;
    public final rh5 w1;
    public final j97 x1;
    public final lm2 y1;
    public o8 z1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public i54(e eVar, Context context, krd krdVar, ArrayList arrayList) {
        super(1, r4, context, false);
        krd resourceProvider = (eVar == null || eVar.getResourceProvider() == null) ? krdVar : eVar.getResourceProvider();
        byte b = 1;
        this.D1 = -1;
        this.E1 = -1;
        this.G1 = new u44(this);
        this.H1 = -1;
        this.I1 = false;
        this.L1 = true;
        this.l1 = eVar;
        D();
        if (arrayList != null) {
            this.A1 = arrayList.size() > 1;
        }
        this.n1 = new v44(this, this.a, arrayList);
        float M = an.M(32.0f);
        float M2 = an.M(3.5f);
        int i = ord.xi;
        this.y1 = new lm2(M, M2, ord.u0(i, this.K0));
        a54 a54Var = new a54(this, context);
        this.o1 = a54Var;
        this.b = a54Var;
        this.m1 = new ga2(context, (byte) 8);
        fy fyVar = new fy(this, context, this.K0);
        this.p1 = fyVar;
        this.F1 = new go(0.0f, fyVar, 0L, 1250L, d93.i);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, an.m, i2, 0);
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        this.b.setWillNotDraw(false);
        fyVar.setWillNotDraw(false);
        fyVar.setSelectorRadius(an.M(6.0f));
        qsd.l(fyVar, 20, ord.c6, resourceProvider);
        fyVar.setPadding(an.M(8.0f), 0, an.M(8.0f), an.M(this.A1 ? 8.0f : 68.0f));
        rh5 rh5Var = new rh5(8);
        this.w1 = rh5Var;
        fyVar.setLayoutManager(rh5Var);
        fyVar.i(new kt(this, (byte) 6));
        fyVar.l(new ts2(this, (byte) 10));
        u92 u92Var = new u92(this, arrayList, eVar, resourceProvider);
        fyVar.setOnItemClickListener(u92Var);
        fyVar.setOnItemLongClickListener(new j04(this, context, b));
        fyVar.setOnTouchListener(new h8(this, u92Var, (byte) 4));
        rh5Var.j1(false);
        rh5Var.O = new x44(this);
        this.x1 = new j97(fyVar, rh5Var);
        this.b.addView(fyVar, tzg.e(-1, -1, 51));
        View view = new View(context);
        this.r1 = view;
        qsd.h(ord.P5, null, view);
        this.b.addView(view, tzg.a(-1.0f, 1.0f / an.p, 80));
        view.setTranslationY(-an.M(68.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s1 = frameLayout;
        qsd.h(ord.b5, this.K0, frameLayout);
        this.b.addView(frameLayout, tzg.e(-1, 68, 87));
        TextView textView = new TextView(context);
        this.t1 = textView;
        textView.setVisibility(8);
        e4a e = grd.e(ord.u0(i, this.K0), 24.0f);
        msd M3 = qsd.M(i);
        msd e2 = qsd.e(i);
        krd krdVar2 = this.K0;
        textView.setBackground(e);
        qsd.j(textView, e, M3, e2, krdVar2);
        qsd.X(textView, ord.Bi, this.K0);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        m6h.b(textView, 0.02f, 1.2f);
        TextView m = g19.m(frameLayout, textView, tzg.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f), context);
        this.u1 = m;
        m.setVisibility(8);
        int i3 = ord.k7;
        e4a W = ord.W(ord.u0(i3, this.K0) & 268435455, 0, 0);
        msd g = qsd.g(i3, 15);
        krd krdVar3 = this.K0;
        m.setBackground(W);
        qsd.j(m, W, null, g, krdVar3);
        qsd.X(m, i3, this.K0);
        m.setTypeface(an.o());
        m.setGravity(17);
        m.setClickable(true);
        frameLayout.addView(m, tzg.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 19.0f));
        n19 n19Var = new n19(this.K0, context, false);
        this.v1 = n19Var;
        n19Var.b(qo6.M0(2131743314, null), new pk3(this, (byte) 7), false);
        n19Var.setIcon(R.raw.unlock_icon);
        n19Var.y.setClickable(true);
        frameLayout.addView(n19Var, tzg.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f));
    }

    public static void A0(final e eVar, TLObject tLObject, final boolean z, final kt2 kt2Var, final g24 g24Var) {
        int currentAccount;
        final View fragmentView;
        TLRPC.StickerSet stickerSet = null;
        if (eVar == null) {
            currentAccount = mfe.w0;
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
                Runnable runnable = (Runnable) q57.e0(i).X.f(stickerSet2.id);
                if (runnable != null) {
                    runnable.run();
                    if (kt2Var != null) {
                        kt2Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                z8d z8dVar = new z8d();
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                z8dVar.stickerset = tL_inputStickerSetID;
                tL_inputStickerSetID.id = stickerSet2.id;
                tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                ConnectionsManager.getInstance(i).sendRequest(z8dVar, new RequestDelegate() { // from class: t44
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                        final TLRPC.StickerSet stickerSet3 = TLRPC.StickerSet.this;
                        final boolean z2 = z;
                        final View view = fragmentView;
                        final e eVar2 = eVar;
                        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        final int i2 = i;
                        final kt2 kt2Var2 = kt2Var;
                        final g24 g24Var2 = g24Var;
                        an.h3(new Runnable() { // from class: r44
                            @Override // java.lang.Runnable
                            public final void run() {
                                TLObject tLObject3 = tLObject2;
                                TLRPC.StickerSet stickerSet4 = TLRPC.StickerSet.this;
                                int i3 = stickerSet4.masks ? 1 : stickerSet4.emojis ? 5 : 0;
                                TLRPC.TL_error tL_error2 = tL_error;
                                View view2 = view;
                                e eVar3 = eVar2;
                                int i4 = i2;
                                kt2 kt2Var3 = kt2Var2;
                                try {
                                    if (tL_error2 == null) {
                                        if (z2 && view2 != null) {
                                            Context context = eVar3.getFragmentView().getContext();
                                            TLObject tLObject4 = tL_messages_stickerSet2;
                                            q51.g(eVar3, new vmb(context, tLObject4 == null ? stickerSet4 : tLObject4, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject3 instanceof nnc) {
                                            q57.e0(i4).E1(eVar3, true, i3, (nnc) tLObject3);
                                        }
                                        if (kt2Var3 != null) {
                                            kt2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), qo6.M0(2131751028, null), 0).show();
                                        if (kt2Var3 != null) {
                                            kt2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (kt2Var3 != null) {
                                        kt2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                }
                                q57.e0(i4).e1(i3, false, true, false, new eq3(g24Var2, (byte) 6));
                            }
                        });
                    }
                });
            }
        }
    }

    public final void D0() {
        e eVar = this.l1;
        if (eVar != null) {
            new w19(eVar, 11, false).show();
        } else if (getContext() instanceof LaunchActivity) {
            ((LaunchActivity) getContext()).u0(new PremiumPreviewFragment(0, null));
        }
    }

    public final void E0() {
        final byte b;
        TLRPC.StickerSet stickerSet;
        if (this.s1 == null) {
            return;
        }
        v44 v44Var = this.n1;
        ArrayList arrayList = v44Var.b == null ? new ArrayList() : new ArrayList(v44Var.b);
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
        q57 e0 = q57.e0(this.a);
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
        boolean z = v44Var.a != null && arrayList.size() == v44Var.a.size();
        if (!this.L1 && z && this.K1 == null) {
            this.K1 = ValueAnimator.ofFloat(this.C1, 1.0f);
            this.b.getY();
            this.K1.addUpdateListener(new vu1(this, (byte) 23));
            this.K1.setDuration(250L);
            this.K1.setInterpolator(d93.h);
            this.K1.start();
        }
        this.L1 = z;
        fy fyVar = this.p1;
        if (!z) {
            fyVar.setAlpha(0.0f);
        } else if (this.H1 >= 0) {
            int K0 = this.w1.K0();
            int E = this.q1.E(this.H1);
            if (Math.abs(K0 - E) > 54) {
                int i3 = K0 < E ? 0 : 1;
                j97 j97Var = this.x1;
                j97Var.b = i3;
                j97Var.d(E, (an.q.y / 2) - an.M(170.0f), false, false);
            } else {
                fyVar.E0(E);
            }
            this.D1 = this.q1.E(this.H1);
            z44 z44Var = this.q1;
            int i4 = this.H1;
            i54 i54Var = z44Var.c;
            boolean z2 = i54Var.B1;
            v44 v44Var2 = i54Var.n1;
            int i5 = z2 ? 2 : 1;
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = v44Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (v44Var2.c.length > 1) {
                    size = Math.min(i54Var.w1.J << 1, size);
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
            this.F1.f(true, 1.0f);
            fyVar.invalidate();
            this.H1 = -1;
        }
        boolean z3 = this.L1;
        n19 n19Var = this.v1;
        TextView textView = this.t1;
        TextView textView2 = this.u1;
        if (!z3 || this.A1) {
            n19Var.setVisibility(8);
            textView.setVisibility(8);
            textView2.setVisibility(8);
            G0(false);
            return;
        }
        n19Var.setVisibility(4);
        if (arrayList4.size() > 0) {
            textView.setVisibility(0);
            textView2.setVisibility(8);
            if (arrayList4.size() == 1) {
                textView.setText(qo6.G(((TLRPC.TL_messages_stickerSet) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
            } else {
                textView.setText(qo6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
            }
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: s44
                public final /* synthetic */ i54 b;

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
                                i54 i54Var2 = this.b;
                                if (i9 >= size3) {
                                    i54Var2.B0(true);
                                    if (size2 <= 1) {
                                        i54Var2.dismiss();
                                        break;
                                    }
                                } else {
                                    i54.A0(i54Var2.l1, (TLObject) arrayList5.get(i9), size2 == 1, size2 > 1 ? new kt2(i54Var2, iArr, size2, arrayList5, (byte) 1) : null, null);
                                    i9++;
                                }
                            }
                            break;
                        default:
                            i54 i54Var3 = this.b;
                            i54Var3.dismiss();
                            e eVar = i54Var3.l1;
                            ArrayList arrayList6 = arrayList4;
                            if (eVar != null) {
                                q57 e02 = q57.e0(eVar.getCurrentAccount());
                                Context context = eVar.getContext();
                                ArrayList[] arrayListArr2 = e02.K;
                                if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) w50.g(1, arrayList6)) != null) {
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
                                                    e02.M.l(tL_messages_stickerSet3.set.id);
                                                    e02.N.l(tL_messages_stickerSet3.set.id);
                                                    e02.R.remove(tL_messages_stickerSet3.set.short_name);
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
                                    int i15 = e02.c0[i10];
                                    long[] jArr = e02.b0;
                                    long t = q57.t(arrayList7);
                                    jArr[i10] = t;
                                    int i16 = i10;
                                    e02.O1(i16, i15, t, arrayList7);
                                    e38 notificationCenter = e02.getNotificationCenter();
                                    Object[] objArr = new Object[2];
                                    objArr[z6 ? 1 : 0] = Integer.valueOf(i16);
                                    objArr[i14] = Boolean.TRUE;
                                    notificationCenter.k(63, objArr);
                                    for (int i17 = z6 ? 1 : 0; i17 < arrayList6.size(); i17++) {
                                        e02.j1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, i14);
                                    }
                                    vmb vmbVar = new vmb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                    ?? r14 = new boolean[i14];
                                    o51 o51Var = new o51(null, context, z6);
                                    o51Var.b = new iq6(e02, r14, arrayList6, i16, r8, (byte) 1);
                                    o51Var.c = new ny2(e02, (boolean[]) r14, arrayList6, context, eVar, i16);
                                    vmbVar.setButton(o51Var);
                                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                        e02.X.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i18)).set.id, new m46(o51Var, (byte) 29));
                                    }
                                    q51.g(eVar, vmbVar, 2750).j();
                                }
                            } else {
                                int i19 = 0;
                                while (i19 < arrayList6.size()) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i19);
                                    Context context2 = i54Var3.getContext();
                                    boolean z7 = i19 == 0;
                                    if (tL_messages_stickerSet4 != null) {
                                        q57.e0(mfe.w0).k2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                    }
                                    i19++;
                                }
                            }
                            i54Var3.B0(false);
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
            textView2.setText(qo6.G(((TLRPC.TL_messages_stickerSet) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
        } else {
            textView2.setText(qo6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
        }
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: s44
            public final /* synthetic */ i54 b;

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
                            i54 i54Var2 = this.b;
                            if (i9 >= size3) {
                                i54Var2.B0(true);
                                if (size2 <= 1) {
                                    i54Var2.dismiss();
                                    break;
                                }
                            } else {
                                i54.A0(i54Var2.l1, (TLObject) arrayList5.get(i9), size2 == 1, size2 > 1 ? new kt2(i54Var2, iArr, size2, arrayList5, (byte) 1) : null, null);
                                i9++;
                            }
                        }
                        break;
                    default:
                        i54 i54Var3 = this.b;
                        i54Var3.dismiss();
                        e eVar = i54Var3.l1;
                        ArrayList arrayList6 = arrayList2;
                        if (eVar != null) {
                            q57 e02 = q57.e0(eVar.getCurrentAccount());
                            Context context = eVar.getContext();
                            ArrayList[] arrayListArr2 = e02.K;
                            if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) w50.g(1, arrayList6)) != null) {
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
                                                e02.M.l(tL_messages_stickerSet3.set.id);
                                                e02.N.l(tL_messages_stickerSet3.set.id);
                                                e02.R.remove(tL_messages_stickerSet3.set.short_name);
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
                                int i15 = e02.c0[i10];
                                long[] jArr = e02.b0;
                                long t = q57.t(arrayList7);
                                jArr[i10] = t;
                                int i16 = i10;
                                e02.O1(i16, i15, t, arrayList7);
                                e38 notificationCenter = e02.getNotificationCenter();
                                Object[] objArr = new Object[2];
                                objArr[z6 ? 1 : 0] = Integer.valueOf(i16);
                                objArr[i14] = Boolean.TRUE;
                                notificationCenter.k(63, objArr);
                                for (int i17 = z6 ? 1 : 0; i17 < arrayList6.size(); i17++) {
                                    e02.j1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, i14);
                                }
                                vmb vmbVar = new vmb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                ?? r14 = new boolean[i14];
                                o51 o51Var = new o51(null, context, z6);
                                o51Var.b = new iq6(e02, r14, arrayList6, i16, r8, (byte) 1);
                                o51Var.c = new ny2(e02, (boolean[]) r14, arrayList6, context, eVar, i16);
                                vmbVar.setButton(o51Var);
                                for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                    e02.X.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i18)).set.id, new m46(o51Var, (byte) 29));
                                }
                                q51.g(eVar, vmbVar, 2750).j();
                            }
                        } else {
                            int i19 = 0;
                            while (i19 < arrayList6.size()) {
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i19);
                                Context context2 = i54Var3.getContext();
                                boolean z7 = i19 == 0;
                                if (tL_messages_stickerSet4 != null) {
                                    q57.e0(mfe.w0).k2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                }
                                i19++;
                            }
                        }
                        i54Var3.B0(false);
                        break;
                }
            }
        });
        G0(true);
    }

    public final void F0(boolean z) {
        boolean z2 = an.B(ord.u0(ord.b5, this.K0)) > 0.721f;
        boolean z3 = an.B(ord.s(ord.u0(ord.m8, this.K0), 855638016)) > 0.721f;
        if (!z) {
            z2 = z3;
        }
        an.q3(this, z2);
    }

    public final void G0(boolean z) {
        boolean z2 = !this.I1 && z;
        float M = this.u1.getVisibility() == 0 ? an.M(19.0f) : 0;
        boolean z3 = this.A1;
        fy fyVar = this.p1;
        FrameLayout frameLayout = this.s1;
        View view = this.r1;
        float f = 0.0f;
        if (z2) {
            ViewPropertyAnimator duration = frameLayout.animate().translationY(z ? M : an.M(16.0f)).alpha(z ? 1.0f : 0.0f).setDuration(250L);
            d93 d93Var = d93.h;
            duration.setInterpolator(d93Var).start();
            view.animate().translationY(z ? -(an.M(68.0f) - M) : 0.0f).alpha(z ? 1.0f : 0.0f).setDuration(250L).setInterpolator(d93Var).start();
            ViewPropertyAnimator animate = fyVar.animate();
            if (!z3 && !z) {
                f = an.M(68.0f) - M;
            }
            animate.translationY(f).setDuration(250L).setInterpolator(d93Var).start();
        } else {
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setTranslationY(z ? M : an.M(16.0f));
            view.setAlpha(z ? 1.0f : 0.0f);
            view.setTranslationY(z ? -(an.M(68.0f) - M) : 0.0f);
            if (!z3 && !z) {
                f = an.M(68.0f) - M;
            }
            fyVar.setTranslationY(f);
        }
        this.I1 = z;
    }

    @Override // d01
    public final int K() {
        fy fyVar = this.p1;
        int measuredHeight = (fyVar == null ? 0 : fyVar.getMeasuredHeight()) - z0();
        ViewGroup viewGroup = this.b;
        return an.M(8.0f) + measuredHeight + (viewGroup != null ? viewGroup.getPaddingTop() : 0) + an.n;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        e54 e54Var;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        if (i != e38.z0) {
            return;
        }
        int i3 = 0;
        while (true) {
            fy fyVar = this.p1;
            if (i3 >= fyVar.getChildCount()) {
                E0();
                return;
            }
            View childAt = fyVar.getChildAt(i3);
            if ((childAt instanceof e54) && (tL_messages_stickerSet = (e54Var = (e54) childAt).r) != null && tL_messages_stickerSet.set != null) {
                e54Var.a(q57.e0(this.a).E0(e54Var.r.set.id, true), true);
            }
            i3++;
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public void dismiss() {
        a54 a54Var = this.o1;
        if (a54Var != null && a54Var.s) {
            a54Var.s = false;
            a54Var.invalidate();
        }
        super.dismiss();
        v44 v44Var = this.n1;
        if (v44Var != null) {
            e38.f(v44Var.d).n(v44Var, e38.D0);
        }
        e38.e().k(e38.m1, 4);
    }

    @Override // d01
    public final void m0() {
        Boolean bool;
        try {
            super.m0();
            lm2 lm2Var = this.y1;
            if (lm2Var != null) {
                lm2Var.b(ord.u0(ord.xi, this.K0));
            }
            a54 a54Var = this.o1;
            if (a54Var != null && (bool = a54Var.c) != null) {
                F0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(this.a).b(this, e38.z0);
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        if (h13.e().E) {
            h13.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.a).n(this, e38.z0);
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        TLRPC.StickerSet stickerSet;
        super.show();
        z44 z44Var = new z44(this);
        this.q1 = z44Var;
        this.p1.setAdapter(z44Var);
        byte b = 0;
        e38.e().k(e38.l1, 4);
        v44 v44Var = this.n1;
        if (!v44Var.e) {
            v44Var.e = true;
            i54 i54Var = v44Var.f;
            int i = v44Var.d;
            v44Var.b = new ArrayList(v44Var.a.size());
            v44Var.c = new ArrayList[v44Var.a.size()];
            e38.f(i).b(v44Var, 67);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < v44Var.c.length) {
                    TLRPC.TL_messages_stickerSet n0 = q57.e0(i).n0((TLRPC.InputStickerSet) v44Var.a.get(i2), null, false, false, new pw1(v44Var, zArr, (byte) 19));
                    if (v44Var.c.length != 1 || n0 == null || (stickerSet = n0.set) == null || stickerSet.emojis) {
                        v44Var.b.add(n0);
                        v44Var.a(i2, n0);
                        i2++;
                    } else {
                        an.h3(new f54(v44Var, b));
                        Context context = i54Var.getContext();
                        e eVar = i54Var.l1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) v44Var.a.get(i2);
                        e eVar2 = i54Var.l1;
                        new bob(context, eVar, inputStickerSet, null, eVar2 instanceof rx1 ? ((rx1) eVar2).e0 : null, i54Var.K0).show();
                    }
                } else {
                    i54 i54Var2 = v44Var.h;
                    i54Var2.E0();
                    fy fyVar = i54Var2.p1;
                    if (fyVar != null && fyVar.getAdapter() != null) {
                        fyVar.getAdapter().f();
                    }
                }
            }
        }
        E0();
        e eVar3 = this.l1;
        q57.e0(eVar3 == null ? mfe.w0 : eVar3.getCurrentAccount()).E(5);
    }

    @Override // d01
    public final boolean z() {
        return false;
    }

    public final int z0() {
        if (this.b == null) {
            return 0;
        }
        fy fyVar = this.p1;
        if (fyVar == null || fyVar.getChildCount() < 1) {
            return this.b.getPaddingTop();
        }
        View childAt = fyVar.getChildAt(0);
        ga2 ga2Var = this.m1;
        return childAt != ga2Var ? this.b.getPaddingTop() : ga2Var.getBottom() + ((int) fyVar.getY());
    }

    public void C0() {
    }

    public void B0(boolean z) {
    }
}
