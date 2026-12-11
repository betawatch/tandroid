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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class l93 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ l93(uz5 uz5Var, boolean z, ht7 ht7Var, String str) {
        this.a = (byte) 1;
        this.d = uz5Var;
        this.b = z;
        this.e = ht7Var;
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
                if (!TextUtils.equals(uma.d0, str)) {
                    if (z2) {
                        uma.d0 = str;
                        uma.x();
                        uma.a = false;
                        dataSettingsActivity.t0(dataSettingsActivity.n);
                        us5.z().e(new i93(dataSettingsActivity, b2));
                        alertDialog$Builder.a.J0.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dataSettingsActivity.getParentActivity());
                        String M0 = jh6.M0(2131751560, null);
                        ce ceVar = alertDialog$Builder2.a;
                        ceVar.S = M0;
                        ceVar.U = jh6.M0(2131745495, null);
                        alertDialog$Builder2.j(jh6.M0(2131746403, null), new jw2(dataSettingsActivity, str, alertDialog$Builder, b3));
                        zr8.y(null, 2131753742, alertDialog$Builder2, null);
                        break;
                    }
                }
                break;
            case 1:
                ht7 ht7Var = (ht7) obj;
                String str2 = (String) obj2;
                ((uz5) obj3).v();
                if (!z2 && ht7Var != null) {
                    ht7Var.a(str2);
                    break;
                }
                break;
            case 2:
                final m88 m88Var = (m88) obj3;
                final ArrayList arrayList = (ArrayList) obj2;
                final TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) obj;
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (0; i2 < size2; i2 + 1) {
                        tL_secureRequiredType = (TLRPC.TL_secureRequiredType) arrayList.get(i2);
                        i2 = (m88Var.m1(tL_secureRequiredType, false) == null && size2 != 1) ? i2 + 1 : 0;
                        secureValueType = tL_secureRequiredType2.type;
                        if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) || (secureValueType instanceof TLRPC.TL_secureValueTypeAddress)) {
                            if (tL_secureRequiredType == null && arrayList != null && !arrayList.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(m88Var.getParentActivity());
                                alertDialog$Builder3.j(jh6.M0(2131752564, null), null);
                                TLRPC.SecureValueType secureValueType2 = tL_secureRequiredType2.type;
                                z = secureValueType2 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                                ce ceVar2 = alertDialog$Builder3.a;
                                if (!z) {
                                    ceVar2.S = jh6.M0(2131747223, null);
                                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeAddress) {
                                    ceVar2.S = jh6.M0(2131747260, null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                size = arrayList.size();
                                for (i = 0; i < size; i++) {
                                    TLRPC.SecureValueType secureValueType3 = ((TLRPC.TL_secureRequiredType) arrayList.get(i)).type;
                                    if (secureValueType3 instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                        arrayList2.add(jh6.M0(2131747273, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassport) {
                                        arrayList2.add(jh6.M0(2131747272, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                        arrayList2.add(jh6.M0(2131747275, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                        arrayList2.add(jh6.M0(2131747278, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                                        arrayList2.add(jh6.M0(2131747280, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                                        arrayList2.add(jh6.M0(2131747282, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                                        arrayList2.add(jh6.M0(2131747284, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                                        arrayList2.add(jh6.M0(2131747268, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                                        arrayList2.add(jh6.M0(2131747270, null));
                                    }
                                }
                                alertDialog$Builder3.e((CharSequence[]) arrayList2.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: j78
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i3) {
                                        ArrayList arrayList3 = arrayList;
                                        m88.this.I1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                                    }
                                });
                                m88Var.showDialog(ceVar2);
                                break;
                            }
                        } else {
                            boolean z3 = secureValueType instanceof TLRPC.TL_secureValueTypePhone;
                            if ((z3 || (secureValueType instanceof TLRPC.TL_secureValueTypeEmail)) && m88Var.m1(tL_secureRequiredType2, false) != null) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(m88Var.getParentActivity());
                                alertDialog$Builder4.j(jh6.M0(2131747489, null), new uh((Object) m88Var, (Object) tL_secureRequiredType2, z2, (byte) 11));
                                alertDialog$Builder4.g(jh6.M0(2131752564, null), null);
                                String M02 = jh6.M0(R.string.AppName, null);
                                ce ceVar3 = alertDialog$Builder4.a;
                                ceVar3.S = M02;
                                ceVar3.U = jh6.M0(z3 ? 2131747243 : 2131747246, null);
                                m88Var.showDialog(ceVar3);
                                break;
                            }
                        }
                        m88Var.I1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                        break;
                    }
                }
                tL_secureRequiredType = null;
                secureValueType = tL_secureRequiredType2.type;
                if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
                }
                if (tL_secureRequiredType == null) {
                    AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(m88Var.getParentActivity());
                    alertDialog$Builder32.j(jh6.M0(2131752564, null), null);
                    TLRPC.SecureValueType secureValueType22 = tL_secureRequiredType2.type;
                    z = secureValueType22 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                    ce ceVar22 = alertDialog$Builder32.a;
                    if (!z) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    size = arrayList.size();
                    while (i < size) {
                    }
                    alertDialog$Builder32.e((CharSequence[]) arrayList22.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: j78
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ArrayList arrayList3 = arrayList;
                            m88.this.I1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                        }
                    });
                    m88Var.showDialog(ceVar22);
                }
                m88Var.I1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                break;
            case 3:
                ((p) obj3).u0((e41) obj2, z2, (TLRPC.Message) obj);
                break;
            case 4:
                ((p) obj3).s0((e41) obj2, z2, (TLRPC.Message[]) obj);
                break;
            case 5:
                ud8 ud8Var = (ud8) obj3;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(storyItem);
                zd8 zd8Var = ud8Var.x;
                meb O1 = li7.s1(zd8Var.c2).O1();
                long j = zd8Var.b1;
                boolean z4 = this.b;
                O1.r0(j, arrayList3, z4, new ex1(ud8Var, storyItem, z4, (e83) obj));
                ud8 ud8Var2 = zd8Var.T0;
                if (ud8Var2 != null) {
                    ud8Var2.a();
                    break;
                }
                break;
            case 6:
                os8 os8Var = (os8) obj3;
                e eVar = (e) obj2;
                kt8 kt8Var = (kt8) obj;
                if (eVar instanceof hw1) {
                    hw1 hw1Var = (hw1) eVar;
                    hw1Var.N5(true);
                    o51 o51Var = hw1Var.Y1;
                    if (o51Var != null) {
                        o51Var.W(true);
                    }
                }
                e Q = LaunchActivity.Q();
                int i3 = 0;
                while (i3 < 2) {
                    e eVar2 = i3 == 0 ? eVar : Q;
                    if (eVar2 != null && eVar2.getLastStoryViewer() != null) {
                        ukb lastStoryViewer = eVar2.getLastStoryViewer();
                        Dialog dialog = lastStoryViewer.v0;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        jh0 jh0Var = lastStoryViewer.w0;
                        if (jh0Var != null) {
                            jh0Var.dismiss();
                        }
                        zd8 w = lastStoryViewer.w();
                        if (w != null) {
                            ec9 ec9Var = w.F1;
                            if (ec9Var != null && ec9Var.getReactionsWindow() != null) {
                                w.F1.getReactionsWindow().d();
                            }
                            yc8 yc8Var = w.z2;
                            if (yc8Var != null) {
                                yc8Var.dismiss();
                            }
                            w.A0();
                        }
                    }
                    if (eVar2 != null && eVar2.getVisibleDialog() != null) {
                        eVar2.getVisibleDialog().dismiss();
                    }
                    i3++;
                }
                if (z2 || os8Var.v1) {
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, PremiumPreviewFragment.q0(kt8Var.a));
                    if (eVar instanceof zyb) {
                        kh0 kh0Var = new kh0();
                        kh0Var.a = true;
                        eVar.showAsSheet(premiumPreviewFragment, kh0Var);
                    } else if (eVar != null) {
                        eVar.presentFragment(premiumPreviewFragment);
                    } else {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.presentFragment(premiumPreviewFragment);
                        }
                    }
                } else {
                    PremiumPreviewFragment.p0(eVar, os8Var.z1, PremiumPreviewFragment.q0(kt8Var.a), null);
                }
                os8Var.dismiss();
                break;
            default:
                mab mabVar = (mab) obj3;
                ewb ewbVar = (ewb) obj;
                if (((TLRPC.User) obj2).premium) {
                    if (mabVar.i1) {
                        mabVar.dismiss();
                        ok3 ok3Var = mabVar.k1;
                        if (ok3Var != null) {
                            ok3Var.a(false);
                            break;
                        }
                    } else {
                        meb O12 = li7.s1(mabVar.a).O1();
                        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = O12.B;
                        if (tL_storiesStealthMode == null || ConnectionsManager.getInstance(mabVar.a).getCurrentTime() > tL_storiesStealthMode.cooldown_until_date) {
                            TL_stories.TL_stories_activateStealthMode tL_stories_activateStealthMode = new TL_stories.TL_stories_activateStealthMode();
                            tL_stories_activateStealthMode.future = true;
                            tL_stories_activateStealthMode.past = true;
                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode2 = new TL_stories.TL_storiesStealthMode();
                            tL_storiesStealthMode2.flags |= 3;
                            int currentTime = ConnectionsManager.getInstance(mabVar.a).getCurrentTime();
                            su2 su2Var = li7.s1(mabVar.a).n4.o3;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            tL_storiesStealthMode2.cooldown_until_date = currentTime + ((int) su2Var.g(timeUnit));
                            tL_storiesStealthMode2.active_until_date = ConnectionsManager.getInstance(mabVar.a).getCurrentTime() + ((int) li7.s1(mabVar.a).n4.n3.g(timeUnit));
                            O12.h0(tL_storiesStealthMode2);
                            ConnectionsManager.getInstance(mabVar.a).sendRequest(tL_stories_activateStealthMode, new vg2((byte) 8));
                            try {
                                mabVar.b.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            mabVar.dismiss();
                            if (!z2) {
                                mab.y0();
                            }
                            ok3 ok3Var2 = mabVar.k1;
                            if (ok3Var2 != null) {
                                ok3Var2.a(true);
                                break;
                            }
                        } else if (mabVar.i1) {
                            mabVar.dismiss();
                            ok3 ok3Var3 = mabVar.k1;
                            if (ok3Var3 != null) {
                                ok3Var3.a(false);
                                break;
                            }
                        } else {
                            new m41(mabVar.c, ewbVar).t(am.V2(jh6.M0(2131744460, null)), null).k(true);
                            break;
                        }
                    }
                } else {
                    mabVar.dismiss();
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        Q2.showDialog(new os8(Q2, 14, false));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ l93(m88 m88Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 2;
        this.d = m88Var;
        this.c = arrayList;
        this.e = tL_secureRequiredType;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ l93(mab mabVar, TLRPC.User user, int i, ewb ewbVar) {
        this.a = (byte) 7;
        this.d = mabVar;
        this.c = user;
        this.b = i;
        this.e = ewbVar;
    }

    public /* synthetic */ l93(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
