// default package

import android.app.Dialog;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class q73 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ q73(wx5 wx5Var, boolean z, lr7 lr7Var, String str) {
        this.a = (byte) 1;
        this.d = wx5Var;
        this.b = z;
        this.e = lr7Var;
        this.c = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0298  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        duc ducVar;
        suc sucVar;
        suc sucVar2;
        suc sucVar3;
        int size;
        int i;
        int i2;
        byte b = this.a;
        byte b2 = 2;
        final boolean z = this.b;
        Object obj = this.e;
        Object obj2 = this.c;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                String str = (String) obj2;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) obj;
                dataSettingsActivity.getClass();
                if (!TextUtils.equals(oia.c0, str)) {
                    if (z) {
                        oia.c0 = str;
                        oia.z();
                        oia.a = false;
                        dataSettingsActivity.z0(dataSettingsActivity.n);
                        sq5.z().e(new n73(dataSettingsActivity, b2));
                        alertDialog$Builder.a.M0.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dataSettingsActivity.getParentActivity());
                        String M0 = rf6.M0(2131751524, null);
                        bf bfVar = alertDialog$Builder2.a;
                        bfVar.V = M0;
                        bfVar.X = rf6.M0(2131745368, null);
                        alertDialog$Builder2.j(rf6.M0(2131746276, null), new qu2(dataSettingsActivity, str, alertDialog$Builder, (byte) 3));
                        qp8.z(null, 2131753710, alertDialog$Builder2, null);
                        break;
                    }
                }
                break;
            case 1:
                lr7 lr7Var = (lr7) obj;
                String str2 = (String) obj2;
                ((wx5) obj3).v();
                if (!z && lr7Var != null) {
                    lr7Var.a(str2);
                    break;
                }
                break;
            case 2:
                final x68 x68Var = (x68) obj3;
                final ArrayList arrayList = (ArrayList) obj2;
                final duc ducVar2 = (duc) obj;
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (0; i2 < size2; i2 + 1) {
                        ducVar = (duc) arrayList.get(i2);
                        i2 = (x68Var.t1(ducVar, false) == null && size2 != 1) ? i2 + 1 : 0;
                        sucVar = ducVar2.type;
                        suc sucVar4 = suc.a;
                        sucVar2 = suc.r;
                        if (sucVar != sucVar2 || sucVar == sucVar4) {
                            if (ducVar == null && arrayList != null && !arrayList.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(x68Var.getParentActivity());
                                alertDialog$Builder3.j(rf6.M0(2131752532, null), null);
                                sucVar3 = ducVar2.type;
                                bf bfVar2 = alertDialog$Builder3.a;
                                if (sucVar3 != sucVar2) {
                                    bfVar2.V = rf6.M0(2131747097, null);
                                } else if (sucVar3 == sucVar4) {
                                    bfVar2.V = rf6.M0(2131747134, null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                size = arrayList.size();
                                for (i = 0; i < size; i++) {
                                    suc sucVar5 = ((duc) arrayList.get(i)).type;
                                    if (sucVar5 == suc.c) {
                                        arrayList2.add(rf6.M0(2131747147, null));
                                    } else if (sucVar5 == suc.h) {
                                        arrayList2.add(rf6.M0(2131747146, null));
                                    } else if (sucVar5 == suc.f) {
                                        arrayList2.add(rf6.M0(2131747149, null));
                                    } else if (sucVar5 == suc.e) {
                                        arrayList2.add(rf6.M0(2131747152, null));
                                    } else if (sucVar5 == suc.y) {
                                        arrayList2.add(rf6.M0(2131747154, null));
                                    } else if (sucVar5 == suc.b) {
                                        arrayList2.add(rf6.M0(2131747156, null));
                                    } else if (sucVar5 == suc.w) {
                                        arrayList2.add(rf6.M0(2131747158, null));
                                    } else if (sucVar5 == suc.x) {
                                        arrayList2.add(rf6.M0(2131747142, null));
                                    } else if (sucVar5 == suc.n) {
                                        arrayList2.add(rf6.M0(2131747144, null));
                                    }
                                }
                                alertDialog$Builder3.e((CharSequence[]) arrayList2.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: x58
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i3) {
                                        ArrayList arrayList3 = arrayList;
                                        x68.this.P1(ducVar2, (duc) arrayList3.get(i3), arrayList3, z);
                                    }
                                });
                                x68Var.showDialog(bfVar2);
                                break;
                            }
                        } else {
                            boolean z2 = sucVar == suc.s;
                            if ((z2 || sucVar == suc.d) && x68Var.t1(ducVar2, false) != null) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(x68Var.getParentActivity());
                                alertDialog$Builder4.j(rf6.M0(2131747363, null), new li((Object) x68Var, (Object) ducVar2, z, (byte) 11));
                                alertDialog$Builder4.g(rf6.M0(2131752532, null), null);
                                String M02 = rf6.M0(R.string.AppName, null);
                                bf bfVar3 = alertDialog$Builder4.a;
                                bfVar3.V = M02;
                                bfVar3.X = rf6.M0(z2 ? 2131747117 : 2131747120, null);
                                x68Var.showDialog(bfVar3);
                                break;
                            }
                        }
                        x68Var.P1(ducVar2, ducVar, arrayList, z);
                        break;
                    }
                }
                ducVar = null;
                sucVar = ducVar2.type;
                suc sucVar42 = suc.a;
                sucVar2 = suc.r;
                if (sucVar != sucVar2) {
                }
                if (ducVar == null) {
                    AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(x68Var.getParentActivity());
                    alertDialog$Builder32.j(rf6.M0(2131752532, null), null);
                    sucVar3 = ducVar2.type;
                    bf bfVar22 = alertDialog$Builder32.a;
                    if (sucVar3 != sucVar2) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    size = arrayList.size();
                    while (i < size) {
                    }
                    alertDialog$Builder32.e((CharSequence[]) arrayList22.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: x58
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ArrayList arrayList3 = arrayList;
                            x68.this.P1(ducVar2, (duc) arrayList3.get(i3), arrayList3, z);
                        }
                    });
                    x68Var.showDialog(bfVar22);
                }
                x68Var.P1(ducVar2, ducVar, arrayList, z);
                break;
            case 3:
                ((m) obj3).A0((c41) obj2, z, (fac) obj);
                break;
            case 4:
                ((m) obj3).y0((c41) obj2, z, (fac[]) obj);
                break;
            case 5:
                sb8 sb8Var = (sb8) obj3;
                e0d e0dVar = (e0d) obj2;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(e0dVar);
                xb8 xb8Var = sb8Var.x;
                t8b S1 = gg7.w1(xb8Var.g2).S1();
                long j = xb8Var.f1;
                boolean z3 = this.b;
                S1.r0(j, arrayList3, z3, new vv1(sb8Var, e0dVar, z3, (j63) obj));
                sb8 sb8Var2 = xb8Var.X0;
                if (sb8Var2 != null) {
                    sb8Var2.a();
                    break;
                }
                break;
            case 6:
                gq8 gq8Var = (gq8) obj3;
                e eVar = (e) obj2;
                ar8 ar8Var = (ar8) obj;
                if (eVar instanceof wu1) {
                    wu1 wu1Var = (wu1) eVar;
                    wu1Var.T5(true);
                    l51 l51Var = wu1Var.c2;
                    if (l51Var != null) {
                        l51Var.V(true);
                    }
                }
                e R = LaunchActivity.R();
                int i3 = 0;
                while (i3 < 2) {
                    e eVar2 = i3 == 0 ? eVar : R;
                    if (eVar2 != null && eVar2.getLastStoryViewer() != null) {
                        efb lastStoryViewer = eVar2.getLastStoryViewer();
                        Dialog dialog = lastStoryViewer.y0;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        th0 th0Var = lastStoryViewer.z0;
                        if (th0Var != null) {
                            th0Var.dismiss();
                        }
                        xb8 x = lastStoryViewer.x();
                        if (x != null) {
                            c99 c99Var = x.J1;
                            if (c99Var != null && c99Var.getReactionsWindow() != null) {
                                x.J1.getReactionsWindow().d();
                            }
                            v vVar = x.D2;
                            if (vVar != null) {
                                vVar.dismiss();
                            }
                            x.A0();
                        }
                    }
                    if (eVar2 != null && eVar2.getVisibleDialog() != null) {
                        eVar2.getVisibleDialog().dismiss();
                    }
                    i3++;
                }
                if (z || gq8Var.y1) {
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, PremiumPreviewFragment.w0(ar8Var.a));
                    if (eVar instanceof kxe) {
                        uh0 uh0Var = new uh0();
                        uh0Var.a = true;
                        eVar.showAsSheet(premiumPreviewFragment, uh0Var);
                    } else if (eVar != null) {
                        eVar.presentFragment(premiumPreviewFragment);
                    } else {
                        e T = LaunchActivity.T();
                        if (T != null) {
                            T.presentFragment(premiumPreviewFragment);
                        }
                    }
                } else {
                    PremiumPreviewFragment.v0(eVar, gq8Var.C1, PremiumPreviewFragment.w0(ar8Var.a), null);
                }
                gq8Var.dismiss();
                break;
            default:
                z4b z4bVar = (z4b) obj3;
                wue wueVar = (wue) obj;
                if (((s8d) obj2).premium) {
                    if (z4bVar.l1) {
                        z4bVar.dismiss();
                        ak3 ak3Var = z4bVar.n1;
                        if (ak3Var != null) {
                            ak3Var.a(false);
                            break;
                        }
                    } else {
                        t8b S12 = gg7.w1(z4bVar.a).S1();
                        b0d b0dVar = S12.B;
                        if (b0dVar == null || ConnectionsManager.getInstance(z4bVar.a).getCurrentTime() > b0dVar.cooldown_until_date) {
                            xle xleVar = new xle();
                            xleVar.future = true;
                            xleVar.past = true;
                            b0d b0dVar2 = new b0d();
                            b0dVar2.flags |= 3;
                            int currentTime = ConnectionsManager.getInstance(z4bVar.a).getCurrentTime();
                            ys2 ys2Var = gg7.w1(z4bVar.a).r4.w3;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            b0dVar2.cooldown_until_date = currentTime + ((int) ys2Var.g(timeUnit));
                            b0dVar2.active_until_date = ConnectionsManager.getInstance(z4bVar.a).getCurrentTime() + ((int) gg7.w1(z4bVar.a).r4.v3.g(timeUnit));
                            S12.h0(b0dVar2);
                            ConnectionsManager.getInstance(z4bVar.a).sendRequest(xleVar, new mf1((byte) 10));
                            try {
                                z4bVar.b.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            z4bVar.dismiss();
                            if (!z) {
                                z4b.y0();
                            }
                            ak3 ak3Var2 = z4bVar.n1;
                            if (ak3Var2 != null) {
                                ak3Var2.a(true);
                                break;
                            }
                        } else if (z4bVar.l1) {
                            z4bVar.dismiss();
                            ak3 ak3Var3 = z4bVar.n1;
                            if (ak3Var3 != null) {
                                ak3Var3.a(false);
                                break;
                            }
                        } else {
                            new j41(z4bVar.c, wueVar).t(pm.X2(rf6.M0(2131744302, null)), null).k(true);
                            break;
                        }
                    }
                } else {
                    z4bVar.dismiss();
                    e R2 = LaunchActivity.R();
                    if (R2 != null) {
                        R2.showDialog(new gq8(R2, 14, false));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ q73(x68 x68Var, duc ducVar, ArrayList arrayList, boolean z) {
        this.a = (byte) 2;
        this.d = x68Var;
        this.c = arrayList;
        this.e = ducVar;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q73(z4b z4bVar, s8d s8dVar, int i, wue wueVar) {
        this.a = (byte) 7;
        this.d = z4bVar;
        this.c = s8dVar;
        this.b = i;
        this.e = wueVar;
    }

    public /* synthetic */ q73(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
