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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class t04 extends qy0 implements ut7 {
    public static Pattern L1;
    public int A1;
    public int B1;
    public final zm C1;
    public final e04 D1;
    public int E1;
    public boolean F1;
    public long G1;
    public ValueAnimator H1;
    public boolean I1;
    public PorterDuffColorFilter J1;
    public int K1;
    public LongSparseArray h1;
    public final e i1;
    public final m82 j1;
    public final f04 k1;
    public final l04 l1;
    public final zw m1;
    public j04 n1;
    public final View o1;
    public final FrameLayout p1;
    public final TextView q1;
    public final TextView r1;
    public final kr8 s1;
    public final ba5 t1;
    public final v07 u1;
    public final xj2 v1;
    public o8 w1;
    public final boolean x1;
    public boolean y1;
    public float z1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t04(e eVar, Context context, nvb nvbVar, ArrayList arrayList) {
        super(1, r4, context, false);
        nvb resourceProvider = (eVar == null || eVar.getResourceProvider() == null) ? nvbVar : eVar.getResourceProvider();
        this.A1 = -1;
        this.B1 = -1;
        this.D1 = new e04(this);
        this.E1 = -1;
        this.F1 = false;
        this.I1 = true;
        this.i1 = eVar;
        F();
        if (arrayList != null) {
            this.x1 = arrayList.size() > 1;
        }
        this.k1 = new f04(this, this.a, arrayList);
        float M = ul.M(32.0f);
        float M2 = ul.M(3.5f);
        int i = svb.Di;
        this.v1 = new xj2(M, M2, svb.w0(i, this.H0));
        l04 l04Var = new l04(this, context);
        this.l1 = l04Var;
        this.b = l04Var;
        this.j1 = new m82(context, (byte) 8);
        zw zwVar = new zw(this, context, this.H0);
        this.m1 = zwVar;
        this.C1 = new zm(0.0f, zwVar, 0L, 1250L, n63.i);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, ul.m, i2, 0);
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        this.b.setWillNotDraw(false);
        zwVar.setWillNotDraw(false);
        zwVar.setSelectorRadius(ul.M(6.0f));
        qwb.l(zwVar, 20, svb.i6, resourceProvider);
        zwVar.setPadding(ul.M(8.0f), 0, ul.M(8.0f), ul.M(this.x1 ? 8.0f : 68.0f));
        ba5 ba5Var = new ba5(8);
        this.t1 = ba5Var;
        zwVar.setLayoutManager(ba5Var);
        byte b = 4;
        zwVar.i(new cs(this, b));
        zwVar.j(new lq2(this, (byte) 9));
        a82 a82Var = new a82(this, arrayList, eVar, resourceProvider);
        zwVar.setOnItemClickListener(a82Var);
        zwVar.setOnItemLongClickListener(new j92((Object) this, (Object) context, (byte) 29));
        zwVar.setOnTouchListener(new h8(this, a82Var, b));
        ba5Var.j1(false);
        ba5Var.O = new h04(this);
        this.u1 = new v07(zwVar, ba5Var);
        this.b.addView(zwVar, n0f.e(-1, -1, 51));
        View view = new View(context);
        this.o1 = view;
        qwb.h(svb.V5, null, view);
        this.b.addView(view, n0f.a(-1.0f, 1.0f / ul.p, 80));
        view.setTranslationY(-ul.M(68.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.p1 = frameLayout;
        qwb.h(svb.h5, this.H0, frameLayout);
        this.b.addView(frameLayout, n0f.e(-1, 68, 87));
        TextView textView = new TextView(context);
        this.q1 = textView;
        textView.setVisibility(8);
        kg0 e = jvb.e(svb.w0(i, this.H0), 24.0f);
        mwb M3 = qwb.M(i);
        mwb e2 = qwb.e(i);
        nvb nvbVar2 = this.H0;
        textView.setBackground(e);
        qwb.j(textView, e, M3, e2, nvbVar2);
        qwb.X(textView, svb.Hi, this.H0);
        textView.setTypeface(ul.o());
        textView.setGravity(17);
        b7f.b(textView, 0.02f, 1.2f);
        TextView l = er8.l(frameLayout, textView, n0f.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f), context);
        this.r1 = l;
        l.setVisibility(8);
        int i3 = svb.q7;
        kg0 Y = svb.Y(svb.w0(i3, this.H0) & 268435455, 0, 0);
        mwb g = qwb.g(i3, 15);
        nvb nvbVar3 = this.H0;
        l.setBackground(Y);
        qwb.j(l, Y, null, g, nvbVar3);
        qwb.X(l, i3, this.H0);
        l.setTypeface(ul.o());
        l.setGravity(17);
        l.setClickable(true);
        frameLayout.addView(l, n0f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 19.0f));
        kr8 kr8Var = new kr8(this.H0, context, false);
        this.s1 = kr8Var;
        kr8Var.b(fg6.M0(2131743462, null), new qj3(this, (byte) 5), false);
        kr8Var.setIcon(R.raw.unlock_icon);
        kr8Var.w.setClickable(true);
        frameLayout.addView(kr8Var, n0f.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f));
    }

    public static void z0(final e eVar, TLObject tLObject, final boolean z, final uq2 uq2Var, final dy3 dy3Var) {
        int currentAccount;
        final View fragmentView;
        TLRPC.StickerSet stickerSet = null;
        if (eVar == null) {
            currentAccount = uic.t0;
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
                Runnable runnable = (Runnable) yw6.d0(i).U.f(stickerSet2.id);
                if (runnable != null) {
                    runnable.run();
                    if (uq2Var != null) {
                        uq2Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tL_messages_installStickerSet.stickerset = tL_inputStickerSetID;
                tL_inputStickerSetID.id = stickerSet2.id;
                tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_installStickerSet, new RequestDelegate() { // from class: d04
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                        final TLRPC.StickerSet stickerSet3 = TLRPC.StickerSet.this;
                        final boolean z2 = z;
                        final View view = fragmentView;
                        final e eVar2 = eVar;
                        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        final int i2 = i;
                        final uq2 uq2Var2 = uq2Var;
                        final dy3 dy3Var2 = dy3Var;
                        ul.e3(new Runnable() { // from class: b04
                            @Override // java.lang.Runnable
                            public final void run() {
                                TLObject tLObject3 = tLObject2;
                                TLRPC.StickerSet stickerSet4 = TLRPC.StickerSet.this;
                                int i3 = stickerSet4.masks ? 1 : stickerSet4.emojis ? 5 : 0;
                                TLRPC.TL_error tL_error2 = tL_error;
                                View view2 = view;
                                e eVar3 = eVar2;
                                int i4 = i2;
                                uq2 uq2Var3 = uq2Var2;
                                try {
                                    if (tL_error2 == null) {
                                        if (z2 && view2 != null) {
                                            Context context = eVar3.getFragmentView().getContext();
                                            TLObject tLObject4 = tL_messages_stickerSet2;
                                            z31.g(eVar3, new cbb(context, tLObject4 == null ? stickerSet4 : tLObject4, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject3 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                            yw6.d0(i4).D1(eVar3, true, i3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject3);
                                        }
                                        if (uq2Var3 != null) {
                                            uq2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), fg6.M0(2131751063, null), 0).show();
                                        if (uq2Var3 != null) {
                                            uq2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (uq2Var3 != null) {
                                        uq2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    if4.g(e, true);
                                }
                                yw6.d0(i4).d1(i3, false, true, false, new cm3(dy3Var2, (byte) 6));
                            }
                        });
                    }
                });
            }
        }
    }

    @Override // qy0
    public final boolean A() {
        return false;
    }

    public final void C0() {
        e eVar = this.i1;
        if (eVar != null) {
            new tr8(eVar, 11, false).show();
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
        f04 f04Var = this.k1;
        ArrayList arrayList = f04Var.b == null ? new ArrayList() : new ArrayList(f04Var.b);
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
        yw6 d0 = yw6.d0(this.a);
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
        boolean z = f04Var.a != null && arrayList.size() == f04Var.a.size();
        if (!this.I1 && z && this.H1 == null) {
            this.H1 = ValueAnimator.ofFloat(this.z1, 1.0f);
            this.b.getY();
            this.H1.addUpdateListener(new lt1(this, (byte) 22));
            this.H1.setDuration(250L);
            this.H1.setInterpolator(n63.h);
            this.H1.start();
        }
        this.I1 = z;
        zw zwVar = this.m1;
        if (!z) {
            zwVar.setAlpha(0.0f);
        } else if (this.E1 >= 0) {
            int K0 = this.t1.K0();
            int E = this.n1.E(this.E1);
            if (Math.abs(K0 - E) > 54) {
                int i3 = K0 < E ? 0 : 1;
                v07 v07Var = this.u1;
                v07Var.b = i3;
                v07Var.o(E, (ul.q.y / 2) - ul.M(170.0f), false, false);
            } else {
                zwVar.C0(E);
            }
            this.A1 = this.n1.E(this.E1);
            j04 j04Var = this.n1;
            int i4 = this.E1;
            t04 t04Var = j04Var.c;
            boolean z2 = t04Var.y1;
            f04 f04Var2 = t04Var.k1;
            int i5 = z2 ? 2 : 1;
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = f04Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (f04Var2.c.length > 1) {
                    size = Math.min(t04Var.t1.J << 1, size);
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
            zwVar.invalidate();
            this.E1 = -1;
        }
        boolean z3 = this.I1;
        kr8 kr8Var = this.s1;
        TextView textView = this.q1;
        TextView textView2 = this.r1;
        if (!z3 || this.x1) {
            kr8Var.setVisibility(8);
            textView.setVisibility(8);
            textView2.setVisibility(8);
            F0(false);
            return;
        }
        kr8Var.setVisibility(4);
        if (arrayList4.size() > 0) {
            textView.setVisibility(0);
            textView2.setVisibility(8);
            if (arrayList4.size() == 1) {
                textView.setText(fg6.G(((TLRPC.TL_messages_stickerSet) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
            } else {
                textView.setText(fg6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
            }
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: c04
                public final /* synthetic */ t04 b;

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
                    t04 t04Var2 = this.b;
                    int i8 = 0;
                    boolean z5 = true;
                    switch (b3) {
                        case 0:
                            ArrayList arrayList5 = arrayList4;
                            int size2 = arrayList5.size();
                            int[] iArr = new int[2];
                            while (i8 < arrayList5.size()) {
                                t04.z0(t04Var2.i1, (TLObject) arrayList5.get(i8), size2 == 1, size2 > 1 ? new uq2(t04Var2, iArr, size2, arrayList5) : null, null);
                                i8++;
                            }
                            t04Var2.A0(true);
                            if (size2 <= 1) {
                                t04Var2.dismiss();
                                break;
                            }
                            break;
                        default:
                            t04Var2.dismiss();
                            e eVar = t04Var2.i1;
                            ArrayList arrayList6 = arrayList4;
                            if (eVar != null) {
                                yw6 d02 = yw6.d0(eVar.getCurrentAccount());
                                Context context = eVar.getContext();
                                ArrayList[] arrayListArr2 = d02.H;
                                if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) f10.g(1, arrayList6)) != null) {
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
                                    long s = yw6.s(arrayList7);
                                    jArr[i15] = s;
                                    d02.N1(i15, i14, s, arrayList7);
                                    yt7 notificationCenter = d02.getNotificationCenter();
                                    Object[] objArr = new Object[2];
                                    objArr[z6 ? 1 : 0] = Integer.valueOf(i15);
                                    objArr[i13] = Boolean.TRUE;
                                    notificationCenter.k(63, objArr);
                                    for (int i16 = z6 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                        d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                    }
                                    cbb cbbVar = new cbb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                    ?? r15 = new boolean[i13];
                                    x31 x31Var = new x31(null, context, z6);
                                    x31Var.b = new wh6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                    x31Var.c = new wv2(d02, (boolean[]) r15, arrayList6, context, eVar, i15);
                                    cbbVar.setButton(x31Var);
                                    for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                        d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new pa6(x31Var, (byte) 20));
                                    }
                                    z31.g(eVar, cbbVar, 2750).j();
                                }
                            } else {
                                int i18 = 0;
                                while (i18 < arrayList6.size()) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                    Context context2 = t04Var2.getContext();
                                    boolean z7 = i18 == 0;
                                    if (tL_messages_stickerSet4 != null) {
                                        yw6.d0(uic.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                    }
                                    i18++;
                                }
                            }
                            t04Var2.A0(false);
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
            textView2.setText(fg6.G(((TLRPC.TL_messages_stickerSet) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
        } else {
            textView2.setText(fg6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
        }
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: c04
            public final /* synthetic */ t04 b;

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
                t04 t04Var2 = this.b;
                int i8 = 0;
                boolean z5 = true;
                switch (b3) {
                    case 0:
                        ArrayList arrayList5 = arrayList2;
                        int size2 = arrayList5.size();
                        int[] iArr = new int[2];
                        while (i8 < arrayList5.size()) {
                            t04.z0(t04Var2.i1, (TLObject) arrayList5.get(i8), size2 == 1, size2 > 1 ? new uq2(t04Var2, iArr, size2, arrayList5) : null, null);
                            i8++;
                        }
                        t04Var2.A0(true);
                        if (size2 <= 1) {
                            t04Var2.dismiss();
                            break;
                        }
                        break;
                    default:
                        t04Var2.dismiss();
                        e eVar = t04Var2.i1;
                        ArrayList arrayList6 = arrayList2;
                        if (eVar != null) {
                            yw6 d02 = yw6.d0(eVar.getCurrentAccount());
                            Context context = eVar.getContext();
                            ArrayList[] arrayListArr2 = d02.H;
                            if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) f10.g(1, arrayList6)) != null) {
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
                                long s = yw6.s(arrayList7);
                                jArr[i15] = s;
                                d02.N1(i15, i14, s, arrayList7);
                                yt7 notificationCenter = d02.getNotificationCenter();
                                Object[] objArr = new Object[2];
                                objArr[z6 ? 1 : 0] = Integer.valueOf(i15);
                                objArr[i13] = Boolean.TRUE;
                                notificationCenter.k(63, objArr);
                                for (int i16 = z6 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                    d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                }
                                cbb cbbVar = new cbb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                ?? r15 = new boolean[i13];
                                x31 x31Var = new x31(null, context, z6);
                                x31Var.b = new wh6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                x31Var.c = new wv2(d02, (boolean[]) r15, arrayList6, context, eVar, i15);
                                cbbVar.setButton(x31Var);
                                for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                    d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new pa6(x31Var, (byte) 20));
                                }
                                z31.g(eVar, cbbVar, 2750).j();
                            }
                        } else {
                            int i18 = 0;
                            while (i18 < arrayList6.size()) {
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                Context context2 = t04Var2.getContext();
                                boolean z7 = i18 == 0;
                                if (tL_messages_stickerSet4 != null) {
                                    yw6.d0(uic.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                }
                                i18++;
                            }
                        }
                        t04Var2.A0(false);
                        break;
                }
            }
        });
        F0(true);
    }

    public final void E0(boolean z) {
        boolean z2 = ul.B(svb.w0(svb.h5, this.H0)) > 0.721f;
        boolean z3 = ul.B(svb.v(svb.w0(svb.s8, this.H0), 855638016)) > 0.721f;
        if (!z) {
            z2 = z3;
        }
        ul.n3(this, z2);
    }

    public final void F0(boolean z) {
        boolean z2 = !this.F1 && z;
        float M = this.r1.getVisibility() == 0 ? ul.M(19.0f) : 0;
        boolean z3 = this.x1;
        zw zwVar = this.m1;
        FrameLayout frameLayout = this.p1;
        View view = this.o1;
        float f = 0.0f;
        if (z2) {
            ViewPropertyAnimator duration = frameLayout.animate().translationY(z ? M : ul.M(16.0f)).alpha(z ? 1.0f : 0.0f).setDuration(250L);
            n63 n63Var = n63.h;
            duration.setInterpolator(n63Var).start();
            view.animate().translationY(z ? -(ul.M(68.0f) - M) : 0.0f).alpha(z ? 1.0f : 0.0f).setDuration(250L).setInterpolator(n63Var).start();
            ViewPropertyAnimator animate = zwVar.animate();
            if (!z3 && !z) {
                f = ul.M(68.0f) - M;
            }
            animate.translationY(f).setDuration(250L).setInterpolator(n63Var).start();
        } else {
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setTranslationY(z ? M : ul.M(16.0f));
            view.setAlpha(z ? 1.0f : 0.0f);
            view.setTranslationY(z ? -(ul.M(68.0f) - M) : 0.0f);
            if (!z3 && !z) {
                f = ul.M(68.0f) - M;
            }
            zwVar.setTranslationY(f);
        }
        this.F1 = z;
    }

    @Override // qy0
    public final int L() {
        zw zwVar = this.m1;
        int measuredHeight = (zwVar == null ? 0 : zwVar.getMeasuredHeight()) - y0();
        ViewGroup viewGroup = this.b;
        return ul.M(8.0f) + measuredHeight + (viewGroup != null ? viewGroup.getPaddingTop() : 0) + ul.n;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        p04 p04Var;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        if (i != yt7.z0) {
            return;
        }
        int i3 = 0;
        while (true) {
            zw zwVar = this.m1;
            if (i3 >= zwVar.getChildCount()) {
                D0();
                return;
            }
            View childAt = zwVar.getChildAt(i3);
            if ((childAt instanceof p04) && (tL_messages_stickerSet = (p04Var = (p04) childAt).r) != null && tL_messages_stickerSet.set != null) {
                p04Var.a(yw6.d0(this.a).D0(p04Var.r.set.id, true), true);
            }
            i3++;
        }
    }

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public void dismiss() {
        l04 l04Var = this.l1;
        if (l04Var != null && l04Var.x) {
            l04Var.x = false;
            l04Var.invalidate();
        }
        super.dismiss();
        f04 f04Var = this.k1;
        if (f04Var != null) {
            yt7.f(f04Var.d).n(f04Var, yt7.D0);
        }
        yt7.e().k(yt7.m1, 4);
    }

    @Override // qy0
    public final void l0() {
        Boolean bool;
        try {
            super.l0();
            xj2 xj2Var = this.v1;
            if (xj2Var != null) {
                xj2Var.b(svb.w0(svb.Di, this.H0));
            }
            l04 l04Var = this.l1;
            if (l04Var != null && (bool = l04Var.c) != null) {
                E0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.a).b(this, yt7.z0);
    }

    @Override // qy0, android.app.Dialog
    public final void onBackPressed() {
        if (ty2.e().E) {
            ty2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.a).n(this, yt7.z0);
    }

    @Override // qy0, android.app.Dialog
    public final void show() {
        TLRPC.StickerSet stickerSet;
        super.show();
        j04 j04Var = new j04(this);
        this.n1 = j04Var;
        this.m1.setAdapter(j04Var);
        byte b = 0;
        yt7.e().k(yt7.l1, 4);
        f04 f04Var = this.k1;
        if (!f04Var.e) {
            f04Var.e = true;
            t04 t04Var = f04Var.f;
            int i = f04Var.d;
            f04Var.b = new ArrayList(f04Var.a.size());
            f04Var.c = new ArrayList[f04Var.a.size()];
            yt7.f(i).b(f04Var, 67);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < f04Var.c.length) {
                    TLRPC.TL_messages_stickerSet m0 = yw6.d0(i).m0((TLRPC.InputStickerSet) f04Var.a.get(i2), null, false, false, new yy1((Object) f04Var, (Object) zArr, (byte) 16));
                    if (f04Var.c.length != 1 || m0 == null || (stickerSet = m0.set) == null || stickerSet.emojis) {
                        f04Var.b.add(m0);
                        f04Var.a(i2, m0);
                        i2++;
                    } else {
                        ul.e3(new q04(f04Var, b));
                        Context context = t04Var.getContext();
                        e eVar = t04Var.i1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) f04Var.a.get(i2);
                        e eVar2 = t04Var.i1;
                        new icb(context, eVar, inputStickerSet, null, eVar2 instanceof gw1 ? ((gw1) eVar2).a0 : null, t04Var.H0).show();
                    }
                } else {
                    t04 t04Var2 = f04Var.h;
                    t04Var2.D0();
                    zw zwVar = t04Var2.m1;
                    if (zwVar != null && zwVar.getAdapter() != null) {
                        zwVar.getAdapter().f();
                    }
                }
            }
        }
        D0();
        e eVar3 = this.i1;
        yw6.d0(eVar3 == null ? uic.t0 : eVar3.getCurrentAccount()).D(5);
    }

    public final int y0() {
        if (this.b == null) {
            return 0;
        }
        zw zwVar = this.m1;
        if (zwVar == null || zwVar.getChildCount() < 1) {
            return this.b.getPaddingTop();
        }
        View childAt = zwVar.getChildAt(0);
        m82 m82Var = this.j1;
        return childAt != m82Var ? this.b.getPaddingTop() : m82Var.getBottom() + ((int) zwVar.getY());
    }

    public void A0(boolean z) {
    }

    public void B0() {
    }
}
