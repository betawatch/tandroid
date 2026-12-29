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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class f24 extends dz0 implements ax7 {
    public static Pattern O1;
    public final boolean A1;
    public boolean B1;
    public float C1;
    public int D1;
    public int E1;
    public final sn F1;
    public final s14 G1;
    public int H1;
    public boolean I1;
    public long J1;
    public ValueAnimator K1;
    public boolean L1;
    public PorterDuffColorFilter M1;
    public int N1;
    public LongSparseArray k1;
    public final e l1;
    public final h82 m1;
    public final t14 n1;
    public final x14 o1;
    public final qx p1;
    public w14 q1;
    public final View r1;
    public final FrameLayout s1;
    public final TextView t1;
    public final TextView u1;
    public final uu8 v1;
    public final pd5 w1;
    public final t37 x1;
    public final yj2 y1;
    public m8 z1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public f24(e eVar, Context context, ule uleVar, ArrayList arrayList) {
        super(1, r4, context, false);
        ule resourceProvider = (eVar == null || eVar.getResourceProvider() == null) ? uleVar : eVar.getResourceProvider();
        byte b = 1;
        this.D1 = -1;
        this.E1 = -1;
        this.G1 = new s14(this);
        this.H1 = -1;
        this.I1 = false;
        this.L1 = true;
        this.l1 = eVar;
        D();
        if (arrayList != null) {
            this.A1 = arrayList.size() > 1;
        }
        this.n1 = new t14(this, this.a, arrayList);
        float M = nm.M(32.0f);
        float M2 = nm.M(3.5f);
        int i = yle.xi;
        this.y1 = new yj2(M, M2, yle.u0(i, this.K0));
        x14 x14Var = new x14(this, context);
        this.o1 = x14Var;
        this.b = x14Var;
        this.m1 = new h82(context, (byte) 8);
        qx qxVar = new qx(this, context, this.K0);
        this.p1 = qxVar;
        this.F1 = new sn(0.0f, qxVar, 0L, 1250L, i63.i);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, nm.m, i2, 0);
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        this.b.setWillNotDraw(false);
        qxVar.setWillNotDraw(false);
        qxVar.setSelectorRadius(nm.M(6.0f));
        ane.l(qxVar, 20, yle.c6, resourceProvider);
        qxVar.setPadding(nm.M(8.0f), 0, nm.M(8.0f), nm.M(this.A1 ? 8.0f : 68.0f));
        pd5 pd5Var = new pd5(8);
        this.w1 = pd5Var;
        qxVar.setLayoutManager(pd5Var);
        qxVar.i(new ws(this, (byte) 6));
        qxVar.l(new fq2(this, (byte) 10));
        v72 v72Var = new v72(this, arrayList, eVar, resourceProvider);
        qxVar.setOnItemClickListener(v72Var);
        qxVar.setOnItemLongClickListener(new jx3(this, context, b));
        qxVar.setOnTouchListener(new f8(this, v72Var, (byte) 4));
        pd5Var.j1(false);
        pd5Var.O = new u14(this);
        this.x1 = new t37(qxVar, pd5Var);
        this.b.addView(qxVar, euh.e(-1, -1, 51));
        View view = new View(context);
        this.r1 = view;
        ane.h(yle.P5, null, view);
        this.b.addView(view, euh.a(-1.0f, 1.0f / nm.p, 80));
        view.setTranslationY(-nm.M(68.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s1 = frameLayout;
        ane.h(yle.b5, this.K0, frameLayout);
        this.b.addView(frameLayout, euh.e(-1, 68, 87));
        TextView textView = new TextView(context);
        this.t1 = textView;
        textView.setVisibility(8);
        qw9 e = qle.e(yle.u0(i, this.K0), 24.0f);
        wme M3 = ane.M(i);
        wme e2 = ane.e(i);
        ule uleVar2 = this.K0;
        textView.setBackground(e);
        ane.j(textView, e, M3, e2, uleVar2);
        ane.X(textView, yle.Bi, this.K0);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        u0i.b(textView, 0.02f, 1.2f);
        TextView m = nu8.m(frameLayout, textView, euh.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f), context);
        this.u1 = m;
        m.setVisibility(8);
        int i3 = yle.k7;
        qw9 W = yle.W(yle.u0(i3, this.K0) & 268435455, 0, 0);
        wme g = ane.g(i3, 15);
        ule uleVar3 = this.K0;
        m.setBackground(W);
        ane.j(m, W, null, g, uleVar3);
        ane.X(m, i3, this.K0);
        m.setTypeface(nm.o());
        m.setGravity(17);
        m.setClickable(true);
        frameLayout.addView(m, euh.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 19.0f));
        uu8 uu8Var = new uu8(this.K0, context, false);
        this.v1 = uu8Var;
        uu8Var.b(fj6.M0(2131743280, null), new uh3(this, (byte) 7), false);
        uu8Var.setIcon(R.raw.unlock_icon);
        uu8Var.y.setClickable(true);
        frameLayout.addView(uu8Var, euh.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f));
    }

    public static void A0(final e eVar, TLObject tLObject, final boolean z, final wq2 wq2Var, final xy3 xy3Var) {
        int currentAccount;
        final View fragmentView;
        TLRPC.StickerSet stickerSet = null;
        if (eVar == null) {
            currentAccount = t9f.w0;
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
                Runnable runnable = (Runnable) zz6.e0(i).X.f(stickerSet2.id);
                if (runnable != null) {
                    runnable.run();
                    if (wq2Var != null) {
                        wq2Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                u3e u3eVar = new u3e();
                wac wacVar = new wac();
                u3eVar.stickerset = wacVar;
                wacVar.id = stickerSet2.id;
                wacVar.access_hash = stickerSet2.access_hash;
                ConnectionsManager.getInstance(i).sendRequest(u3eVar, new RequestDelegate() { // from class: r14
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                        final TLRPC.StickerSet stickerSet3 = TLRPC.StickerSet.this;
                        final boolean z2 = z;
                        final View view = fragmentView;
                        final e eVar2 = eVar;
                        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        final int i2 = i;
                        final wq2 wq2Var2 = wq2Var;
                        final xy3 xy3Var2 = xy3Var;
                        nm.h3(new Runnable() { // from class: p14
                            @Override // java.lang.Runnable
                            public final void run() {
                                TLObject tLObject3 = tLObject2;
                                TLRPC.StickerSet stickerSet4 = TLRPC.StickerSet.this;
                                int i3 = stickerSet4.masks ? 1 : stickerSet4.emojis ? 5 : 0;
                                TLRPC.TL_error tL_error2 = tL_error;
                                View view2 = view;
                                e eVar3 = eVar2;
                                int i4 = i2;
                                wq2 wq2Var3 = wq2Var2;
                                try {
                                    if (tL_error2 == null) {
                                        if (z2 && view2 != null) {
                                            Context context = eVar3.getFragmentView().getContext();
                                            TLObject tLObject4 = tL_messages_stickerSet2;
                                            o41.g(eVar3, new gdb(context, tLObject4 == null ? stickerSet4 : tLObject4, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject3 instanceof vgd) {
                                            zz6.e0(i4).E1(eVar3, true, i3, (vgd) tLObject3);
                                        }
                                        if (wq2Var3 != null) {
                                            wq2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), fj6.M0(2131751028, null), 0).show();
                                        if (wq2Var3 != null) {
                                            wq2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (wq2Var3 != null) {
                                        wq2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    ug4.g(e, true);
                                }
                                zz6.e0(i4).e1(i3, false, true, false, new fn3(xy3Var2, (byte) 6));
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
            new dv8(eVar, 11, false).show();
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
        t14 t14Var = this.n1;
        ArrayList arrayList = t14Var.b == null ? new ArrayList() : new ArrayList(t14Var.b);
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
        zz6 e0 = zz6.e0(this.a);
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
        boolean z = t14Var.a != null && arrayList.size() == t14Var.a.size();
        if (!this.L1 && z && this.K1 == null) {
            this.K1 = ValueAnimator.ofFloat(this.C1, 1.0f);
            this.b.getY();
            this.K1.addUpdateListener(new jt1(this, (byte) 23));
            this.K1.setDuration(250L);
            this.K1.setInterpolator(i63.h);
            this.K1.start();
        }
        this.L1 = z;
        qx qxVar = this.p1;
        if (!z) {
            qxVar.setAlpha(0.0f);
        } else if (this.H1 >= 0) {
            int K0 = this.w1.K0();
            int E = this.q1.E(this.H1);
            if (Math.abs(K0 - E) > 54) {
                int i3 = K0 < E ? 0 : 1;
                t37 t37Var = this.x1;
                t37Var.b = i3;
                t37Var.d(E, (nm.q.y / 2) - nm.M(170.0f), false, false);
            } else {
                qxVar.E0(E);
            }
            this.D1 = this.q1.E(this.H1);
            w14 w14Var = this.q1;
            int i4 = this.H1;
            f24 f24Var = w14Var.c;
            boolean z2 = f24Var.B1;
            t14 t14Var2 = f24Var.n1;
            int i5 = z2 ? 2 : 1;
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = t14Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (t14Var2.c.length > 1) {
                    size = Math.min(f24Var.w1.J << 1, size);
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
            qxVar.invalidate();
            this.H1 = -1;
        }
        boolean z3 = this.L1;
        uu8 uu8Var = this.v1;
        TextView textView = this.t1;
        TextView textView2 = this.u1;
        if (!z3 || this.A1) {
            uu8Var.setVisibility(8);
            textView.setVisibility(8);
            textView2.setVisibility(8);
            G0(false);
            return;
        }
        uu8Var.setVisibility(4);
        if (arrayList4.size() > 0) {
            textView.setVisibility(0);
            textView2.setVisibility(8);
            if (arrayList4.size() == 1) {
                textView.setText(fj6.G(((TLRPC.TL_messages_stickerSet) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
            } else {
                textView.setText(fj6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
            }
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: q14
                public final /* synthetic */ f24 b;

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
                                f24 f24Var2 = this.b;
                                if (i9 >= size3) {
                                    f24Var2.B0(true);
                                    if (size2 <= 1) {
                                        f24Var2.dismiss();
                                        break;
                                    }
                                } else {
                                    f24.A0(f24Var2.l1, (TLObject) arrayList5.get(i9), size2 == 1, size2 > 1 ? new wq2(f24Var2, iArr, size2, arrayList5, (byte) 1) : null, null);
                                    i9++;
                                }
                            }
                            break;
                        default:
                            f24 f24Var3 = this.b;
                            f24Var3.dismiss();
                            e eVar = f24Var3.l1;
                            ArrayList arrayList6 = arrayList4;
                            if (eVar != null) {
                                zz6 e02 = zz6.e0(eVar.getCurrentAccount());
                                Context context = eVar.getContext();
                                ArrayList[] arrayListArr2 = e02.K;
                                if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) h50.g(1, arrayList6)) != null) {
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
                                    long t = zz6.t(arrayList7);
                                    jArr[i10] = t;
                                    int i16 = i10;
                                    e02.O1(i16, i15, t, arrayList7);
                                    ex7 notificationCenter = e02.getNotificationCenter();
                                    Object[] objArr = new Object[2];
                                    objArr[z6 ? 1 : 0] = Integer.valueOf(i16);
                                    objArr[i14] = Boolean.TRUE;
                                    notificationCenter.k(63, objArr);
                                    for (int i17 = z6 ? 1 : 0; i17 < arrayList6.size(); i17++) {
                                        e02.j1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, i14);
                                    }
                                    gdb gdbVar = new gdb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                    ?? r14 = new boolean[i14];
                                    m41 m41Var = new m41(null, context, z6);
                                    m41Var.b = new wk6(e02, r14, arrayList6, i16, r8, (byte) 1);
                                    m41Var.c = new wv2(e02, (boolean[]) r14, arrayList6, context, eVar, i16);
                                    gdbVar.setButton(m41Var);
                                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                        e02.X.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i18)).set.id, new yv6(m41Var, (byte) 3));
                                    }
                                    o41.g(eVar, gdbVar, 2750).j();
                                }
                            } else {
                                int i19 = 0;
                                while (i19 < arrayList6.size()) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i19);
                                    Context context2 = f24Var3.getContext();
                                    boolean z7 = i19 == 0;
                                    if (tL_messages_stickerSet4 != null) {
                                        zz6.e0(t9f.w0).k2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                    }
                                    i19++;
                                }
                            }
                            f24Var3.B0(false);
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
            textView2.setText(fj6.G(((TLRPC.TL_messages_stickerSet) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
        } else {
            textView2.setText(fj6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
        }
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: q14
            public final /* synthetic */ f24 b;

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
                            f24 f24Var2 = this.b;
                            if (i9 >= size3) {
                                f24Var2.B0(true);
                                if (size2 <= 1) {
                                    f24Var2.dismiss();
                                    break;
                                }
                            } else {
                                f24.A0(f24Var2.l1, (TLObject) arrayList5.get(i9), size2 == 1, size2 > 1 ? new wq2(f24Var2, iArr, size2, arrayList5, (byte) 1) : null, null);
                                i9++;
                            }
                        }
                        break;
                    default:
                        f24 f24Var3 = this.b;
                        f24Var3.dismiss();
                        e eVar = f24Var3.l1;
                        ArrayList arrayList6 = arrayList2;
                        if (eVar != null) {
                            zz6 e02 = zz6.e0(eVar.getCurrentAccount());
                            Context context = eVar.getContext();
                            ArrayList[] arrayListArr2 = e02.K;
                            if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) h50.g(1, arrayList6)) != null) {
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
                                long t = zz6.t(arrayList7);
                                jArr[i10] = t;
                                int i16 = i10;
                                e02.O1(i16, i15, t, arrayList7);
                                ex7 notificationCenter = e02.getNotificationCenter();
                                Object[] objArr = new Object[2];
                                objArr[z6 ? 1 : 0] = Integer.valueOf(i16);
                                objArr[i14] = Boolean.TRUE;
                                notificationCenter.k(63, objArr);
                                for (int i17 = z6 ? 1 : 0; i17 < arrayList6.size(); i17++) {
                                    e02.j1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, i14);
                                }
                                gdb gdbVar = new gdb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                ?? r14 = new boolean[i14];
                                m41 m41Var = new m41(null, context, z6);
                                m41Var.b = new wk6(e02, r14, arrayList6, i16, r8, (byte) 1);
                                m41Var.c = new wv2(e02, (boolean[]) r14, arrayList6, context, eVar, i16);
                                gdbVar.setButton(m41Var);
                                for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                    e02.X.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i18)).set.id, new yv6(m41Var, (byte) 3));
                                }
                                o41.g(eVar, gdbVar, 2750).j();
                            }
                        } else {
                            int i19 = 0;
                            while (i19 < arrayList6.size()) {
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i19);
                                Context context2 = f24Var3.getContext();
                                boolean z7 = i19 == 0;
                                if (tL_messages_stickerSet4 != null) {
                                    zz6.e0(t9f.w0).k2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                }
                                i19++;
                            }
                        }
                        f24Var3.B0(false);
                        break;
                }
            }
        });
        G0(true);
    }

    public final void F0(boolean z) {
        boolean z2 = nm.B(yle.u0(yle.b5, this.K0)) > 0.721f;
        boolean z3 = nm.B(yle.s(yle.u0(yle.m8, this.K0), 855638016)) > 0.721f;
        if (!z) {
            z2 = z3;
        }
        nm.q3(this, z2);
    }

    public final void G0(boolean z) {
        boolean z2 = !this.I1 && z;
        float M = this.u1.getVisibility() == 0 ? nm.M(19.0f) : 0;
        boolean z3 = this.A1;
        qx qxVar = this.p1;
        FrameLayout frameLayout = this.s1;
        View view = this.r1;
        float f = 0.0f;
        if (z2) {
            ViewPropertyAnimator duration = frameLayout.animate().translationY(z ? M : nm.M(16.0f)).alpha(z ? 1.0f : 0.0f).setDuration(250L);
            i63 i63Var = i63.h;
            duration.setInterpolator(i63Var).start();
            view.animate().translationY(z ? -(nm.M(68.0f) - M) : 0.0f).alpha(z ? 1.0f : 0.0f).setDuration(250L).setInterpolator(i63Var).start();
            ViewPropertyAnimator animate = qxVar.animate();
            if (!z3 && !z) {
                f = nm.M(68.0f) - M;
            }
            animate.translationY(f).setDuration(250L).setInterpolator(i63Var).start();
        } else {
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setTranslationY(z ? M : nm.M(16.0f));
            view.setAlpha(z ? 1.0f : 0.0f);
            view.setTranslationY(z ? -(nm.M(68.0f) - M) : 0.0f);
            if (!z3 && !z) {
                f = nm.M(68.0f) - M;
            }
            qxVar.setTranslationY(f);
        }
        this.I1 = z;
    }

    @Override // dz0
    public final int L() {
        qx qxVar = this.p1;
        int measuredHeight = (qxVar == null ? 0 : qxVar.getMeasuredHeight()) - z0();
        ViewGroup viewGroup = this.b;
        return nm.M(8.0f) + measuredHeight + (viewGroup != null ? viewGroup.getPaddingTop() : 0) + nm.n;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        b24 b24Var;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        if (i != ex7.z0) {
            return;
        }
        int i3 = 0;
        while (true) {
            qx qxVar = this.p1;
            if (i3 >= qxVar.getChildCount()) {
                E0();
                return;
            }
            View childAt = qxVar.getChildAt(i3);
            if ((childAt instanceof b24) && (tL_messages_stickerSet = (b24Var = (b24) childAt).r) != null && tL_messages_stickerSet.set != null) {
                b24Var.a(zz6.e0(this.a).E0(b24Var.r.set.id, true), true);
            }
            i3++;
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public void dismiss() {
        x14 x14Var = this.o1;
        if (x14Var != null && x14Var.s) {
            x14Var.s = false;
            x14Var.invalidate();
        }
        super.dismiss();
        t14 t14Var = this.n1;
        if (t14Var != null) {
            ex7.f(t14Var.d).n(t14Var, ex7.D0);
        }
        ex7.e().k(ex7.m1, 4);
    }

    @Override // dz0
    public final void m0() {
        Boolean bool;
        try {
            super.m0();
            yj2 yj2Var = this.y1;
            if (yj2Var != null) {
                yj2Var.b(yle.u0(yle.xi, this.K0));
            }
            x14 x14Var = this.o1;
            if (x14Var != null && (bool = x14Var.c) != null) {
                F0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(this.a).b(this, ex7.z0);
    }

    @Override // dz0, android.app.Dialog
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
        ex7.f(this.a).n(this, ex7.z0);
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        TLRPC.StickerSet stickerSet;
        super.show();
        w14 w14Var = new w14(this);
        this.q1 = w14Var;
        this.p1.setAdapter(w14Var);
        byte b = 0;
        ex7.e().k(ex7.l1, 4);
        t14 t14Var = this.n1;
        if (!t14Var.e) {
            t14Var.e = true;
            f24 f24Var = t14Var.f;
            int i = t14Var.d;
            t14Var.b = new ArrayList(t14Var.a.size());
            t14Var.c = new ArrayList[t14Var.a.size()];
            ex7.f(i).b(t14Var, 67);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < t14Var.c.length) {
                    TLRPC.TL_messages_stickerSet n0 = zz6.e0(i).n0((oac) t14Var.a.get(i2), null, false, false, new ox1(t14Var, zArr, (byte) 18));
                    if (t14Var.c.length != 1 || n0 == null || (stickerSet = n0.set) == null || stickerSet.emojis) {
                        t14Var.b.add(n0);
                        t14Var.a(i2, n0);
                        i2++;
                    } else {
                        nm.h3(new c24(t14Var, b));
                        Context context = f24Var.getContext();
                        e eVar = f24Var.l1;
                        oac oacVar = (oac) t14Var.a.get(i2);
                        e eVar2 = f24Var.l1;
                        new meb(context, eVar, oacVar, null, eVar2 instanceof yv1 ? ((yv1) eVar2).e0 : null, f24Var.K0).show();
                    }
                } else {
                    f24 f24Var2 = t14Var.h;
                    f24Var2.E0();
                    qx qxVar = f24Var2.p1;
                    if (qxVar != null && qxVar.getAdapter() != null) {
                        qxVar.getAdapter().f();
                    }
                }
            }
        }
        E0();
        e eVar3 = this.l1;
        zz6.e0(eVar3 == null ? t9f.w0 : eVar3.getCurrentAccount()).E(5);
    }

    @Override // dz0
    public final boolean z() {
        return false;
    }

    public final int z0() {
        if (this.b == null) {
            return 0;
        }
        qx qxVar = this.p1;
        if (qxVar == null || qxVar.getChildCount() < 1) {
            return this.b.getPaddingTop();
        }
        View childAt = qxVar.getChildAt(0);
        h82 h82Var = this.m1;
        return childAt != h82Var ? this.b.getPaddingTop() : h82Var.getBottom() + ((int) qxVar.getY());
    }

    public void C0() {
    }

    public void B0(boolean z) {
    }
}
