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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class l04 extends sy0 implements ss7 {
    public static Pattern O1;
    public final boolean A1;
    public boolean B1;
    public float C1;
    public int D1;
    public int E1;
    public final un F1;
    public final b04 G1;
    public int H1;
    public boolean I1;
    public long J1;
    public ValueAnimator K1;
    public boolean L1;
    public PorterDuffColorFilter M1;
    public int N1;
    public LongSparseArray k1;
    public final e l1;
    public final b72 m1;
    public final c04 n1;
    public final e04 o1;
    public final mx p1;
    public d04 q1;
    public final View r1;
    public final FrameLayout s1;
    public final TextView t1;
    public final TextView u1;
    public final xp8 v1;
    public final va5 w1;
    public final vz6 x1;
    public final mi2 y1;
    public o8 z1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l04(e eVar, Context context, wue wueVar, ArrayList arrayList) {
        super(1, r4, context, false);
        wue resourceProvider = (eVar == null || eVar.getResourceProvider() == null) ? wueVar : eVar.getResourceProvider();
        byte b = 1;
        this.D1 = -1;
        this.E1 = -1;
        this.G1 = new b04(this);
        this.H1 = -1;
        this.I1 = false;
        this.L1 = true;
        this.l1 = eVar;
        D();
        if (arrayList != null) {
            this.A1 = arrayList.size() > 1;
        }
        this.n1 = new c04(this, this.a, arrayList);
        float M = pm.M(32.0f);
        float M2 = pm.M(3.5f);
        int i = ave.xi;
        this.y1 = new mi2(M, M2, ave.u0(i, this.K0));
        e04 e04Var = new e04(this, context);
        this.o1 = e04Var;
        this.b = e04Var;
        this.m1 = new b72(context, (byte) 8);
        mx mxVar = new mx(this, context, this.K0);
        this.p1 = mxVar;
        this.F1 = new un(0.0f, mxVar, 0L, 1250L, t43.i);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, pm.m, i2, 0);
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        this.b.setWillNotDraw(false);
        mxVar.setWillNotDraw(false);
        mxVar.setSelectorRadius(pm.M(6.0f));
        bwe.l(mxVar, 20, ave.c6, resourceProvider);
        mxVar.setPadding(pm.M(8.0f), 0, pm.M(8.0f), pm.M(this.A1 ? 8.0f : 68.0f));
        va5 va5Var = new va5(8);
        this.w1 = va5Var;
        mxVar.setLayoutManager(va5Var);
        byte b2 = 7;
        mxVar.i(new ys(this, b2));
        mxVar.l(new qo2(this, (byte) 10));
        q62 q62Var = new q62(this, arrayList, eVar, resourceProvider);
        mxVar.setOnItemClickListener(q62Var);
        mxVar.setOnItemLongClickListener(new sv3(this, context, b));
        mxVar.setOnTouchListener(new h8(this, q62Var, (byte) 4));
        va5Var.j1(false);
        va5Var.O = new rv(this, b2);
        this.x1 = new vz6(mxVar, va5Var);
        this.b.addView(mxVar, g2i.e(-1, -1, 51));
        View view = new View(context);
        this.r1 = view;
        bwe.h(ave.P5, null, view);
        this.b.addView(view, g2i.a(-1.0f, 1.0f / pm.p, 80));
        view.setTranslationY(-pm.M(68.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s1 = frameLayout;
        bwe.h(ave.b5, this.K0, frameLayout);
        this.b.addView(frameLayout, g2i.e(-1, 68, 87));
        TextView textView = new TextView(context);
        this.t1 = textView;
        textView.setVisibility(8);
        rq9 e = sue.e(ave.u0(i, this.K0), 24.0f);
        xve M3 = bwe.M(i);
        xve e2 = bwe.e(i);
        wue wueVar2 = this.K0;
        textView.setBackground(e);
        bwe.j(textView, e, M3, e2, wueVar2);
        bwe.X(textView, ave.Bi, this.K0);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        u8i.b(textView, 0.02f, 1.2f);
        TextView m = qp8.m(frameLayout, textView, g2i.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f), context);
        this.u1 = m;
        m.setVisibility(8);
        int i3 = ave.k7;
        rq9 W = ave.W(ave.u0(i3, this.K0) & 268435455, 0, 0);
        xve g = bwe.g(i3, 15);
        wue wueVar3 = this.K0;
        m.setBackground(W);
        bwe.j(m, W, null, g, wueVar3);
        bwe.X(m, i3, this.K0);
        m.setTypeface(pm.o());
        m.setGravity(17);
        m.setClickable(true);
        frameLayout.addView(m, g2i.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 19.0f));
        xp8 xp8Var = new xp8(this.K0, context, false);
        this.v1 = xp8Var;
        xp8Var.b(rf6.M0(2131743278, null), new dg3(this, b2), false);
        xp8Var.setIcon(R.raw.unlock_icon);
        xp8Var.y.setClickable(true);
        frameLayout.addView(xp8Var, g2i.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f));
    }

    public static void z0(final e eVar, TLObject tLObject, final boolean z, final hp2 hp2Var, final xx3 xx3Var) {
        int currentAccount;
        final View fragmentView;
        rzc rzcVar = null;
        if (eVar == null) {
            currentAccount = zhf.w0;
            fragmentView = null;
        } else {
            currentAccount = eVar.getCurrentAccount();
            fragmentView = eVar.getFragmentView();
        }
        final int i = currentAccount;
        if (tLObject != null) {
            final dpd dpdVar = tLObject instanceof dpd ? (dpd) tLObject : null;
            if (dpdVar != null) {
                rzcVar = dpdVar.set;
            } else if (tLObject instanceof rzc) {
                rzcVar = (rzc) tLObject;
            }
            final rzc rzcVar2 = rzcVar;
            if (rzcVar2 != null) {
                Runnable runnable = (Runnable) cw6.e0(i).X.f(rzcVar2.id);
                if (runnable != null) {
                    runnable.run();
                    if (hp2Var != null) {
                        hp2Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                vce vceVar = new vce();
                a7c a7cVar = new a7c();
                vceVar.stickerset = a7cVar;
                a7cVar.id = rzcVar2.id;
                a7cVar.access_hash = rzcVar2.access_hash;
                ConnectionsManager.getInstance(i).sendRequest(vceVar, new RequestDelegate() { // from class: a04
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject2, final jxb jxbVar) {
                        final rzc rzcVar3 = rzc.this;
                        final boolean z2 = z;
                        final View view = fragmentView;
                        final e eVar2 = eVar;
                        final dpd dpdVar2 = dpdVar;
                        final int i2 = i;
                        final hp2 hp2Var2 = hp2Var;
                        final xx3 xx3Var2 = xx3Var;
                        pm.h3(new Runnable() { // from class: yz3
                            @Override // java.lang.Runnable
                            public final void run() {
                                TLObject tLObject3 = tLObject2;
                                rzc rzcVar4 = rzc.this;
                                int i3 = rzcVar4.masks ? 1 : rzcVar4.emojis ? 5 : 0;
                                jxb jxbVar2 = jxbVar;
                                View view2 = view;
                                e eVar3 = eVar2;
                                int i4 = i2;
                                hp2 hp2Var3 = hp2Var2;
                                try {
                                    if (jxbVar2 == null) {
                                        if (z2 && view2 != null) {
                                            Context context = eVar3.getFragmentView().getContext();
                                            TLObject tLObject4 = dpdVar2;
                                            c41.g(eVar3, new f6b(context, tLObject4 == null ? rzcVar4 : tLObject4, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject3 instanceof fpd) {
                                            cw6.e0(i4).E1(eVar3, true, i3, (fpd) tLObject3);
                                        }
                                        if (hp2Var3 != null) {
                                            hp2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), rf6.M0(2131751028, null), 0).show();
                                        if (hp2Var3 != null) {
                                            hp2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (hp2Var3 != null) {
                                        hp2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                }
                                cw6.e0(i4).e1(i3, false, true, false, new ol3(xx3Var2, (byte) 6));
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
            new gq8(eVar, 11, false).show();
        } else if (getContext() instanceof LaunchActivity) {
            ((LaunchActivity) getContext()).u0(new PremiumPreviewFragment(0, null));
        }
    }

    public final void D0() {
        final byte b;
        rzc rzcVar;
        if (this.s1 == null) {
            return;
        }
        c04 c04Var = this.n1;
        ArrayList arrayList = c04Var.b == null ? new ArrayList() : new ArrayList(c04Var.b);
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
        cw6 e0 = cw6.e0(this.a);
        final ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            dpd dpdVar = (dpd) arrayList.get(i2);
            if (dpdVar != null && (rzcVar = dpdVar.set) != null) {
                if (e0.E0(rzcVar.id, true)) {
                    arrayList2.add(dpdVar);
                } else {
                    arrayList3.add(dpdVar);
                }
            }
        }
        final ArrayList arrayList4 = new ArrayList(arrayList3);
        boolean z = c04Var.a != null && arrayList.size() == c04Var.a.size();
        if (!this.L1 && z && this.K1 == null) {
            this.K1 = ValueAnimator.ofFloat(this.C1, 1.0f);
            this.b.getY();
            this.K1.addUpdateListener(new ls1(this, (byte) 23));
            this.K1.setDuration(250L);
            this.K1.setInterpolator(t43.h);
            this.K1.start();
        }
        this.L1 = z;
        mx mxVar = this.p1;
        if (!z) {
            mxVar.setAlpha(0.0f);
        } else if (this.H1 >= 0) {
            int K0 = this.w1.K0();
            int E = this.q1.E(this.H1);
            if (Math.abs(K0 - E) > 54) {
                int i3 = K0 < E ? 0 : 1;
                vz6 vz6Var = this.x1;
                vz6Var.b = i3;
                vz6Var.d(E, (pm.q.y / 2) - pm.M(170.0f), false, false);
            } else {
                mxVar.E0(E);
            }
            this.D1 = this.q1.E(this.H1);
            d04 d04Var = this.q1;
            int i4 = this.H1;
            l04 l04Var = d04Var.c;
            boolean z2 = l04Var.B1;
            c04 c04Var2 = l04Var.n1;
            int i5 = z2 ? 2 : 1;
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = c04Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (c04Var2.c.length > 1) {
                    size = Math.min(l04Var.w1.J << 1, size);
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
            mxVar.invalidate();
            this.H1 = -1;
        }
        boolean z3 = this.L1;
        xp8 xp8Var = this.v1;
        TextView textView = this.t1;
        TextView textView2 = this.u1;
        if (!z3 || this.A1) {
            xp8Var.setVisibility(8);
            textView.setVisibility(8);
            textView2.setVisibility(8);
            F0(false);
            return;
        }
        xp8Var.setVisibility(4);
        if (arrayList4.size() > 0) {
            textView.setVisibility(0);
            textView2.setVisibility(8);
            if (arrayList4.size() == 1) {
                textView.setText(rf6.G(((dpd) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
            } else {
                textView.setText(rf6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
            }
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: zz3
                public final /* synthetic */ l04 b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r14v0, types: [boolean[], java.io.Serializable] */
                /* JADX WARN: Type inference failed for: r8v7, types: [int[], java.io.Serializable] */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    dpd dpdVar2;
                    boolean z4;
                    int i7;
                    dpd dpdVar3;
                    boolean z5 = true;
                    int i8 = 0;
                    switch (b2) {
                        case 0:
                            ArrayList arrayList5 = arrayList4;
                            int size2 = arrayList5.size();
                            int[] iArr = new int[2];
                            int i9 = 0;
                            while (true) {
                                int size3 = arrayList5.size();
                                l04 l04Var2 = this.b;
                                if (i9 >= size3) {
                                    l04Var2.A0(true);
                                    if (size2 <= 1) {
                                        l04Var2.dismiss();
                                        break;
                                    }
                                } else {
                                    l04.z0(l04Var2.l1, (TLObject) arrayList5.get(i9), size2 == 1, size2 > 1 ? new hp2(l04Var2, iArr, size2, arrayList5, (byte) 1) : null, null);
                                    i9++;
                                }
                            }
                            break;
                        default:
                            l04 l04Var3 = this.b;
                            l04Var3.dismiss();
                            e eVar = l04Var3.l1;
                            ArrayList arrayList6 = arrayList4;
                            if (eVar != null) {
                                cw6 e02 = cw6.e0(eVar.getCurrentAccount());
                                Context context = eVar.getContext();
                                ArrayList[] arrayListArr2 = e02.K;
                                if (!arrayList6.isEmpty() && (dpdVar2 = (dpd) c50.g(1, arrayList6)) != null) {
                                    rzc rzcVar2 = dpdVar2.set;
                                    int i10 = rzcVar2.masks ? 1 : rzcVar2.emojis ? 5 : 0;
                                    for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                        ((dpd) arrayList6.get(i11)).set.archived = false;
                                    }
                                    ?? r8 = new int[arrayList6.size()];
                                    int i12 = 0;
                                    while (i12 < arrayListArr2[i10].size()) {
                                        dpd dpdVar4 = (dpd) arrayListArr2[i10].get(i12);
                                        int i13 = i8;
                                        while (true) {
                                            if (i13 < arrayList6.size()) {
                                                i7 = i8;
                                                dpdVar3 = dpdVar2;
                                                z4 = z5;
                                                if (dpdVar4.set.id == ((dpd) arrayList6.get(i13)).set.id) {
                                                    r8[i13] = i12;
                                                    arrayListArr2[i10].remove(i12);
                                                    e02.M.l(dpdVar4.set.id);
                                                    e02.N.l(dpdVar4.set.id);
                                                    e02.R.remove(dpdVar4.set.short_name);
                                                } else {
                                                    i13++;
                                                    dpdVar2 = dpdVar3;
                                                    i8 = i7;
                                                    z5 = z4;
                                                }
                                            } else {
                                                z4 = z5;
                                                i7 = i8;
                                                dpdVar3 = dpdVar2;
                                            }
                                        }
                                        i12++;
                                        dpdVar2 = dpdVar3;
                                        i8 = i7;
                                        z5 = z4;
                                    }
                                    int i14 = z5;
                                    boolean z6 = i8;
                                    dpd dpdVar5 = dpdVar2;
                                    ArrayList arrayList7 = arrayListArr2[i10];
                                    int i15 = e02.c0[i10];
                                    long[] jArr = e02.b0;
                                    long t = cw6.t(arrayList7);
                                    jArr[i10] = t;
                                    int i16 = i10;
                                    e02.O1(i16, i15, t, arrayList7);
                                    ws7 notificationCenter = e02.getNotificationCenter();
                                    Object[] objArr = new Object[2];
                                    objArr[z6 ? 1 : 0] = Integer.valueOf(i16);
                                    objArr[i14] = Boolean.TRUE;
                                    notificationCenter.k(63, objArr);
                                    for (int i17 = z6 ? 1 : 0; i17 < arrayList6.size(); i17++) {
                                        e02.j1(((dpd) arrayList6.get(i17)).set.id, i14);
                                    }
                                    f6b f6bVar = new f6b(context, dpdVar5, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                    ?? r14 = new boolean[i14];
                                    a41 a41Var = new a41(null, context, z6);
                                    a41Var.b = new fh6(e02, r14, arrayList6, i16, r8, (byte) 1);
                                    a41Var.c = new gu2(e02, (boolean[]) r14, arrayList6, context, eVar, i16);
                                    f6bVar.setButton(a41Var);
                                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                        e02.X.k(((dpd) arrayList6.get(i18)).set.id, new pt6(a41Var, (byte) 0));
                                    }
                                    c41.g(eVar, f6bVar, 2750).j();
                                }
                            } else {
                                int i19 = 0;
                                while (i19 < arrayList6.size()) {
                                    dpd dpdVar6 = (dpd) arrayList6.get(i19);
                                    Context context2 = l04Var3.getContext();
                                    boolean z7 = i19 == 0;
                                    if (dpdVar6 != null) {
                                        cw6.e0(zhf.w0).k2(context2, dpdVar6, null, 0, null, null, true, z7, null, true);
                                    }
                                    i19++;
                                }
                            }
                            l04Var3.A0(false);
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
            textView2.setText(rf6.G(((dpd) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
        } else {
            textView2.setText(rf6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
        }
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: zz3
            public final /* synthetic */ l04 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r14v0, types: [boolean[], java.io.Serializable] */
            /* JADX WARN: Type inference failed for: r8v7, types: [int[], java.io.Serializable] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dpd dpdVar2;
                boolean z4;
                int i7;
                dpd dpdVar3;
                boolean z5 = true;
                int i8 = 0;
                switch (b) {
                    case 0:
                        ArrayList arrayList5 = arrayList2;
                        int size2 = arrayList5.size();
                        int[] iArr = new int[2];
                        int i9 = 0;
                        while (true) {
                            int size3 = arrayList5.size();
                            l04 l04Var2 = this.b;
                            if (i9 >= size3) {
                                l04Var2.A0(true);
                                if (size2 <= 1) {
                                    l04Var2.dismiss();
                                    break;
                                }
                            } else {
                                l04.z0(l04Var2.l1, (TLObject) arrayList5.get(i9), size2 == 1, size2 > 1 ? new hp2(l04Var2, iArr, size2, arrayList5, (byte) 1) : null, null);
                                i9++;
                            }
                        }
                        break;
                    default:
                        l04 l04Var3 = this.b;
                        l04Var3.dismiss();
                        e eVar = l04Var3.l1;
                        ArrayList arrayList6 = arrayList2;
                        if (eVar != null) {
                            cw6 e02 = cw6.e0(eVar.getCurrentAccount());
                            Context context = eVar.getContext();
                            ArrayList[] arrayListArr2 = e02.K;
                            if (!arrayList6.isEmpty() && (dpdVar2 = (dpd) c50.g(1, arrayList6)) != null) {
                                rzc rzcVar2 = dpdVar2.set;
                                int i10 = rzcVar2.masks ? 1 : rzcVar2.emojis ? 5 : 0;
                                for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                    ((dpd) arrayList6.get(i11)).set.archived = false;
                                }
                                ?? r8 = new int[arrayList6.size()];
                                int i12 = 0;
                                while (i12 < arrayListArr2[i10].size()) {
                                    dpd dpdVar4 = (dpd) arrayListArr2[i10].get(i12);
                                    int i13 = i8;
                                    while (true) {
                                        if (i13 < arrayList6.size()) {
                                            i7 = i8;
                                            dpdVar3 = dpdVar2;
                                            z4 = z5;
                                            if (dpdVar4.set.id == ((dpd) arrayList6.get(i13)).set.id) {
                                                r8[i13] = i12;
                                                arrayListArr2[i10].remove(i12);
                                                e02.M.l(dpdVar4.set.id);
                                                e02.N.l(dpdVar4.set.id);
                                                e02.R.remove(dpdVar4.set.short_name);
                                            } else {
                                                i13++;
                                                dpdVar2 = dpdVar3;
                                                i8 = i7;
                                                z5 = z4;
                                            }
                                        } else {
                                            z4 = z5;
                                            i7 = i8;
                                            dpdVar3 = dpdVar2;
                                        }
                                    }
                                    i12++;
                                    dpdVar2 = dpdVar3;
                                    i8 = i7;
                                    z5 = z4;
                                }
                                int i14 = z5;
                                boolean z6 = i8;
                                dpd dpdVar5 = dpdVar2;
                                ArrayList arrayList7 = arrayListArr2[i10];
                                int i15 = e02.c0[i10];
                                long[] jArr = e02.b0;
                                long t = cw6.t(arrayList7);
                                jArr[i10] = t;
                                int i16 = i10;
                                e02.O1(i16, i15, t, arrayList7);
                                ws7 notificationCenter = e02.getNotificationCenter();
                                Object[] objArr = new Object[2];
                                objArr[z6 ? 1 : 0] = Integer.valueOf(i16);
                                objArr[i14] = Boolean.TRUE;
                                notificationCenter.k(63, objArr);
                                for (int i17 = z6 ? 1 : 0; i17 < arrayList6.size(); i17++) {
                                    e02.j1(((dpd) arrayList6.get(i17)).set.id, i14);
                                }
                                f6b f6bVar = new f6b(context, dpdVar5, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                ?? r14 = new boolean[i14];
                                a41 a41Var = new a41(null, context, z6);
                                a41Var.b = new fh6(e02, r14, arrayList6, i16, r8, (byte) 1);
                                a41Var.c = new gu2(e02, (boolean[]) r14, arrayList6, context, eVar, i16);
                                f6bVar.setButton(a41Var);
                                for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                    e02.X.k(((dpd) arrayList6.get(i18)).set.id, new pt6(a41Var, (byte) 0));
                                }
                                c41.g(eVar, f6bVar, 2750).j();
                            }
                        } else {
                            int i19 = 0;
                            while (i19 < arrayList6.size()) {
                                dpd dpdVar6 = (dpd) arrayList6.get(i19);
                                Context context2 = l04Var3.getContext();
                                boolean z7 = i19 == 0;
                                if (dpdVar6 != null) {
                                    cw6.e0(zhf.w0).k2(context2, dpdVar6, null, 0, null, null, true, z7, null, true);
                                }
                                i19++;
                            }
                        }
                        l04Var3.A0(false);
                        break;
                }
            }
        });
        F0(true);
    }

    public final void E0(boolean z) {
        boolean z2 = pm.B(ave.u0(ave.b5, this.K0)) > 0.721f;
        boolean z3 = pm.B(ave.s(ave.u0(ave.m8, this.K0), 855638016)) > 0.721f;
        if (!z) {
            z2 = z3;
        }
        pm.q3(this, z2);
    }

    public final void F0(boolean z) {
        boolean z2 = !this.I1 && z;
        float M = this.u1.getVisibility() == 0 ? pm.M(19.0f) : 0;
        boolean z3 = this.A1;
        mx mxVar = this.p1;
        FrameLayout frameLayout = this.s1;
        View view = this.r1;
        float f = 0.0f;
        if (z2) {
            ViewPropertyAnimator duration = frameLayout.animate().translationY(z ? M : pm.M(16.0f)).alpha(z ? 1.0f : 0.0f).setDuration(250L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).start();
            view.animate().translationY(z ? -(pm.M(68.0f) - M) : 0.0f).alpha(z ? 1.0f : 0.0f).setDuration(250L).setInterpolator(t43Var).start();
            ViewPropertyAnimator animate = mxVar.animate();
            if (!z3 && !z) {
                f = pm.M(68.0f) - M;
            }
            animate.translationY(f).setDuration(250L).setInterpolator(t43Var).start();
        } else {
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setTranslationY(z ? M : pm.M(16.0f));
            view.setAlpha(z ? 1.0f : 0.0f);
            view.setTranslationY(z ? -(pm.M(68.0f) - M) : 0.0f);
            if (!z3 && !z) {
                f = pm.M(68.0f) - M;
            }
            mxVar.setTranslationY(f);
        }
        this.I1 = z;
    }

    @Override // sy0
    public final int K() {
        mx mxVar = this.p1;
        int measuredHeight = (mxVar == null ? 0 : mxVar.getMeasuredHeight()) - y0();
        ViewGroup viewGroup = this.b;
        return pm.M(8.0f) + measuredHeight + (viewGroup != null ? viewGroup.getPaddingTop() : 0) + pm.n;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        h04 h04Var;
        dpd dpdVar;
        if (i != ws7.z0) {
            return;
        }
        int i3 = 0;
        while (true) {
            mx mxVar = this.p1;
            if (i3 >= mxVar.getChildCount()) {
                D0();
                return;
            }
            View childAt = mxVar.getChildAt(i3);
            if ((childAt instanceof h04) && (dpdVar = (h04Var = (h04) childAt).r) != null && dpdVar.set != null) {
                h04Var.a(cw6.e0(this.a).E0(h04Var.r.set.id, true), true);
            }
            i3++;
        }
    }

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
    public void dismiss() {
        e04 e04Var = this.o1;
        if (e04Var != null && e04Var.s) {
            e04Var.s = false;
            e04Var.invalidate();
        }
        super.dismiss();
        c04 c04Var = this.n1;
        if (c04Var != null) {
            ws7.f(c04Var.d).n(c04Var, ws7.D0);
        }
        ws7.e().k(ws7.m1, 4);
    }

    @Override // sy0
    public final void l0() {
        Boolean bool;
        try {
            super.l0();
            mi2 mi2Var = this.y1;
            if (mi2Var != null) {
                mi2Var.b(ave.u0(ave.xi, this.K0));
            }
            e04 e04Var = this.o1;
            if (e04Var != null && (bool = e04Var.c) != null) {
                E0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.a).b(this, ws7.z0);
    }

    @Override // sy0, android.app.Dialog
    public final void onBackPressed() {
        if (zw2.e().E) {
            zw2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.a).n(this, ws7.z0);
    }

    @Override // sy0, android.app.Dialog
    public final void show() {
        rzc rzcVar;
        super.show();
        d04 d04Var = new d04(this);
        this.q1 = d04Var;
        this.p1.setAdapter(d04Var);
        byte b = 0;
        ws7.e().k(ws7.l1, 4);
        c04 c04Var = this.n1;
        if (!c04Var.e) {
            c04Var.e = true;
            l04 l04Var = c04Var.f;
            int i = c04Var.d;
            c04Var.b = new ArrayList(c04Var.a.size());
            c04Var.c = new ArrayList[c04Var.a.size()];
            ws7.f(i).b(c04Var, 67);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < c04Var.c.length) {
                    dpd n0 = cw6.e0(i).n0((q6c) c04Var.a.get(i2), null, false, false, new mw1(c04Var, zArr, (byte) 18));
                    if (c04Var.c.length != 1 || n0 == null || (rzcVar = n0.set) == null || rzcVar.emojis) {
                        c04Var.b.add(n0);
                        c04Var.a(i2, n0);
                        i2++;
                    } else {
                        pm.h3(new i04(c04Var, b));
                        Context context = l04Var.getContext();
                        e eVar = l04Var.l1;
                        q6c q6cVar = (q6c) c04Var.a.get(i2);
                        e eVar2 = l04Var.l1;
                        new l7b(context, eVar, q6cVar, null, eVar2 instanceof wu1 ? ((wu1) eVar2).e0 : null, l04Var.K0).show();
                    }
                } else {
                    l04 l04Var2 = c04Var.h;
                    l04Var2.D0();
                    mx mxVar = l04Var2.p1;
                    if (mxVar != null && mxVar.getAdapter() != null) {
                        mxVar.getAdapter().f();
                    }
                }
            }
        }
        D0();
        e eVar3 = this.l1;
        cw6.e0(eVar3 == null ? zhf.w0 : eVar3.getCurrentAccount()).E(5);
    }

    public final int y0() {
        if (this.b == null) {
            return 0;
        }
        mx mxVar = this.p1;
        if (mxVar == null || mxVar.getChildCount() < 1) {
            return this.b.getPaddingTop();
        }
        View childAt = mxVar.getChildAt(0);
        b72 b72Var = this.m1;
        return childAt != b72Var ? this.b.getPaddingTop() : b72Var.getBottom() + ((int) mxVar.getY());
    }

    @Override // sy0
    public final boolean z() {
        return false;
    }

    public void B0() {
    }

    public void A0(boolean z) {
    }
}
