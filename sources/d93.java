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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d93 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ d93(a68 a68Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 1;
        this.c = a68Var;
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
                if (!TextUtils.equals(lka.d0, str)) {
                    if (z2) {
                        lka.d0 = str;
                        lka.x();
                        lka.a = false;
                        dataSettingsActivity.s0(dataSettingsActivity.n);
                        br5.z().e(new a93(dataSettingsActivity, b2));
                        alertDialog$Builder.a.M0.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dataSettingsActivity.getParentActivity());
                        String M0 = of6.M0(2131751558, null);
                        pd pdVar = alertDialog$Builder2.a;
                        pdVar.S = M0;
                        pdVar.U = of6.M0(2131745554, null);
                        alertDialog$Builder2.j(of6.M0(2131746459, null), new bw2(dataSettingsActivity, str, alertDialog$Builder, b3));
                        np8.y(null, 2131753741, alertDialog$Builder2, null);
                        break;
                    }
                }
                break;
            case 1:
                final a68 a68Var = (a68) obj3;
                final ArrayList arrayList = (ArrayList) obj2;
                final TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) obj;
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (0; i2 < size2; i2 + 1) {
                        tL_secureRequiredType = (TLRPC.TL_secureRequiredType) arrayList.get(i2);
                        i2 = (a68Var.l1(tL_secureRequiredType, false) == null && size2 != 1) ? i2 + 1 : 0;
                        secureValueType = tL_secureRequiredType2.type;
                        if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) || (secureValueType instanceof TLRPC.TL_secureValueTypeAddress)) {
                            if (tL_secureRequiredType == null && arrayList != null && !arrayList.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(a68Var.getParentActivity());
                                alertDialog$Builder3.j(of6.M0(2131752562, null), null);
                                TLRPC.SecureValueType secureValueType2 = tL_secureRequiredType2.type;
                                z = secureValueType2 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                                pd pdVar2 = alertDialog$Builder3.a;
                                if (!z) {
                                    pdVar2.S = of6.M0(2131747279, null);
                                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeAddress) {
                                    pdVar2.S = of6.M0(2131747316, null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                size = arrayList.size();
                                for (i = 0; i < size; i++) {
                                    TLRPC.SecureValueType secureValueType3 = ((TLRPC.TL_secureRequiredType) arrayList.get(i)).type;
                                    if (secureValueType3 instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                        arrayList2.add(of6.M0(2131747329, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassport) {
                                        arrayList2.add(of6.M0(2131747328, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                        arrayList2.add(of6.M0(2131747331, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                        arrayList2.add(of6.M0(2131747334, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                                        arrayList2.add(of6.M0(2131747336, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                                        arrayList2.add(of6.M0(2131747338, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                                        arrayList2.add(of6.M0(2131747340, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                                        arrayList2.add(of6.M0(2131747324, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                                        arrayList2.add(of6.M0(2131747326, null));
                                    }
                                }
                                alertDialog$Builder3.e((CharSequence[]) arrayList2.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: x48
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i3) {
                                        ArrayList arrayList3 = arrayList;
                                        a68.this.H1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                                    }
                                });
                                a68Var.showDialog(pdVar2);
                                break;
                            }
                        } else {
                            boolean z3 = secureValueType instanceof TLRPC.TL_secureValueTypePhone;
                            if ((z3 || (secureValueType instanceof TLRPC.TL_secureValueTypeEmail)) && a68Var.l1(tL_secureRequiredType2, false) != null) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(a68Var.getParentActivity());
                                alertDialog$Builder4.j(of6.M0(2131747545, null), new ih((Object) a68Var, (Object) tL_secureRequiredType2, z2, (byte) 11));
                                alertDialog$Builder4.g(of6.M0(2131752562, null), null);
                                String M02 = of6.M0(R.string.AppName, null);
                                pd pdVar3 = alertDialog$Builder4.a;
                                pdVar3.S = M02;
                                pdVar3.U = of6.M0(z3 ? 2131747299 : 2131747302, null);
                                a68Var.showDialog(pdVar3);
                                break;
                            }
                        }
                        a68Var.H1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                        break;
                    }
                }
                tL_secureRequiredType = null;
                secureValueType = tL_secureRequiredType2.type;
                if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
                }
                if (tL_secureRequiredType == null) {
                    AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(a68Var.getParentActivity());
                    alertDialog$Builder32.j(of6.M0(2131752562, null), null);
                    TLRPC.SecureValueType secureValueType22 = tL_secureRequiredType2.type;
                    z = secureValueType22 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                    pd pdVar22 = alertDialog$Builder32.a;
                    if (!z) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    size = arrayList.size();
                    while (i < size) {
                    }
                    alertDialog$Builder32.e((CharSequence[]) arrayList22.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: x48
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ArrayList arrayList3 = arrayList;
                            a68.this.H1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                        }
                    });
                    a68Var.showDialog(pdVar22);
                }
                a68Var.H1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                break;
            case 2:
                ((p) obj3).t0((t31) obj2, z2, (TLRPC.Message) obj);
                break;
            case 3:
                ((p) obj3).r0((t31) obj2, z2, (TLRPC.Message[]) obj);
                break;
            case 4:
                hb8 hb8Var = (hb8) obj3;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(storyItem);
                nb8 nb8Var = hb8Var.x;
                wbb O1 = yg7.s1(nb8Var.w2).O1();
                long j = nb8Var.v1;
                boolean z4 = this.b;
                O1.r0(j, arrayList3, z4, new yw1(hb8Var, storyItem, z4, (w73) obj));
                hb8 hb8Var2 = nb8Var.n1;
                if (hb8Var2 != null) {
                    hb8Var2.a();
                    break;
                }
                break;
            case 5:
                cq8 cq8Var = (cq8) obj3;
                e eVar = (e) obj2;
                yq8 yq8Var = (yq8) obj;
                if (eVar instanceof bw1) {
                    bw1 bw1Var = (bw1) eVar;
                    bw1Var.M5(true);
                    d51 d51Var = bw1Var.Y1;
                    if (d51Var != null) {
                        d51Var.W(true);
                    }
                }
                e Q = LaunchActivity.Q();
                int i3 = 0;
                while (i3 < 2) {
                    e eVar2 = i3 == 0 ? eVar : Q;
                    if (eVar2 != null && eVar2.getLastStoryViewer() != null) {
                        gib lastStoryViewer = eVar2.getLastStoryViewer();
                        Dialog dialog = lastStoryViewer.v0;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        xg0 xg0Var = lastStoryViewer.w0;
                        if (xg0Var != null) {
                            xg0Var.dismiss();
                        }
                        nb8 x = lastStoryViewer.x();
                        if (x != null) {
                            q99 q99Var = x.Z1;
                            if (q99Var != null && q99Var.getReactionsWindow() != null) {
                                x.Z1.getReactionsWindow().d();
                            }
                            la8 la8Var = x.T2;
                            if (la8Var != null) {
                                la8Var.dismiss();
                            }
                            x.I0();
                        }
                    }
                    if (eVar2 != null && eVar2.getVisibleDialog() != null) {
                        eVar2.getVisibleDialog().dismiss();
                    }
                    i3++;
                }
                if (z2 || cq8Var.v1) {
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(yq8Var.a));
                    if (eVar instanceof mwb) {
                        yg0 yg0Var = new yg0();
                        yg0Var.a = true;
                        eVar.showAsSheet(premiumPreviewFragment, yg0Var);
                    } else if (eVar != null) {
                        eVar.presentFragment(premiumPreviewFragment);
                    } else {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.presentFragment(premiumPreviewFragment);
                        }
                    }
                } else {
                    PremiumPreviewFragment.o0(eVar, cq8Var.z1, PremiumPreviewFragment.p0(yq8Var.a), null);
                }
                cq8Var.dismiss();
                break;
            default:
                y7b y7bVar = (y7b) obj3;
                rtb rtbVar = (rtb) obj;
                if (((TLRPC.User) obj2).premium) {
                    if (y7bVar.i1) {
                        y7bVar.dismiss();
                        fk3 fk3Var = y7bVar.k1;
                        if (fk3Var != null) {
                            fk3Var.a(false);
                            break;
                        }
                    } else {
                        wbb O12 = yg7.s1(y7bVar.a).O1();
                        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = O12.B;
                        if (tL_storiesStealthMode == null || ConnectionsManager.getInstance(y7bVar.a).getCurrentTime() > tL_storiesStealthMode.cooldown_until_date) {
                            TL_stories.TL_stories_activateStealthMode tL_stories_activateStealthMode = new TL_stories.TL_stories_activateStealthMode();
                            tL_stories_activateStealthMode.future = true;
                            tL_stories_activateStealthMode.past = true;
                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode2 = new TL_stories.TL_storiesStealthMode();
                            tL_storiesStealthMode2.flags |= 3;
                            int currentTime = ConnectionsManager.getInstance(y7bVar.a).getCurrentTime();
                            ju2 ju2Var = yg7.s1(y7bVar.a).l4.o3;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            tL_storiesStealthMode2.cooldown_until_date = currentTime + ((int) ju2Var.g(timeUnit));
                            tL_storiesStealthMode2.active_until_date = ConnectionsManager.getInstance(y7bVar.a).getCurrentTime() + ((int) yg7.s1(y7bVar.a).l4.n3.g(timeUnit));
                            O12.h0(tL_storiesStealthMode2);
                            ConnectionsManager.getInstance(y7bVar.a).sendRequest(tL_stories_activateStealthMode, new ng2((byte) 8));
                            try {
                                y7bVar.b.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            y7bVar.dismiss();
                            if (!z2) {
                                y7b.y0();
                            }
                            fk3 fk3Var2 = y7bVar.k1;
                            if (fk3Var2 != null) {
                                fk3Var2.a(true);
                                break;
                            }
                        } else if (y7bVar.i1) {
                            y7bVar.dismiss();
                            fk3 fk3Var3 = y7bVar.k1;
                            if (fk3Var3 != null) {
                                fk3Var3.a(false);
                                break;
                            }
                        } else {
                            new b41(y7bVar.c, rtbVar).t(ol.T2(of6.M0(2131744527, null)), null).k(true);
                            break;
                        }
                    }
                } else {
                    y7bVar.dismiss();
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        Q2.showDialog(new cq8(Q2, 14, false));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ d93(y7b y7bVar, TLRPC.User user, int i, rtb rtbVar) {
        this.a = (byte) 6;
        this.c = y7bVar;
        this.d = user;
        this.b = i;
        this.e = rtbVar;
    }

    public /* synthetic */ d93(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
