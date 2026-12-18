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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fb3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fb3(y56 y56Var, boolean z, k08 k08Var, String str) {
        this.a = (byte) 1;
        this.d = y56Var;
        this.b = z;
        this.e = k08Var;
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
                if (!TextUtils.equals(hwa.d0, str)) {
                    if (z2) {
                        hwa.d0 = str;
                        hwa.x();
                        hwa.a = false;
                        dataSettingsActivity.A0(dataSettingsActivity.n);
                        py5.z().e(new cb3(dataSettingsActivity, b2));
                        alertDialog$Builder.a.M0.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dataSettingsActivity.getParentActivity());
                        String M0 = on6.M0(2131751560, null);
                        ee eeVar = alertDialog$Builder2.a;
                        eeVar.V = M0;
                        eeVar.X = on6.M0(2131745443, null);
                        alertDialog$Builder2.j(on6.M0(2131746351, null), new by2(dataSettingsActivity, str, alertDialog$Builder, b3));
                        wz8.z(null, 2131753742, alertDialog$Builder2, null);
                        break;
                    }
                }
                break;
            case 1:
                k08 k08Var = (k08) obj;
                String str2 = (String) obj2;
                ((y56) obj3).v();
                if (!z2 && k08Var != null) {
                    k08Var.a(str2);
                    break;
                }
                break;
            case 2:
                final lg8 lg8Var = (lg8) obj3;
                final ArrayList arrayList = (ArrayList) obj2;
                final TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) obj;
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (0; i2 < size2; i2 + 1) {
                        tL_secureRequiredType = (TLRPC.TL_secureRequiredType) arrayList.get(i2);
                        i2 = (lg8Var.t1(tL_secureRequiredType, false) == null && size2 != 1) ? i2 + 1 : 0;
                        secureValueType = tL_secureRequiredType2.type;
                        if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) || (secureValueType instanceof TLRPC.TL_secureValueTypeAddress)) {
                            if (tL_secureRequiredType == null && arrayList != null && !arrayList.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(lg8Var.getParentActivity());
                                alertDialog$Builder3.j(on6.M0(2131752564, null), null);
                                TLRPC.SecureValueType secureValueType2 = tL_secureRequiredType2.type;
                                z = secureValueType2 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                                ee eeVar2 = alertDialog$Builder3.a;
                                if (!z) {
                                    eeVar2.V = on6.M0(2131747171, null);
                                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeAddress) {
                                    eeVar2.V = on6.M0(2131747208, null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                size = arrayList.size();
                                for (i = 0; i < size; i++) {
                                    TLRPC.SecureValueType secureValueType3 = ((TLRPC.TL_secureRequiredType) arrayList.get(i)).type;
                                    if (secureValueType3 instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                        arrayList2.add(on6.M0(2131747221, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassport) {
                                        arrayList2.add(on6.M0(2131747220, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                        arrayList2.add(on6.M0(2131747223, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                        arrayList2.add(on6.M0(2131747226, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                                        arrayList2.add(on6.M0(2131747228, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                                        arrayList2.add(on6.M0(2131747230, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                                        arrayList2.add(on6.M0(2131747232, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                                        arrayList2.add(on6.M0(2131747216, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                                        arrayList2.add(on6.M0(2131747218, null));
                                    }
                                }
                                alertDialog$Builder3.e((CharSequence[]) arrayList2.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: ff8
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i3) {
                                        ArrayList arrayList3 = arrayList;
                                        lg8.this.P1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                                    }
                                });
                                lg8Var.showDialog(eeVar2);
                                break;
                            }
                        } else {
                            boolean z3 = secureValueType instanceof TLRPC.TL_secureValueTypePhone;
                            if ((z3 || (secureValueType instanceof TLRPC.TL_secureValueTypeEmail)) && lg8Var.t1(tL_secureRequiredType2, false) != null) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(lg8Var.getParentActivity());
                                alertDialog$Builder4.j(on6.M0(2131747437, null), new wh((Object) lg8Var, (Object) tL_secureRequiredType2, z2, (byte) 11));
                                alertDialog$Builder4.g(on6.M0(2131752564, null), null);
                                String M02 = on6.M0(R.string.AppName, null);
                                ee eeVar3 = alertDialog$Builder4.a;
                                eeVar3.V = M02;
                                eeVar3.X = on6.M0(z3 ? 2131747191 : 2131747194, null);
                                lg8Var.showDialog(eeVar3);
                                break;
                            }
                        }
                        lg8Var.P1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                        break;
                    }
                }
                tL_secureRequiredType = null;
                secureValueType = tL_secureRequiredType2.type;
                if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
                }
                if (tL_secureRequiredType == null) {
                    AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(lg8Var.getParentActivity());
                    alertDialog$Builder32.j(on6.M0(2131752564, null), null);
                    TLRPC.SecureValueType secureValueType22 = tL_secureRequiredType2.type;
                    z = secureValueType22 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                    ee eeVar22 = alertDialog$Builder32.a;
                    if (!z) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    size = arrayList.size();
                    while (i < size) {
                    }
                    alertDialog$Builder32.e((CharSequence[]) arrayList22.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: ff8
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ArrayList arrayList3 = arrayList;
                            lg8.this.P1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                        }
                    });
                    lg8Var.showDialog(eeVar22);
                }
                lg8Var.P1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                break;
            case 3:
                ((p) obj3).B0((w41) obj2, z2, (TLRPC.Message) obj);
                break;
            case 4:
                ((p) obj3).y0((w41) obj2, z2, (TLRPC.Message[]) obj);
                break;
            case 5:
                sl8 sl8Var = (sl8) obj3;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(storyItem);
                xl8 xl8Var = sl8Var.x;
                vnb O1 = ep7.s1(xl8Var.g2).O1();
                long j = xl8Var.f1;
                boolean z4 = this.b;
                O1.r0(j, arrayList3, z4, new ay1(sl8Var, storyItem, z4, (y93) obj));
                sl8 sl8Var2 = xl8Var.X0;
                if (sl8Var2 != null) {
                    sl8Var2.a();
                    break;
                }
                break;
            case 6:
                m09 m09Var = (m09) obj3;
                e eVar = (e) obj2;
                j19 j19Var = (j19) obj;
                if (eVar instanceof zw1) {
                    zw1 zw1Var = (zw1) eVar;
                    zw1Var.S5(true);
                    f61 f61Var = zw1Var.b2;
                    if (f61Var != null) {
                        f61Var.V(true);
                    }
                }
                e Q = LaunchActivity.Q();
                int i3 = 0;
                while (i3 < 2) {
                    e eVar2 = i3 == 0 ? eVar : Q;
                    if (eVar2 != null && eVar2.getLastStoryViewer() != null) {
                        kub lastStoryViewer = eVar2.getLastStoryViewer();
                        Dialog dialog = lastStoryViewer.y0;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        uh0 uh0Var = lastStoryViewer.z0;
                        if (uh0Var != null) {
                            uh0Var.dismiss();
                        }
                        xl8 x = lastStoryViewer.x();
                        if (x != null) {
                            hk9 hk9Var = x.J1;
                            if (hk9Var != null && hk9Var.getReactionsWindow() != null) {
                                x.J1.getReactionsWindow().d();
                            }
                            xk8 xk8Var = x.D2;
                            if (xk8Var != null) {
                                xk8Var.dismiss();
                            }
                            x.A0();
                        }
                    }
                    if (eVar2 != null && eVar2.getVisibleDialog() != null) {
                        eVar2.getVisibleDialog().dismiss();
                    }
                    i3++;
                }
                if (z2 || m09Var.y1) {
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, PremiumPreviewFragment.w0(j19Var.a));
                    if (eVar instanceof f9c) {
                        vh0 vh0Var = new vh0();
                        vh0Var.a = true;
                        eVar.showAsSheet(premiumPreviewFragment, vh0Var);
                    } else if (eVar != null) {
                        eVar.presentFragment(premiumPreviewFragment);
                    } else {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.presentFragment(premiumPreviewFragment);
                        }
                    }
                } else {
                    PremiumPreviewFragment.v0(eVar, m09Var.C1, PremiumPreviewFragment.w0(j19Var.a), null);
                }
                m09Var.dismiss();
                break;
            default:
                xjb xjbVar = (xjb) obj3;
                f6c f6cVar = (f6c) obj;
                if (((TLRPC.User) obj2).premium) {
                    if (xjbVar.l1) {
                        xjbVar.dismiss();
                        pn3 pn3Var = xjbVar.n1;
                        if (pn3Var != null) {
                            pn3Var.a(false);
                            break;
                        }
                    } else {
                        vnb O12 = ep7.s1(xjbVar.a).O1();
                        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = O12.B;
                        if (tL_storiesStealthMode == null || ConnectionsManager.getInstance(xjbVar.a).getCurrentTime() > tL_storiesStealthMode.cooldown_until_date) {
                            TL_stories.TL_stories_activateStealthMode tL_stories_activateStealthMode = new TL_stories.TL_stories_activateStealthMode();
                            tL_stories_activateStealthMode.future = true;
                            tL_stories_activateStealthMode.past = true;
                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode2 = new TL_stories.TL_storiesStealthMode();
                            tL_storiesStealthMode2.flags |= 3;
                            int currentTime = ConnectionsManager.getInstance(xjbVar.a).getCurrentTime();
                            kw2 kw2Var = ep7.s1(xjbVar.a).q4.o3;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            tL_storiesStealthMode2.cooldown_until_date = currentTime + ((int) kw2Var.g(timeUnit));
                            tL_storiesStealthMode2.active_until_date = ConnectionsManager.getInstance(xjbVar.a).getCurrentTime() + ((int) ep7.s1(xjbVar.a).q4.n3.g(timeUnit));
                            O12.h0(tL_storiesStealthMode2);
                            ConnectionsManager.getInstance(xjbVar.a).sendRequest(tL_stories_activateStealthMode, new hi2((byte) 8));
                            try {
                                xjbVar.b.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            xjbVar.dismiss();
                            if (!z2) {
                                xjb.x0();
                            }
                            pn3 pn3Var2 = xjbVar.n1;
                            if (pn3Var2 != null) {
                                pn3Var2.a(true);
                                break;
                            }
                        } else if (xjbVar.l1) {
                            xjbVar.dismiss();
                            pn3 pn3Var3 = xjbVar.n1;
                            if (pn3Var3 != null) {
                                pn3Var3.a(false);
                                break;
                            }
                        } else {
                            new d51(xjbVar.c, f6cVar).t(cm.V2(on6.M0(2131744408, null)), null).k(true);
                            break;
                        }
                    }
                } else {
                    xjbVar.dismiss();
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        Q2.showDialog(new m09(Q2, 14, false));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ fb3(lg8 lg8Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 2;
        this.d = lg8Var;
        this.c = arrayList;
        this.e = tL_secureRequiredType;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fb3(xjb xjbVar, TLRPC.User user, int i, f6c f6cVar) {
        this.a = (byte) 7;
        this.d = xjbVar;
        this.c = user;
        this.b = i;
        this.e = f6cVar;
    }

    public /* synthetic */ fb3(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
