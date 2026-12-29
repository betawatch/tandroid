// default package

import android.app.Activity;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ cg7(i64 i64Var, boolean z, String str, boolean z2, g6c g6cVar, b6c b6cVar, byte[] bArr, byte[] bArr2, ii4 ii4Var) {
        this.e = i64Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = g6cVar;
        this.h = b6cVar;
        this.n = bArr;
        this.r = bArr2;
        this.s = ii4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ii4 ii4Var;
        ii4 ii4Var2;
        String str;
        hpc hpcVar;
        switch (this.a) {
            case 0:
                mk7 mk7Var = (mk7) this.e;
                e eVar = (e) this.f;
                e21 e21Var = (e21) this.h;
                boolean[] zArr = (boolean[]) this.n;
                k2d k2dVar = (k2d) this.r;
                String str2 = (String) this.c;
                boolean z = this.b;
                boolean z2 = this.d;
                wsb[] wsbVarArr = (wsb[]) this.s;
                if (eVar == null) {
                    eVar = LaunchActivity.T();
                }
                if (eVar != null) {
                    if (e21Var != null) {
                        e21Var.b();
                    }
                    if (!zArr[0]) {
                        String I1 = mk7Var.I1(k2dVar.restriction_reason);
                        if (!TextUtils.isEmpty(I1)) {
                            mk7.k5(I1, eVar);
                            break;
                        } else if (!k2dVar.bot_has_main_app) {
                            wsb wsbVar = wsbVarArr[0];
                            if (wsbVar != null && (wsbVar.menu_button instanceof stb)) {
                                if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                    eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                                }
                                stb stbVar = (stb) wsbVarArr[0].menu_button;
                                nm.x1(eVar.getFragmentView());
                                int i = mk7Var.currentAccount;
                                long j = k2dVar.id;
                                t0g b = t0g.b(i, j, j, stbVar.text, stbVar.url, 2, 0, 0L, null, false, str2, k2dVar, 0, z, z2);
                                LaunchActivity launchActivity = LaunchActivity.N1;
                                if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().m(b) == null) {
                                    ny0 ny0Var = new ny0(eVar.getContext(), eVar.getResourceProvider());
                                    ny0Var.B(false);
                                    ny0Var.F0 = true;
                                    ny0Var.p0 = eVar.getParentActivity();
                                    ny0Var.x(eVar, b);
                                    ny0Var.show();
                                    break;
                                }
                            } else {
                                eVar.presentFragment(yv1.ra(k2dVar.id));
                                break;
                            }
                        } else {
                            long j2 = k2dVar.id;
                            if (eVar instanceof yv1) {
                                j2 = ((yv1) eVar).a();
                            } else if (eVar instanceof ProfileActivity) {
                                j2 = ((ProfileActivity) eVar).a();
                            }
                            if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                            }
                            nm.x1(eVar.getFragmentView());
                            t0g b2 = t0g.b(mk7Var.currentAccount, j2, k2dVar.id, null, null, 4, 0, 0L, null, false, str2, k2dVar, 0, z, z2);
                            LaunchActivity launchActivity2 = LaunchActivity.N1;
                            if (launchActivity2 == null || launchActivity2.P() == null || LaunchActivity.N1.P().m(b2) == null) {
                                ny0 ny0Var2 = new ny0(eVar.getContext(), eVar.getResourceProvider());
                                ny0Var2.B(true);
                                ny0Var2.F0 = false;
                                ny0Var2.p0 = eVar.getParentActivity();
                                ny0Var2.x(eVar, b2);
                                ny0Var2.show();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                i64 i64Var = (i64) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                g6c g6cVar = (g6c) this.f;
                b6c b6cVar = (b6c) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                ii4 ii4Var3 = (ii4) this.s;
                pg4 pg4Var = (pg4) i64Var.e;
                if (z3) {
                    pg4Var.n.remove(str3);
                } else {
                    pg4Var.h.remove(str3);
                }
                pg4 pg4Var2 = (pg4) i64Var.e;
                if (z4) {
                    int i2 = pg4Var2.s - 1;
                    pg4Var2.s = i2;
                    if (i2 < 1 && (ii4Var2 = (ii4) pg4Var2.f.poll()) != null) {
                        ((pg4) i64Var.e).s++;
                        ii4Var2.c();
                    }
                } else {
                    int i3 = pg4Var2.r - 1;
                    pg4Var2.r = i3;
                    if (i3 < 1 && (ii4Var = (ii4) pg4Var2.e.poll()) != null) {
                        ((pg4) i64Var.e).r++;
                        ii4Var.c();
                    }
                }
                ne neVar = ((pg4) i64Var.e).I;
                if (neVar != null) {
                    Utilities.d.b(new tt0(neVar, neVar.b, str3, g6cVar, b6cVar, bArr, bArr2, ii4Var3.t));
                    break;
                }
                break;
            case 2:
                ov7 ov7Var = (ov7) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                kh7 kh7Var = (kh7) this.f;
                String str4 = (String) this.c;
                dc7 dc7Var = (dc7) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                od6 od6Var = (od6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    kh7Var.run();
                    f21.p(str4);
                    break;
                } else if (!ov7Var.f(dc7Var, characterStyle)) {
                    ov7Var.j(od6Var, dc7Var, arrayList, characterStyle, true);
                    break;
                }
                break;
            default:
                mb8 mb8Var = (mb8) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                ha8 ha8Var = (ha8) this.h;
                boolean z7 = this.b;
                upc upcVar = (upc) this.n;
                upc upcVar2 = (upc) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                ea8 ea8Var = (ea8) this.s;
                String str5 = null;
                if (tL_error == null) {
                    if (!z7) {
                        if (z8) {
                            mb8Var.S1(upcVar2);
                        }
                        mb8Var.S1(upcVar);
                    } else if (upcVar != null) {
                        mb8Var.S1(upcVar);
                    } else {
                        mb8Var.S1(upcVar2);
                    }
                    if (mb8Var.b == 8) {
                        lb8 lb8Var = (lb8) mb8Var.u1.remove(upcVar2);
                        if (lb8Var != null) {
                            mb8Var.g0.removeView(lb8Var);
                            View childAt = mb8Var.g0.getChildAt(r1.getChildCount() - 6);
                            if (childAt instanceof lb8) {
                                ((lb8) childAt).setNeedDivider(false);
                            }
                        }
                        mb8Var.c2();
                    } else {
                        if (upcVar == null || arrayList2 == null || arrayList2.size() <= 1) {
                            str = null;
                        } else {
                            int size = arrayList2.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size) {
                                    str = null;
                                } else {
                                    upc upcVar3 = (upc) arrayList2.get(i4);
                                    xpc t1 = mb8Var.t1(upcVar3, false);
                                    if (t1 != null) {
                                        hpc hpcVar2 = t1.data;
                                        str = hpcVar2 != null ? mb8.i1(hpcVar2.data, mb8Var.j1(hpcVar2.secret, hpcVar2.data_hash), t1.data.data_hash) : null;
                                        upcVar = upcVar3;
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            if (upcVar == null) {
                                upcVar = (upc) arrayList2.get(0);
                            }
                        }
                        if (z8) {
                            mb8Var.W1(upcVar2, null, null, upcVar, str, z7, arrayList2 != null ? arrayList2.size() : 0);
                        } else {
                            String str6 = str;
                            upc upcVar4 = upcVar;
                            xpc t12 = mb8Var.t1(upcVar2, false);
                            if (t12 != null && (hpcVar = t12.data) != null) {
                                str5 = mb8.i1(hpcVar.data, mb8Var.j1(hpcVar.secret, hpcVar.data_hash), t12.data.data_hash);
                            }
                            mb8Var.W1(upcVar2, null, str5, upcVar4, str6, z7, arrayList2 != null ? arrayList2.size() : 0);
                        }
                    }
                    if (ea8Var != null) {
                        ea8Var.run();
                        break;
                    }
                } else {
                    if (ha8Var != null) {
                        String str7 = tL_error.text;
                        ha8Var.b.I1();
                    }
                    mb8Var.X1(fj6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ cg7(mk7 mk7Var, e eVar, e21 e21Var, boolean[] zArr, k2d k2dVar, String str, boolean z, boolean z2, wsb[] wsbVarArr) {
        this.e = mk7Var;
        this.f = eVar;
        this.h = e21Var;
        this.n = zArr;
        this.r = k2dVar;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = wsbVarArr;
    }

    public /* synthetic */ cg7(ov7 ov7Var, boolean z, boolean z2, kh7 kh7Var, Activity activity, String str, dc7 dc7Var, CharacterStyle characterStyle, od6 od6Var, ArrayList arrayList) {
        this.e = ov7Var;
        this.b = z;
        this.d = z2;
        this.f = kh7Var;
        this.c = str;
        this.h = dc7Var;
        this.n = characterStyle;
        this.r = od6Var;
        this.s = arrayList;
    }

    public /* synthetic */ cg7(mb8 mb8Var, TLRPC.TL_error tL_error, ha8 ha8Var, boolean z, upc upcVar, upc upcVar2, boolean z2, ArrayList arrayList, ea8 ea8Var) {
        this.e = mb8Var;
        this.f = tL_error;
        this.h = ha8Var;
        this.b = z;
        this.n = upcVar;
        this.r = upcVar2;
        this.d = z2;
        this.c = arrayList;
        this.s = ea8Var;
    }
}
