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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ac3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ac3(w66 w66Var, boolean z, e18 e18Var, String str) {
        this.a = (byte) 1;
        this.d = w66Var;
        this.b = z;
        this.e = e18Var;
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
        w6c w6cVar;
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
                if (!TextUtils.equals(pwa.c0, str)) {
                    if (z2) {
                        pwa.c0 = str;
                        pwa.z();
                        pwa.a = false;
                        dataSettingsActivity.A0(dataSettingsActivity.n);
                        lz5.z().e(new xb3(dataSettingsActivity, b2));
                        alertDialog$Builder.a.M0.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dataSettingsActivity.getParentActivity());
                        String M0 = oo6.M0(2131751524, null);
                        df dfVar = alertDialog$Builder2.a;
                        dfVar.V = M0;
                        dfVar.X = oo6.M0(2131745401, null);
                        alertDialog$Builder2.j(oo6.M0(2131746309, null), new vy2(dataSettingsActivity, str, alertDialog$Builder, b3));
                        g09.z(null, 2131753710, alertDialog$Builder2, null);
                        break;
                    }
                }
                break;
            case 1:
                e18 e18Var = (e18) obj;
                String str2 = (String) obj2;
                ((w66) obj3).v();
                if (!z2 && e18Var != null) {
                    e18Var.a(str2);
                    break;
                }
                break;
            case 2:
                final rg8 rg8Var = (rg8) obj3;
                final ArrayList arrayList = (ArrayList) obj2;
                final w6c w6cVar2 = (w6c) obj;
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (0; i2 < size2; i2 + 1) {
                        w6cVar = (w6c) arrayList.get(i2);
                        i2 = (rg8Var.t1(w6cVar, false) == null && size2 != 1) ? i2 + 1 : 0;
                        secureValueType = w6cVar2.type;
                        if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) || (secureValueType instanceof TLRPC.TL_secureValueTypeAddress)) {
                            if (w6cVar == null && arrayList != null && !arrayList.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(rg8Var.getParentActivity());
                                alertDialog$Builder3.j(oo6.M0(2131752532, null), null);
                                TLRPC.SecureValueType secureValueType2 = w6cVar2.type;
                                z = secureValueType2 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                                df dfVar2 = alertDialog$Builder3.a;
                                if (!z) {
                                    dfVar2.V = oo6.M0(2131747130, null);
                                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeAddress) {
                                    dfVar2.V = oo6.M0(2131747167, null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                size = arrayList.size();
                                for (i = 0; i < size; i++) {
                                    TLRPC.SecureValueType secureValueType3 = ((w6c) arrayList.get(i)).type;
                                    if (secureValueType3 instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                        arrayList2.add(oo6.M0(2131747180, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassport) {
                                        arrayList2.add(oo6.M0(2131747179, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                        arrayList2.add(oo6.M0(2131747182, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                        arrayList2.add(oo6.M0(2131747185, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                                        arrayList2.add(oo6.M0(2131747187, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                                        arrayList2.add(oo6.M0(2131747189, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                                        arrayList2.add(oo6.M0(2131747191, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                                        arrayList2.add(oo6.M0(2131747175, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                                        arrayList2.add(oo6.M0(2131747177, null));
                                    }
                                }
                                alertDialog$Builder3.e((CharSequence[]) arrayList2.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: nf8
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i3) {
                                        ArrayList arrayList3 = arrayList;
                                        rg8.this.P1(w6cVar2, (w6c) arrayList3.get(i3), arrayList3, z2);
                                    }
                                });
                                rg8Var.showDialog(dfVar2);
                                break;
                            }
                        } else {
                            boolean z3 = secureValueType instanceof TLRPC.TL_secureValueTypePhone;
                            if ((z3 || (secureValueType instanceof TLRPC.TL_secureValueTypeEmail)) && rg8Var.t1(w6cVar2, false) != null) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(rg8Var.getParentActivity());
                                alertDialog$Builder4.j(oo6.M0(2131747396, null), new vi((Object) rg8Var, (Object) w6cVar2, z2, (byte) 11));
                                alertDialog$Builder4.g(oo6.M0(2131752532, null), null);
                                String M02 = oo6.M0(R.string.AppName, null);
                                df dfVar3 = alertDialog$Builder4.a;
                                dfVar3.V = M02;
                                dfVar3.X = oo6.M0(z3 ? 2131747150 : 2131747153, null);
                                rg8Var.showDialog(dfVar3);
                                break;
                            }
                        }
                        rg8Var.P1(w6cVar2, w6cVar, arrayList, z2);
                        break;
                    }
                }
                w6cVar = null;
                secureValueType = w6cVar2.type;
                if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
                }
                if (w6cVar == null) {
                    AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(rg8Var.getParentActivity());
                    alertDialog$Builder32.j(oo6.M0(2131752532, null), null);
                    TLRPC.SecureValueType secureValueType22 = w6cVar2.type;
                    z = secureValueType22 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                    df dfVar22 = alertDialog$Builder32.a;
                    if (!z) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    size = arrayList.size();
                    while (i < size) {
                    }
                    alertDialog$Builder32.e((CharSequence[]) arrayList22.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: nf8
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ArrayList arrayList3 = arrayList;
                            rg8.this.P1(w6cVar2, (w6c) arrayList3.get(i3), arrayList3, z2);
                        }
                    });
                    rg8Var.showDialog(dfVar22);
                }
                rg8Var.P1(w6cVar2, w6cVar, arrayList, z2);
                break;
            case 3:
                ((p) obj3).B0((p51) obj2, z2, (TLRPC.Message) obj);
                break;
            case 4:
                ((p) obj3).z0((p51) obj2, z2, (TLRPC.Message[]) obj);
                break;
            case 5:
                am8 am8Var = (am8) obj3;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(storyItem);
                fm8 fm8Var = am8Var.x;
                nob S1 = wp7.w1(fm8Var.g2).S1();
                long j = fm8Var.f1;
                boolean z4 = this.b;
                S1.r0(j, arrayList3, z4, new qy1(am8Var, storyItem, z4, (ta3) obj));
                am8 am8Var2 = fm8Var.X0;
                if (am8Var2 != null) {
                    am8Var2.a();
                    break;
                }
                break;
            case 6:
                w09 w09Var = (w09) obj3;
                e eVar = (e) obj2;
                s19 s19Var = (s19) obj;
                if (eVar instanceof qx1) {
                    qx1 qx1Var = (qx1) eVar;
                    qx1Var.T5(true);
                    y61 y61Var = qx1Var.c2;
                    if (y61Var != null) {
                        y61Var.V(true);
                    }
                }
                e R = LaunchActivity.R();
                int i3 = 0;
                while (i3 < 2) {
                    e eVar2 = i3 == 0 ? eVar : R;
                    if (eVar2 != null && eVar2.getLastStoryViewer() != null) {
                        gvb lastStoryViewer = eVar2.getLastStoryViewer();
                        Dialog dialog = lastStoryViewer.y0;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        si0 si0Var = lastStoryViewer.z0;
                        if (si0Var != null) {
                            si0Var.dismiss();
                        }
                        fm8 x = lastStoryViewer.x();
                        if (x != null) {
                            wk9 wk9Var = x.J1;
                            if (wk9Var != null && wk9Var.getReactionsWindow() != null) {
                                x.J1.getReactionsWindow().d();
                            }
                            fl8 fl8Var = x.D2;
                            if (fl8Var != null) {
                                fl8Var.dismiss();
                            }
                            x.A0();
                        }
                    }
                    if (eVar2 != null && eVar2.getVisibleDialog() != null) {
                        eVar2.getVisibleDialog().dismiss();
                    }
                    i3++;
                }
                if (z2 || w09Var.y1) {
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, PremiumPreviewFragment.x0(s19Var.a));
                    if (eVar instanceof atd) {
                        ti0 ti0Var = new ti0();
                        ti0Var.a = true;
                        eVar.showAsSheet(premiumPreviewFragment, ti0Var);
                    } else if (eVar != null) {
                        eVar.presentFragment(premiumPreviewFragment);
                    } else {
                        e T = LaunchActivity.T();
                        if (T != null) {
                            T.presentFragment(premiumPreviewFragment);
                        }
                    }
                } else {
                    PremiumPreviewFragment.w0(eVar, w09Var.C1, PremiumPreviewFragment.x0(s19Var.a), null);
                }
                w09Var.dismiss();
                break;
            default:
                pkb pkbVar = (pkb) obj3;
                bqd bqdVar = (bqd) obj;
                if (((TLRPC.User) obj2).premium) {
                    if (pkbVar.l1) {
                        pkbVar.dismiss();
                        mo3 mo3Var = pkbVar.n1;
                        if (mo3Var != null) {
                            mo3Var.a(false);
                            break;
                        }
                    } else {
                        nob S12 = wp7.w1(pkbVar.a).S1();
                        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = S12.B;
                        if (tL_storiesStealthMode == null || ConnectionsManager.getInstance(pkbVar.a).getCurrentTime() > tL_storiesStealthMode.cooldown_until_date) {
                            rgd rgdVar = new rgd();
                            rgdVar.future = true;
                            rgdVar.past = true;
                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode2 = new TL_stories.TL_storiesStealthMode();
                            tL_storiesStealthMode2.flags |= 3;
                            int currentTime = ConnectionsManager.getInstance(pkbVar.a).getCurrentTime();
                            ex2 ex2Var = wp7.w1(pkbVar.a).r4.u3;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            tL_storiesStealthMode2.cooldown_until_date = currentTime + ((int) ex2Var.g(timeUnit));
                            tL_storiesStealthMode2.active_until_date = ConnectionsManager.getInstance(pkbVar.a).getCurrentTime() + ((int) wp7.w1(pkbVar.a).r4.t3.g(timeUnit));
                            S12.h0(tL_storiesStealthMode2);
                            ConnectionsManager.getInstance(pkbVar.a).sendRequest(rgdVar, new bj2((byte) 8));
                            try {
                                pkbVar.b.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            pkbVar.dismiss();
                            if (!z2) {
                                pkb.z0();
                            }
                            mo3 mo3Var2 = pkbVar.n1;
                            if (mo3Var2 != null) {
                                mo3Var2.a(true);
                                break;
                            }
                        } else if (pkbVar.l1) {
                            pkbVar.dismiss();
                            mo3 mo3Var3 = pkbVar.n1;
                            if (mo3Var3 != null) {
                                mo3Var3.a(false);
                                break;
                            }
                        } else {
                            new w51(pkbVar.c, bqdVar).t(an.X2(oo6.M0(2131744337, null)), null).k(true);
                            break;
                        }
                    }
                } else {
                    pkbVar.dismiss();
                    e R2 = LaunchActivity.R();
                    if (R2 != null) {
                        R2.showDialog(new w09(R2, 14, false));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ac3(rg8 rg8Var, w6c w6cVar, ArrayList arrayList, boolean z) {
        this.a = (byte) 2;
        this.d = rg8Var;
        this.c = arrayList;
        this.e = w6cVar;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ac3(pkb pkbVar, TLRPC.User user, int i, bqd bqdVar) {
        this.a = (byte) 7;
        this.d = pkbVar;
        this.c = user;
        this.b = i;
        this.e = bqdVar;
    }

    public /* synthetic */ ac3(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
