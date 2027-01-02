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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m63 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ m63(uv5 uv5Var, boolean z, yo7 yo7Var, String str) {
        this.a = (byte) 1;
        this.d = uv5Var;
        this.b = z;
        this.e = yo7Var;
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
        vtc vtcVar;
        kuc kucVar;
        kuc kucVar2;
        kuc kucVar3;
        int size;
        int i;
        int i2;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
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
                if (!TextUtils.equals(yda.c0, str)) {
                    if (z) {
                        yda.c0 = str;
                        yda.z();
                        yda.a = false;
                        dataSettingsActivity.A0(dataSettingsActivity.n);
                        uo5.z().e(new j63(dataSettingsActivity, b2));
                        alertDialog$Builder.a.M0.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dataSettingsActivity.getParentActivity());
                        String M0 = md6.M0(2131751524, null);
                        bf bfVar = alertDialog$Builder2.a;
                        bfVar.V = M0;
                        bfVar.X = md6.M0(2131745368, null);
                        alertDialog$Builder2.j(md6.M0(2131746276, null), new st2(dataSettingsActivity, str, alertDialog$Builder, b3));
                        qm8.z(null, 2131753710, alertDialog$Builder2, null);
                        break;
                    }
                }
                break;
            case 1:
                yo7 yo7Var = (yo7) obj;
                String str2 = (String) obj2;
                ((uv5) obj3).v();
                if (!z && yo7Var != null) {
                    yo7Var.a(str2);
                    break;
                }
                break;
            case 2:
                final i48 i48Var = (i48) obj3;
                final ArrayList arrayList = (ArrayList) obj2;
                final vtc vtcVar2 = (vtc) obj;
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (0; i2 < size2; i2 + 1) {
                        vtcVar = (vtc) arrayList.get(i2);
                        i2 = (i48Var.t1(vtcVar, false) == null && size2 != 1) ? i2 + 1 : 0;
                        kucVar = vtcVar2.type;
                        kuc kucVar4 = kuc.a;
                        kucVar2 = kuc.r;
                        if (kucVar != kucVar2 || kucVar == kucVar4) {
                            if (vtcVar == null && arrayList != null && !arrayList.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(i48Var.getParentActivity());
                                alertDialog$Builder3.j(md6.M0(2131752532, null), null);
                                kucVar3 = vtcVar2.type;
                                bf bfVar2 = alertDialog$Builder3.a;
                                if (kucVar3 != kucVar2) {
                                    bfVar2.V = md6.M0(2131747097, null);
                                } else if (kucVar3 == kucVar4) {
                                    bfVar2.V = md6.M0(2131747134, null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                size = arrayList.size();
                                for (i = 0; i < size; i++) {
                                    kuc kucVar5 = ((vtc) arrayList.get(i)).type;
                                    if (kucVar5 == kuc.c) {
                                        arrayList2.add(md6.M0(2131747147, null));
                                    } else if (kucVar5 == kuc.h) {
                                        arrayList2.add(md6.M0(2131747146, null));
                                    } else if (kucVar5 == kuc.f) {
                                        arrayList2.add(md6.M0(2131747149, null));
                                    } else if (kucVar5 == kuc.e) {
                                        arrayList2.add(md6.M0(2131747152, null));
                                    } else if (kucVar5 == kuc.y) {
                                        arrayList2.add(md6.M0(2131747154, null));
                                    } else if (kucVar5 == kuc.b) {
                                        arrayList2.add(md6.M0(2131747156, null));
                                    } else if (kucVar5 == kuc.w) {
                                        arrayList2.add(md6.M0(2131747158, null));
                                    } else if (kucVar5 == kuc.x) {
                                        arrayList2.add(md6.M0(2131747142, null));
                                    } else if (kucVar5 == kuc.n) {
                                        arrayList2.add(md6.M0(2131747144, null));
                                    }
                                }
                                alertDialog$Builder3.e((CharSequence[]) arrayList2.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: h38
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i3) {
                                        ArrayList arrayList3 = arrayList;
                                        i48.this.P1(vtcVar2, (vtc) arrayList3.get(i3), arrayList3, z);
                                    }
                                });
                                i48Var.showDialog(bfVar2);
                                break;
                            }
                        } else {
                            boolean z2 = kucVar == kuc.s;
                            if ((z2 || kucVar == kuc.d) && i48Var.t1(vtcVar2, false) != null) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(i48Var.getParentActivity());
                                alertDialog$Builder4.j(md6.M0(2131747363, null), new mi((Object) i48Var, (Object) vtcVar2, z, (byte) 11));
                                alertDialog$Builder4.g(md6.M0(2131752532, null), null);
                                String M02 = md6.M0(R.string.AppName, null);
                                bf bfVar3 = alertDialog$Builder4.a;
                                bfVar3.V = M02;
                                bfVar3.X = md6.M0(z2 ? 2131747117 : 2131747120, null);
                                i48Var.showDialog(bfVar3);
                                break;
                            }
                        }
                        i48Var.P1(vtcVar2, vtcVar, arrayList, z);
                        break;
                    }
                }
                vtcVar = null;
                kucVar = vtcVar2.type;
                kuc kucVar42 = kuc.a;
                kucVar2 = kuc.r;
                if (kucVar != kucVar2) {
                }
                if (vtcVar == null) {
                    AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(i48Var.getParentActivity());
                    alertDialog$Builder32.j(md6.M0(2131752532, null), null);
                    kucVar3 = vtcVar2.type;
                    bf bfVar22 = alertDialog$Builder32.a;
                    if (kucVar3 != kucVar2) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    size = arrayList.size();
                    while (i < size) {
                    }
                    alertDialog$Builder32.e((CharSequence[]) arrayList22.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: h38
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ArrayList arrayList3 = arrayList;
                            i48.this.P1(vtcVar2, (vtc) arrayList3.get(i3), arrayList3, z);
                        }
                    });
                    i48Var.showDialog(bfVar22);
                }
                i48Var.P1(vtcVar2, vtcVar, arrayList, z);
                break;
            case 3:
                ((m) obj3).B0((w31) obj2, z, (a9c) obj);
                break;
            case 4:
                ((m) obj3).z0((w31) obj2, z, (a9c[]) obj);
                break;
            case 5:
                a98 a98Var = (a98) obj3;
                i0d i0dVar = (i0d) obj2;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(i0dVar);
                f98 f98Var = a98Var.x;
                o3b S1 = rd7.w1(f98Var.g2).S1();
                long j = f98Var.f1;
                boolean z3 = this.b;
                S1.r0(j, arrayList3, z3, new jv1(a98Var, i0dVar, z3, (e53) obj));
                a98 a98Var2 = f98Var.X0;
                if (a98Var2 != null) {
                    a98Var2.a();
                    break;
                }
                break;
            case 6:
                gn8 gn8Var = (gn8) obj3;
                e eVar = (e) obj2;
                zn8 zn8Var = (zn8) obj;
                if (eVar instanceof ku1) {
                    ku1 ku1Var = (ku1) eVar;
                    ku1Var.T5(true);
                    f51 f51Var = ku1Var.c2;
                    if (f51Var != null) {
                        f51Var.V(true);
                    }
                }
                e R = LaunchActivity.R();
                int i3 = 0;
                while (i3 < 2) {
                    e eVar2 = i3 == 0 ? eVar : R;
                    if (eVar2 != null && eVar2.getLastStoryViewer() != null) {
                        v9b lastStoryViewer = eVar2.getLastStoryViewer();
                        Dialog dialog = lastStoryViewer.y0;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        sh0 sh0Var = lastStoryViewer.z0;
                        if (sh0Var != null) {
                            sh0Var.dismiss();
                        }
                        f98 x = lastStoryViewer.x();
                        if (x != null) {
                            o59 o59Var = x.J1;
                            if (o59Var != null && o59Var.getReactionsWindow() != null) {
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
                if (z || gn8Var.y1) {
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, PremiumPreviewFragment.x0(zn8Var.a));
                    if (eVar instanceof oxe) {
                        th0 th0Var = new th0();
                        th0Var.a = true;
                        eVar.showAsSheet(premiumPreviewFragment, th0Var);
                    } else if (eVar != null) {
                        eVar.presentFragment(premiumPreviewFragment);
                    } else {
                        e T = LaunchActivity.T();
                        if (T != null) {
                            T.presentFragment(premiumPreviewFragment);
                        }
                    }
                } else {
                    PremiumPreviewFragment.w0(eVar, gn8Var.C1, PremiumPreviewFragment.x0(zn8Var.a), null);
                }
                gn8Var.dismiss();
                break;
            default:
                zza zzaVar = (zza) obj3;
                ave aveVar = (ave) obj;
                if (((w8d) obj2).premium) {
                    if (zzaVar.l1) {
                        zzaVar.dismiss();
                        wi3 wi3Var = zzaVar.n1;
                        if (wi3Var != null) {
                            wi3Var.a(false);
                            break;
                        }
                    } else {
                        o3b S12 = rd7.w1(zzaVar.a).S1();
                        f0d f0dVar = S12.B;
                        if (f0dVar == null || ConnectionsManager.getInstance(zzaVar.a).getCurrentTime() > f0dVar.cooldown_until_date) {
                            fme fmeVar = new fme();
                            fmeVar.future = true;
                            fmeVar.past = true;
                            f0d f0dVar2 = new f0d();
                            f0dVar2.flags |= 3;
                            int currentTime = ConnectionsManager.getInstance(zzaVar.a).getCurrentTime();
                            cs2 cs2Var = rd7.w1(zzaVar.a).r4.w3;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            f0dVar2.cooldown_until_date = currentTime + ((int) cs2Var.g(timeUnit));
                            f0dVar2.active_until_date = ConnectionsManager.getInstance(zzaVar.a).getCurrentTime() + ((int) rd7.w1(zzaVar.a).r4.v3.g(timeUnit));
                            S12.h0(f0dVar2);
                            ConnectionsManager.getInstance(zzaVar.a).sendRequest(fmeVar, new gf1((byte) 10));
                            try {
                                zzaVar.b.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            zzaVar.dismiss();
                            if (!z) {
                                zza.z0();
                            }
                            wi3 wi3Var2 = zzaVar.n1;
                            if (wi3Var2 != null) {
                                wi3Var2.a(true);
                                break;
                            }
                        } else if (zzaVar.l1) {
                            zzaVar.dismiss();
                            wi3 wi3Var3 = zzaVar.n1;
                            if (wi3Var3 != null) {
                                wi3Var3.a(false);
                                break;
                            }
                        } else {
                            new d41(zzaVar.c, aveVar).t(pm.X2(md6.M0(2131744289, null)), null).k(true);
                            break;
                        }
                    }
                } else {
                    zzaVar.dismiss();
                    e R2 = LaunchActivity.R();
                    if (R2 != null) {
                        R2.showDialog(new gn8(R2, 14, false));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ m63(i48 i48Var, vtc vtcVar, ArrayList arrayList, boolean z) {
        this.a = (byte) 2;
        this.d = i48Var;
        this.c = arrayList;
        this.e = vtcVar;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m63(zza zzaVar, w8d w8dVar, int i, ave aveVar) {
        this.a = (byte) 7;
        this.d = zzaVar;
        this.c = w8dVar;
        this.b = i;
        this.e = aveVar;
    }

    public /* synthetic */ m63(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
