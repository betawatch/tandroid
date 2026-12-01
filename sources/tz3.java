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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class tz3 extends yx0 implements kr7 {
    public static Pattern L1;
    public int A1;
    public int B1;
    public final lm C1;
    public final ez3 D1;
    public int E1;
    public boolean F1;
    public long G1;
    public ValueAnimator H1;
    public boolean I1;
    public PorterDuffColorFilter J1;
    public int K1;
    public LongSparseArray h1;
    public final e i1;
    public final u72 j1;
    public final fz3 k1;
    public final lz3 l1;
    public final gw m1;
    public jz3 n1;
    public final View o1;
    public final FrameLayout p1;
    public final TextView q1;
    public final TextView r1;
    public final fp8 s1;
    public final r85 t1;
    public final kz6 u1;
    public final fj2 v1;
    public m8 w1;
    public final boolean x1;
    public boolean y1;
    public float z1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tz3(e eVar, Context context, atb atbVar, ArrayList arrayList) {
        super(1, r4, context, false);
        atb resourceProvider = (eVar == null || eVar.getResourceProvider() == null) ? atbVar : eVar.getResourceProvider();
        this.A1 = -1;
        this.B1 = -1;
        this.D1 = new ez3(this);
        this.E1 = -1;
        this.F1 = false;
        this.I1 = true;
        this.i1 = eVar;
        G();
        if (arrayList != null) {
            this.x1 = arrayList.size() > 1;
        }
        this.k1 = new fz3(this, this.a, arrayList);
        float M = gl.M(32.0f);
        float M2 = gl.M(3.5f);
        int i = etb.Fi;
        this.v1 = new fj2(M, M2, etb.v0(i, this.H0));
        lz3 lz3Var = new lz3(this, context);
        this.l1 = lz3Var;
        this.b = lz3Var;
        this.j1 = new u72(context, (byte) 8);
        gw gwVar = new gw(this, context, this.H0);
        this.m1 = gwVar;
        this.C1 = new lm(0.0f, gwVar, 0L, 1250L, q53.i);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, gl.m, i2, 0);
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        this.b.setWillNotDraw(false);
        gwVar.setWillNotDraw(false);
        gwVar.setSelectorRadius(gl.M(6.0f));
        cub.l(gwVar, 20, etb.i6, resourceProvider);
        gwVar.setPadding(gl.M(8.0f), 0, gl.M(8.0f), gl.M(this.x1 ? 8.0f : 68.0f));
        r85 r85Var = new r85(8);
        this.t1 = r85Var;
        gwVar.setLayoutManager(r85Var);
        byte b = 4;
        gwVar.i(new jr(this, b));
        gwVar.j(new tp2(this, (byte) 9));
        i72 i72Var = new i72(this, arrayList, eVar, resourceProvider);
        gwVar.setOnItemClickListener(i72Var);
        gwVar.setOnItemLongClickListener(new r82((Object) this, (Object) context, (byte) 29));
        gwVar.setOnTouchListener(new f8(this, i72Var, b));
        r85Var.j1(false);
        r85Var.O = new hz3(this);
        this.u1 = new kz6(gwVar, r85Var);
        this.b.addView(gwVar, vxe.e(-1, -1, 51));
        View view = new View(context);
        this.o1 = view;
        cub.h(etb.V5, null, view);
        this.b.addView(view, vxe.a(-1.0f, 1.0f / gl.p, 80));
        view.setTranslationY(-gl.M(68.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.p1 = frameLayout;
        cub.h(etb.h5, this.H0, frameLayout);
        this.b.addView(frameLayout, vxe.e(-1, 68, 87));
        TextView textView = new TextView(context);
        this.q1 = textView;
        textView.setVisibility(8);
        rf0 e = wsb.e(etb.v0(i, this.H0), 24.0f);
        ytb M3 = cub.M(i);
        ytb e2 = cub.e(i);
        atb atbVar2 = this.H0;
        textView.setBackground(e);
        cub.j(textView, e, M3, e2, atbVar2);
        cub.X(textView, etb.Ji, this.H0);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        g4f.b(textView, 0.02f, 1.2f);
        TextView l = zo8.l(frameLayout, textView, vxe.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f), context);
        this.r1 = l;
        l.setVisibility(8);
        int i3 = etb.q7;
        rf0 Y = etb.Y(etb.v0(i3, this.H0) & 268435455, 0, 0);
        ytb g = cub.g(i3, 15);
        atb atbVar3 = this.H0;
        l.setBackground(Y);
        cub.j(l, Y, null, g, atbVar3);
        cub.X(l, i3, this.H0);
        l.setTypeface(gl.o());
        l.setGravity(17);
        l.setClickable(true);
        frameLayout.addView(l, vxe.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 19.0f));
        fp8 fp8Var = new fp8(this.H0, context, false);
        this.s1 = fp8Var;
        fp8Var.b(ue6.M0(2131743510, null), new ri3(this, (byte) 5), false);
        fp8Var.setIcon(R.raw.unlock_icon);
        fp8Var.w.setClickable(true);
        frameLayout.addView(fp8Var, vxe.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f));
    }

    public static void z0(final e eVar, TLObject tLObject, final boolean z, final cq2 cq2Var, final zw3 zw3Var) {
        int currentAccount;
        final View fragmentView;
        TLRPC.StickerSet stickerSet = null;
        if (eVar == null) {
            currentAccount = dgc.t0;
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
                Runnable runnable = (Runnable) nv6.d0(i).U.f(stickerSet2.id);
                if (runnable != null) {
                    runnable.run();
                    if (cq2Var != null) {
                        cq2Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tL_messages_installStickerSet.stickerset = tL_inputStickerSetID;
                tL_inputStickerSetID.id = stickerSet2.id;
                tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_installStickerSet, new RequestDelegate() { // from class: dz3
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                        final TLRPC.StickerSet stickerSet3 = TLRPC.StickerSet.this;
                        final boolean z2 = z;
                        final View view = fragmentView;
                        final e eVar2 = eVar;
                        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        final int i2 = i;
                        final cq2 cq2Var2 = cq2Var;
                        final zw3 zw3Var2 = zw3Var;
                        gl.d3(new Runnable() { // from class: bz3
                            @Override // java.lang.Runnable
                            public final void run() {
                                TLObject tLObject3 = tLObject2;
                                TLRPC.StickerSet stickerSet4 = TLRPC.StickerSet.this;
                                int i3 = stickerSet4.masks ? 1 : stickerSet4.emojis ? 5 : 0;
                                TLRPC.TL_error tL_error2 = tL_error;
                                View view2 = view;
                                e eVar3 = eVar2;
                                int i4 = i2;
                                cq2 cq2Var3 = cq2Var2;
                                try {
                                    if (tL_error2 == null) {
                                        if (z2 && view2 != null) {
                                            Context context = eVar3.getFragmentView().getContext();
                                            TLObject tLObject4 = tL_messages_stickerSet2;
                                            h31.g(eVar3, new n8b(context, tLObject4 == null ? stickerSet4 : tLObject4, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject3 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                            nv6.d0(i4).D1(eVar3, true, i3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject3);
                                        }
                                        if (cq2Var3 != null) {
                                            cq2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), ue6.M0(2131751062, null), 0).show();
                                        if (cq2Var3 != null) {
                                            cq2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (cq2Var3 != null) {
                                        cq2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    zd4.g(e, true);
                                }
                                nv6.d0(i4).d1(i3, false, true, false, new dl3(zw3Var2, (byte) 6));
                            }
                        });
                    }
                });
            }
        }
    }

    @Override // yx0
    public final boolean A() {
        return false;
    }

    public final void C0() {
        e eVar = this.i1;
        if (eVar != null) {
            new op8(eVar, 11, false).show();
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
        fz3 fz3Var = this.k1;
        ArrayList arrayList = fz3Var.b == null ? new ArrayList() : new ArrayList(fz3Var.b);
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
        nv6 d0 = nv6.d0(this.a);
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
        boolean z = fz3Var.a != null && arrayList.size() == fz3Var.a.size();
        if (!this.I1 && z && this.H1 == null) {
            this.H1 = ValueAnimator.ofFloat(this.z1, 1.0f);
            this.b.getY();
            this.H1.addUpdateListener(new ts1(this, (byte) 22));
            this.H1.setDuration(250L);
            this.H1.setInterpolator(q53.h);
            this.H1.start();
        }
        this.I1 = z;
        gw gwVar = this.m1;
        if (!z) {
            gwVar.setAlpha(0.0f);
        } else if (this.E1 >= 0) {
            int K0 = this.t1.K0();
            int E = this.n1.E(this.E1);
            if (Math.abs(K0 - E) > 54) {
                int i3 = K0 < E ? 0 : 1;
                kz6 kz6Var = this.u1;
                kz6Var.b = i3;
                kz6Var.o(E, (gl.q.y / 2) - gl.M(170.0f), false, false);
            } else {
                gwVar.C0(E);
            }
            this.A1 = this.n1.E(this.E1);
            jz3 jz3Var = this.n1;
            int i4 = this.E1;
            tz3 tz3Var = jz3Var.c;
            boolean z2 = tz3Var.y1;
            fz3 fz3Var2 = tz3Var.k1;
            int i5 = z2 ? 2 : 1;
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = fz3Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (fz3Var2.c.length > 1) {
                    size = Math.min(tz3Var.t1.J << 1, size);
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
            gwVar.invalidate();
            this.E1 = -1;
        }
        boolean z3 = this.I1;
        fp8 fp8Var = this.s1;
        TextView textView = this.q1;
        TextView textView2 = this.r1;
        if (!z3 || this.x1) {
            fp8Var.setVisibility(8);
            textView.setVisibility(8);
            textView2.setVisibility(8);
            F0(false);
            return;
        }
        fp8Var.setVisibility(4);
        if (arrayList4.size() > 0) {
            textView.setVisibility(0);
            textView2.setVisibility(8);
            if (arrayList4.size() == 1) {
                textView.setText(ue6.G(((TLRPC.TL_messages_stickerSet) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
            } else {
                textView.setText(ue6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
            }
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: cz3
                public final /* synthetic */ tz3 b;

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
                    tz3 tz3Var2 = this.b;
                    int i8 = 0;
                    boolean z5 = true;
                    switch (b3) {
                        case 0:
                            ArrayList arrayList5 = arrayList4;
                            int size2 = arrayList5.size();
                            int[] iArr = new int[2];
                            while (i8 < arrayList5.size()) {
                                tz3.z0(tz3Var2.i1, (TLObject) arrayList5.get(i8), size2 == 1, size2 > 1 ? new cq2(tz3Var2, iArr, size2, arrayList5) : null, null);
                                i8++;
                            }
                            tz3Var2.A0(true);
                            if (size2 <= 1) {
                                tz3Var2.dismiss();
                                break;
                            }
                            break;
                        default:
                            tz3Var2.dismiss();
                            e eVar = tz3Var2.i1;
                            ArrayList arrayList6 = arrayList4;
                            if (eVar != null) {
                                nv6 d02 = nv6.d0(eVar.getCurrentAccount());
                                Context context = eVar.getContext();
                                ArrayList[] arrayListArr2 = d02.H;
                                if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) m00.g(1, arrayList6)) != null) {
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
                                    long s = nv6.s(arrayList7);
                                    jArr[i15] = s;
                                    d02.N1(i15, i14, s, arrayList7);
                                    or7 notificationCenter = d02.getNotificationCenter();
                                    Object[] objArr = new Object[2];
                                    objArr[z6 ? 1 : 0] = Integer.valueOf(i15);
                                    objArr[i13] = Boolean.TRUE;
                                    notificationCenter.k(61, objArr);
                                    for (int i16 = z6 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                        d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                    }
                                    n8b n8bVar = new n8b(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                    ?? r15 = new boolean[i13];
                                    f31 f31Var = new f31(null, context, z6);
                                    f31Var.b = new lg6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                    f31Var.c = new zu2(d02, (boolean[]) r15, arrayList6, context, eVar, i15);
                                    n8bVar.setButton(f31Var);
                                    for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                        d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new f96(f31Var, (byte) 20));
                                    }
                                    h31.g(eVar, n8bVar, 2750).j();
                                }
                            } else {
                                int i18 = 0;
                                while (i18 < arrayList6.size()) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                    Context context2 = tz3Var2.getContext();
                                    boolean z7 = i18 == 0;
                                    if (tL_messages_stickerSet4 != null) {
                                        nv6.d0(dgc.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                    }
                                    i18++;
                                }
                            }
                            tz3Var2.A0(false);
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
            textView2.setText(ue6.G(((TLRPC.TL_messages_stickerSet) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
        } else {
            textView2.setText(ue6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
        }
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: cz3
            public final /* synthetic */ tz3 b;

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
                tz3 tz3Var2 = this.b;
                int i8 = 0;
                boolean z5 = true;
                switch (b3) {
                    case 0:
                        ArrayList arrayList5 = arrayList2;
                        int size2 = arrayList5.size();
                        int[] iArr = new int[2];
                        while (i8 < arrayList5.size()) {
                            tz3.z0(tz3Var2.i1, (TLObject) arrayList5.get(i8), size2 == 1, size2 > 1 ? new cq2(tz3Var2, iArr, size2, arrayList5) : null, null);
                            i8++;
                        }
                        tz3Var2.A0(true);
                        if (size2 <= 1) {
                            tz3Var2.dismiss();
                            break;
                        }
                        break;
                    default:
                        tz3Var2.dismiss();
                        e eVar = tz3Var2.i1;
                        ArrayList arrayList6 = arrayList2;
                        if (eVar != null) {
                            nv6 d02 = nv6.d0(eVar.getCurrentAccount());
                            Context context = eVar.getContext();
                            ArrayList[] arrayListArr2 = d02.H;
                            if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) m00.g(1, arrayList6)) != null) {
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
                                long s = nv6.s(arrayList7);
                                jArr[i15] = s;
                                d02.N1(i15, i14, s, arrayList7);
                                or7 notificationCenter = d02.getNotificationCenter();
                                Object[] objArr = new Object[2];
                                objArr[z6 ? 1 : 0] = Integer.valueOf(i15);
                                objArr[i13] = Boolean.TRUE;
                                notificationCenter.k(61, objArr);
                                for (int i16 = z6 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                    d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                }
                                n8b n8bVar = new n8b(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                ?? r15 = new boolean[i13];
                                f31 f31Var = new f31(null, context, z6);
                                f31Var.b = new lg6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                f31Var.c = new zu2(d02, (boolean[]) r15, arrayList6, context, eVar, i15);
                                n8bVar.setButton(f31Var);
                                for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                    d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new f96(f31Var, (byte) 20));
                                }
                                h31.g(eVar, n8bVar, 2750).j();
                            }
                        } else {
                            int i18 = 0;
                            while (i18 < arrayList6.size()) {
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                Context context2 = tz3Var2.getContext();
                                boolean z7 = i18 == 0;
                                if (tL_messages_stickerSet4 != null) {
                                    nv6.d0(dgc.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                }
                                i18++;
                            }
                        }
                        tz3Var2.A0(false);
                        break;
                }
            }
        });
        F0(true);
    }

    public final void E0(boolean z) {
        boolean z2 = gl.B(etb.v0(etb.h5, this.H0)) > 0.721f;
        boolean z3 = gl.B(etb.v(etb.v0(etb.s8, this.H0), 855638016)) > 0.721f;
        if (!z) {
            z2 = z3;
        }
        gl.m3(this, z2);
    }

    public final void F0(boolean z) {
        boolean z2 = !this.F1 && z;
        float M = this.r1.getVisibility() == 0 ? gl.M(19.0f) : 0;
        boolean z3 = this.x1;
        gw gwVar = this.m1;
        FrameLayout frameLayout = this.p1;
        View view = this.o1;
        float f = 0.0f;
        if (z2) {
            ViewPropertyAnimator duration = frameLayout.animate().translationY(z ? M : gl.M(16.0f)).alpha(z ? 1.0f : 0.0f).setDuration(250L);
            q53 q53Var = q53.h;
            duration.setInterpolator(q53Var).start();
            view.animate().translationY(z ? -(gl.M(68.0f) - M) : 0.0f).alpha(z ? 1.0f : 0.0f).setDuration(250L).setInterpolator(q53Var).start();
            ViewPropertyAnimator animate = gwVar.animate();
            if (!z3 && !z) {
                f = gl.M(68.0f) - M;
            }
            animate.translationY(f).setDuration(250L).setInterpolator(q53Var).start();
        } else {
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setTranslationY(z ? M : gl.M(16.0f));
            view.setAlpha(z ? 1.0f : 0.0f);
            view.setTranslationY(z ? -(gl.M(68.0f) - M) : 0.0f);
            if (!z3 && !z) {
                f = gl.M(68.0f) - M;
            }
            gwVar.setTranslationY(f);
        }
        this.F1 = z;
    }

    @Override // yx0
    public final int L() {
        gw gwVar = this.m1;
        int measuredHeight = (gwVar == null ? 0 : gwVar.getMeasuredHeight()) - y0();
        ViewGroup viewGroup = this.b;
        return gl.M(8.0f) + measuredHeight + (viewGroup != null ? viewGroup.getPaddingTop() : 0) + gl.n;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pz3 pz3Var;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        if (i != or7.x0) {
            return;
        }
        int i3 = 0;
        while (true) {
            gw gwVar = this.m1;
            if (i3 >= gwVar.getChildCount()) {
                D0();
                return;
            }
            View childAt = gwVar.getChildAt(i3);
            if ((childAt instanceof pz3) && (tL_messages_stickerSet = (pz3Var = (pz3) childAt).r) != null && tL_messages_stickerSet.set != null) {
                pz3Var.a(nv6.d0(this.a).D0(pz3Var.r.set.id, true), true);
            }
            i3++;
        }
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public void dismiss() {
        lz3 lz3Var = this.l1;
        if (lz3Var != null && lz3Var.x) {
            lz3Var.x = false;
            lz3Var.invalidate();
        }
        super.dismiss();
        fz3 fz3Var = this.k1;
        if (fz3Var != null) {
            or7.f(fz3Var.d).n(fz3Var, or7.B0);
        }
        or7.e().k(or7.k1, 4);
    }

    @Override // yx0
    public final void l0() {
        Boolean bool;
        try {
            super.l0();
            fj2 fj2Var = this.v1;
            if (fj2Var != null) {
                fj2Var.b(etb.v0(etb.Fi, this.H0));
            }
            lz3 lz3Var = this.l1;
            if (lz3Var != null && (bool = lz3Var.c) != null) {
                E0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        or7.f(this.a).b(this, or7.x0);
    }

    @Override // yx0, android.app.Dialog
    public final void onBackPressed() {
        if (vx2.e().E) {
            vx2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.f(this.a).n(this, or7.x0);
    }

    @Override // yx0, android.app.Dialog
    public final void show() {
        TLRPC.StickerSet stickerSet;
        super.show();
        jz3 jz3Var = new jz3(this);
        this.n1 = jz3Var;
        this.m1.setAdapter(jz3Var);
        byte b = 0;
        or7.e().k(or7.j1, 4);
        fz3 fz3Var = this.k1;
        if (!fz3Var.e) {
            fz3Var.e = true;
            tz3 tz3Var = fz3Var.f;
            int i = fz3Var.d;
            fz3Var.b = new ArrayList(fz3Var.a.size());
            fz3Var.c = new ArrayList[fz3Var.a.size()];
            or7.f(i).b(fz3Var, 65);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < fz3Var.c.length) {
                    TLRPC.TL_messages_stickerSet m0 = nv6.d0(i).m0((TLRPC.InputStickerSet) fz3Var.a.get(i2), null, false, false, new gy1((Object) fz3Var, (Object) zArr, (byte) 16));
                    if (fz3Var.c.length != 1 || m0 == null || (stickerSet = m0.set) == null || stickerSet.emojis) {
                        fz3Var.b.add(m0);
                        fz3Var.a(i2, m0);
                        i2++;
                    } else {
                        gl.d3(new qz3(fz3Var, b));
                        Context context = tz3Var.getContext();
                        e eVar = tz3Var.i1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) fz3Var.a.get(i2);
                        e eVar2 = tz3Var.i1;
                        new u9b(context, eVar, inputStickerSet, null, eVar2 instanceof ov1 ? ((ov1) eVar2).a0 : null, tz3Var.H0).show();
                    }
                } else {
                    tz3 tz3Var2 = fz3Var.h;
                    tz3Var2.D0();
                    gw gwVar = tz3Var2.m1;
                    if (gwVar != null && gwVar.getAdapter() != null) {
                        gwVar.getAdapter().f();
                    }
                }
            }
        }
        D0();
        e eVar3 = this.i1;
        nv6.d0(eVar3 == null ? dgc.t0 : eVar3.getCurrentAccount()).D(5);
    }

    public final int y0() {
        if (this.b == null) {
            return 0;
        }
        gw gwVar = this.m1;
        if (gwVar == null || gwVar.getChildCount() < 1) {
            return this.b.getPaddingTop();
        }
        View childAt = gwVar.getChildAt(0);
        u72 u72Var = this.j1;
        return childAt != u72Var ? this.b.getPaddingTop() : u72Var.getBottom() + ((int) gwVar.getY());
    }

    public void B0() {
    }

    public void A0(boolean z) {
    }
}
