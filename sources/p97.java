// default package

import android.app.Activity;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class p97 implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ p97(s24 s24Var, boolean z, String str, boolean z2, qzb qzbVar, kzb kzbVar, byte[] bArr, byte[] bArr2, le4 le4Var) {
        this.e = s24Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = qzbVar;
        this.h = kzbVar;
        this.n = bArr;
        this.r = bArr2;
        this.s = le4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        le4 le4Var;
        le4 le4Var2;
        String str;
        itc itcVar;
        switch (this.a) {
            case 0:
                rd7 rd7Var = (rd7) this.e;
                e eVar = (e) this.f;
                o11 o11Var = (o11) this.h;
                boolean[] zArr = (boolean[]) this.n;
                w8d w8dVar = (w8d) this.r;
                String str2 = (String) this.c;
                boolean z = this.b;
                boolean z2 = this.d;
                igb[] igbVarArr = (igb[]) this.s;
                if (eVar == null) {
                    eVar = LaunchActivity.T();
                }
                if (eVar != null) {
                    if (o11Var != null) {
                        o11Var.b();
                    }
                    if (!zArr[0]) {
                        String I1 = rd7Var.I1(w8dVar.restriction_reason);
                        if (!TextUtils.isEmpty(I1)) {
                            rd7.k5(I1, eVar);
                            break;
                        } else if (!w8dVar.bot_has_main_app) {
                            igb igbVar = igbVarArr[0];
                            if (igbVar != null && (igbVar.menu_button instanceof lhb)) {
                                if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                    eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                                }
                                lhb lhbVar = (lhb) igbVarArr[0].menu_button;
                                pm.x1(eVar.getFragmentView());
                                int i = rd7Var.currentAccount;
                                long j = w8dVar.id;
                                g8g b = g8g.b(i, j, j, lhbVar.text, lhbVar.url, 2, 0, 0L, null, false, str2, w8dVar, 0, z, z2);
                                LaunchActivity launchActivity = LaunchActivity.N1;
                                if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().m(b) == null) {
                                    xx0 xx0Var = new xx0(eVar.getContext(), eVar.getResourceProvider());
                                    xx0Var.B(false);
                                    xx0Var.F0 = true;
                                    xx0Var.p0 = eVar.getParentActivity();
                                    xx0Var.x(eVar, b);
                                    xx0Var.show();
                                    break;
                                }
                            } else {
                                eVar.presentFragment(ku1.ra(w8dVar.id));
                                break;
                            }
                        } else {
                            long j2 = w8dVar.id;
                            if (eVar instanceof ku1) {
                                j2 = ((ku1) eVar).a();
                            } else if (eVar instanceof ProfileActivity) {
                                j2 = ((ProfileActivity) eVar).a();
                            }
                            if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                            }
                            pm.x1(eVar.getFragmentView());
                            g8g b2 = g8g.b(rd7Var.currentAccount, j2, w8dVar.id, null, null, 4, 0, 0L, null, false, str2, w8dVar, 0, z, z2);
                            LaunchActivity launchActivity2 = LaunchActivity.N1;
                            if (launchActivity2 == null || launchActivity2.P() == null || LaunchActivity.N1.P().m(b2) == null) {
                                xx0 xx0Var2 = new xx0(eVar.getContext(), eVar.getResourceProvider());
                                xx0Var2.B(true);
                                xx0Var2.F0 = false;
                                xx0Var2.p0 = eVar.getParentActivity();
                                xx0Var2.x(eVar, b2);
                                xx0Var2.show();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                s24 s24Var = (s24) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                qzb qzbVar = (qzb) this.f;
                kzb kzbVar = (kzb) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                le4 le4Var3 = (le4) this.s;
                sc4 sc4Var = (sc4) s24Var.e;
                if (z3) {
                    sc4Var.n.remove(str3);
                } else {
                    sc4Var.h.remove(str3);
                }
                sc4 sc4Var2 = (sc4) s24Var.e;
                if (z4) {
                    int i2 = sc4Var2.s - 1;
                    sc4Var2.s = i2;
                    if (i2 < 1 && (le4Var2 = (le4) sc4Var2.f.poll()) != null) {
                        ((sc4) s24Var.e).s++;
                        le4Var2.c();
                    }
                } else {
                    int i3 = sc4Var2.r - 1;
                    sc4Var2.r = i3;
                    if (i3 < 1 && (le4Var = (le4) sc4Var2.e.poll()) != null) {
                        ((sc4) s24Var.e).r++;
                        le4Var.c();
                    }
                }
                pe peVar = ((sc4) s24Var.e).I;
                if (peVar != null) {
                    Utilities.d.b(new ft0(peVar, peVar.b, str3, qzbVar, kzbVar, bArr, bArr2, le4Var3.t));
                    break;
                }
                break;
            case 2:
                m7g m7gVar = (m7g) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                ka7 ka7Var = (ka7) this.f;
                String str4 = (String) this.c;
                n57 n57Var = (n57) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                x76 x76Var = (x76) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    ka7Var.run();
                    i4h.p(str4);
                    break;
                } else if (!m7gVar.H(n57Var, characterStyle)) {
                    m7gVar.P(x76Var, n57Var, arrayList, characterStyle, true);
                    break;
                }
                break;
            default:
                i48 i48Var = (i48) this.e;
                bvb bvbVar = (bvb) this.f;
                e38 e38Var = (e38) this.h;
                boolean z7 = this.b;
                vtc vtcVar = (vtc) this.n;
                vtc vtcVar2 = (vtc) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                b38 b38Var = (b38) this.s;
                String str5 = null;
                if (bvbVar == null) {
                    if (!z7) {
                        if (z8) {
                            i48Var.S1(vtcVar2);
                        }
                        i48Var.S1(vtcVar);
                    } else if (vtcVar != null) {
                        i48Var.S1(vtcVar);
                    } else {
                        i48Var.S1(vtcVar2);
                    }
                    if (i48Var.b == 8) {
                        h48 h48Var = (h48) i48Var.u1.remove(vtcVar2);
                        if (h48Var != null) {
                            i48Var.g0.removeView(h48Var);
                            View childAt = i48Var.g0.getChildAt(r1.getChildCount() - 6);
                            if (childAt instanceof h48) {
                                ((h48) childAt).setNeedDivider(false);
                            }
                        }
                        i48Var.c2();
                    } else {
                        if (vtcVar == null || arrayList2 == null || arrayList2.size() <= 1) {
                            str = null;
                        } else {
                            int size = arrayList2.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size) {
                                    str = null;
                                } else {
                                    vtc vtcVar3 = (vtc) arrayList2.get(i4);
                                    ytc t1 = i48Var.t1(vtcVar3, false);
                                    if (t1 != null) {
                                        itc itcVar2 = t1.data;
                                        str = itcVar2 != null ? i48.i1(itcVar2.data, i48Var.j1(itcVar2.secret, itcVar2.data_hash), t1.data.data_hash) : null;
                                        vtcVar = vtcVar3;
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            if (vtcVar == null) {
                                vtcVar = (vtc) arrayList2.get(0);
                            }
                        }
                        if (z8) {
                            i48Var.W1(vtcVar2, null, null, vtcVar, str, z7, arrayList2 != null ? arrayList2.size() : 0);
                        } else {
                            String str6 = str;
                            vtc vtcVar4 = vtcVar;
                            ytc t12 = i48Var.t1(vtcVar2, false);
                            if (t12 != null && (itcVar = t12.data) != null) {
                                str5 = i48.i1(itcVar.data, i48Var.j1(itcVar.secret, itcVar.data_hash), t12.data.data_hash);
                            }
                            i48Var.W1(vtcVar2, null, str5, vtcVar4, str6, z7, arrayList2 != null ? arrayList2.size() : 0);
                        }
                    }
                    if (b38Var != null) {
                        b38Var.run();
                        break;
                    }
                } else {
                    if (e38Var != null) {
                        String str7 = bvbVar.text;
                        e38Var.b.I1();
                    }
                    i48Var.X1(md6.M0(R.string.AppName, null), bvbVar.text);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ p97(rd7 rd7Var, e eVar, o11 o11Var, boolean[] zArr, w8d w8dVar, String str, boolean z, boolean z2, igb[] igbVarArr) {
        this.e = rd7Var;
        this.f = eVar;
        this.h = o11Var;
        this.n = zArr;
        this.r = w8dVar;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = igbVarArr;
    }

    public /* synthetic */ p97(i48 i48Var, bvb bvbVar, e38 e38Var, boolean z, vtc vtcVar, vtc vtcVar2, boolean z2, ArrayList arrayList, b38 b38Var) {
        this.e = i48Var;
        this.f = bvbVar;
        this.h = e38Var;
        this.b = z;
        this.n = vtcVar;
        this.r = vtcVar2;
        this.d = z2;
        this.c = arrayList;
        this.s = b38Var;
    }

    public /* synthetic */ p97(m7g m7gVar, boolean z, boolean z2, ka7 ka7Var, Activity activity, String str, n57 n57Var, CharacterStyle characterStyle, x76 x76Var, ArrayList arrayList) {
        this.e = m7gVar;
        this.b = z;
        this.d = z2;
        this.f = ka7Var;
        this.c = str;
        this.h = n57Var;
        this.n = characterStyle;
        this.r = x76Var;
        this.s = arrayList;
    }
}
