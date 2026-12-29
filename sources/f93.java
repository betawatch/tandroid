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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class f93 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ f93(h16 h16Var, boolean z, uv7 uv7Var, String str) {
        this.a = (byte) 1;
        this.d = h16Var;
        this.b = z;
        this.e = uv7Var;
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
        upc upcVar;
        jqc jqcVar;
        jqc jqcVar2;
        jqc jqcVar3;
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
                if (!TextUtils.equals(apa.c0, str)) {
                    if (z) {
                        apa.c0 = str;
                        apa.z();
                        apa.a = false;
                        dataSettingsActivity.A0(dataSettingsActivity.n);
                        zt5.z().e(new c93(dataSettingsActivity, b2));
                        alertDialog$Builder.a.M0.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dataSettingsActivity.getParentActivity());
                        String M0 = fj6.M0(2131751524, null);
                        ze zeVar = alertDialog$Builder2.a;
                        zeVar.V = M0;
                        zeVar.X = fj6.M0(2131745368, null);
                        alertDialog$Builder2.j(fj6.M0(2131746276, null), new fw2(dataSettingsActivity, str, alertDialog$Builder, (byte) 3));
                        nu8.z(null, 2131753710, alertDialog$Builder2, null);
                        break;
                    }
                }
                break;
            case 1:
                uv7 uv7Var = (uv7) obj;
                String str2 = (String) obj2;
                ((h16) obj3).v();
                if (!z && uv7Var != null) {
                    uv7Var.a(str2);
                    break;
                }
                break;
            case 2:
                final mb8 mb8Var = (mb8) obj3;
                final ArrayList arrayList = (ArrayList) obj2;
                final upc upcVar2 = (upc) obj;
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (0; i2 < size2; i2 + 1) {
                        upcVar = (upc) arrayList.get(i2);
                        i2 = (mb8Var.t1(upcVar, false) == null && size2 != 1) ? i2 + 1 : 0;
                        jqcVar = upcVar2.type;
                        jqc jqcVar4 = jqc.a;
                        jqcVar2 = jqc.r;
                        if (jqcVar != jqcVar2 || jqcVar == jqcVar4) {
                            if (upcVar == null && arrayList != null && !arrayList.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(mb8Var.getParentActivity());
                                alertDialog$Builder3.j(fj6.M0(2131752532, null), null);
                                jqcVar3 = upcVar2.type;
                                ze zeVar2 = alertDialog$Builder3.a;
                                if (jqcVar3 != jqcVar2) {
                                    zeVar2.V = fj6.M0(2131747097, null);
                                } else if (jqcVar3 == jqcVar4) {
                                    zeVar2.V = fj6.M0(2131747134, null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                size = arrayList.size();
                                for (i = 0; i < size; i++) {
                                    jqc jqcVar5 = ((upc) arrayList.get(i)).type;
                                    if (jqcVar5 == jqc.c) {
                                        arrayList2.add(fj6.M0(2131747147, null));
                                    } else if (jqcVar5 == jqc.h) {
                                        arrayList2.add(fj6.M0(2131747146, null));
                                    } else if (jqcVar5 == jqc.f) {
                                        arrayList2.add(fj6.M0(2131747149, null));
                                    } else if (jqcVar5 == jqc.e) {
                                        arrayList2.add(fj6.M0(2131747152, null));
                                    } else if (jqcVar5 == jqc.y) {
                                        arrayList2.add(fj6.M0(2131747154, null));
                                    } else if (jqcVar5 == jqc.b) {
                                        arrayList2.add(fj6.M0(2131747156, null));
                                    } else if (jqcVar5 == jqc.w) {
                                        arrayList2.add(fj6.M0(2131747158, null));
                                    } else if (jqcVar5 == jqc.x) {
                                        arrayList2.add(fj6.M0(2131747142, null));
                                    } else if (jqcVar5 == jqc.n) {
                                        arrayList2.add(fj6.M0(2131747144, null));
                                    }
                                }
                                alertDialog$Builder3.e((CharSequence[]) arrayList2.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: ka8
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i3) {
                                        ArrayList arrayList3 = arrayList;
                                        mb8.this.P1(upcVar2, (upc) arrayList3.get(i3), arrayList3, z);
                                    }
                                });
                                mb8Var.showDialog(zeVar2);
                                break;
                            }
                        } else {
                            boolean z2 = jqcVar == jqc.s;
                            if ((z2 || jqcVar == jqc.d) && mb8Var.t1(upcVar2, false) != null) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(mb8Var.getParentActivity());
                                alertDialog$Builder4.j(fj6.M0(2131747363, null), new ii((Object) mb8Var, (Object) upcVar2, z, (byte) 11));
                                alertDialog$Builder4.g(fj6.M0(2131752532, null), null);
                                String M02 = fj6.M0(R.string.AppName, null);
                                ze zeVar3 = alertDialog$Builder4.a;
                                zeVar3.V = M02;
                                zeVar3.X = fj6.M0(z2 ? 2131747117 : 2131747120, null);
                                mb8Var.showDialog(zeVar3);
                                break;
                            }
                        }
                        mb8Var.P1(upcVar2, upcVar, arrayList, z);
                        break;
                    }
                }
                upcVar = null;
                jqcVar = upcVar2.type;
                jqc jqcVar42 = jqc.a;
                jqcVar2 = jqc.r;
                if (jqcVar != jqcVar2) {
                }
                if (upcVar == null) {
                    AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(mb8Var.getParentActivity());
                    alertDialog$Builder32.j(fj6.M0(2131752532, null), null);
                    jqcVar3 = upcVar2.type;
                    ze zeVar22 = alertDialog$Builder32.a;
                    if (jqcVar3 != jqcVar2) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    size = arrayList.size();
                    while (i < size) {
                    }
                    alertDialog$Builder32.e((CharSequence[]) arrayList22.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: ka8
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ArrayList arrayList3 = arrayList;
                            mb8.this.P1(upcVar2, (upc) arrayList3.get(i3), arrayList3, z);
                        }
                    });
                    mb8Var.showDialog(zeVar22);
                }
                mb8Var.P1(upcVar2, upcVar, arrayList, z);
                break;
            case 3:
                ((m) obj3).B0((o41) obj2, z, (TLRPC.Message) obj);
                break;
            case 4:
                ((m) obj3).z0((o41) obj2, z, (TLRPC.Message[]) obj);
                break;
            case 5:
                og8 og8Var = (og8) obj3;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(storyItem);
                tg8 tg8Var = og8Var.x;
                xfb S1 = mk7.w1(tg8Var.g2).S1();
                long j = tg8Var.f1;
                boolean z3 = this.b;
                S1.r0(j, arrayList3, z3, new xw1(og8Var, storyItem, z3, (y73) obj));
                og8 og8Var2 = tg8Var.X0;
                if (og8Var2 != null) {
                    og8Var2.a();
                    break;
                }
                break;
            case 6:
                dv8 dv8Var = (dv8) obj3;
                e eVar = (e) obj2;
                zv8 zv8Var = (zv8) obj;
                if (eVar instanceof yv1) {
                    yv1 yv1Var = (yv1) eVar;
                    yv1Var.T5(true);
                    x51 x51Var = yv1Var.c2;
                    if (x51Var != null) {
                        x51Var.W(true);
                    }
                }
                e R = LaunchActivity.R();
                int i3 = 0;
                while (i3 < 2) {
                    e eVar2 = i3 == 0 ? eVar : R;
                    if (eVar2 != null && eVar2.getLastStoryViewer() != null) {
                        lmb lastStoryViewer = eVar2.getLastStoryViewer();
                        Dialog dialog = lastStoryViewer.y0;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        zh0 zh0Var = lastStoryViewer.z0;
                        if (zh0Var != null) {
                            zh0Var.dismiss();
                        }
                        tg8 x = lastStoryViewer.x();
                        if (x != null) {
                            ne9 ne9Var = x.J1;
                            if (ne9Var != null && ne9Var.getReactionsWindow() != null) {
                                x.J1.getReactionsWindow().d();
                            }
                            tf8 tf8Var = x.D2;
                            if (tf8Var != null) {
                                tf8Var.dismiss();
                            }
                            x.A0();
                        }
                    }
                    if (eVar2 != null && eVar2.getVisibleDialog() != null) {
                        eVar2.getVisibleDialog().dismiss();
                    }
                    i3++;
                }
                if (z || dv8Var.y1) {
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, PremiumPreviewFragment.x0(zv8Var.a));
                    if (eVar instanceof ooe) {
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
                    PremiumPreviewFragment.w0(eVar, dv8Var.C1, PremiumPreviewFragment.x0(zv8Var.a), null);
                }
                dv8Var.dismiss();
                break;
            default:
                zbb zbbVar = (zbb) obj3;
                ule uleVar = (ule) obj;
                if (((k2d) obj2).premium) {
                    if (zbbVar.l1) {
                        zbbVar.dismiss();
                        ql3 ql3Var = zbbVar.n1;
                        if (ql3Var != null) {
                            ql3Var.a(false);
                            break;
                        }
                    } else {
                        xfb S12 = mk7.w1(zbbVar.a).S1();
                        ouc oucVar = S12.B;
                        if (oucVar == null || ConnectionsManager.getInstance(zbbVar.a).getCurrentTime() > oucVar.cooldown_until_date) {
                            wce wceVar = new wce();
                            wceVar.future = true;
                            wceVar.past = true;
                            ouc oucVar2 = new ouc();
                            oucVar2.flags |= 3;
                            int currentTime = ConnectionsManager.getInstance(zbbVar.a).getCurrentTime();
                            ou2 ou2Var = mk7.w1(zbbVar.a).r4.w3;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            oucVar2.cooldown_until_date = currentTime + ((int) ou2Var.g(timeUnit));
                            oucVar2.active_until_date = ConnectionsManager.getInstance(zbbVar.a).getCurrentTime() + ((int) mk7.w1(zbbVar.a).r4.v3.g(timeUnit));
                            S12.h0(oucVar2);
                            ConnectionsManager.getInstance(zbbVar.a).sendRequest(wceVar, new bg1((byte) 10));
                            try {
                                zbbVar.b.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            zbbVar.dismiss();
                            if (!z) {
                                zbb.z0();
                            }
                            ql3 ql3Var2 = zbbVar.n1;
                            if (ql3Var2 != null) {
                                ql3Var2.a(true);
                                break;
                            }
                        } else if (zbbVar.l1) {
                            zbbVar.dismiss();
                            ql3 ql3Var3 = zbbVar.n1;
                            if (ql3Var3 != null) {
                                ql3Var3.a(false);
                                break;
                            }
                        } else {
                            new v41(zbbVar.c, uleVar).t(nm.X2(fj6.M0(2131744304, null)), null).k(true);
                            break;
                        }
                    }
                } else {
                    zbbVar.dismiss();
                    e R2 = LaunchActivity.R();
                    if (R2 != null) {
                        R2.showDialog(new dv8(R2, 14, false));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ f93(mb8 mb8Var, upc upcVar, ArrayList arrayList, boolean z) {
        this.a = (byte) 2;
        this.d = mb8Var;
        this.c = arrayList;
        this.e = upcVar;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ f93(zbb zbbVar, k2d k2dVar, int i, ule uleVar) {
        this.a = (byte) 7;
        this.d = zbbVar;
        this.c = k2dVar;
        this.b = i;
        this.e = uleVar;
    }

    public /* synthetic */ f93(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
