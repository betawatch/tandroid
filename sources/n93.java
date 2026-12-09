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
import org.telegram.ui.p;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n93 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ n93(wz5 wz5Var, boolean z, tt7 tt7Var, String str) {
        this.a = (byte) 1;
        this.d = wz5Var;
        this.b = z;
        this.e = tt7Var;
        this.c = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0297  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        TLRPC.TL_secureRequiredType tL_secureRequiredType;
        TLRPC.SecureValueType secureValueType;
        boolean z;
        int size;
        int i;
        int i2;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        final boolean z2 = this.b;
        Object obj = this.e;
        Object obj2 = this.c;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                String str = (String) obj2;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) obj;
                dataSettingsActivity.getClass();
                if (!TextUtils.equals(bna.d0, str)) {
                    if (z2) {
                        bna.d0 = str;
                        bna.x();
                        bna.a = false;
                        dataSettingsActivity.s0(dataSettingsActivity.n);
                        vs5.z().e(new k93(dataSettingsActivity, b2));
                        alertDialog$Builder.a.J0.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dataSettingsActivity.getParentActivity());
                        String M0 = kh6.M0(2131751559, null);
                        de deVar = alertDialog$Builder2.a;
                        deVar.S = M0;
                        deVar.U = kh6.M0(2131745503, null);
                        alertDialog$Builder2.j(kh6.M0(2131746411, null), new lw2(dataSettingsActivity, str, alertDialog$Builder, b3));
                        js8.y(null, 2131753741, alertDialog$Builder2, null);
                        break;
                    }
                }
                break;
            case 1:
                tt7 tt7Var = (tt7) obj;
                String str2 = (String) obj2;
                ((wz5) obj3).v();
                if (!z2 && tt7Var != null) {
                    tt7Var.a(str2);
                    break;
                }
                break;
            case 2:
                final w88 w88Var = (w88) obj3;
                final ArrayList arrayList = (ArrayList) obj2;
                final TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) obj;
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (0; i2 < size2; i2 + 1) {
                        tL_secureRequiredType = (TLRPC.TL_secureRequiredType) arrayList.get(i2);
                        i2 = (w88Var.l1(tL_secureRequiredType, false) == null && size2 != 1) ? i2 + 1 : 0;
                        secureValueType = tL_secureRequiredType2.type;
                        if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) || (secureValueType instanceof TLRPC.TL_secureValueTypeAddress)) {
                            if (tL_secureRequiredType == null && arrayList != null && !arrayList.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(w88Var.getParentActivity());
                                alertDialog$Builder3.j(kh6.M0(2131752563, null), null);
                                TLRPC.SecureValueType secureValueType2 = tL_secureRequiredType2.type;
                                z = secureValueType2 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                                de deVar2 = alertDialog$Builder3.a;
                                if (!z) {
                                    deVar2.S = kh6.M0(2131747231, null);
                                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeAddress) {
                                    deVar2.S = kh6.M0(2131747268, null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                size = arrayList.size();
                                for (i = 0; i < size; i++) {
                                    TLRPC.SecureValueType secureValueType3 = ((TLRPC.TL_secureRequiredType) arrayList.get(i)).type;
                                    if (secureValueType3 instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                        arrayList2.add(kh6.M0(2131747281, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassport) {
                                        arrayList2.add(kh6.M0(2131747280, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                        arrayList2.add(kh6.M0(2131747283, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                        arrayList2.add(kh6.M0(2131747286, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                                        arrayList2.add(kh6.M0(2131747288, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                                        arrayList2.add(kh6.M0(2131747290, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                                        arrayList2.add(kh6.M0(2131747292, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                                        arrayList2.add(kh6.M0(2131747276, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                                        arrayList2.add(kh6.M0(2131747278, null));
                                    }
                                }
                                alertDialog$Builder3.e((CharSequence[]) arrayList2.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: u78
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i3) {
                                        ArrayList arrayList3 = arrayList;
                                        w88.this.H1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                                    }
                                });
                                w88Var.showDialog(deVar2);
                                break;
                            }
                        } else {
                            boolean z3 = secureValueType instanceof TLRPC.TL_secureValueTypePhone;
                            if ((z3 || (secureValueType instanceof TLRPC.TL_secureValueTypeEmail)) && w88Var.l1(tL_secureRequiredType2, false) != null) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(w88Var.getParentActivity());
                                alertDialog$Builder4.j(kh6.M0(2131747497, null), new vh((Object) w88Var, (Object) tL_secureRequiredType2, z2, (byte) 11));
                                alertDialog$Builder4.g(kh6.M0(2131752563, null), null);
                                String M02 = kh6.M0(R.string.AppName, null);
                                de deVar3 = alertDialog$Builder4.a;
                                deVar3.S = M02;
                                deVar3.U = kh6.M0(z3 ? 2131747251 : 2131747254, null);
                                w88Var.showDialog(deVar3);
                                break;
                            }
                        }
                        w88Var.H1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                        break;
                    }
                }
                tL_secureRequiredType = null;
                secureValueType = tL_secureRequiredType2.type;
                if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
                }
                if (tL_secureRequiredType == null) {
                    AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(w88Var.getParentActivity());
                    alertDialog$Builder32.j(kh6.M0(2131752563, null), null);
                    TLRPC.SecureValueType secureValueType22 = tL_secureRequiredType2.type;
                    z = secureValueType22 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                    de deVar22 = alertDialog$Builder32.a;
                    if (!z) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    size = arrayList.size();
                    while (i < size) {
                    }
                    alertDialog$Builder32.e((CharSequence[]) arrayList22.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: u78
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ArrayList arrayList3 = arrayList;
                            w88.this.H1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                        }
                    });
                    w88Var.showDialog(deVar22);
                }
                w88Var.H1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                break;
            case 3:
                ((p) obj3).t0((e41) obj2, z2, (TLRPC.Message) obj);
                break;
            case 4:
                ((p) obj3).r0((e41) obj2, z2, (TLRPC.Message[]) obj);
                break;
            case 5:
                de8 de8Var = (de8) obj3;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(storyItem);
                ie8 ie8Var = de8Var.x;
                reb O1 = xi7.s1(ie8Var.c2).O1();
                long j = ie8Var.b1;
                boolean z4 = this.b;
                O1.r0(j, arrayList3, z4, new hx1(de8Var, storyItem, z4, (g83) obj));
                de8 de8Var2 = ie8Var.T0;
                if (de8Var2 != null) {
                    de8Var2.a();
                    break;
                }
                break;
            case 6:
                ys8 ys8Var = (ys8) obj3;
                e eVar = (e) obj2;
                ut8 ut8Var = (ut8) obj;
                if (eVar instanceof kw1) {
                    kw1 kw1Var = (kw1) eVar;
                    kw1Var.M5(true);
                    o51 o51Var = kw1Var.Y1;
                    if (o51Var != null) {
                        o51Var.W(true);
                    }
                }
                e Q = LaunchActivity.Q();
                int i3 = 0;
                while (i3 < 2) {
                    e eVar2 = i3 == 0 ? eVar : Q;
                    if (eVar2 != null && eVar2.getLastStoryViewer() != null) {
                        zkb lastStoryViewer = eVar2.getLastStoryViewer();
                        Dialog dialog = lastStoryViewer.v0;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        ih0 ih0Var = lastStoryViewer.w0;
                        if (ih0Var != null) {
                            ih0Var.dismiss();
                        }
                        ie8 w = lastStoryViewer.w();
                        if (w != null) {
                            nc9 nc9Var = w.F1;
                            if (nc9Var != null && nc9Var.getReactionsWindow() != null) {
                                w.F1.getReactionsWindow().d();
                            }
                            hd8 hd8Var = w.z2;
                            if (hd8Var != null) {
                                hd8Var.dismiss();
                            }
                            w.A0();
                        }
                    }
                    if (eVar2 != null && eVar2.getVisibleDialog() != null) {
                        eVar2.getVisibleDialog().dismiss();
                    }
                    i3++;
                }
                if (z2 || ys8Var.v1) {
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(ut8Var.a));
                    if (eVar instanceof dzb) {
                        jh0 jh0Var = new jh0();
                        jh0Var.a = true;
                        eVar.showAsSheet(premiumPreviewFragment, jh0Var);
                    } else if (eVar != null) {
                        eVar.presentFragment(premiumPreviewFragment);
                    } else {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.presentFragment(premiumPreviewFragment);
                        }
                    }
                } else {
                    PremiumPreviewFragment.o0(eVar, ys8Var.z1, PremiumPreviewFragment.p0(ut8Var.a), null);
                }
                ys8Var.dismiss();
                break;
            default:
                qab qabVar = (qab) obj3;
                iwb iwbVar = (iwb) obj;
                if (((TLRPC.User) obj2).premium) {
                    if (qabVar.i1) {
                        qabVar.dismiss();
                        pk3 pk3Var = qabVar.k1;
                        if (pk3Var != null) {
                            pk3Var.a(false);
                            break;
                        }
                    } else {
                        reb O12 = xi7.s1(qabVar.a).O1();
                        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = O12.B;
                        if (tL_storiesStealthMode == null || ConnectionsManager.getInstance(qabVar.a).getCurrentTime() > tL_storiesStealthMode.cooldown_until_date) {
                            TL_stories.TL_stories_activateStealthMode tL_stories_activateStealthMode = new TL_stories.TL_stories_activateStealthMode();
                            tL_stories_activateStealthMode.future = true;
                            tL_stories_activateStealthMode.past = true;
                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode2 = new TL_stories.TL_storiesStealthMode();
                            tL_storiesStealthMode2.flags |= 3;
                            int currentTime = ConnectionsManager.getInstance(qabVar.a).getCurrentTime();
                            tu2 tu2Var = xi7.s1(qabVar.a).n4.p3;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            tL_storiesStealthMode2.cooldown_until_date = currentTime + ((int) tu2Var.g(timeUnit));
                            tL_storiesStealthMode2.active_until_date = ConnectionsManager.getInstance(qabVar.a).getCurrentTime() + ((int) xi7.s1(qabVar.a).n4.o3.g(timeUnit));
                            O12.h0(tL_storiesStealthMode2);
                            ConnectionsManager.getInstance(qabVar.a).sendRequest(tL_stories_activateStealthMode, new wg2((byte) 8));
                            try {
                                qabVar.b.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            qabVar.dismiss();
                            if (!z2) {
                                qab.y0();
                            }
                            pk3 pk3Var2 = qabVar.k1;
                            if (pk3Var2 != null) {
                                pk3Var2.a(true);
                                break;
                            }
                        } else if (qabVar.i1) {
                            qabVar.dismiss();
                            pk3 pk3Var3 = qabVar.k1;
                            if (pk3Var3 != null) {
                                pk3Var3.a(false);
                                break;
                            }
                        } else {
                            new m41(qabVar.c, iwbVar).t(bm.V2(kh6.M0(2131744474, null)), null).k(true);
                            break;
                        }
                    }
                } else {
                    qabVar.dismiss();
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        Q2.showDialog(new ys8(Q2, 14, false));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ n93(w88 w88Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 2;
        this.d = w88Var;
        this.c = arrayList;
        this.e = tL_secureRequiredType;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n93(qab qabVar, TLRPC.User user, int i, iwb iwbVar) {
        this.a = (byte) 7;
        this.d = qabVar;
        this.c = user;
        this.b = i;
        this.e = iwbVar;
    }

    public /* synthetic */ n93(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
