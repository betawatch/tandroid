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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class qz3 extends my0 implements kp7 {
    public static Pattern P1;
    public m8 A1;
    public final boolean B1;
    public boolean C1;
    public float D1;
    public int E1;
    public int F1;
    public final mn G1;
    public final bz3 H1;
    public int I1;
    public boolean J1;
    public long K1;
    public ValueAnimator L1;
    public boolean M1;
    public PorterDuffColorFilter N1;
    public int O1;
    public LongSparseArray l1;
    public final e m1;
    public final w72 n1;
    public final cz3 o1;
    public final iz3 p1;
    public final hx q1;
    public gz3 r1;
    public final View s1;
    public final FrameLayout t1;
    public final TextView u1;
    public final TextView v1;
    public final an8 w1;
    public final m75 x1;
    public final ey6 y1;
    public final kj2 z1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qz3(e eVar, Context context, wqb wqbVar, ArrayList arrayList) {
        super(1, r4, context, false);
        wqb resourceProvider = (eVar == null || eVar.getResourceProvider() == null) ? wqbVar : eVar.getResourceProvider();
        this.E1 = -1;
        this.F1 = -1;
        this.H1 = new bz3(this);
        this.I1 = -1;
        this.J1 = false;
        this.M1 = true;
        this.m1 = eVar;
        J();
        if (arrayList != null) {
            this.B1 = arrayList.size() > 1;
        }
        this.o1 = new cz3(this, this.a, arrayList);
        float L = hm.L(32.0f);
        float L2 = hm.L(3.5f);
        int i = brb.Fi;
        this.z1 = new kj2(L, L2, brb.v0(i, this.J0));
        iz3 iz3Var = new iz3(this, context);
        this.p1 = iz3Var;
        this.b = iz3Var;
        this.n1 = new w72(context, (byte) 8);
        hx hxVar = new hx(this, context, this.J0);
        this.q1 = hxVar;
        this.G1 = new mn(0.0f, hxVar, 0L, 1250L, r53.i);
        ViewGroup viewGroup = this.b;
        int i2 = this.u0;
        viewGroup.setPadding(i2, hm.m, i2, 0);
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        this.b.setWillNotDraw(false);
        hxVar.setWillNotDraw(false);
        hxVar.setSelectorRadius(hm.L(6.0f));
        asb.l(hxVar, 20, brb.i6, resourceProvider);
        hxVar.setPadding(hm.L(8.0f), 0, hm.L(8.0f), hm.L(this.B1 ? 8.0f : 68.0f));
        m75 m75Var = new m75(8);
        this.x1 = m75Var;
        hxVar.setLayoutManager(m75Var);
        byte b = 4;
        hxVar.i(new ks(this, b));
        hxVar.j(new wp2(this, (byte) 9));
        k72 k72Var = new k72(this, arrayList, eVar, resourceProvider);
        hxVar.setOnItemClickListener(k72Var);
        hxVar.setOnItemLongClickListener(new t82((Object) this, (Object) context, (byte) 29));
        hxVar.setOnTouchListener(new f8(this, k72Var, b));
        m75Var.j1(false);
        m75Var.O = new ez3(this);
        this.y1 = new ey6(hxVar, m75Var);
        this.b.addView(hxVar, dve.e(-1, -1, 51));
        View view = new View(context);
        this.s1 = view;
        asb.h(brb.V5, null, view);
        this.b.addView(view, dve.a(-1.0f, 1.0f / hm.p, 80));
        view.setTranslationY(-hm.L(68.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.t1 = frameLayout;
        asb.h(brb.h5, this.J0, frameLayout);
        this.b.addView(frameLayout, dve.e(-1, 68, 87));
        TextView textView = new TextView(context);
        this.u1 = textView;
        textView.setVisibility(8);
        hg0 e = sqb.e(brb.v0(i, this.J0), 24.0f);
        wrb M = asb.M(i);
        wrb e2 = asb.e(i);
        wqb wqbVar2 = this.J0;
        textView.setBackground(e);
        asb.j(textView, e, M, e2, wqbVar2);
        asb.X(textView, brb.Ji, this.J0);
        textView.setTypeface(hm.o());
        textView.setGravity(17);
        s1f.b(textView, 0.02f, 1.2f);
        TextView l = um8.l(frameLayout, textView, dve.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f), context);
        this.v1 = l;
        l.setVisibility(8);
        int i3 = brb.q7;
        hg0 Y = brb.Y(brb.v0(i3, this.J0) & 268435455, 0, 0);
        wrb g = asb.g(i3, 15);
        wqb wqbVar3 = this.J0;
        l.setBackground(Y);
        asb.j(l, Y, null, g, wqbVar3);
        asb.X(l, i3, this.J0);
        l.setTypeface(hm.o());
        l.setGravity(17);
        l.setClickable(true);
        frameLayout.addView(l, dve.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 19.0f));
        an8 an8Var = new an8(this.J0, context, false);
        this.w1 = an8Var;
        an8Var.b(nd6.M0(2131743488, null), new jg3(this, (byte) 6), false);
        an8Var.setIcon(R.raw.unlock_icon);
        an8Var.w.setClickable(true);
        frameLayout.addView(an8Var, dve.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f));
    }

    public static void F0(final e eVar, TLObject tLObject, final boolean z, final fq2 fq2Var, final zw3 zw3Var) {
        int currentAccount;
        final View fragmentView;
        TLRPC.StickerSet stickerSet = null;
        if (eVar == null) {
            currentAccount = aec.t0;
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
                Runnable runnable = (Runnable) iu6.d0(i).U.f(stickerSet2.id);
                if (runnable != null) {
                    runnable.run();
                    if (fq2Var != null) {
                        fq2Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tL_messages_installStickerSet.stickerset = tL_inputStickerSetID;
                tL_inputStickerSetID.id = stickerSet2.id;
                tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_installStickerSet, new RequestDelegate() { // from class: az3
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                        final TLRPC.StickerSet stickerSet3 = TLRPC.StickerSet.this;
                        final boolean z2 = z;
                        final View view = fragmentView;
                        final e eVar2 = eVar;
                        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        final int i2 = i;
                        final fq2 fq2Var2 = fq2Var;
                        final zw3 zw3Var2 = zw3Var;
                        hm.c3(new Runnable() { // from class: yy3
                            @Override // java.lang.Runnable
                            public final void run() {
                                TLObject tLObject3 = tLObject2;
                                TLRPC.StickerSet stickerSet4 = TLRPC.StickerSet.this;
                                int i3 = stickerSet4.masks ? 1 : stickerSet4.emojis ? 5 : 0;
                                TLRPC.TL_error tL_error2 = tL_error;
                                View view2 = view;
                                e eVar3 = eVar2;
                                int i4 = i2;
                                fq2 fq2Var3 = fq2Var2;
                                try {
                                    if (tL_error2 == null) {
                                        if (z2 && view2 != null) {
                                            Context context = eVar3.getFragmentView().getContext();
                                            TLObject tLObject4 = tL_messages_stickerSet2;
                                            v31.g(eVar3, new i6b(context, tLObject4 == null ? stickerSet4 : tLObject4, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject3 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                            iu6.d0(i4).D1(eVar3, true, i3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject3);
                                        }
                                        if (fq2Var3 != null) {
                                            fq2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), nd6.M0(2131751038, null), 0).show();
                                        if (fq2Var3 != null) {
                                            fq2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (fq2Var3 != null) {
                                        fq2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    fd4.g(e, true);
                                }
                                iu6.d0(i4).d1(i3, false, true, false, new gl3(zw3Var2, (byte) 6));
                            }
                        });
                    }
                });
            }
        }
    }

    @Override // my0
    public final boolean D() {
        return false;
    }

    public final int E0() {
        if (this.b == null) {
            return 0;
        }
        hx hxVar = this.q1;
        if (hxVar == null || hxVar.getChildCount() < 1) {
            return this.b.getPaddingTop();
        }
        View childAt = hxVar.getChildAt(0);
        w72 w72Var = this.n1;
        return childAt != w72Var ? this.b.getPaddingTop() : w72Var.getBottom() + ((int) hxVar.getY());
    }

    public final void I0() {
        e eVar = this.m1;
        if (eVar != null) {
            new jn8(eVar, 11, false).show();
        } else if (getContext() instanceof LaunchActivity) {
            ((LaunchActivity) getContext()).t0(new PremiumPreviewFragment(0, null));
        }
    }

    public final void J0() {
        final byte b;
        TLRPC.StickerSet stickerSet;
        if (this.t1 == null) {
            return;
        }
        cz3 cz3Var = this.o1;
        ArrayList arrayList = cz3Var.b == null ? new ArrayList() : new ArrayList(cz3Var.b);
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
        iu6 d0 = iu6.d0(this.a);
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
        boolean z = cz3Var.a != null && arrayList.size() == cz3Var.a.size();
        if (!this.M1 && z && this.L1 == null) {
            this.L1 = ValueAnimator.ofFloat(this.D1, 1.0f);
            this.b.getY();
            this.L1.addUpdateListener(new ft1(this, (byte) 20));
            this.L1.setDuration(250L);
            this.L1.setInterpolator(r53.h);
            this.L1.start();
        }
        this.M1 = z;
        hx hxVar = this.q1;
        if (!z) {
            hxVar.setAlpha(0.0f);
        } else if (this.I1 >= 0) {
            int K0 = this.x1.K0();
            int E = this.r1.E(this.I1);
            if (Math.abs(K0 - E) > 54) {
                int i3 = K0 < E ? 0 : 1;
                ey6 ey6Var = this.y1;
                ey6Var.b = i3;
                ey6Var.m(E, (hm.q.y / 2) - hm.L(170.0f), false, false);
            } else {
                hxVar.A0(E);
            }
            this.E1 = this.r1.E(this.I1);
            gz3 gz3Var = this.r1;
            int i4 = this.I1;
            qz3 qz3Var = gz3Var.c;
            boolean z2 = qz3Var.C1;
            cz3 cz3Var2 = qz3Var.o1;
            int i5 = z2 ? 2 : 1;
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = cz3Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (cz3Var2.c.length > 1) {
                    size = Math.min(qz3Var.x1.J << 1, size);
                }
                if (i6 == i4) {
                    i5 = i5 + size + 1;
                    break;
                } else {
                    i5 += size + 2;
                    i6++;
                }
            }
            this.F1 = i5;
            this.G1.e(true, 1.0f);
            hxVar.invalidate();
            this.I1 = -1;
        }
        boolean z3 = this.M1;
        an8 an8Var = this.w1;
        TextView textView = this.u1;
        TextView textView2 = this.v1;
        if (!z3 || this.B1) {
            an8Var.setVisibility(8);
            textView.setVisibility(8);
            textView2.setVisibility(8);
            L0(false);
            return;
        }
        an8Var.setVisibility(4);
        if (arrayList4.size() > 0) {
            textView.setVisibility(0);
            textView2.setVisibility(8);
            if (arrayList4.size() == 1) {
                textView.setText(nd6.G(((TLRPC.TL_messages_stickerSet) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
            } else {
                textView.setText(nd6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
            }
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: zy3
                public final /* synthetic */ qz3 b;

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
                    qz3 qz3Var2 = this.b;
                    int i8 = 0;
                    boolean z5 = true;
                    switch (b3) {
                        case 0:
                            ArrayList arrayList5 = arrayList4;
                            int size2 = arrayList5.size();
                            int[] iArr = new int[2];
                            while (i8 < arrayList5.size()) {
                                qz3.F0(qz3Var2.m1, (TLObject) arrayList5.get(i8), size2 == 1, size2 > 1 ? new fq2(qz3Var2, iArr, size2, arrayList5) : null, null);
                                i8++;
                            }
                            qz3Var2.G0(true);
                            if (size2 <= 1) {
                                qz3Var2.dismiss();
                                break;
                            }
                            break;
                        default:
                            qz3Var2.dismiss();
                            e eVar = qz3Var2.m1;
                            ArrayList arrayList6 = arrayList4;
                            if (eVar != null) {
                                iu6 d02 = iu6.d0(eVar.getCurrentAccount());
                                Context context = eVar.getContext();
                                ArrayList[] arrayListArr2 = d02.H;
                                if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) b10.g(1, arrayList6)) != null) {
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
                                    long s = iu6.s(arrayList7);
                                    jArr[i15] = s;
                                    d02.N1(i15, i14, s, arrayList7);
                                    op7 notificationCenter = d02.getNotificationCenter();
                                    Object[] objArr = new Object[2];
                                    objArr[z6 ? 1 : 0] = Integer.valueOf(i15);
                                    objArr[i13] = Boolean.TRUE;
                                    notificationCenter.k(61, objArr);
                                    for (int i16 = z6 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                        d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                    }
                                    i6b i6bVar = new i6b(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                    ?? r15 = new boolean[i13];
                                    t31 t31Var = new t31(null, context, z6);
                                    t31Var.b = new ef6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                    t31Var.c = new bv2(d02, (boolean[]) r15, arrayList6, context, eVar, i15);
                                    i6bVar.setButton(t31Var);
                                    for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                        d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new z76(t31Var, (byte) 20));
                                    }
                                    v31.g(eVar, i6bVar, 2750).j();
                                }
                            } else {
                                int i18 = 0;
                                while (i18 < arrayList6.size()) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                    Context context2 = qz3Var2.getContext();
                                    boolean z7 = i18 == 0;
                                    if (tL_messages_stickerSet4 != null) {
                                        iu6.d0(aec.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                    }
                                    i18++;
                                }
                            }
                            qz3Var2.G0(false);
                            break;
                    }
                }
            });
            L0(true);
            return;
        }
        if (arrayList2.size() <= 0) {
            textView.setVisibility(8);
            textView2.setVisibility(8);
            L0(false);
            return;
        }
        textView.setVisibility(8);
        textView2.setVisibility(0);
        if (arrayList2.size() == 1) {
            textView2.setText(nd6.G(((TLRPC.TL_messages_stickerSet) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
        } else {
            textView2.setText(nd6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
        }
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: zy3
            public final /* synthetic */ qz3 b;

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
                qz3 qz3Var2 = this.b;
                int i8 = 0;
                boolean z5 = true;
                switch (b3) {
                    case 0:
                        ArrayList arrayList5 = arrayList2;
                        int size2 = arrayList5.size();
                        int[] iArr = new int[2];
                        while (i8 < arrayList5.size()) {
                            qz3.F0(qz3Var2.m1, (TLObject) arrayList5.get(i8), size2 == 1, size2 > 1 ? new fq2(qz3Var2, iArr, size2, arrayList5) : null, null);
                            i8++;
                        }
                        qz3Var2.G0(true);
                        if (size2 <= 1) {
                            qz3Var2.dismiss();
                            break;
                        }
                        break;
                    default:
                        qz3Var2.dismiss();
                        e eVar = qz3Var2.m1;
                        ArrayList arrayList6 = arrayList2;
                        if (eVar != null) {
                            iu6 d02 = iu6.d0(eVar.getCurrentAccount());
                            Context context = eVar.getContext();
                            ArrayList[] arrayListArr2 = d02.H;
                            if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) b10.g(1, arrayList6)) != null) {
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
                                long s = iu6.s(arrayList7);
                                jArr[i15] = s;
                                d02.N1(i15, i14, s, arrayList7);
                                op7 notificationCenter = d02.getNotificationCenter();
                                Object[] objArr = new Object[2];
                                objArr[z6 ? 1 : 0] = Integer.valueOf(i15);
                                objArr[i13] = Boolean.TRUE;
                                notificationCenter.k(61, objArr);
                                for (int i16 = z6 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                    d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                }
                                i6b i6bVar = new i6b(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                ?? r15 = new boolean[i13];
                                t31 t31Var = new t31(null, context, z6);
                                t31Var.b = new ef6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                t31Var.c = new bv2(d02, (boolean[]) r15, arrayList6, context, eVar, i15);
                                i6bVar.setButton(t31Var);
                                for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                    d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new z76(t31Var, (byte) 20));
                                }
                                v31.g(eVar, i6bVar, 2750).j();
                            }
                        } else {
                            int i18 = 0;
                            while (i18 < arrayList6.size()) {
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                Context context2 = qz3Var2.getContext();
                                boolean z7 = i18 == 0;
                                if (tL_messages_stickerSet4 != null) {
                                    iu6.d0(aec.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                }
                                i18++;
                            }
                        }
                        qz3Var2.G0(false);
                        break;
                }
            }
        });
        L0(true);
    }

    public final void K0(boolean z) {
        boolean z2 = hm.B(brb.v0(brb.h5, this.J0)) > 0.721f;
        boolean z3 = hm.B(brb.v(brb.v0(brb.s8, this.J0), 855638016)) > 0.721f;
        if (!z) {
            z2 = z3;
        }
        hm.l3(this, z2);
    }

    public final void L0(boolean z) {
        boolean z2 = !this.J1 && z;
        float L = this.v1.getVisibility() == 0 ? hm.L(19.0f) : 0;
        boolean z3 = this.B1;
        hx hxVar = this.q1;
        FrameLayout frameLayout = this.t1;
        View view = this.s1;
        float f = 0.0f;
        if (z2) {
            ViewPropertyAnimator duration = frameLayout.animate().translationY(z ? L : hm.L(16.0f)).alpha(z ? 1.0f : 0.0f).setDuration(250L);
            r53 r53Var = r53.h;
            duration.setInterpolator(r53Var).start();
            view.animate().translationY(z ? -(hm.L(68.0f) - L) : 0.0f).alpha(z ? 1.0f : 0.0f).setDuration(250L).setInterpolator(r53Var).start();
            ViewPropertyAnimator animate = hxVar.animate();
            if (!z3 && !z) {
                f = hm.L(68.0f) - L;
            }
            animate.translationY(f).setDuration(250L).setInterpolator(r53Var).start();
        } else {
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setTranslationY(z ? L : hm.L(16.0f));
            view.setAlpha(z ? 1.0f : 0.0f);
            view.setTranslationY(z ? -(hm.L(68.0f) - L) : 0.0f);
            if (!z3 && !z) {
                f = hm.L(68.0f) - L;
            }
            hxVar.setTranslationY(f);
        }
        this.J1 = z;
    }

    @Override // my0
    public final int P() {
        hx hxVar = this.q1;
        int measuredHeight = (hxVar == null ? 0 : hxVar.getMeasuredHeight()) - E0();
        ViewGroup viewGroup = this.b;
        return hm.L(8.0f) + measuredHeight + (viewGroup != null ? viewGroup.getPaddingTop() : 0) + hm.n;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        mz3 mz3Var;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        if (i != op7.x0) {
            return;
        }
        int i3 = 0;
        while (true) {
            hx hxVar = this.q1;
            if (i3 >= hxVar.getChildCount()) {
                J0();
                return;
            }
            View childAt = hxVar.getChildAt(i3);
            if ((childAt instanceof mz3) && (tL_messages_stickerSet = (mz3Var = (mz3) childAt).r) != null && tL_messages_stickerSet.set != null) {
                mz3Var.a(iu6.d0(this.a).D0(mz3Var.r.set.id, true), true);
            }
            i3++;
        }
    }

    @Override // my0, android.app.Dialog, android.content.DialogInterface, bh0
    public void dismiss() {
        iz3 iz3Var = this.p1;
        if (iz3Var != null && iz3Var.x) {
            iz3Var.x = false;
            iz3Var.invalidate();
        }
        super.dismiss();
        cz3 cz3Var = this.o1;
        if (cz3Var != null) {
            op7.f(cz3Var.d).n(cz3Var, op7.B0);
        }
        op7.e().k(op7.k1, 4);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.f(this.a).b(this, op7.x0);
    }

    @Override // my0, android.app.Dialog
    public final void onBackPressed() {
        if (xx2.e().E) {
            xx2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.a).n(this, op7.x0);
    }

    @Override // my0
    public final void q0() {
        Boolean bool;
        try {
            super.q0();
            kj2 kj2Var = this.z1;
            if (kj2Var != null) {
                kj2Var.b(brb.v0(brb.Fi, this.J0));
            }
            iz3 iz3Var = this.p1;
            if (iz3Var != null && (bool = iz3Var.c) != null) {
                K0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // my0, android.app.Dialog
    public final void show() {
        TLRPC.StickerSet stickerSet;
        super.show();
        gz3 gz3Var = new gz3(this);
        this.r1 = gz3Var;
        this.q1.setAdapter(gz3Var);
        byte b = 0;
        op7.e().k(op7.j1, 4);
        cz3 cz3Var = this.o1;
        if (!cz3Var.e) {
            cz3Var.e = true;
            qz3 qz3Var = cz3Var.f;
            int i = cz3Var.d;
            cz3Var.b = new ArrayList(cz3Var.a.size());
            cz3Var.c = new ArrayList[cz3Var.a.size()];
            op7.f(i).b(cz3Var, 65);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < cz3Var.c.length) {
                    TLRPC.TL_messages_stickerSet m0 = iu6.d0(i).m0((TLRPC.InputStickerSet) cz3Var.a.get(i2), null, false, false, new ox1((Object) cz3Var, (Object) zArr, (byte) 17));
                    if (cz3Var.c.length != 1 || m0 == null || (stickerSet = m0.set) == null || stickerSet.emojis) {
                        cz3Var.b.add(m0);
                        cz3Var.a(i2, m0);
                        i2++;
                    } else {
                        hm.c3(new nz3(cz3Var, b));
                        Context context = qz3Var.getContext();
                        e eVar = qz3Var.m1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) cz3Var.a.get(i2);
                        e eVar2 = qz3Var.m1;
                        new p7b(context, eVar, inputStickerSet, null, eVar2 instanceof zv1 ? ((zv1) eVar2).a0 : null, qz3Var.J0).show();
                    }
                } else {
                    qz3 qz3Var2 = cz3Var.h;
                    qz3Var2.J0();
                    hx hxVar = qz3Var2.q1;
                    if (hxVar != null && hxVar.getAdapter() != null) {
                        hxVar.getAdapter().f();
                    }
                }
            }
        }
        J0();
        e eVar3 = this.m1;
        iu6.d0(eVar3 == null ? aec.t0 : eVar3.getCurrentAccount()).D(5);
    }

    public void H0() {
    }

    public void G0(boolean z) {
    }
}
