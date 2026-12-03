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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class p04 extends ly0 implements as7 {
    public static Pattern L1;
    public int A1;
    public int B1;
    public final um C1;
    public final a04 D1;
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
    public final b04 k1;
    public final h04 l1;
    public final uw m1;
    public f04 n1;
    public final View o1;
    public final FrameLayout p1;
    public final TextView q1;
    public final TextView r1;
    public final up8 s1;
    public final n95 t1;
    public final e07 u1;
    public final tj2 v1;
    public m8 w1;
    public final boolean x1;
    public boolean y1;
    public float z1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p04(e eVar, Context context, stb stbVar, ArrayList arrayList) {
        super(1, r4, context, false);
        stb resourceProvider = (eVar == null || eVar.getResourceProvider() == null) ? stbVar : eVar.getResourceProvider();
        this.A1 = -1;
        this.B1 = -1;
        this.D1 = new a04(this);
        this.E1 = -1;
        this.F1 = false;
        this.I1 = true;
        this.i1 = eVar;
        F();
        if (arrayList != null) {
            this.x1 = arrayList.size() > 1;
        }
        this.k1 = new b04(this, this.a, arrayList);
        float M = pl.M(32.0f);
        float M2 = pl.M(3.5f);
        int i = wtb.Fi;
        this.v1 = new tj2(M, M2, wtb.v0(i, this.H0));
        h04 h04Var = new h04(this, context);
        this.l1 = h04Var;
        this.b = h04Var;
        this.j1 = new i82(context, (byte) 8);
        uw uwVar = new uw(this, context, this.H0);
        this.m1 = uwVar;
        this.C1 = new um(0.0f, uwVar, 0L, 1250L, k63.i);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, pl.m, i2, 0);
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        this.b.setWillNotDraw(false);
        uwVar.setWillNotDraw(false);
        uwVar.setSelectorRadius(pl.M(6.0f));
        uub.l(uwVar, 20, wtb.i6, resourceProvider);
        uwVar.setPadding(pl.M(8.0f), 0, pl.M(8.0f), pl.M(this.x1 ? 8.0f : 68.0f));
        n95 n95Var = new n95(8);
        this.t1 = n95Var;
        uwVar.setLayoutManager(n95Var);
        byte b = 4;
        uwVar.i(new xr(this, b));
        uwVar.j(new hq2(this, (byte) 9));
        w72 w72Var = new w72(this, arrayList, eVar, resourceProvider);
        uwVar.setOnItemClickListener(w72Var);
        uwVar.setOnItemLongClickListener(new f92((Object) this, (Object) context, (byte) 29));
        uwVar.setOnTouchListener(new f8(this, w72Var, b));
        n95Var.j1(false);
        n95Var.O = new d04(this);
        this.u1 = new e07(uwVar, n95Var);
        this.b.addView(uwVar, sye.e(-1, -1, 51));
        View view = new View(context);
        this.o1 = view;
        uub.h(wtb.V5, null, view);
        this.b.addView(view, sye.a(-1.0f, 1.0f / pl.p, 80));
        view.setTranslationY(-pl.M(68.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.p1 = frameLayout;
        uub.h(wtb.h5, this.H0, frameLayout);
        this.b.addView(frameLayout, sye.e(-1, 68, 87));
        TextView textView = new TextView(context);
        this.q1 = textView;
        textView.setVisibility(8);
        fg0 e = otb.e(wtb.v0(i, this.H0), 24.0f);
        qub M3 = uub.M(i);
        qub e2 = uub.e(i);
        stb stbVar2 = this.H0;
        textView.setBackground(e);
        uub.j(textView, e, M3, e2, stbVar2);
        uub.X(textView, wtb.Ji, this.H0);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        d5f.b(textView, 0.02f, 1.2f);
        TextView l = op8.l(frameLayout, textView, sye.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f), context);
        this.r1 = l;
        l.setVisibility(8);
        int i3 = wtb.q7;
        fg0 Y = wtb.Y(wtb.v0(i3, this.H0) & 268435455, 0, 0);
        qub g = uub.g(i3, 15);
        stb stbVar3 = this.H0;
        l.setBackground(Y);
        uub.j(l, Y, null, g, stbVar3);
        uub.X(l, i3, this.H0);
        l.setTypeface(pl.o());
        l.setGravity(17);
        l.setClickable(true);
        frameLayout.addView(l, sye.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 19.0f));
        up8 up8Var = new up8(this.H0, context, false);
        this.s1 = up8Var;
        up8Var.b(qf6.M0(2131743504, null), new lj3(this, (byte) 5), false);
        up8Var.setIcon(R.raw.unlock_icon);
        up8Var.w.setClickable(true);
        frameLayout.addView(up8Var, sye.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f));
    }

    public static void z0(final e eVar, TLObject tLObject, final boolean z, final qq2 qq2Var, final yx3 yx3Var) {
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
                Runnable runnable = (Runnable) iw6.d0(i).U.f(stickerSet2.id);
                if (runnable != null) {
                    runnable.run();
                    if (qq2Var != null) {
                        qq2Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tL_messages_installStickerSet.stickerset = tL_inputStickerSetID;
                tL_inputStickerSetID.id = stickerSet2.id;
                tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_installStickerSet, new RequestDelegate() { // from class: zz3
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                        final TLRPC.StickerSet stickerSet3 = TLRPC.StickerSet.this;
                        final boolean z2 = z;
                        final View view = fragmentView;
                        final e eVar2 = eVar;
                        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        final int i2 = i;
                        final qq2 qq2Var2 = qq2Var;
                        final yx3 yx3Var2 = yx3Var;
                        pl.e3(new Runnable() { // from class: xz3
                            @Override // java.lang.Runnable
                            public final void run() {
                                TLObject tLObject3 = tLObject2;
                                TLRPC.StickerSet stickerSet4 = TLRPC.StickerSet.this;
                                int i3 = stickerSet4.masks ? 1 : stickerSet4.emojis ? 5 : 0;
                                TLRPC.TL_error tL_error2 = tL_error;
                                View view2 = view;
                                e eVar3 = eVar2;
                                int i4 = i2;
                                qq2 qq2Var3 = qq2Var2;
                                try {
                                    if (tL_error2 == null) {
                                        if (z2 && view2 != null) {
                                            Context context = eVar3.getFragmentView().getContext();
                                            TLObject tLObject4 = tL_messages_stickerSet2;
                                            u31.g(eVar3, new g9b(context, tLObject4 == null ? stickerSet4 : tLObject4, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject3 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                            iw6.d0(i4).D1(eVar3, true, i3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject3);
                                        }
                                        if (qq2Var3 != null) {
                                            qq2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), qf6.M0(2131751062, null), 0).show();
                                        if (qq2Var3 != null) {
                                            qq2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (qq2Var3 != null) {
                                        qq2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    ve4.g(e, true);
                                }
                                iw6.d0(i4).d1(i3, false, true, false, new xl3(yx3Var2, (byte) 6));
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
        b04 b04Var = this.k1;
        ArrayList arrayList = b04Var.b == null ? new ArrayList() : new ArrayList(b04Var.b);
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
        iw6 d0 = iw6.d0(this.a);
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
        boolean z = b04Var.a != null && arrayList.size() == b04Var.a.size();
        if (!this.I1 && z && this.H1 == null) {
            this.H1 = ValueAnimator.ofFloat(this.z1, 1.0f);
            this.b.getY();
            this.H1.addUpdateListener(new ht1(this, (byte) 22));
            this.H1.setDuration(250L);
            this.H1.setInterpolator(k63.h);
            this.H1.start();
        }
        this.I1 = z;
        uw uwVar = this.m1;
        if (!z) {
            uwVar.setAlpha(0.0f);
        } else if (this.E1 >= 0) {
            int K0 = this.t1.K0();
            int E = this.n1.E(this.E1);
            if (Math.abs(K0 - E) > 54) {
                int i3 = K0 < E ? 0 : 1;
                e07 e07Var = this.u1;
                e07Var.b = i3;
                e07Var.o(E, (pl.q.y / 2) - pl.M(170.0f), false, false);
            } else {
                uwVar.C0(E);
            }
            this.A1 = this.n1.E(this.E1);
            f04 f04Var = this.n1;
            int i4 = this.E1;
            p04 p04Var = f04Var.c;
            boolean z2 = p04Var.y1;
            b04 b04Var2 = p04Var.k1;
            int i5 = z2 ? 2 : 1;
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = b04Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (b04Var2.c.length > 1) {
                    size = Math.min(p04Var.t1.J << 1, size);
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
            uwVar.invalidate();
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
                textView.setText(qf6.G(((TLRPC.TL_messages_stickerSet) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
            } else {
                textView.setText(qf6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
            }
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: yz3
                public final /* synthetic */ p04 b;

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
                    p04 p04Var2 = this.b;
                    int i8 = 0;
                    boolean z5 = true;
                    switch (b3) {
                        case 0:
                            ArrayList arrayList5 = arrayList4;
                            int size2 = arrayList5.size();
                            int[] iArr = new int[2];
                            while (i8 < arrayList5.size()) {
                                p04.z0(p04Var2.i1, (TLObject) arrayList5.get(i8), size2 == 1, size2 > 1 ? new qq2(p04Var2, iArr, size2, arrayList5) : null, null);
                                i8++;
                            }
                            p04Var2.A0(true);
                            if (size2 <= 1) {
                                p04Var2.dismiss();
                                break;
                            }
                            break;
                        default:
                            p04Var2.dismiss();
                            e eVar = p04Var2.i1;
                            ArrayList arrayList6 = arrayList4;
                            if (eVar != null) {
                                iw6 d02 = iw6.d0(eVar.getCurrentAccount());
                                Context context = eVar.getContext();
                                ArrayList[] arrayListArr2 = d02.H;
                                if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) a10.g(1, arrayList6)) != null) {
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
                                    long s = iw6.s(arrayList7);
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
                                    s31 s31Var = new s31(null, context, z6);
                                    s31Var.b = new hh6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                    s31Var.c = new tv2(d02, (boolean[]) r15, arrayList6, context, eVar, i15);
                                    g9bVar.setButton(s31Var);
                                    for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                        d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new rc6(s31Var, (byte) 19));
                                    }
                                    u31.g(eVar, g9bVar, 2750).j();
                                }
                            } else {
                                int i18 = 0;
                                while (i18 < arrayList6.size()) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                    Context context2 = p04Var2.getContext();
                                    boolean z7 = i18 == 0;
                                    if (tL_messages_stickerSet4 != null) {
                                        iw6.d0(ygc.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                    }
                                    i18++;
                                }
                            }
                            p04Var2.A0(false);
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
            textView2.setText(qf6.G(((TLRPC.TL_messages_stickerSet) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
        } else {
            textView2.setText(qf6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
        }
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: yz3
            public final /* synthetic */ p04 b;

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
                p04 p04Var2 = this.b;
                int i8 = 0;
                boolean z5 = true;
                switch (b3) {
                    case 0:
                        ArrayList arrayList5 = arrayList2;
                        int size2 = arrayList5.size();
                        int[] iArr = new int[2];
                        while (i8 < arrayList5.size()) {
                            p04.z0(p04Var2.i1, (TLObject) arrayList5.get(i8), size2 == 1, size2 > 1 ? new qq2(p04Var2, iArr, size2, arrayList5) : null, null);
                            i8++;
                        }
                        p04Var2.A0(true);
                        if (size2 <= 1) {
                            p04Var2.dismiss();
                            break;
                        }
                        break;
                    default:
                        p04Var2.dismiss();
                        e eVar = p04Var2.i1;
                        ArrayList arrayList6 = arrayList2;
                        if (eVar != null) {
                            iw6 d02 = iw6.d0(eVar.getCurrentAccount());
                            Context context = eVar.getContext();
                            ArrayList[] arrayListArr2 = d02.H;
                            if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) a10.g(1, arrayList6)) != null) {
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
                                long s = iw6.s(arrayList7);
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
                                s31 s31Var = new s31(null, context, z6);
                                s31Var.b = new hh6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                s31Var.c = new tv2(d02, (boolean[]) r15, arrayList6, context, eVar, i15);
                                g9bVar.setButton(s31Var);
                                for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                    d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new rc6(s31Var, (byte) 19));
                                }
                                u31.g(eVar, g9bVar, 2750).j();
                            }
                        } else {
                            int i18 = 0;
                            while (i18 < arrayList6.size()) {
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                Context context2 = p04Var2.getContext();
                                boolean z7 = i18 == 0;
                                if (tL_messages_stickerSet4 != null) {
                                    iw6.d0(ygc.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                }
                                i18++;
                            }
                        }
                        p04Var2.A0(false);
                        break;
                }
            }
        });
        F0(true);
    }

    public final void E0(boolean z) {
        boolean z2 = pl.B(wtb.v0(wtb.h5, this.H0)) > 0.721f;
        boolean z3 = pl.B(wtb.v(wtb.v0(wtb.s8, this.H0), 855638016)) > 0.721f;
        if (!z) {
            z2 = z3;
        }
        pl.n3(this, z2);
    }

    public final void F0(boolean z) {
        boolean z2 = !this.F1 && z;
        float M = this.r1.getVisibility() == 0 ? pl.M(19.0f) : 0;
        boolean z3 = this.x1;
        uw uwVar = this.m1;
        FrameLayout frameLayout = this.p1;
        View view = this.o1;
        float f = 0.0f;
        if (z2) {
            ViewPropertyAnimator duration = frameLayout.animate().translationY(z ? M : pl.M(16.0f)).alpha(z ? 1.0f : 0.0f).setDuration(250L);
            k63 k63Var = k63.h;
            duration.setInterpolator(k63Var).start();
            view.animate().translationY(z ? -(pl.M(68.0f) - M) : 0.0f).alpha(z ? 1.0f : 0.0f).setDuration(250L).setInterpolator(k63Var).start();
            ViewPropertyAnimator animate = uwVar.animate();
            if (!z3 && !z) {
                f = pl.M(68.0f) - M;
            }
            animate.translationY(f).setDuration(250L).setInterpolator(k63Var).start();
        } else {
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setTranslationY(z ? M : pl.M(16.0f));
            view.setAlpha(z ? 1.0f : 0.0f);
            view.setTranslationY(z ? -(pl.M(68.0f) - M) : 0.0f);
            if (!z3 && !z) {
                f = pl.M(68.0f) - M;
            }
            uwVar.setTranslationY(f);
        }
        this.F1 = z;
    }

    @Override // ly0
    public final int L() {
        uw uwVar = this.m1;
        int measuredHeight = (uwVar == null ? 0 : uwVar.getMeasuredHeight()) - y0();
        ViewGroup viewGroup = this.b;
        return pl.M(8.0f) + measuredHeight + (viewGroup != null ? viewGroup.getPaddingTop() : 0) + pl.n;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        l04 l04Var;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        if (i != es7.x0) {
            return;
        }
        int i3 = 0;
        while (true) {
            uw uwVar = this.m1;
            if (i3 >= uwVar.getChildCount()) {
                D0();
                return;
            }
            View childAt = uwVar.getChildAt(i3);
            if ((childAt instanceof l04) && (tL_messages_stickerSet = (l04Var = (l04) childAt).r) != null && tL_messages_stickerSet.set != null) {
                l04Var.a(iw6.d0(this.a).D0(l04Var.r.set.id, true), true);
            }
            i3++;
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public void dismiss() {
        h04 h04Var = this.l1;
        if (h04Var != null && h04Var.x) {
            h04Var.x = false;
            h04Var.invalidate();
        }
        super.dismiss();
        b04 b04Var = this.k1;
        if (b04Var != null) {
            es7.f(b04Var.d).n(b04Var, es7.B0);
        }
        es7.e().k(es7.k1, 4);
    }

    @Override // ly0
    public final void l0() {
        Boolean bool;
        try {
            super.l0();
            tj2 tj2Var = this.v1;
            if (tj2Var != null) {
                tj2Var.b(wtb.v0(wtb.Fi, this.H0));
            }
            h04 h04Var = this.l1;
            if (h04Var != null && (bool = h04Var.c) != null) {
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

    @Override // ly0, android.app.Dialog
    public final void onBackPressed() {
        if (py2.e().E) {
            py2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.a).n(this, es7.x0);
    }

    @Override // ly0, android.app.Dialog
    public final void show() {
        TLRPC.StickerSet stickerSet;
        super.show();
        f04 f04Var = new f04(this);
        this.n1 = f04Var;
        this.m1.setAdapter(f04Var);
        byte b = 0;
        es7.e().k(es7.j1, 4);
        b04 b04Var = this.k1;
        if (!b04Var.e) {
            b04Var.e = true;
            p04 p04Var = b04Var.f;
            int i = b04Var.d;
            b04Var.b = new ArrayList(b04Var.a.size());
            b04Var.c = new ArrayList[b04Var.a.size()];
            es7.f(i).b(b04Var, 65);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < b04Var.c.length) {
                    TLRPC.TL_messages_stickerSet m0 = iw6.d0(i).m0((TLRPC.InputStickerSet) b04Var.a.get(i2), null, false, false, new uy1((Object) b04Var, (Object) zArr, (byte) 16));
                    if (b04Var.c.length != 1 || m0 == null || (stickerSet = m0.set) == null || stickerSet.emojis) {
                        b04Var.b.add(m0);
                        b04Var.a(i2, m0);
                        i2++;
                    } else {
                        pl.e3(new m04(b04Var, b));
                        Context context = p04Var.getContext();
                        e eVar = p04Var.i1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) b04Var.a.get(i2);
                        e eVar2 = p04Var.i1;
                        new nab(context, eVar, inputStickerSet, null, eVar2 instanceof cw1 ? ((cw1) eVar2).a0 : null, p04Var.H0).show();
                    }
                } else {
                    p04 p04Var2 = b04Var.h;
                    p04Var2.D0();
                    uw uwVar = p04Var2.m1;
                    if (uwVar != null && uwVar.getAdapter() != null) {
                        uwVar.getAdapter().f();
                    }
                }
            }
        }
        D0();
        e eVar3 = this.i1;
        iw6.d0(eVar3 == null ? ygc.t0 : eVar3.getCurrentAccount()).D(5);
    }

    public final int y0() {
        if (this.b == null) {
            return 0;
        }
        uw uwVar = this.m1;
        if (uwVar == null || uwVar.getChildCount() < 1) {
            return this.b.getPaddingTop();
        }
        View childAt = uwVar.getChildAt(0);
        i82 i82Var = this.j1;
        return childAt != i82Var ? this.b.getPaddingTop() : i82Var.getBottom() + ((int) uwVar.getY());
    }

    @Override // ly0
    public final boolean z() {
        return false;
    }

    public void A0(boolean z) {
    }

    public void B0() {
    }
}
