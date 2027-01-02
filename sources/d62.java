// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.os.SystemClock;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class d62 implements o79 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ave b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ d62(s62 s62Var, ave aveVar, f12 f12Var, Context context) {
        this.c = s62Var;
        this.b = aveVar;
        this.d = f12Var;
        this.e = context;
    }

    @Override // o79
    public final void f(int i, View view) {
        boolean z;
        boolean z2;
        byte b = this.a;
        int i2 = 1;
        int i3 = 0;
        jpd jpdVar = null;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                s62 s62Var = (s62) obj3;
                f12 f12Var = (f12) obj2;
                Context context = (Context) obj;
                zh5 zh5Var = s62Var.S;
                boolean[] zArr = s62Var.d0;
                kkf kkfVar = s62Var.c1;
                j62 j62Var = s62Var.P;
                st stVar = s62Var.N;
                tve tveVar = s62Var.O;
                int i4 = s62Var.a1;
                ave aveVar = this.b;
                if (i == i4) {
                    zx2 zx2Var = new zx2(s62Var.getContext(), aveVar);
                    zx2Var.e2 = new mm9((Object) s62Var, (byte) 22);
                    ArrayList arrayList = s62Var.e1;
                    zx2Var.W1 = null;
                    zx2Var.i2 = new HashSet(arrayList);
                    zx2Var.show();
                    break;
                } else if (i == s62Var.X0) {
                    uv5 I = uv5.I(f12Var.b, aveVar, view);
                    int i5 = 0;
                    while (true) {
                        int[] iArr = s62Var.i1;
                        if (i5 >= iArr.length) {
                            I.b(R.drawable.msg_customize, md6.M0(2131746662, null), new po1(s62Var, context, view, aveVar, (byte) 6), false);
                            I.t = false;
                            I.s = (short) 0;
                            I.c0();
                            break;
                        } else {
                            int i6 = iArr[i5];
                            zze a = zze.a(i6);
                            int i7 = eve.z8;
                            fwe.x(s62Var, a, i7, aveVar, PorterDuff.Mode.SRC_IN);
                            I.a(0, a, md6.G(i6 / 3600, "Hours", new Object[0]), null, i7, eve.y8, new ce7((Object) s62Var, i6, (Object) view, (byte) 16));
                            i5++;
                        }
                    }
                } else if (i == s62Var.J0) {
                    s62Var.c0();
                    break;
                } else {
                    boolean z3 = view instanceof ase;
                    if (z3 || (view instanceof hk8)) {
                        boolean z4 = s62Var.r0;
                        l62 l62Var = s62Var.R;
                        if (l62Var != null) {
                            l62Var.f();
                        }
                        kkf[] kkfVarArr = s62Var.d1;
                        int length = kkfVarArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                kkf kkfVar2 = kkfVarArr[i8];
                                int i9 = i2;
                                if (i == kkfVar2.b) {
                                    boolean z5 = kkfVar2.a;
                                    z2 = !z5;
                                    kkfVar2.a = z2;
                                    int i10 = kkfVar.b;
                                    s62 s62Var2 = (s62) kkfVar.c;
                                    st stVar2 = s62Var2.N;
                                    if (i == i10) {
                                        tveVar.setItemAnimator(j62Var);
                                        int i11 = kkfVar.b;
                                        if (i11 >= 0) {
                                            z89 N = s62Var2.O.N(i11);
                                            if (N != null) {
                                                View view2 = N.a;
                                                if (view2 instanceof hk8) {
                                                    ((hk8) view2).setDivider(z2);
                                                }
                                            }
                                            stVar2.g(kkfVar.b);
                                        }
                                        if (z5) {
                                            stVar2.q(kkfVar.b + i9, i9);
                                        } else {
                                            stVar2.p(kkfVar.b + 1, i9);
                                        }
                                        s62Var.C0();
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
                            if (i == s62Var.Q0) {
                                z2 = s62Var.p0;
                                s62Var.p0 = !z2;
                                s62Var.e0();
                            } else {
                                int i12 = s62Var.N0;
                                if (i == i12) {
                                    z2 = !s62Var.u0;
                                    s62Var.u0 = z2;
                                } else if (i == s62Var.R0) {
                                    if (!s62Var.r0 && !s62Var.p0) {
                                        s62Var.l0 = !s62Var.l0;
                                    }
                                    z2 = s62Var.l0;
                                } else if (i == s62Var.T0) {
                                    z2 = !s62Var.k0;
                                    s62Var.k0 = z2;
                                } else if (i == s62Var.W0) {
                                    if (s62Var.m0 == 0 && s62Var.n0 == 0) {
                                        s62Var.m0 = 86400;
                                        s62Var.n0 = 0;
                                        int i13 = s62Var.X0;
                                        s62Var.C0();
                                        if (i13 < 0) {
                                            z89 N2 = tveVar.N(s62Var.W0);
                                            if (N2 != null) {
                                                View view3 = N2.a;
                                                if (view3 instanceof hk8) {
                                                    ((hk8) view3).setDivider(true);
                                                }
                                            }
                                            tveVar.setItemAnimator(j62Var);
                                            stVar.p(s62Var.X0, 3);
                                        }
                                    } else {
                                        s62Var.m0 = 0;
                                        s62Var.n0 = 0;
                                        int i14 = s62Var.X0;
                                        s62Var.C0();
                                        tveVar.setItemAnimator(j62Var);
                                        stVar.q(i14, 3);
                                        z89 N3 = tveVar.N(s62Var.W0);
                                        if (N3 != null) {
                                            View view4 = N3.a;
                                            if (view4 instanceof hk8) {
                                                ((hk8) view4).setDivider(false);
                                            }
                                        }
                                    }
                                    z2 = (s62Var.m0 == 0 && s62Var.n0 == 0) ? false : true;
                                } else if (i == s62Var.S0) {
                                    z2 = !s62Var.j0;
                                    s62Var.j0 = z2;
                                } else if (i == s62Var.O0) {
                                    z2 = !s62Var.v0;
                                    s62Var.v0 = z2;
                                    s62Var.C0();
                                    int i15 = s62Var.N0;
                                    if (i15 >= 0 && i12 < 0) {
                                        tveVar.setItemAnimator(j62Var);
                                        stVar.i(s62Var.N0);
                                    } else if (i12 >= 0 && i15 < 0) {
                                        tveVar.setItemAnimator(j62Var);
                                        stVar.s(i12);
                                    }
                                } else if (i == s62Var.U0) {
                                    boolean z6 = s62Var.q0;
                                    z2 = !z6;
                                    s62Var.q0 = z2;
                                    if (z6 && s62Var.r0) {
                                        boolean z7 = false;
                                        for (int i16 = 0; i16 < zArr.length; i16++) {
                                            if (z7) {
                                                zArr[i16] = false;
                                            } else if (zArr[i16]) {
                                                z7 = true;
                                            }
                                        }
                                    }
                                    int childCount = tveVar.getChildCount();
                                    for (int i17 = 0; i17 < childCount; i17++) {
                                        z89 W = tveVar.W(tveVar.getChildAt(i17));
                                        if (W.f == 5) {
                                            ((jk8) W.a).a.a(s62Var.q0, true);
                                        }
                                    }
                                } else if (i == s62Var.Y0) {
                                    z2 = !s62Var.o0;
                                    s62Var.o0 = z2;
                                } else if (i == s62Var.V0) {
                                    if (!s62Var.t0) {
                                        tveVar.setItemAnimator(j62Var);
                                        z2 = !s62Var.r0;
                                        s62Var.r0 = z2;
                                        int i18 = s62Var.D0;
                                        s62Var.C0();
                                        if (s62Var.r0) {
                                            stVar.p(s62Var.D0, 3);
                                        } else {
                                            stVar.q(i18, 3);
                                        }
                                        stVar.g(s62Var.P0);
                                        if (s62Var.r0) {
                                            s62Var.j0 = false;
                                            int i19 = s62Var.S0;
                                            if (i19 >= 0) {
                                                z89 N4 = tveVar.N(i19);
                                                if (N4 != null) {
                                                    ((hk8) N4.a).setChecked(false);
                                                } else {
                                                    stVar.g(s62Var.S0);
                                                }
                                            }
                                        } else {
                                            int i20 = s62Var.S0;
                                            if (i20 >= 0 && tveVar.N(i20) == null) {
                                                stVar.g(s62Var.S0);
                                            }
                                        }
                                        s62Var.e0();
                                        if (s62Var.r0 && !s62Var.q0) {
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
                        if (s62Var.s0 && !s62Var.r0) {
                            tveVar.getChildCount();
                            zh5Var.a();
                        }
                        for (int i22 = s62Var.I0; i22 < s62Var.I0 + s62Var.e0; i22++) {
                            z89 N5 = tveVar.N(i22);
                            if (N5 != null) {
                                View view5 = N5.a;
                                if (view5 instanceof jk8) {
                                    jk8 jk8Var = (jk8) view5;
                                    jk8Var.n(s62Var.r0, true);
                                    jk8Var.r.a(zArr[i22 - s62Var.I0], z4);
                                    if (jk8Var.getTop() > pm.M(40.0f) && i == s62Var.V0 && !s62Var.s0) {
                                        zh5Var.setText(md6.M0(2131746686, null));
                                        zh5Var.c(jk8Var.getCheckBox());
                                        s62Var.s0 = true;
                                    }
                                }
                            }
                        }
                        if (z3) {
                            ((ase) view).setChecked(z2);
                        } else if (view instanceof hk8) {
                            ((hk8) view).setChecked(z2);
                        }
                        s62Var.i0();
                        break;
                    }
                }
                break;
            default:
                wy3 wy3Var = (wy3) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                e eVar = (e) obj;
                oy3 oy3Var = wy3Var.n1;
                if (arrayList2 == null || arrayList2.size() <= 1) {
                    o8 o8Var = wy3Var.z1;
                    if (o8Var != null) {
                        o8Var.d(true);
                        wy3Var.z1 = null;
                        break;
                    } else if ((eVar instanceof ku1) && ((ku1) eVar).e0.getVisibility() == 0 && (view instanceof qy3)) {
                        pn pnVar = ((qy3) view).a;
                        try {
                            dsb dsbVar = pnVar.document;
                            if (dsbVar == null) {
                                dsbVar = en.e(wy3Var.a, pnVar.getDocumentId());
                            }
                            SpannableString spannableString = new SpannableString(n57.V(dsbVar));
                            spannableString.setSpan(pnVar, 0, spannableString.length(), 33);
                            ((ku1) eVar).e0.I0.getText().append((CharSequence) spannableString);
                            wy3Var.C0();
                            wy3Var.dismiss();
                        } catch (Exception unused) {
                        }
                        try {
                            view.performHapticFeedback(3, 1);
                            break;
                        } catch (Exception unused2) {
                            return;
                        }
                    }
                } else if (SystemClock.elapsedRealtime() - wy3Var.J1 >= 250) {
                    int i23 = 0;
                    while (true) {
                        ArrayList[] arrayListArr = oy3Var.c;
                        if (i3 < arrayListArr.length) {
                            int size = arrayListArr[i3].size();
                            if (oy3Var.c.length > 1) {
                                size = Math.min(wy3Var.w1.J << 1, size);
                            }
                            i23 += size + 2;
                            if (i >= i23) {
                                i3++;
                            }
                        }
                    }
                    ArrayList arrayList3 = oy3Var.b;
                    if (arrayList3 != null && i3 < arrayList3.size()) {
                        jpdVar = (jpd) oy3Var.b.get(i3);
                    }
                    if (jpdVar != null && jpdVar.set != null) {
                        ArrayList arrayList4 = new ArrayList();
                        k5c k5cVar = new k5c();
                        uzc uzcVar = jpdVar.set;
                        k5cVar.id = uzcVar.id;
                        k5cVar.access_hash = uzcVar.access_hash;
                        arrayList4.add(k5cVar);
                        new yp1(wy3Var, eVar, wy3Var.getContext(), this.b, arrayList4, (byte) 1).show();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ d62(wy3 wy3Var, ArrayList arrayList, e eVar, ave aveVar) {
        this.c = wy3Var;
        this.d = arrayList;
        this.e = eVar;
        this.b = aveVar;
    }
}
