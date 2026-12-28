// default package

import android.app.Dialog;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e93 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ e93(g16 g16Var, boolean z, mu7 mu7Var, String str) {
        this.a = (byte) 1;
        this.d = g16Var;
        this.b = z;
        this.e = mu7Var;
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
        cnc cncVar;
        rnc rncVar;
        rnc rncVar2;
        rnc rncVar3;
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
                if (!TextUtils.equals(fna.c0, str)) {
                    if (z) {
                        fna.c0 = str;
                        fna.z();
                        fna.a = false;
                        dataSettingsActivity.A0(dataSettingsActivity.n);
                        xt5.z().e(new b93(dataSettingsActivity, b2));
                        alertDialog$Builder.a.M0.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dataSettingsActivity.getParentActivity());
                        String M0 = ki6.M0(2131751524, null);
                        ze zeVar = alertDialog$Builder2.a;
                        zeVar.V = M0;
                        zeVar.X = ki6.M0(2131745401, null);
                        alertDialog$Builder2.j(ki6.M0(2131746309, null), new ew2(dataSettingsActivity, str, alertDialog$Builder, b3));
                        vs8.z(null, 2131753710, alertDialog$Builder2, null);
                        break;
                    }
                }
                break;
            case 1:
                mu7 mu7Var = (mu7) obj;
                String str2 = (String) obj2;
                ((g16) obj3).v();
                if (!z && mu7Var != null) {
                    mu7Var.a(str2);
                    break;
                }
                break;
            case 2:
                final u98 u98Var = (u98) obj3;
                final ArrayList arrayList = (ArrayList) obj2;
                final cnc cncVar2 = (cnc) obj;
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (0; i2 < size2; i2 + 1) {
                        cncVar = (cnc) arrayList.get(i2);
                        i2 = (u98Var.t1(cncVar, false) == null && size2 != 1) ? i2 + 1 : 0;
                        rncVar = cncVar2.type;
                        rnc rncVar4 = rnc.a;
                        rncVar2 = rnc.r;
                        if (rncVar != rncVar2 || rncVar == rncVar4) {
                            if (cncVar == null && arrayList != null && !arrayList.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(u98Var.getParentActivity());
                                alertDialog$Builder3.j(ki6.M0(2131752532, null), null);
                                rncVar3 = cncVar2.type;
                                ze zeVar2 = alertDialog$Builder3.a;
                                if (rncVar3 != rncVar2) {
                                    zeVar2.V = ki6.M0(2131747130, null);
                                } else if (rncVar3 == rncVar4) {
                                    zeVar2.V = ki6.M0(2131747167, null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                size = arrayList.size();
                                for (i = 0; i < size; i++) {
                                    rnc rncVar5 = ((cnc) arrayList.get(i)).type;
                                    if (rncVar5 == rnc.c) {
                                        arrayList2.add(ki6.M0(2131747180, null));
                                    } else if (rncVar5 == rnc.h) {
                                        arrayList2.add(ki6.M0(2131747179, null));
                                    } else if (rncVar5 == rnc.f) {
                                        arrayList2.add(ki6.M0(2131747182, null));
                                    } else if (rncVar5 == rnc.e) {
                                        arrayList2.add(ki6.M0(2131747185, null));
                                    } else if (rncVar5 == rnc.y) {
                                        arrayList2.add(ki6.M0(2131747187, null));
                                    } else if (rncVar5 == rnc.b) {
                                        arrayList2.add(ki6.M0(2131747189, null));
                                    } else if (rncVar5 == rnc.w) {
                                        arrayList2.add(ki6.M0(2131747191, null));
                                    } else if (rncVar5 == rnc.x) {
                                        arrayList2.add(ki6.M0(2131747175, null));
                                    } else if (rncVar5 == rnc.n) {
                                        arrayList2.add(ki6.M0(2131747177, null));
                                    }
                                }
                                alertDialog$Builder3.e((CharSequence[]) arrayList2.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: s88
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i3) {
                                        ArrayList arrayList3 = arrayList;
                                        u98.this.P1(cncVar2, (cnc) arrayList3.get(i3), arrayList3, z);
                                    }
                                });
                                u98Var.showDialog(zeVar2);
                                break;
                            }
                        } else {
                            boolean z2 = rncVar == rnc.s;
                            if ((z2 || rncVar == rnc.d) && u98Var.t1(cncVar2, false) != null) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(u98Var.getParentActivity());
                                alertDialog$Builder4.j(ki6.M0(2131747396, null), new ii((Object) u98Var, (Object) cncVar2, z, (byte) 11));
                                alertDialog$Builder4.g(ki6.M0(2131752532, null), null);
                                String M02 = ki6.M0(R.string.AppName, null);
                                ze zeVar3 = alertDialog$Builder4.a;
                                zeVar3.V = M02;
                                zeVar3.X = ki6.M0(z2 ? 2131747150 : 2131747153, null);
                                u98Var.showDialog(zeVar3);
                                break;
                            }
                        }
                        u98Var.P1(cncVar2, cncVar, arrayList, z);
                        break;
                    }
                }
                cncVar = null;
                rncVar = cncVar2.type;
                rnc rncVar42 = rnc.a;
                rncVar2 = rnc.r;
                if (rncVar != rncVar2) {
                }
                if (cncVar == null) {
                    AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(u98Var.getParentActivity());
                    alertDialog$Builder32.j(ki6.M0(2131752532, null), null);
                    rncVar3 = cncVar2.type;
                    ze zeVar22 = alertDialog$Builder32.a;
                    if (rncVar3 != rncVar2) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    size = arrayList.size();
                    while (i < size) {
                    }
                    alertDialog$Builder32.e((CharSequence[]) arrayList22.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: s88
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ArrayList arrayList3 = arrayList;
                            u98.this.P1(cncVar2, (cnc) arrayList3.get(i3), arrayList3, z);
                        }
                    });
                    u98Var.showDialog(zeVar22);
                }
                u98Var.P1(cncVar2, cncVar, arrayList, z);
                break;
            case 3:
                ((m) obj3).B0((n41) obj2, z, (TLRPC.Message) obj);
                break;
            case 4:
                ((m) obj3).z0((n41) obj2, z, (TLRPC.Message[]) obj);
                break;
            case 5:
                we8 we8Var = (we8) obj3;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(storyItem);
                bf8 bf8Var = we8Var.x;
                deb S1 = gj7.w1(bf8Var.g2).S1();
                long j = bf8Var.f1;
                boolean z3 = this.b;
                S1.r0(j, arrayList3, z3, new xw1(we8Var, storyItem, z3, (x73) obj));
                we8 we8Var2 = bf8Var.X0;
                if (we8Var2 != null) {
                    we8Var2.a();
                    break;
                }
                break;
            case 6:
                lt8 lt8Var = (lt8) obj3;
                e eVar = (e) obj2;
                gu8 gu8Var = (gu8) obj;
                if (eVar instanceof yv1) {
                    yv1 yv1Var = (yv1) eVar;
                    yv1Var.T5(true);
                    w51 w51Var = yv1Var.c2;
                    if (w51Var != null) {
                        w51Var.V(true);
                    }
                }
                e R = LaunchActivity.R();
                int i3 = 0;
                while (i3 < 2) {
                    e eVar2 = i3 == 0 ? eVar : R;
                    if (eVar2 != null && eVar2.getLastStoryViewer() != null) {
                        qkb lastStoryViewer = eVar2.getLastStoryViewer();
                        Dialog dialog = lastStoryViewer.y0;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        zh0 zh0Var = lastStoryViewer.z0;
                        if (zh0Var != null) {
                            zh0Var.dismiss();
                        }
                        bf8 x = lastStoryViewer.x();
                        if (x != null) {
                            vc9 vc9Var = x.J1;
                            if (vc9Var != null && vc9Var.getReactionsWindow() != null) {
                                x.J1.getReactionsWindow().d();
                            }
                            be8 be8Var = x.D2;
                            if (be8Var != null) {
                                be8Var.dismiss();
                            }
                            x.A0();
                        }
                    }
                    if (eVar2 != null && eVar2.getVisibleDialog() != null) {
                        eVar2.getVisibleDialog().dismiss();
                    }
                    i3++;
                }
                if (z || lt8Var.y1) {
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, PremiumPreviewFragment.x0(gu8Var.a));
                    if (eVar instanceof ple) {
                        ai0 ai0Var = new ai0();
                        ai0Var.a = true;
                        eVar.showAsSheet(premiumPreviewFragment, ai0Var);
                    } else if (eVar != null) {
                        eVar.presentFragment(premiumPreviewFragment);
                    } else {
                        e T = LaunchActivity.T();
                        if (T != null) {
                            T.presentFragment(premiumPreviewFragment);
                        }
                    }
                } else {
                    PremiumPreviewFragment.w0(eVar, lt8Var.C1, PremiumPreviewFragment.x0(gu8Var.a), null);
                }
                lt8Var.dismiss();
                break;
            default:
                gab gabVar = (gab) obj3;
                wie wieVar = (wie) obj;
                if (((qzc) obj2).premium) {
                    if (gabVar.l1) {
                        gabVar.dismiss();
                        pl3 pl3Var = gabVar.n1;
                        if (pl3Var != null) {
                            pl3Var.a(false);
                            break;
                        }
                    } else {
                        deb S12 = gj7.w1(gabVar.a).S1();
                        wrc wrcVar = S12.B;
                        if (wrcVar == null || ConnectionsManager.getInstance(gabVar.a).getCurrentTime() > wrcVar.cooldown_until_date) {
                            z9e z9eVar = new z9e();
                            z9eVar.future = true;
                            z9eVar.past = true;
                            wrc wrcVar2 = new wrc();
                            wrcVar2.flags |= 3;
                            int currentTime = ConnectionsManager.getInstance(gabVar.a).getCurrentTime();
                            nu2 nu2Var = gj7.w1(gabVar.a).r4.u3;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            wrcVar2.cooldown_until_date = currentTime + ((int) nu2Var.g(timeUnit));
                            wrcVar2.active_until_date = ConnectionsManager.getInstance(gabVar.a).getCurrentTime() + ((int) gj7.w1(gabVar.a).r4.t3.g(timeUnit));
                            S12.h0(wrcVar2);
                            ConnectionsManager.getInstance(gabVar.a).sendRequest(z9eVar, new ag1((byte) 10));
                            try {
                                gabVar.b.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            gabVar.dismiss();
                            if (!z) {
                                gab.z0();
                            }
                            pl3 pl3Var2 = gabVar.n1;
                            if (pl3Var2 != null) {
                                pl3Var2.a(true);
                                break;
                            }
                        } else if (gabVar.l1) {
                            gabVar.dismiss();
                            pl3 pl3Var3 = gabVar.n1;
                            if (pl3Var3 != null) {
                                pl3Var3.a(false);
                                break;
                            }
                        } else {
                            new u41(gabVar.c, wieVar).t(nm.X2(ki6.M0(2131744337, null)), null).k(true);
                            break;
                        }
                    }
                } else {
                    gabVar.dismiss();
                    e R2 = LaunchActivity.R();
                    if (R2 != null) {
                        R2.showDialog(new lt8(R2, 14, false));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ e93(u98 u98Var, cnc cncVar, ArrayList arrayList, boolean z) {
        this.a = (byte) 2;
        this.d = u98Var;
        this.c = arrayList;
        this.e = cncVar;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ e93(gab gabVar, qzc qzcVar, int i, wie wieVar) {
        this.a = (byte) 7;
        this.d = gabVar;
        this.c = qzcVar;
        this.b = i;
        this.e = wieVar;
    }

    public /* synthetic */ e93(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
