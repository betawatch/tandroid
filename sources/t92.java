// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.os.SystemClock;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t92 implements dn9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ bqd b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ t92(na2 na2Var, bqd bqdVar, s42 s42Var, Context context) {
        this.c = na2Var;
        this.b = bqdVar;
        this.d = s42Var;
        this.e = context;
    }

    @Override // dn9
    public final void e(int i, View view) {
        boolean z;
        boolean z2;
        byte b = this.a;
        int i2 = 1;
        int i3 = 0;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                na2 na2Var = (na2) obj3;
                s42 s42Var = (s42) obj2;
                Context context = (Context) obj;
                ms5 ms5Var = na2Var.S;
                boolean[] zArr = na2Var.d0;
                rge rgeVar = na2Var.c1;
                ca2 ca2Var = na2Var.P;
                la2 la2Var = na2Var.N;
                vqd vqdVar = na2Var.O;
                int i4 = na2Var.a1;
                bqd bqdVar = this.b;
                if (i == i4) {
                    g33 g33Var = new g33(na2Var.getContext(), bqdVar);
                    g33Var.e2 = new jb5(na2Var);
                    ArrayList arrayList = na2Var.e1;
                    g33Var.W1 = null;
                    g33Var.i2 = new HashSet(arrayList);
                    g33Var.show();
                    break;
                } else if (i == na2Var.X0) {
                    w66 I = w66.I(s42Var.b, bqdVar, view);
                    int i5 = 0;
                    while (true) {
                        int[] iArr = na2Var.i1;
                        if (i5 >= iArr.length) {
                            I.b(R.drawable.msg_customize, oo6.M0(2131746695, null), new wq1(na2Var, context, view, bqdVar, (byte) 6), false);
                            I.t = false;
                            I.s = (short) 0;
                            I.c0();
                            break;
                        } else {
                            int i6 = iArr[i5];
                            ivd a = ivd.a(i6);
                            int i7 = fqd.z8;
                            hrd.x(na2Var, a, i7, bqdVar, PorterDuff.Mode.SRC_IN);
                            I.a(0, a, oo6.G(i6 / 3600, "Hours", new Object[0]), null, i7, fqd.y8, new bs7((Object) na2Var, i6, (Object) view, (byte) 16));
                            i5++;
                        }
                    }
                } else if (i == na2Var.J0) {
                    na2Var.c0();
                    break;
                } else {
                    boolean z3 = view instanceof cnd;
                    if (z3 || (view instanceof tx8)) {
                        boolean z4 = na2Var.r0;
                        ea2 ea2Var = na2Var.R;
                        if (ea2Var != null) {
                            ea2Var.f();
                        }
                        rge[] rgeVarArr = na2Var.d1;
                        int length = rgeVarArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                rge rgeVar2 = rgeVarArr[i8];
                                int i9 = i2;
                                if (i == rgeVar2.b) {
                                    boolean z5 = rgeVar2.a;
                                    z2 = !z5;
                                    rgeVar2.a = z2;
                                    int i10 = rgeVar.b;
                                    na2 na2Var2 = (na2) rgeVar.c;
                                    la2 la2Var2 = na2Var2.N;
                                    if (i == i10) {
                                        vqdVar.setItemAnimator(ca2Var);
                                        int i11 = rgeVar.b;
                                        if (i11 >= 0) {
                                            qo9 N = na2Var2.O.N(i11);
                                            if (N != null) {
                                                View view2 = N.a;
                                                if (view2 instanceof tx8) {
                                                    ((tx8) view2).setDivider(z2);
                                                }
                                            }
                                            la2Var2.g(rgeVar.b);
                                        }
                                        if (z5) {
                                            la2Var2.q(rgeVar.b + i9, i9);
                                        } else {
                                            la2Var2.p(rgeVar.b + 1, i9);
                                        }
                                        na2Var.C0();
                                    }
                                    z = true;
                                } else {
                                    i8++;
                                    i2 = 1;
                                }
                            } else {
                                z = false;
                                z2 = false;
                            }
                        }
                        if (!z) {
                            if (i == na2Var.Q0) {
                                z2 = na2Var.p0;
                                na2Var.p0 = !z2;
                                na2Var.f0();
                            } else {
                                int i12 = na2Var.N0;
                                if (i == i12) {
                                    z2 = !na2Var.u0;
                                    na2Var.u0 = z2;
                                } else if (i == na2Var.R0) {
                                    if (!na2Var.r0 && !na2Var.p0) {
                                        na2Var.l0 = !na2Var.l0;
                                    }
                                    z2 = na2Var.l0;
                                } else if (i == na2Var.T0) {
                                    z2 = !na2Var.k0;
                                    na2Var.k0 = z2;
                                } else if (i == na2Var.W0) {
                                    if (na2Var.m0 == 0 && na2Var.n0 == 0) {
                                        na2Var.m0 = 86400;
                                        na2Var.n0 = 0;
                                        int i13 = na2Var.X0;
                                        na2Var.C0();
                                        if (i13 < 0) {
                                            qo9 N2 = vqdVar.N(na2Var.W0);
                                            if (N2 != null) {
                                                View view3 = N2.a;
                                                if (view3 instanceof tx8) {
                                                    ((tx8) view3).setDivider(true);
                                                }
                                            }
                                            vqdVar.setItemAnimator(ca2Var);
                                            la2Var.p(na2Var.X0, 3);
                                        }
                                    } else {
                                        na2Var.m0 = 0;
                                        na2Var.n0 = 0;
                                        int i14 = na2Var.X0;
                                        na2Var.C0();
                                        vqdVar.setItemAnimator(ca2Var);
                                        la2Var.q(i14, 3);
                                        qo9 N3 = vqdVar.N(na2Var.W0);
                                        if (N3 != null) {
                                            View view4 = N3.a;
                                            if (view4 instanceof tx8) {
                                                ((tx8) view4).setDivider(false);
                                            }
                                        }
                                    }
                                    z2 = (na2Var.m0 == 0 && na2Var.n0 == 0) ? false : true;
                                } else if (i == na2Var.S0) {
                                    z2 = !na2Var.j0;
                                    na2Var.j0 = z2;
                                } else if (i == na2Var.O0) {
                                    z2 = !na2Var.v0;
                                    na2Var.v0 = z2;
                                    na2Var.C0();
                                    int i15 = na2Var.N0;
                                    if (i15 >= 0 && i12 < 0) {
                                        vqdVar.setItemAnimator(ca2Var);
                                        la2Var.i(na2Var.N0);
                                    } else if (i12 >= 0 && i15 < 0) {
                                        vqdVar.setItemAnimator(ca2Var);
                                        la2Var.s(i12);
                                    }
                                } else if (i == na2Var.U0) {
                                    boolean z6 = na2Var.q0;
                                    z2 = !z6;
                                    na2Var.q0 = z2;
                                    if (z6 && na2Var.r0) {
                                        boolean z7 = false;
                                        for (int i16 = 0; i16 < zArr.length; i16++) {
                                            if (z7) {
                                                zArr[i16] = false;
                                            } else if (zArr[i16]) {
                                                z7 = true;
                                            }
                                        }
                                    }
                                    int childCount = vqdVar.getChildCount();
                                    for (int i17 = 0; i17 < childCount; i17++) {
                                        qo9 W = vqdVar.W(vqdVar.getChildAt(i17));
                                        if (W.f == 5) {
                                            ((vx8) W.a).a.a(na2Var.q0, true);
                                        }
                                    }
                                } else if (i == na2Var.Y0) {
                                    z2 = !na2Var.o0;
                                    na2Var.o0 = z2;
                                } else if (i == na2Var.V0) {
                                    if (!na2Var.t0) {
                                        vqdVar.setItemAnimator(ca2Var);
                                        z2 = !na2Var.r0;
                                        na2Var.r0 = z2;
                                        int i18 = na2Var.D0;
                                        na2Var.C0();
                                        if (na2Var.r0) {
                                            la2Var.p(na2Var.D0, 3);
                                        } else {
                                            la2Var.q(i18, 3);
                                        }
                                        la2Var.g(na2Var.P0);
                                        if (na2Var.r0) {
                                            na2Var.j0 = false;
                                            int i19 = na2Var.S0;
                                            if (i19 >= 0) {
                                                qo9 N4 = vqdVar.N(i19);
                                                if (N4 != null) {
                                                    ((tx8) N4.a).setChecked(false);
                                                } else {
                                                    la2Var.g(na2Var.S0);
                                                }
                                            }
                                        } else {
                                            int i20 = na2Var.S0;
                                            if (i20 >= 0 && vqdVar.N(i20) == null) {
                                                la2Var.g(na2Var.S0);
                                            }
                                        }
                                        na2Var.f0();
                                        if (na2Var.r0 && !na2Var.q0) {
                                            boolean z8 = false;
                                            for (int i21 = 0; i21 < zArr.length; i21++) {
                                                if (z8) {
                                                    zArr[i21] = false;
                                                } else if (zArr[i21]) {
                                                    z8 = true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (na2Var.s0 && !na2Var.r0) {
                            vqdVar.getChildCount();
                            ms5Var.a();
                        }
                        for (int i22 = na2Var.I0; i22 < na2Var.I0 + na2Var.e0; i22++) {
                            qo9 N5 = vqdVar.N(i22);
                            if (N5 != null) {
                                View view5 = N5.a;
                                if (view5 instanceof vx8) {
                                    vx8 vx8Var = (vx8) view5;
                                    vx8Var.n(na2Var.r0, true);
                                    vx8Var.r.a(zArr[i22 - na2Var.I0], z4);
                                    if (vx8Var.getTop() > an.M(40.0f) && i == na2Var.V0 && !na2Var.s0) {
                                        ms5Var.setText(oo6.M0(2131746719, null));
                                        ms5Var.c(vx8Var.getCheckBox());
                                        na2Var.s0 = true;
                                    }
                                }
                            }
                        }
                        if (z3) {
                            ((cnd) view).setChecked(z2);
                        } else if (view instanceof tx8) {
                            ((tx8) view).setChecked(z2);
                        }
                        na2Var.i0();
                        break;
                    }
                }
                break;
            default:
                h54 h54Var = (h54) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                e eVar = (e) obj;
                u44 u44Var = h54Var.n1;
                if (arrayList2 == null || arrayList2.size() <= 1) {
                    o8 o8Var = h54Var.z1;
                    if (o8Var != null) {
                        o8Var.d(true);
                        h54Var.z1 = null;
                        break;
                    } else if ((eVar instanceof qx1) && ((qx1) eVar).e0.getVisibility() == 0 && (view instanceof a54)) {
                        ao aoVar = ((a54) view).a;
                        try {
                            TLRPC.Document document = aoVar.document;
                            if (document == null) {
                                document = pn.e(h54Var.a, aoVar.getDocumentId());
                            }
                            SpannableString spannableString = new SpannableString(hh7.V(document));
                            spannableString.setSpan(aoVar, 0, spannableString.length(), 33);
                            ((qx1) eVar).e0.I0.getText().append((CharSequence) spannableString);
                            h54Var.C0();
                            h54Var.dismiss();
                        } catch (Exception unused) {
                        }
                        try {
                            view.performHapticFeedback(3, 1);
                            break;
                        } catch (Exception unused2) {
                            return;
                        }
                    }
                } else if (SystemClock.elapsedRealtime() - h54Var.J1 >= 250) {
                    int i23 = 0;
                    while (true) {
                        ArrayList[] arrayListArr = u44Var.c;
                        if (i3 < arrayListArr.length) {
                            int size = arrayListArr[i3].size();
                            if (u44Var.c.length > 1) {
                                size = Math.min(h54Var.w1.J << 1, size);
                            }
                            i23 += size + 2;
                            if (i >= i23) {
                                i3++;
                            }
                        }
                    }
                    ArrayList arrayList3 = u44Var.b;
                    if (arrayList3 != null && i3 < arrayList3.size()) {
                        tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u44Var.b.get(i3);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        ArrayList arrayList4 = new ArrayList();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        arrayList4.add(tL_inputStickerSetID);
                        new v44(h54Var, eVar, h54Var.getContext(), this.b, arrayList4).show();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ t92(h54 h54Var, ArrayList arrayList, e eVar, bqd bqdVar) {
        this.c = h54Var;
        this.d = arrayList;
        this.e = eVar;
        this.b = bqdVar;
    }
}
