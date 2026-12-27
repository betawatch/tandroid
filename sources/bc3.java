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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bc3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bc3(y66 y66Var, boolean z, s18 s18Var, String str) {
        this.a = (byte) 1;
        this.d = y66Var;
        this.b = z;
        this.e = s18Var;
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
        e8c e8cVar;
        TLRPC.SecureValueType secureValueType;
        boolean z;
        int size;
        int i;
        int i2;
        byte b = this.a;
        byte b2 = 2;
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
                if (!TextUtils.equals(pxa.c0, str)) {
                    if (z2) {
                        pxa.c0 = str;
                        pxa.z();
                        pxa.a = false;
                        dataSettingsActivity.A0(dataSettingsActivity.n);
                        nz5.z().e(new yb3(dataSettingsActivity, b2));
                        alertDialog$Builder.a.M0.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dataSettingsActivity.getParentActivity());
                        String M0 = qo6.M0(2131751524, null);
                        df dfVar = alertDialog$Builder2.a;
                        dfVar.V = M0;
                        dfVar.X = qo6.M0(2131745401, null);
                        alertDialog$Builder2.j(qo6.M0(2131746309, null), new wy2(dataSettingsActivity, str, alertDialog$Builder, (byte) 3));
                        g19.z(null, 2131753710, alertDialog$Builder2, null);
                        break;
                    }
                }
                break;
            case 1:
                s18 s18Var = (s18) obj;
                String str2 = (String) obj2;
                ((y66) obj3).v();
                if (!z2 && s18Var != null) {
                    s18Var.a(str2);
                    break;
                }
                break;
            case 2:
                final rh8 rh8Var = (rh8) obj3;
                final ArrayList arrayList = (ArrayList) obj2;
                final e8c e8cVar2 = (e8c) obj;
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (0; i2 < size2; i2 + 1) {
                        e8cVar = (e8c) arrayList.get(i2);
                        i2 = (rh8Var.t1(e8cVar, false) == null && size2 != 1) ? i2 + 1 : 0;
                        secureValueType = e8cVar2.type;
                        if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) || (secureValueType instanceof TLRPC.TL_secureValueTypeAddress)) {
                            if (e8cVar == null && arrayList != null && !arrayList.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(rh8Var.getParentActivity());
                                alertDialog$Builder3.j(qo6.M0(2131752532, null), null);
                                TLRPC.SecureValueType secureValueType2 = e8cVar2.type;
                                z = secureValueType2 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                                df dfVar2 = alertDialog$Builder3.a;
                                if (!z) {
                                    dfVar2.V = qo6.M0(2131747130, null);
                                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeAddress) {
                                    dfVar2.V = qo6.M0(2131747167, null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                size = arrayList.size();
                                for (i = 0; i < size; i++) {
                                    TLRPC.SecureValueType secureValueType3 = ((e8c) arrayList.get(i)).type;
                                    if (secureValueType3 instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                        arrayList2.add(qo6.M0(2131747180, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassport) {
                                        arrayList2.add(qo6.M0(2131747179, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                        arrayList2.add(qo6.M0(2131747182, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                        arrayList2.add(qo6.M0(2131747185, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                                        arrayList2.add(qo6.M0(2131747187, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                                        arrayList2.add(qo6.M0(2131747189, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                                        arrayList2.add(qo6.M0(2131747191, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                                        arrayList2.add(qo6.M0(2131747175, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                                        arrayList2.add(qo6.M0(2131747177, null));
                                    }
                                }
                                alertDialog$Builder3.e((CharSequence[]) arrayList2.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: ng8
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i3) {
                                        ArrayList arrayList3 = arrayList;
                                        rh8.this.P1(e8cVar2, (e8c) arrayList3.get(i3), arrayList3, z2);
                                    }
                                });
                                rh8Var.showDialog(dfVar2);
                                break;
                            }
                        } else {
                            boolean z3 = secureValueType instanceof TLRPC.TL_secureValueTypePhone;
                            if ((z3 || (secureValueType instanceof TLRPC.TL_secureValueTypeEmail)) && rh8Var.t1(e8cVar2, false) != null) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(rh8Var.getParentActivity());
                                alertDialog$Builder4.j(qo6.M0(2131747396, null), new vi((Object) rh8Var, (Object) e8cVar2, z2, (byte) 11));
                                alertDialog$Builder4.g(qo6.M0(2131752532, null), null);
                                String M02 = qo6.M0(R.string.AppName, null);
                                df dfVar3 = alertDialog$Builder4.a;
                                dfVar3.V = M02;
                                dfVar3.X = qo6.M0(z3 ? 2131747150 : 2131747153, null);
                                rh8Var.showDialog(dfVar3);
                                break;
                            }
                        }
                        rh8Var.P1(e8cVar2, e8cVar, arrayList, z2);
                        break;
                    }
                }
                e8cVar = null;
                secureValueType = e8cVar2.type;
                if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
                }
                if (e8cVar == null) {
                    AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(rh8Var.getParentActivity());
                    alertDialog$Builder32.j(qo6.M0(2131752532, null), null);
                    TLRPC.SecureValueType secureValueType22 = e8cVar2.type;
                    z = secureValueType22 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                    df dfVar22 = alertDialog$Builder32.a;
                    if (!z) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    size = arrayList.size();
                    while (i < size) {
                    }
                    alertDialog$Builder32.e((CharSequence[]) arrayList22.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: ng8
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ArrayList arrayList3 = arrayList;
                            rh8.this.P1(e8cVar2, (e8c) arrayList3.get(i3), arrayList3, z2);
                        }
                    });
                    rh8Var.showDialog(dfVar22);
                }
                rh8Var.P1(e8cVar2, e8cVar, arrayList, z2);
                break;
            case 3:
                ((p) obj3).B0((q51) obj2, z2, (TLRPC.Message) obj);
                break;
            case 4:
                ((p) obj3).z0((q51) obj2, z2, (TLRPC.Message[]) obj);
                break;
            case 5:
                an8 an8Var = (an8) obj3;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(storyItem);
                fn8 fn8Var = an8Var.x;
                npb S1 = kq7.w1(fn8Var.g2).S1();
                long j = fn8Var.f1;
                boolean z4 = this.b;
                S1.r0(j, arrayList3, z4, new ry1(an8Var, storyItem, z4, (ua3) obj));
                an8 an8Var2 = fn8Var.X0;
                if (an8Var2 != null) {
                    an8Var2.a();
                    break;
                }
                break;
            case 6:
                w19 w19Var = (w19) obj3;
                e eVar = (e) obj2;
                s29 s29Var = (s29) obj;
                if (eVar instanceof rx1) {
                    rx1 rx1Var = (rx1) eVar;
                    rx1Var.T5(true);
                    z61 z61Var = rx1Var.c2;
                    if (z61Var != null) {
                        z61Var.V(true);
                    }
                }
                e R = LaunchActivity.R();
                int i3 = 0;
                while (i3 < 2) {
                    e eVar2 = i3 == 0 ? eVar : R;
                    if (eVar2 != null && eVar2.getLastStoryViewer() != null) {
                        ewb lastStoryViewer = eVar2.getLastStoryViewer();
                        Dialog dialog = lastStoryViewer.y0;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        si0 si0Var = lastStoryViewer.z0;
                        if (si0Var != null) {
                            si0Var.dismiss();
                        }
                        fn8 x = lastStoryViewer.x();
                        if (x != null) {
                            vl9 vl9Var = x.J1;
                            if (vl9Var != null && vl9Var.getReactionsWindow() != null) {
                                x.J1.getReactionsWindow().d();
                            }
                            fm8 fm8Var = x.D2;
                            if (fm8Var != null) {
                                fm8Var.dismiss();
                            }
                            x.A0();
                        }
                    }
                    if (eVar2 != null && eVar2.getVisibleDialog() != null) {
                        eVar2.getVisibleDialog().dismiss();
                    }
                    i3++;
                }
                if (z2 || w19Var.y1) {
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, PremiumPreviewFragment.x0(s29Var.a));
                    if (eVar instanceof jud) {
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
                    PremiumPreviewFragment.w0(eVar, w19Var.C1, PremiumPreviewFragment.x0(s29Var.a), null);
                }
                w19Var.dismiss();
                break;
            default:
                olb olbVar = (olb) obj3;
                krd krdVar = (krd) obj;
                if (((TLRPC.User) obj2).premium) {
                    if (olbVar.l1) {
                        olbVar.dismiss();
                        no3 no3Var = olbVar.n1;
                        if (no3Var != null) {
                            no3Var.a(false);
                            break;
                        }
                    } else {
                        npb S12 = kq7.w1(olbVar.a).S1();
                        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = S12.B;
                        if (tL_storiesStealthMode == null || ConnectionsManager.getInstance(olbVar.a).getCurrentTime() > tL_storiesStealthMode.cooldown_until_date) {
                            bid bidVar = new bid();
                            bidVar.future = true;
                            bidVar.past = true;
                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode2 = new TL_stories.TL_storiesStealthMode();
                            tL_storiesStealthMode2.flags |= 3;
                            int currentTime = ConnectionsManager.getInstance(olbVar.a).getCurrentTime();
                            fx2 fx2Var = kq7.w1(olbVar.a).r4.v3;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            tL_storiesStealthMode2.cooldown_until_date = currentTime + ((int) fx2Var.g(timeUnit));
                            tL_storiesStealthMode2.active_until_date = ConnectionsManager.getInstance(olbVar.a).getCurrentTime() + ((int) kq7.w1(olbVar.a).r4.u3.g(timeUnit));
                            S12.h0(tL_storiesStealthMode2);
                            ConnectionsManager.getInstance(olbVar.a).sendRequest(bidVar, new cj2((byte) 8));
                            try {
                                olbVar.b.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            olbVar.dismiss();
                            if (!z2) {
                                olb.z0();
                            }
                            no3 no3Var2 = olbVar.n1;
                            if (no3Var2 != null) {
                                no3Var2.a(true);
                                break;
                            }
                        } else if (olbVar.l1) {
                            olbVar.dismiss();
                            no3 no3Var3 = olbVar.n1;
                            if (no3Var3 != null) {
                                no3Var3.a(false);
                                break;
                            }
                        } else {
                            new x51(olbVar.c, krdVar).t(an.X2(qo6.M0(2131744337, null)), null).k(true);
                            break;
                        }
                    }
                } else {
                    olbVar.dismiss();
                    e R2 = LaunchActivity.R();
                    if (R2 != null) {
                        R2.showDialog(new w19(R2, 14, false));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ bc3(rh8 rh8Var, e8c e8cVar, ArrayList arrayList, boolean z) {
        this.a = (byte) 2;
        this.d = rh8Var;
        this.c = arrayList;
        this.e = e8cVar;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bc3(olb olbVar, TLRPC.User user, int i, krd krdVar) {
        this.a = (byte) 7;
        this.d = olbVar;
        this.c = user;
        this.b = i;
        this.e = krdVar;
    }

    public /* synthetic */ bc3(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
