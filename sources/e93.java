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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e93 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ e93(b68 b68Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 1;
        this.c = b68Var;
        this.d = arrayList;
        this.e = tL_secureRequiredType;
        this.b = z;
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
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                String str = (String) obj2;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) obj;
                dataSettingsActivity.getClass();
                if (!TextUtils.equals(mka.d0, str)) {
                    if (z2) {
                        mka.d0 = str;
                        mka.x();
                        mka.a = false;
                        dataSettingsActivity.s0(dataSettingsActivity.n);
                        dr5.z().e(new b93(dataSettingsActivity, b2));
                        alertDialog$Builder.a.M0.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dataSettingsActivity.getParentActivity());
                        String M0 = qf6.M0(2131751558, null);
                        qd qdVar = alertDialog$Builder2.a;
                        qdVar.S = M0;
                        qdVar.U = qf6.M0(2131745551, null);
                        alertDialog$Builder2.j(qf6.M0(2131746459, null), new cw2(dataSettingsActivity, str, alertDialog$Builder, b3));
                        op8.y(null, 2131753741, alertDialog$Builder2, null);
                        break;
                    }
                }
                break;
            case 1:
                final b68 b68Var = (b68) obj3;
                final ArrayList arrayList = (ArrayList) obj2;
                final TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) obj;
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (0; i2 < size2; i2 + 1) {
                        tL_secureRequiredType = (TLRPC.TL_secureRequiredType) arrayList.get(i2);
                        i2 = (b68Var.l1(tL_secureRequiredType, false) == null && size2 != 1) ? i2 + 1 : 0;
                        secureValueType = tL_secureRequiredType2.type;
                        if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) || (secureValueType instanceof TLRPC.TL_secureValueTypeAddress)) {
                            if (tL_secureRequiredType == null && arrayList != null && !arrayList.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(b68Var.getParentActivity());
                                alertDialog$Builder3.j(qf6.M0(2131752562, null), null);
                                TLRPC.SecureValueType secureValueType2 = tL_secureRequiredType2.type;
                                z = secureValueType2 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                                qd qdVar2 = alertDialog$Builder3.a;
                                if (!z) {
                                    qdVar2.S = qf6.M0(2131747279, null);
                                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeAddress) {
                                    qdVar2.S = qf6.M0(2131747316, null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                size = arrayList.size();
                                for (i = 0; i < size; i++) {
                                    TLRPC.SecureValueType secureValueType3 = ((TLRPC.TL_secureRequiredType) arrayList.get(i)).type;
                                    if (secureValueType3 instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                        arrayList2.add(qf6.M0(2131747329, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassport) {
                                        arrayList2.add(qf6.M0(2131747328, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                        arrayList2.add(qf6.M0(2131747331, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                        arrayList2.add(qf6.M0(2131747334, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                                        arrayList2.add(qf6.M0(2131747336, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                                        arrayList2.add(qf6.M0(2131747338, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                                        arrayList2.add(qf6.M0(2131747340, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                                        arrayList2.add(qf6.M0(2131747324, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                                        arrayList2.add(qf6.M0(2131747326, null));
                                    }
                                }
                                alertDialog$Builder3.e((CharSequence[]) arrayList2.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: y48
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i3) {
                                        ArrayList arrayList3 = arrayList;
                                        b68.this.H1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                                    }
                                });
                                b68Var.showDialog(qdVar2);
                                break;
                            }
                        } else {
                            boolean z3 = secureValueType instanceof TLRPC.TL_secureValueTypePhone;
                            if ((z3 || (secureValueType instanceof TLRPC.TL_secureValueTypeEmail)) && b68Var.l1(tL_secureRequiredType2, false) != null) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(b68Var.getParentActivity());
                                alertDialog$Builder4.j(qf6.M0(2131747545, null), new jh((Object) b68Var, (Object) tL_secureRequiredType2, z2, (byte) 11));
                                alertDialog$Builder4.g(qf6.M0(2131752562, null), null);
                                String M02 = qf6.M0(R.string.AppName, null);
                                qd qdVar3 = alertDialog$Builder4.a;
                                qdVar3.S = M02;
                                qdVar3.U = qf6.M0(z3 ? 2131747299 : 2131747302, null);
                                b68Var.showDialog(qdVar3);
                                break;
                            }
                        }
                        b68Var.H1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                        break;
                    }
                }
                tL_secureRequiredType = null;
                secureValueType = tL_secureRequiredType2.type;
                if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
                }
                if (tL_secureRequiredType == null) {
                    AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(b68Var.getParentActivity());
                    alertDialog$Builder32.j(qf6.M0(2131752562, null), null);
                    TLRPC.SecureValueType secureValueType22 = tL_secureRequiredType2.type;
                    z = secureValueType22 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                    qd qdVar22 = alertDialog$Builder32.a;
                    if (!z) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    size = arrayList.size();
                    while (i < size) {
                    }
                    alertDialog$Builder32.e((CharSequence[]) arrayList22.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: y48
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ArrayList arrayList3 = arrayList;
                            b68.this.H1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                        }
                    });
                    b68Var.showDialog(qdVar22);
                }
                b68Var.H1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                break;
            case 2:
                ((p) obj3).t0((u31) obj2, z2, (TLRPC.Message) obj);
                break;
            case 3:
                ((p) obj3).r0((u31) obj2, z2, (TLRPC.Message[]) obj);
                break;
            case 4:
                ib8 ib8Var = (ib8) obj3;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(storyItem);
                ob8 ob8Var = ib8Var.x;
                xbb O1 = ah7.s1(ob8Var.w2).O1();
                long j = ob8Var.v1;
                boolean z4 = this.b;
                O1.r0(j, arrayList3, z4, new zw1(ib8Var, storyItem, z4, (x73) obj));
                ib8 ib8Var2 = ob8Var.n1;
                if (ib8Var2 != null) {
                    ib8Var2.a();
                    break;
                }
                break;
            case 5:
                dq8 dq8Var = (dq8) obj3;
                e eVar = (e) obj2;
                zq8 zq8Var = (zq8) obj;
                if (eVar instanceof cw1) {
                    cw1 cw1Var = (cw1) eVar;
                    cw1Var.M5(true);
                    e51 e51Var = cw1Var.Y1;
                    if (e51Var != null) {
                        e51Var.W(true);
                    }
                }
                e Q = LaunchActivity.Q();
                int i3 = 0;
                while (i3 < 2) {
                    e eVar2 = i3 == 0 ? eVar : Q;
                    if (eVar2 != null && eVar2.getLastStoryViewer() != null) {
                        hib lastStoryViewer = eVar2.getLastStoryViewer();
                        Dialog dialog = lastStoryViewer.v0;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        yg0 yg0Var = lastStoryViewer.w0;
                        if (yg0Var != null) {
                            yg0Var.dismiss();
                        }
                        ob8 x = lastStoryViewer.x();
                        if (x != null) {
                            s99 s99Var = x.Z1;
                            if (s99Var != null && s99Var.getReactionsWindow() != null) {
                                x.Z1.getReactionsWindow().d();
                            }
                            ma8 ma8Var = x.T2;
                            if (ma8Var != null) {
                                ma8Var.dismiss();
                            }
                            x.I0();
                        }
                    }
                    if (eVar2 != null && eVar2.getVisibleDialog() != null) {
                        eVar2.getVisibleDialog().dismiss();
                    }
                    i3++;
                }
                if (z2 || dq8Var.v1) {
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(zq8Var.a));
                    if (eVar instanceof mwb) {
                        zg0 zg0Var = new zg0();
                        zg0Var.a = true;
                        eVar.showAsSheet(premiumPreviewFragment, zg0Var);
                    } else if (eVar != null) {
                        eVar.presentFragment(premiumPreviewFragment);
                    } else {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.presentFragment(premiumPreviewFragment);
                        }
                    }
                } else {
                    PremiumPreviewFragment.o0(eVar, dq8Var.z1, PremiumPreviewFragment.p0(zq8Var.a), null);
                }
                dq8Var.dismiss();
                break;
            default:
                z7b z7bVar = (z7b) obj3;
                stb stbVar = (stb) obj;
                if (((TLRPC.User) obj2).premium) {
                    if (z7bVar.i1) {
                        z7bVar.dismiss();
                        gk3 gk3Var = z7bVar.k1;
                        if (gk3Var != null) {
                            gk3Var.a(false);
                            break;
                        }
                    } else {
                        xbb O12 = ah7.s1(z7bVar.a).O1();
                        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = O12.B;
                        if (tL_storiesStealthMode == null || ConnectionsManager.getInstance(z7bVar.a).getCurrentTime() > tL_storiesStealthMode.cooldown_until_date) {
                            TL_stories.TL_stories_activateStealthMode tL_stories_activateStealthMode = new TL_stories.TL_stories_activateStealthMode();
                            tL_stories_activateStealthMode.future = true;
                            tL_stories_activateStealthMode.past = true;
                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode2 = new TL_stories.TL_storiesStealthMode();
                            tL_storiesStealthMode2.flags |= 3;
                            int currentTime = ConnectionsManager.getInstance(z7bVar.a).getCurrentTime();
                            ku2 ku2Var = ah7.s1(z7bVar.a).n4.o3;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            tL_storiesStealthMode2.cooldown_until_date = currentTime + ((int) ku2Var.g(timeUnit));
                            tL_storiesStealthMode2.active_until_date = ConnectionsManager.getInstance(z7bVar.a).getCurrentTime() + ((int) ah7.s1(z7bVar.a).n4.n3.g(timeUnit));
                            O12.h0(tL_storiesStealthMode2);
                            ConnectionsManager.getInstance(z7bVar.a).sendRequest(tL_stories_activateStealthMode, new og2((byte) 8));
                            try {
                                z7bVar.b.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            z7bVar.dismiss();
                            if (!z2) {
                                z7b.y0();
                            }
                            gk3 gk3Var2 = z7bVar.k1;
                            if (gk3Var2 != null) {
                                gk3Var2.a(true);
                                break;
                            }
                        } else if (z7bVar.i1) {
                            z7bVar.dismiss();
                            gk3 gk3Var3 = z7bVar.k1;
                            if (gk3Var3 != null) {
                                gk3Var3.a(false);
                                break;
                            }
                        } else {
                            new c41(z7bVar.c, stbVar).t(pl.U2(qf6.M0(2131744524, null)), null).k(true);
                            break;
                        }
                    }
                } else {
                    z7bVar.dismiss();
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        Q2.showDialog(new dq8(Q2, 14, false));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ e93(z7b z7bVar, TLRPC.User user, int i, stb stbVar) {
        this.a = (byte) 6;
        this.c = z7bVar;
        this.d = user;
        this.b = i;
        this.e = stbVar;
    }

    public /* synthetic */ e93(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
