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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class j14 extends vy0 implements kv7 {
    public static Pattern L1;
    public int A1;
    public int B1;
    public final gn C1;
    public final u04 D1;
    public int E1;
    public boolean F1;
    public long G1;
    public ValueAnimator H1;
    public boolean I1;
    public PorterDuffColorFilter J1;
    public int K1;
    public LongSparseArray h1;
    public final e i1;
    public final n82 j1;
    public final v04 k1;
    public final b14 l1;
    public final ex m1;
    public z04 n1;
    public final View o1;
    public final FrameLayout p1;
    public final TextView q1;
    public final TextView r1;
    public final ft8 s1;
    public final yb5 t1;
    public final h27 u1;
    public final nk2 v1;
    public o8 w1;
    public final boolean x1;
    public boolean y1;
    public float z1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j14(e eVar, Context context, rxb rxbVar, ArrayList arrayList) {
        super(1, r4, context, false);
        rxb resourceProvider = (eVar == null || eVar.getResourceProvider() == null) ? rxbVar : eVar.getResourceProvider();
        this.A1 = -1;
        this.B1 = -1;
        this.D1 = new u04(this);
        this.E1 = -1;
        this.F1 = false;
        this.I1 = true;
        this.i1 = eVar;
        G();
        if (arrayList != null) {
            this.x1 = arrayList.size() > 1;
        }
        this.k1 = new v04(this, this.a, arrayList);
        float M = bm.M(32.0f);
        float M2 = bm.M(3.5f);
        int i = vxb.xi;
        this.v1 = new nk2(M, M2, vxb.u0(i, this.H0));
        b14 b14Var = new b14(this, context);
        this.l1 = b14Var;
        this.b = b14Var;
        this.j1 = new n82(context, (byte) 8);
        ex exVar = new ex(this, context, this.H0);
        this.m1 = exVar;
        this.C1 = new gn(0.0f, exVar, 0L, 1250L, f73.i);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, bm.m, i2, 0);
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        this.b.setWillNotDraw(false);
        exVar.setWillNotDraw(false);
        exVar.setSelectorRadius(bm.M(6.0f));
        xyb.l(exVar, 20, vxb.c6, resourceProvider);
        exVar.setPadding(bm.M(8.0f), 0, bm.M(8.0f), bm.M(this.x1 ? 8.0f : 68.0f));
        yb5 yb5Var = new yb5(8);
        this.t1 = yb5Var;
        exVar.setLayoutManager(yb5Var);
        byte b = 4;
        exVar.i(new ks(this, b));
        exVar.k(new br2(this, (byte) 9));
        b82 b82Var = new b82(this, arrayList, eVar, resourceProvider);
        exVar.setOnItemClickListener(b82Var);
        exVar.setOnItemLongClickListener(new l92((Object) this, (Object) context, (byte) 29));
        exVar.setOnTouchListener(new h8(this, b82Var, b));
        yb5Var.j1(false);
        yb5Var.O = new x04(this);
        this.u1 = new h27(exVar, yb5Var);
        this.b.addView(exVar, x2f.e(-1, -1, 51));
        View view = new View(context);
        this.o1 = view;
        xyb.h(vxb.P5, null, view);
        this.b.addView(view, x2f.a(-1.0f, 1.0f / bm.p, 80));
        view.setTranslationY(-bm.M(68.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.p1 = frameLayout;
        xyb.h(vxb.b5, this.H0, frameLayout);
        this.b.addView(frameLayout, x2f.e(-1, 68, 87));
        TextView textView = new TextView(context);
        this.q1 = textView;
        textView.setVisibility(8);
        tv9 e = nxb.e(vxb.u0(i, this.H0), 24.0f);
        tyb M3 = xyb.M(i);
        tyb e2 = xyb.e(i);
        rxb rxbVar2 = this.H0;
        textView.setBackground(e);
        xyb.j(textView, e, M3, e2, rxbVar2);
        xyb.X(textView, vxb.Bi, this.H0);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        h9f.b(textView, 0.02f, 1.2f);
        TextView l = zs8.l(frameLayout, textView, x2f.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f), context);
        this.r1 = l;
        l.setVisibility(8);
        int i3 = vxb.k7;
        tv9 V = vxb.V(vxb.u0(i3, this.H0) & 268435455, 0, 0);
        tyb g = xyb.g(i3, 15);
        rxb rxbVar3 = this.H0;
        l.setBackground(V);
        xyb.j(l, V, null, g, rxbVar3);
        xyb.X(l, i3, this.H0);
        l.setTypeface(bm.o());
        l.setGravity(17);
        l.setClickable(true);
        frameLayout.addView(l, x2f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 19.0f));
        ft8 ft8Var = new ft8(this.H0, context, false);
        this.s1 = ft8Var;
        ft8Var.b(fi6.M0(2131743423, null), new vh3(this, (byte) 6), false);
        ft8Var.setIcon(R.raw.unlock_icon);
        ft8Var.w.setClickable(true);
        frameLayout.addView(ft8Var, x2f.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f));
    }

    public static void z0(final e eVar, TLObject tLObject, final boolean z, final kr2 kr2Var, final ty3 ty3Var) {
        int currentAccount;
        final View fragmentView;
        TLRPC.StickerSet stickerSet = null;
        if (eVar == null) {
            currentAccount = wkc.t0;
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
                Runnable runnable = (Runnable) my6.d0(i).U.f(stickerSet2.id);
                if (runnable != null) {
                    runnable.run();
                    if (kr2Var != null) {
                        kr2Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tL_messages_installStickerSet.stickerset = tL_inputStickerSetID;
                tL_inputStickerSetID.id = stickerSet2.id;
                tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_installStickerSet, new RequestDelegate() { // from class: t04
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                        final TLRPC.StickerSet stickerSet3 = TLRPC.StickerSet.this;
                        final boolean z2 = z;
                        final View view = fragmentView;
                        final e eVar2 = eVar;
                        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        final int i2 = i;
                        final kr2 kr2Var2 = kr2Var;
                        final ty3 ty3Var2 = ty3Var;
                        bm.f3(new Runnable() { // from class: r04
                            @Override // java.lang.Runnable
                            public final void run() {
                                TLObject tLObject3 = tLObject2;
                                TLRPC.StickerSet stickerSet4 = TLRPC.StickerSet.this;
                                int i3 = stickerSet4.masks ? 1 : stickerSet4.emojis ? 5 : 0;
                                TLRPC.TL_error tL_error2 = tL_error;
                                View view2 = view;
                                e eVar3 = eVar2;
                                int i4 = i2;
                                kr2 kr2Var3 = kr2Var2;
                                try {
                                    if (tL_error2 == null) {
                                        if (z2 && view2 != null) {
                                            Context context = eVar3.getFragmentView().getContext();
                                            TLObject tLObject4 = tL_messages_stickerSet2;
                                            e41.g(eVar3, new gdb(context, tLObject4 == null ? stickerSet4 : tLObject4, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject3 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                            my6.d0(i4).D1(eVar3, true, i3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject3);
                                        }
                                        if (kr2Var3 != null) {
                                            kr2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), fi6.M0(2131751064, null), 0).show();
                                        if (kr2Var3 != null) {
                                            kr2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (kr2Var3 != null) {
                                        kr2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                }
                                my6.d0(i4).d1(i3, false, true, false, new sm3(ty3Var2, (byte) 6));
                            }
                        });
                    }
                });
            }
        }
    }

    @Override // vy0
    public final boolean A() {
        return false;
    }

    public final void C0() {
        e eVar = this.i1;
        if (eVar != null) {
            new ot8(eVar, 11, false).show();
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
        v04 v04Var = this.k1;
        ArrayList arrayList = v04Var.b == null ? new ArrayList() : new ArrayList(v04Var.b);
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
        my6 d0 = my6.d0(this.a);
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
        boolean z = v04Var.a != null && arrayList.size() == v04Var.a.size();
        if (!this.I1 && z && this.H1 == null) {
            this.H1 = ValueAnimator.ofFloat(this.z1, 1.0f);
            this.b.getY();
            this.H1.addUpdateListener(new h02(this, (byte) 21));
            this.H1.setDuration(250L);
            this.H1.setInterpolator(f73.h);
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
                h27 h27Var = this.u1;
                h27Var.b = i3;
                h27Var.d(E, (bm.q.y / 2) - bm.M(170.0f), false, false);
            } else {
                exVar.D0(E);
            }
            this.A1 = this.n1.E(this.E1);
            z04 z04Var = this.n1;
            int i4 = this.E1;
            j14 j14Var = z04Var.c;
            boolean z2 = j14Var.y1;
            v04 v04Var2 = j14Var.k1;
            int i5 = z2 ? 2 : 1;
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = v04Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (v04Var2.c.length > 1) {
                    size = Math.min(j14Var.t1.J << 1, size);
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
            exVar.invalidate();
            this.E1 = -1;
        }
        boolean z3 = this.I1;
        ft8 ft8Var = this.s1;
        TextView textView = this.q1;
        TextView textView2 = this.r1;
        if (!z3 || this.x1) {
            ft8Var.setVisibility(8);
            textView.setVisibility(8);
            textView2.setVisibility(8);
            F0(false);
            return;
        }
        ft8Var.setVisibility(4);
        if (arrayList4.size() > 0) {
            textView.setVisibility(0);
            textView2.setVisibility(8);
            if (arrayList4.size() == 1) {
                textView.setText(fi6.G(((TLRPC.TL_messages_stickerSet) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
            } else {
                textView.setText(fi6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
            }
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: s04
                public final /* synthetic */ j14 b;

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
                    j14 j14Var2 = this.b;
                    int i8 = 0;
                    boolean z5 = true;
                    switch (b3) {
                        case 0:
                            ArrayList arrayList5 = arrayList4;
                            int size2 = arrayList5.size();
                            int[] iArr = new int[2];
                            while (i8 < arrayList5.size()) {
                                j14.z0(j14Var2.i1, (TLObject) arrayList5.get(i8), size2 == 1, size2 > 1 ? new kr2(j14Var2, iArr, size2, arrayList5) : null, null);
                                i8++;
                            }
                            j14Var2.A0(true);
                            if (size2 <= 1) {
                                j14Var2.dismiss();
                                break;
                            }
                            break;
                        default:
                            j14Var2.dismiss();
                            e eVar = j14Var2.i1;
                            ArrayList arrayList6 = arrayList4;
                            if (eVar != null) {
                                my6 d02 = my6.d0(eVar.getCurrentAccount());
                                Context context = eVar.getContext();
                                ArrayList[] arrayListArr2 = d02.H;
                                if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) o40.h(1, arrayList6)) != null) {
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
                                    long s = my6.s(arrayList7);
                                    jArr[i15] = s;
                                    d02.N1(i15, i14, s, arrayList7);
                                    ov7 notificationCenter = d02.getNotificationCenter();
                                    Object[] objArr = new Object[2];
                                    objArr[z6 ? 1 : 0] = Integer.valueOf(i15);
                                    objArr[i13] = Boolean.TRUE;
                                    notificationCenter.k(63, objArr);
                                    for (int i16 = z6 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                        d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                    }
                                    gdb gdbVar = new gdb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                    ?? r15 = new boolean[i13];
                                    c41 c41Var = new c41(null, context, z6);
                                    c41Var.b = new wj6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                    c41Var.c = new mw2(d02, (boolean[]) r15, arrayList6, context, eVar, i15);
                                    gdbVar.setButton(c41Var);
                                    for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                        d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new d86(c41Var, (byte) 23));
                                    }
                                    e41.g(eVar, gdbVar, 2750).j();
                                }
                            } else {
                                int i18 = 0;
                                while (i18 < arrayList6.size()) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                    Context context2 = j14Var2.getContext();
                                    boolean z7 = i18 == 0;
                                    if (tL_messages_stickerSet4 != null) {
                                        my6.d0(wkc.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                    }
                                    i18++;
                                }
                            }
                            j14Var2.A0(false);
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
            textView2.setText(fi6.G(((TLRPC.TL_messages_stickerSet) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
        } else {
            textView2.setText(fi6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
        }
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: s04
            public final /* synthetic */ j14 b;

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
                j14 j14Var2 = this.b;
                int i8 = 0;
                boolean z5 = true;
                switch (b3) {
                    case 0:
                        ArrayList arrayList5 = arrayList2;
                        int size2 = arrayList5.size();
                        int[] iArr = new int[2];
                        while (i8 < arrayList5.size()) {
                            j14.z0(j14Var2.i1, (TLObject) arrayList5.get(i8), size2 == 1, size2 > 1 ? new kr2(j14Var2, iArr, size2, arrayList5) : null, null);
                            i8++;
                        }
                        j14Var2.A0(true);
                        if (size2 <= 1) {
                            j14Var2.dismiss();
                            break;
                        }
                        break;
                    default:
                        j14Var2.dismiss();
                        e eVar = j14Var2.i1;
                        ArrayList arrayList6 = arrayList2;
                        if (eVar != null) {
                            my6 d02 = my6.d0(eVar.getCurrentAccount());
                            Context context = eVar.getContext();
                            ArrayList[] arrayListArr2 = d02.H;
                            if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) o40.h(1, arrayList6)) != null) {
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
                                long s = my6.s(arrayList7);
                                jArr[i15] = s;
                                d02.N1(i15, i14, s, arrayList7);
                                ov7 notificationCenter = d02.getNotificationCenter();
                                Object[] objArr = new Object[2];
                                objArr[z6 ? 1 : 0] = Integer.valueOf(i15);
                                objArr[i13] = Boolean.TRUE;
                                notificationCenter.k(63, objArr);
                                for (int i16 = z6 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                    d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                }
                                gdb gdbVar = new gdb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                ?? r15 = new boolean[i13];
                                c41 c41Var = new c41(null, context, z6);
                                c41Var.b = new wj6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                c41Var.c = new mw2(d02, (boolean[]) r15, arrayList6, context, eVar, i15);
                                gdbVar.setButton(c41Var);
                                for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                    d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new d86(c41Var, (byte) 23));
                                }
                                e41.g(eVar, gdbVar, 2750).j();
                            }
                        } else {
                            int i18 = 0;
                            while (i18 < arrayList6.size()) {
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                Context context2 = j14Var2.getContext();
                                boolean z7 = i18 == 0;
                                if (tL_messages_stickerSet4 != null) {
                                    my6.d0(wkc.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                }
                                i18++;
                            }
                        }
                        j14Var2.A0(false);
                        break;
                }
            }
        });
        F0(true);
    }

    public final void E0(boolean z) {
        boolean z2 = bm.B(vxb.u0(vxb.b5, this.H0)) > 0.721f;
        boolean z3 = bm.B(vxb.s(vxb.u0(vxb.m8, this.H0), 855638016)) > 0.721f;
        if (!z) {
            z2 = z3;
        }
        bm.o3(this, z2);
    }

    public final void F0(boolean z) {
        boolean z2 = !this.F1 && z;
        float M = this.r1.getVisibility() == 0 ? bm.M(19.0f) : 0;
        boolean z3 = this.x1;
        ex exVar = this.m1;
        FrameLayout frameLayout = this.p1;
        View view = this.o1;
        float f = 0.0f;
        if (z2) {
            ViewPropertyAnimator duration = frameLayout.animate().translationY(z ? M : bm.M(16.0f)).alpha(z ? 1.0f : 0.0f).setDuration(250L);
            f73 f73Var = f73.h;
            duration.setInterpolator(f73Var).start();
            view.animate().translationY(z ? -(bm.M(68.0f) - M) : 0.0f).alpha(z ? 1.0f : 0.0f).setDuration(250L).setInterpolator(f73Var).start();
            ViewPropertyAnimator animate = exVar.animate();
            if (!z3 && !z) {
                f = bm.M(68.0f) - M;
            }
            animate.translationY(f).setDuration(250L).setInterpolator(f73Var).start();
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

    @Override // vy0
    public final int L() {
        ex exVar = this.m1;
        int measuredHeight = (exVar == null ? 0 : exVar.getMeasuredHeight()) - y0();
        ViewGroup viewGroup = this.b;
        return bm.M(8.0f) + measuredHeight + (viewGroup != null ? viewGroup.getPaddingTop() : 0) + bm.n;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        f14 f14Var;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        if (i != ov7.z0) {
            return;
        }
        int i3 = 0;
        while (true) {
            ex exVar = this.m1;
            if (i3 >= exVar.getChildCount()) {
                D0();
                return;
            }
            View childAt = exVar.getChildAt(i3);
            if ((childAt instanceof f14) && (tL_messages_stickerSet = (f14Var = (f14) childAt).r) != null && tL_messages_stickerSet.set != null) {
                f14Var.a(my6.d0(this.a).D0(f14Var.r.set.id, true), true);
            }
            i3++;
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public void dismiss() {
        b14 b14Var = this.l1;
        if (b14Var != null && b14Var.x) {
            b14Var.x = false;
            b14Var.invalidate();
        }
        super.dismiss();
        v04 v04Var = this.k1;
        if (v04Var != null) {
            ov7.f(v04Var.d).n(v04Var, ov7.D0);
        }
        ov7.e().k(ov7.m1, 4);
    }

    @Override // vy0
    public final void l0() {
        Boolean bool;
        try {
            super.l0();
            nk2 nk2Var = this.v1;
            if (nk2Var != null) {
                nk2Var.b(vxb.u0(vxb.xi, this.H0));
            }
            b14 b14Var = this.l1;
            if (b14Var != null && (bool = b14Var.c) != null) {
                E0(bool.booleanValue());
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
        ov7.f(this.a).b(this, ov7.z0);
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        if (iz2.e().E) {
            iz2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.f(this.a).n(this, ov7.z0);
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        TLRPC.StickerSet stickerSet;
        super.show();
        z04 z04Var = new z04(this);
        this.n1 = z04Var;
        this.m1.setAdapter(z04Var);
        byte b = 0;
        ov7.e().k(ov7.l1, 4);
        v04 v04Var = this.k1;
        if (!v04Var.e) {
            v04Var.e = true;
            j14 j14Var = v04Var.f;
            int i = v04Var.d;
            v04Var.b = new ArrayList(v04Var.a.size());
            v04Var.c = new ArrayList[v04Var.a.size()];
            ov7.f(i).b(v04Var, 67);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < v04Var.c.length) {
                    TLRPC.TL_messages_stickerSet m0 = my6.d0(i).m0((TLRPC.InputStickerSet) v04Var.a.get(i2), null, false, false, new tx1((Object) v04Var, (Object) zArr, (byte) 17));
                    if (v04Var.c.length != 1 || m0 == null || (stickerSet = m0.set) == null || stickerSet.emojis) {
                        v04Var.b.add(m0);
                        v04Var.a(i2, m0);
                        i2++;
                    } else {
                        bm.f3(new g14(v04Var, b));
                        Context context = j14Var.getContext();
                        e eVar = j14Var.i1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) v04Var.a.get(i2);
                        e eVar2 = j14Var.i1;
                        new meb(context, eVar, inputStickerSet, null, eVar2 instanceof gw1 ? ((gw1) eVar2).a0 : null, j14Var.H0).show();
                    }
                } else {
                    j14 j14Var2 = v04Var.h;
                    j14Var2.D0();
                    ex exVar = j14Var2.m1;
                    if (exVar != null && exVar.getAdapter() != null) {
                        exVar.getAdapter().f();
                    }
                }
            }
        }
        D0();
        e eVar3 = this.i1;
        my6.d0(eVar3 == null ? wkc.t0 : eVar3.getCurrentAccount()).D(5);
    }

    public final int y0() {
        if (this.b == null) {
            return 0;
        }
        ex exVar = this.m1;
        if (exVar == null || exVar.getChildCount() < 1) {
            return this.b.getPaddingTop();
        }
        View childAt = exVar.getChildAt(0);
        n82 n82Var = this.j1;
        return childAt != n82Var ? this.b.getPaddingTop() : n82Var.getBottom() + ((int) exVar.getY());
    }

    public void A0(boolean z) {
    }

    public void B0() {
    }
}
