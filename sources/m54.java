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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class m54 extends h01 implements r28 {
    public static Pattern O1;
    public final boolean A1;
    public boolean B1;
    public float C1;
    public int D1;
    public int E1;
    public final io F1;
    public final y44 G1;
    public int H1;
    public boolean I1;
    public long J1;
    public ValueAnimator K1;
    public boolean L1;
    public PorterDuffColorFilter M1;
    public int N1;
    public LongSparseArray k1;
    public final e l1;
    public final la2 m1;
    public final z44 n1;
    public final e54 o1;
    public final hy p1;
    public d54 q1;
    public final View r1;
    public final FrameLayout s1;
    public final TextView t1;
    public final TextView u1;
    public final r09 v1;
    public final wh5 w1;
    public final c97 x1;
    public final rm2 y1;
    public o8 z1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m54(e eVar, Context context, z6c z6cVar, ArrayList arrayList) {
        super(1, r4, context, false);
        z6c resourceProvider = (eVar == null || eVar.getResourceProvider() == null) ? z6cVar : eVar.getResourceProvider();
        byte b = 0;
        this.D1 = -1;
        this.E1 = -1;
        this.G1 = new y44(this);
        this.H1 = -1;
        this.I1 = false;
        this.L1 = true;
        this.l1 = eVar;
        E();
        if (arrayList != null) {
            this.A1 = arrayList.size() > 1;
        }
        this.n1 = new z44(this, this.a, arrayList);
        float M = cn.M(32.0f);
        float M2 = cn.M(3.5f);
        int i = d7c.xi;
        this.y1 = new rm2(M, M2, d7c.u0(i, this.K0));
        e54 e54Var = new e54(this, context);
        this.o1 = e54Var;
        this.b = e54Var;
        this.m1 = new la2(context, (byte) 8);
        hy hyVar = new hy(this, context, this.K0);
        this.p1 = hyVar;
        this.F1 = new io(0.0f, hyVar, 0L, 1250L, k93.i);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, cn.m, i2, 0);
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        this.b.setWillNotDraw(false);
        hyVar.setWillNotDraw(false);
        hyVar.setSelectorRadius(cn.M(6.0f));
        f8c.l(hyVar, 20, d7c.c6, resourceProvider);
        hyVar.setPadding(cn.M(8.0f), 0, cn.M(8.0f), cn.M(this.A1 ? 8.0f : 68.0f));
        wh5 wh5Var = new wh5(8);
        this.w1 = wh5Var;
        hyVar.setLayoutManager(wh5Var);
        hyVar.i(new mt(this, (byte) 5));
        hyVar.l(new zs2(this, (byte) 10));
        z92 z92Var = new z92(this, arrayList, eVar, resourceProvider);
        hyVar.setOnItemClickListener(z92Var);
        hyVar.setOnItemLongClickListener(new v44(this, context, b));
        hyVar.setOnTouchListener(new h8(this, z92Var, (byte) 4));
        wh5Var.j1(false);
        wh5Var.O = new b54(this);
        this.x1 = new c97(hyVar, wh5Var);
        this.b.addView(hyVar, eff.e(-1, -1, 51));
        View view = new View(context);
        this.r1 = view;
        f8c.h(d7c.P5, null, view);
        this.b.addView(view, eff.a(-1.0f, 1.0f / cn.p, 80));
        view.setTranslationY(-cn.M(68.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s1 = frameLayout;
        f8c.h(d7c.b5, this.K0, frameLayout);
        this.b.addView(frameLayout, eff.e(-1, 68, 87));
        TextView textView = new TextView(context);
        this.t1 = textView;
        textView.setVisibility(8);
        k3a e = v6c.e(d7c.u0(i, this.K0), 24.0f);
        b8c M3 = f8c.M(i);
        b8c e2 = f8c.e(i);
        z6c z6cVar2 = this.K0;
        textView.setBackground(e);
        f8c.j(textView, e, M3, e2, z6cVar2);
        f8c.X(textView, d7c.Bi, this.K0);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        slf.b(textView, 0.02f, 1.2f);
        TextView m = k09.m(frameLayout, textView, eff.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f), context);
        this.u1 = m;
        m.setVisibility(8);
        int i3 = d7c.k7;
        k3a W = d7c.W(d7c.u0(i3, this.K0) & 268435455, 0, 0);
        b8c g = f8c.g(i3, 15);
        z6c z6cVar3 = this.K0;
        m.setBackground(W);
        f8c.j(m, W, null, g, z6cVar3);
        f8c.X(m, i3, this.K0);
        m.setTypeface(cn.o());
        m.setGravity(17);
        m.setClickable(true);
        frameLayout.addView(m, eff.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 19.0f));
        r09 r09Var = new r09(this.K0, context, false);
        this.v1 = r09Var;
        r09Var.b(uo6.M0(2131743314, null), new vk3(this, (byte) 7), false);
        r09Var.setIcon(R.raw.unlock_icon);
        r09Var.y.setClickable(true);
        frameLayout.addView(r09Var, eff.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f));
    }

    public static void A0(final e eVar, TLObject tLObject, final boolean z, final qt2 qt2Var, final b24 b24Var) {
        int currentAccount;
        final View fragmentView;
        TLRPC.StickerSet stickerSet = null;
        if (eVar == null) {
            currentAccount = yuc.w0;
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
                Runnable runnable = (Runnable) i57.e0(i).X.f(stickerSet2.id);
                if (runnable != null) {
                    runnable.run();
                    if (qt2Var != null) {
                        qt2Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                TLMethod_messages_installStickerSet tLMethod_messages_installStickerSet = new TLMethod_messages_installStickerSet();
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tLMethod_messages_installStickerSet.stickerset = tL_inputStickerSetID;
                tL_inputStickerSetID.id = stickerSet2.id;
                tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_installStickerSet, new RequestDelegate() { // from class: x44
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                        final TLRPC.StickerSet stickerSet3 = TLRPC.StickerSet.this;
                        final boolean z2 = z;
                        final View view = fragmentView;
                        final e eVar2 = eVar;
                        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        final int i2 = i;
                        final qt2 qt2Var2 = qt2Var;
                        final b24 b24Var2 = b24Var;
                        cn.g3(new Runnable() { // from class: u44
                            @Override // java.lang.Runnable
                            public final void run() {
                                TLObject tLObject3 = tLObject2;
                                TLRPC.StickerSet stickerSet4 = TLRPC.StickerSet.this;
                                int i3 = stickerSet4.masks ? 1 : stickerSet4.emojis ? 5 : 0;
                                TLRPC.TL_error tL_error2 = tL_error;
                                View view2 = view;
                                e eVar3 = eVar2;
                                int i4 = i2;
                                qt2 qt2Var3 = qt2Var2;
                                try {
                                    if (tL_error2 == null) {
                                        if (z2 && view2 != null) {
                                            Context context = eVar3.getFragmentView().getContext();
                                            TLObject tLObject4 = tL_messages_stickerSet2;
                                            u51.g(eVar3, new dmb(context, tLObject4 == null ? stickerSet4 : tLObject4, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject3 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                            i57.e0(i4).E1(eVar3, true, i3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject3);
                                        }
                                        if (qt2Var3 != null) {
                                            qt2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), uo6.M0(2131751028, null), 0).show();
                                        if (qt2Var3 != null) {
                                            qt2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (qt2Var3 != null) {
                                        qt2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    rk4.g(e, true);
                                }
                                i57.e0(i4).e1(i3, false, true, false, new jq3(b24Var2, (byte) 6));
                            }
                        });
                    }
                });
            }
        }
    }

    @Override // h01
    public final boolean A() {
        return false;
    }

    public final void D0() {
        e eVar = this.l1;
        if (eVar != null) {
            new a19(eVar, 11, false).show();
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
        z44 z44Var = this.n1;
        ArrayList arrayList = z44Var.b == null ? new ArrayList() : new ArrayList(z44Var.b);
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
        i57 e0 = i57.e0(this.a);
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
        boolean z = z44Var.a != null && arrayList.size() == z44Var.a.size();
        if (!this.L1 && z && this.K1 == null) {
            this.K1 = ValueAnimator.ofFloat(this.C1, 1.0f);
            this.b.getY();
            this.K1.addUpdateListener(new av1(this, (byte) 23));
            this.K1.setDuration(250L);
            this.K1.setInterpolator(k93.h);
            this.K1.start();
        }
        this.L1 = z;
        hy hyVar = this.p1;
        if (!z) {
            hyVar.setAlpha(0.0f);
        } else if (this.H1 >= 0) {
            int K0 = this.w1.K0();
            int E = this.q1.E(this.H1);
            if (Math.abs(K0 - E) > 54) {
                int i3 = K0 < E ? 0 : 1;
                c97 c97Var = this.x1;
                c97Var.b = i3;
                c97Var.d(E, (cn.q.y / 2) - cn.M(170.0f), false, false);
            } else {
                hyVar.E0(E);
            }
            this.D1 = this.q1.E(this.H1);
            d54 d54Var = this.q1;
            int i4 = this.H1;
            m54 m54Var = d54Var.c;
            boolean z2 = m54Var.B1;
            z44 z44Var2 = m54Var.n1;
            int i5 = z2 ? 2 : 1;
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = z44Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (z44Var2.c.length > 1) {
                    size = Math.min(m54Var.w1.J << 1, size);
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
            hyVar.invalidate();
            this.H1 = -1;
        }
        boolean z3 = this.L1;
        r09 r09Var = this.v1;
        TextView textView = this.t1;
        TextView textView2 = this.u1;
        if (!z3 || this.A1) {
            r09Var.setVisibility(8);
            textView.setVisibility(8);
            textView2.setVisibility(8);
            G0(false);
            return;
        }
        r09Var.setVisibility(4);
        if (arrayList4.size() > 0) {
            textView.setVisibility(0);
            textView2.setVisibility(8);
            if (arrayList4.size() == 1) {
                textView.setText(uo6.G(((TLRPC.TL_messages_stickerSet) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
            } else {
                textView.setText(uo6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
            }
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: w44
                public final /* synthetic */ m54 b;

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
                                m54 m54Var2 = this.b;
                                if (i9 >= size3) {
                                    m54Var2.B0(true);
                                    if (size2 <= 1) {
                                        m54Var2.dismiss();
                                        break;
                                    }
                                } else {
                                    m54.A0(m54Var2.l1, (TLObject) arrayList5.get(i9), size2 == 1, size2 > 1 ? new qt2(m54Var2, iArr, size2, arrayList5, (byte) 1) : null, null);
                                    i9++;
                                }
                            }
                            break;
                        default:
                            m54 m54Var3 = this.b;
                            m54Var3.dismiss();
                            e eVar = m54Var3.l1;
                            ArrayList arrayList6 = arrayList4;
                            if (eVar != null) {
                                i57 e02 = i57.e0(eVar.getCurrentAccount());
                                Context context = eVar.getContext();
                                ArrayList[] arrayListArr2 = e02.K;
                                if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) y50.g(1, arrayList6)) != null) {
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
                                    long t = i57.t(arrayList7);
                                    jArr[i10] = t;
                                    int i16 = i10;
                                    e02.O1(i16, i15, t, arrayList7);
                                    v28 notificationCenter = e02.getNotificationCenter();
                                    Object[] objArr = new Object[2];
                                    objArr[z6 ? 1 : 0] = Integer.valueOf(i16);
                                    objArr[i14] = Boolean.TRUE;
                                    notificationCenter.k(63, objArr);
                                    for (int i17 = z6 ? 1 : 0; i17 < arrayList6.size(); i17++) {
                                        e02.j1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, i14);
                                    }
                                    dmb dmbVar = new dmb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                    ?? r14 = new boolean[i14];
                                    s51 s51Var = new s51(null, context, z6);
                                    s51Var.b = new mq6(e02, r14, arrayList6, i16, r8, (byte) 1);
                                    s51Var.c = new ty2(e02, (boolean[]) r14, arrayList6, context, eVar, i16);
                                    dmbVar.setButton(s51Var);
                                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                        e02.X.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i18)).set.id, new r17(s51Var, (byte) 1));
                                    }
                                    u51.g(eVar, dmbVar, 2750).j();
                                }
                            } else {
                                int i19 = 0;
                                while (i19 < arrayList6.size()) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i19);
                                    Context context2 = m54Var3.getContext();
                                    boolean z7 = i19 == 0;
                                    if (tL_messages_stickerSet4 != null) {
                                        i57.e0(yuc.w0).k2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                    }
                                    i19++;
                                }
                            }
                            m54Var3.B0(false);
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
            textView2.setText(uo6.G(((TLRPC.TL_messages_stickerSet) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
        } else {
            textView2.setText(uo6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
        }
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: w44
            public final /* synthetic */ m54 b;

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
                            m54 m54Var2 = this.b;
                            if (i9 >= size3) {
                                m54Var2.B0(true);
                                if (size2 <= 1) {
                                    m54Var2.dismiss();
                                    break;
                                }
                            } else {
                                m54.A0(m54Var2.l1, (TLObject) arrayList5.get(i9), size2 == 1, size2 > 1 ? new qt2(m54Var2, iArr, size2, arrayList5, (byte) 1) : null, null);
                                i9++;
                            }
                        }
                        break;
                    default:
                        m54 m54Var3 = this.b;
                        m54Var3.dismiss();
                        e eVar = m54Var3.l1;
                        ArrayList arrayList6 = arrayList2;
                        if (eVar != null) {
                            i57 e02 = i57.e0(eVar.getCurrentAccount());
                            Context context = eVar.getContext();
                            ArrayList[] arrayListArr2 = e02.K;
                            if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) y50.g(1, arrayList6)) != null) {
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
                                long t = i57.t(arrayList7);
                                jArr[i10] = t;
                                int i16 = i10;
                                e02.O1(i16, i15, t, arrayList7);
                                v28 notificationCenter = e02.getNotificationCenter();
                                Object[] objArr = new Object[2];
                                objArr[z6 ? 1 : 0] = Integer.valueOf(i16);
                                objArr[i14] = Boolean.TRUE;
                                notificationCenter.k(63, objArr);
                                for (int i17 = z6 ? 1 : 0; i17 < arrayList6.size(); i17++) {
                                    e02.j1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, i14);
                                }
                                dmb dmbVar = new dmb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                ?? r14 = new boolean[i14];
                                s51 s51Var = new s51(null, context, z6);
                                s51Var.b = new mq6(e02, r14, arrayList6, i16, r8, (byte) 1);
                                s51Var.c = new ty2(e02, (boolean[]) r14, arrayList6, context, eVar, i16);
                                dmbVar.setButton(s51Var);
                                for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                    e02.X.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i18)).set.id, new r17(s51Var, (byte) 1));
                                }
                                u51.g(eVar, dmbVar, 2750).j();
                            }
                        } else {
                            int i19 = 0;
                            while (i19 < arrayList6.size()) {
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i19);
                                Context context2 = m54Var3.getContext();
                                boolean z7 = i19 == 0;
                                if (tL_messages_stickerSet4 != null) {
                                    i57.e0(yuc.w0).k2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                }
                                i19++;
                            }
                        }
                        m54Var3.B0(false);
                        break;
                }
            }
        });
        G0(true);
    }

    public final void F0(boolean z) {
        boolean z2 = cn.B(d7c.u0(d7c.b5, this.K0)) > 0.721f;
        boolean z3 = cn.B(d7c.s(d7c.u0(d7c.m8, this.K0), 855638016)) > 0.721f;
        if (!z) {
            z2 = z3;
        }
        cn.p3(this, z2);
    }

    public final void G0(boolean z) {
        boolean z2 = !this.I1 && z;
        float M = this.u1.getVisibility() == 0 ? cn.M(19.0f) : 0;
        boolean z3 = this.A1;
        hy hyVar = this.p1;
        FrameLayout frameLayout = this.s1;
        View view = this.r1;
        float f = 0.0f;
        if (z2) {
            ViewPropertyAnimator duration = frameLayout.animate().translationY(z ? M : cn.M(16.0f)).alpha(z ? 1.0f : 0.0f).setDuration(250L);
            k93 k93Var = k93.h;
            duration.setInterpolator(k93Var).start();
            view.animate().translationY(z ? -(cn.M(68.0f) - M) : 0.0f).alpha(z ? 1.0f : 0.0f).setDuration(250L).setInterpolator(k93Var).start();
            ViewPropertyAnimator animate = hyVar.animate();
            if (!z3 && !z) {
                f = cn.M(68.0f) - M;
            }
            animate.translationY(f).setDuration(250L).setInterpolator(k93Var).start();
        } else {
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setTranslationY(z ? M : cn.M(16.0f));
            view.setAlpha(z ? 1.0f : 0.0f);
            view.setTranslationY(z ? -(cn.M(68.0f) - M) : 0.0f);
            if (!z3 && !z) {
                f = cn.M(68.0f) - M;
            }
            hyVar.setTranslationY(f);
        }
        this.I1 = z;
    }

    @Override // h01
    public final int L() {
        hy hyVar = this.p1;
        int measuredHeight = (hyVar == null ? 0 : hyVar.getMeasuredHeight()) - z0();
        ViewGroup viewGroup = this.b;
        return cn.M(8.0f) + measuredHeight + (viewGroup != null ? viewGroup.getPaddingTop() : 0) + cn.n;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        i54 i54Var;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        if (i != v28.z0) {
            return;
        }
        int i3 = 0;
        while (true) {
            hy hyVar = this.p1;
            if (i3 >= hyVar.getChildCount()) {
                E0();
                return;
            }
            View childAt = hyVar.getChildAt(i3);
            if ((childAt instanceof i54) && (tL_messages_stickerSet = (i54Var = (i54) childAt).r) != null && tL_messages_stickerSet.set != null) {
                i54Var.a(i57.e0(this.a).E0(i54Var.r.set.id, true), true);
            }
            i3++;
        }
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public void dismiss() {
        e54 e54Var = this.o1;
        if (e54Var != null && e54Var.s) {
            e54Var.s = false;
            e54Var.invalidate();
        }
        super.dismiss();
        z44 z44Var = this.n1;
        if (z44Var != null) {
            v28.f(z44Var.d).n(z44Var, v28.D0);
        }
        v28.e().k(v28.m1, 4);
    }

    @Override // h01
    public final void l0() {
        Boolean bool;
        try {
            super.l0();
            rm2 rm2Var = this.y1;
            if (rm2Var != null) {
                rm2Var.b(d7c.u0(d7c.xi, this.K0));
            }
            e54 e54Var = this.o1;
            if (e54Var != null && (bool = e54Var.c) != null) {
                F0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.f(this.a).b(this, v28.z0);
    }

    @Override // h01, android.app.Dialog
    public final void onBackPressed() {
        if (n13.e().E) {
            n13.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.a).n(this, v28.z0);
    }

    @Override // h01, android.app.Dialog
    public final void show() {
        TLRPC.StickerSet stickerSet;
        super.show();
        d54 d54Var = new d54(this);
        this.q1 = d54Var;
        this.p1.setAdapter(d54Var);
        byte b = 0;
        v28.e().k(v28.l1, 4);
        z44 z44Var = this.n1;
        if (!z44Var.e) {
            z44Var.e = true;
            m54 m54Var = z44Var.f;
            int i = z44Var.d;
            z44Var.b = new ArrayList(z44Var.a.size());
            z44Var.c = new ArrayList[z44Var.a.size()];
            v28.f(i).b(z44Var, 67);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < z44Var.c.length) {
                    TLRPC.TL_messages_stickerSet n0 = i57.e0(i).n0((TLRPC.InputStickerSet) z44Var.a.get(i2), null, false, false, new uw1(z44Var, zArr, (byte) 19));
                    if (z44Var.c.length != 1 || n0 == null || (stickerSet = n0.set) == null || stickerSet.emojis) {
                        z44Var.b.add(n0);
                        z44Var.a(i2, n0);
                        i2++;
                    } else {
                        cn.g3(new j54(z44Var, b));
                        Context context = m54Var.getContext();
                        e eVar = m54Var.l1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) z44Var.a.get(i2);
                        e eVar2 = m54Var.l1;
                        new jnb(context, eVar, inputStickerSet, null, eVar2 instanceof wx1 ? ((wx1) eVar2).e0 : null, m54Var.K0).show();
                    }
                } else {
                    m54 m54Var2 = z44Var.h;
                    m54Var2.E0();
                    hy hyVar = m54Var2.p1;
                    if (hyVar != null && hyVar.getAdapter() != null) {
                        hyVar.getAdapter().f();
                    }
                }
            }
        }
        E0();
        e eVar3 = this.l1;
        i57.e0(eVar3 == null ? yuc.w0 : eVar3.getCurrentAccount()).E(5);
    }

    public final int z0() {
        if (this.b == null) {
            return 0;
        }
        hy hyVar = this.p1;
        if (hyVar == null || hyVar.getChildCount() < 1) {
            return this.b.getPaddingTop();
        }
        View childAt = hyVar.getChildAt(0);
        la2 la2Var = this.m1;
        return childAt != la2Var ? this.b.getPaddingTop() : la2Var.getBottom() + ((int) hyVar.getY());
    }

    public void C0() {
    }

    public void B0(boolean z) {
    }
}
