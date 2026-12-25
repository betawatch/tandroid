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
import org.telegram.tlgen.TLMethod_stories_activateStealthMode;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.p;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class hc3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hc3(d76 d76Var, boolean z, j18 j18Var, String str) {
        this.a = (byte) 1;
        this.d = d76Var;
        this.b = z;
        this.e = j18Var;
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
                if (!TextUtils.equals(xwa.c0, str)) {
                    if (z2) {
                        xwa.c0 = str;
                        xwa.z();
                        xwa.a = false;
                        dataSettingsActivity.A0(dataSettingsActivity.n);
                        sz5.z().e(new ec3(dataSettingsActivity, b2));
                        alertDialog$Builder.a.M0.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dataSettingsActivity.getParentActivity());
                        String M0 = uo6.M0(2131751524, null);
                        ef efVar = alertDialog$Builder2.a;
                        efVar.V = M0;
                        efVar.X = uo6.M0(2131745401, null);
                        alertDialog$Builder2.j(uo6.M0(2131746309, null), new cz2(dataSettingsActivity, str, alertDialog$Builder, b3));
                        k09.z(null, 2131753710, alertDialog$Builder2, null);
                        break;
                    }
                }
                break;
            case 1:
                j18 j18Var = (j18) obj;
                String str2 = (String) obj2;
                ((d76) obj3).v();
                if (!z2 && j18Var != null) {
                    j18Var.a(str2);
                    break;
                }
                break;
            case 2:
                final wg8 wg8Var = (wg8) obj3;
                final ArrayList arrayList = (ArrayList) obj2;
                final TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) obj;
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (0; i2 < size2; i2 + 1) {
                        tL_secureRequiredType = (TLRPC.TL_secureRequiredType) arrayList.get(i2);
                        i2 = (wg8Var.t1(tL_secureRequiredType, false) == null && size2 != 1) ? i2 + 1 : 0;
                        secureValueType = tL_secureRequiredType2.type;
                        if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) || (secureValueType instanceof TLRPC.TL_secureValueTypeAddress)) {
                            if (tL_secureRequiredType == null && arrayList != null && !arrayList.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(wg8Var.getParentActivity());
                                alertDialog$Builder3.j(uo6.M0(2131752532, null), null);
                                TLRPC.SecureValueType secureValueType2 = tL_secureRequiredType2.type;
                                z = secureValueType2 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                                ef efVar2 = alertDialog$Builder3.a;
                                if (!z) {
                                    efVar2.V = uo6.M0(2131747130, null);
                                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeAddress) {
                                    efVar2.V = uo6.M0(2131747167, null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                size = arrayList.size();
                                for (i = 0; i < size; i++) {
                                    TLRPC.SecureValueType secureValueType3 = ((TLRPC.TL_secureRequiredType) arrayList.get(i)).type;
                                    if (secureValueType3 instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                        arrayList2.add(uo6.M0(2131747180, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassport) {
                                        arrayList2.add(uo6.M0(2131747179, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                        arrayList2.add(uo6.M0(2131747182, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                        arrayList2.add(uo6.M0(2131747185, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                                        arrayList2.add(uo6.M0(2131747187, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                                        arrayList2.add(uo6.M0(2131747189, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                                        arrayList2.add(uo6.M0(2131747191, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                                        arrayList2.add(uo6.M0(2131747175, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                                        arrayList2.add(uo6.M0(2131747177, null));
                                    }
                                }
                                alertDialog$Builder3.e((CharSequence[]) arrayList2.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: tf8
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i3) {
                                        ArrayList arrayList3 = arrayList;
                                        wg8.this.P1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                                    }
                                });
                                wg8Var.showDialog(efVar2);
                                break;
                            }
                        } else {
                            boolean z3 = secureValueType instanceof TLRPC.TL_secureValueTypePhone;
                            if ((z3 || (secureValueType instanceof TLRPC.TL_secureValueTypeEmail)) && wg8Var.t1(tL_secureRequiredType2, false) != null) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(wg8Var.getParentActivity());
                                alertDialog$Builder4.j(uo6.M0(2131747396, null), new wi((Object) wg8Var, (Object) tL_secureRequiredType2, z2, (byte) 11));
                                alertDialog$Builder4.g(uo6.M0(2131752532, null), null);
                                String M02 = uo6.M0(R.string.AppName, null);
                                ef efVar3 = alertDialog$Builder4.a;
                                efVar3.V = M02;
                                efVar3.X = uo6.M0(z3 ? 2131747150 : 2131747153, null);
                                wg8Var.showDialog(efVar3);
                                break;
                            }
                        }
                        wg8Var.P1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                        break;
                    }
                }
                tL_secureRequiredType = null;
                secureValueType = tL_secureRequiredType2.type;
                if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
                }
                if (tL_secureRequiredType == null) {
                    AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(wg8Var.getParentActivity());
                    alertDialog$Builder32.j(uo6.M0(2131752532, null), null);
                    TLRPC.SecureValueType secureValueType22 = tL_secureRequiredType2.type;
                    z = secureValueType22 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                    ef efVar22 = alertDialog$Builder32.a;
                    if (!z) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    size = arrayList.size();
                    while (i < size) {
                    }
                    alertDialog$Builder32.e((CharSequence[]) arrayList22.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: tf8
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ArrayList arrayList3 = arrayList;
                            wg8.this.P1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                        }
                    });
                    wg8Var.showDialog(efVar22);
                }
                wg8Var.P1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                break;
            case 3:
                ((p) obj3).B0((u51) obj2, z2, (TLRPC.Message) obj);
                break;
            case 4:
                ((p) obj3).z0((u51) obj2, z2, (TLRPC.Message[]) obj);
                break;
            case 5:
                em8 em8Var = (em8) obj3;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(storyItem);
                jm8 jm8Var = em8Var.x;
                uob S1 = cq7.w1(jm8Var.g2).S1();
                long j = jm8Var.f1;
                boolean z4 = this.b;
                S1.r0(j, arrayList3, z4, new wy1(em8Var, storyItem, z4, (ab3) obj));
                em8 em8Var2 = jm8Var.X0;
                if (em8Var2 != null) {
                    em8Var2.a();
                    break;
                }
                break;
            case 6:
                a19 a19Var = (a19) obj3;
                e eVar = (e) obj2;
                w19 w19Var = (w19) obj;
                if (eVar instanceof wx1) {
                    wx1 wx1Var = (wx1) eVar;
                    wx1Var.S5(true);
                    d71 d71Var = wx1Var.c2;
                    if (d71Var != null) {
                        d71Var.V(true);
                    }
                }
                e R = LaunchActivity.R();
                int i3 = 0;
                while (i3 < 2) {
                    e eVar2 = i3 == 0 ? eVar : R;
                    if (eVar2 != null && eVar2.getLastStoryViewer() != null) {
                        nvb lastStoryViewer = eVar2.getLastStoryViewer();
                        Dialog dialog = lastStoryViewer.y0;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        vi0 vi0Var = lastStoryViewer.z0;
                        if (vi0Var != null) {
                            vi0Var.dismiss();
                        }
                        jm8 w = lastStoryViewer.w();
                        if (w != null) {
                            bl9 bl9Var = w.J1;
                            if (bl9Var != null && bl9Var.getReactionsWindow() != null) {
                                w.J1.getReactionsWindow().d();
                            }
                            jl8 jl8Var = w.D2;
                            if (jl8Var != null) {
                                jl8Var.dismiss();
                            }
                            w.A0();
                        }
                    }
                    if (eVar2 != null && eVar2.getVisibleDialog() != null) {
                        eVar2.getVisibleDialog().dismiss();
                    }
                    i3++;
                }
                if (z2 || a19Var.y1) {
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, PremiumPreviewFragment.x0(w19Var.a));
                    if (eVar instanceof y9c) {
                        wi0 wi0Var = new wi0();
                        wi0Var.a = true;
                        eVar.showAsSheet(premiumPreviewFragment, wi0Var);
                    } else if (eVar != null) {
                        eVar.presentFragment(premiumPreviewFragment);
                    } else {
                        e T = LaunchActivity.T();
                        if (T != null) {
                            T.presentFragment(premiumPreviewFragment);
                        }
                    }
                } else {
                    PremiumPreviewFragment.w0(eVar, a19Var.C1, PremiumPreviewFragment.x0(w19Var.a), null);
                }
                a19Var.dismiss();
                break;
            default:
                wkb wkbVar = (wkb) obj3;
                z6c z6cVar = (z6c) obj;
                if (((TLRPC.User) obj2).premium) {
                    if (wkbVar.l1) {
                        wkbVar.dismiss();
                        so3 so3Var = wkbVar.n1;
                        if (so3Var != null) {
                            so3Var.a(false);
                            break;
                        }
                    } else {
                        uob S12 = cq7.w1(wkbVar.a).S1();
                        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = S12.B;
                        if (tL_storiesStealthMode == null || ConnectionsManager.getInstance(wkbVar.a).getCurrentTime() > tL_storiesStealthMode.cooldown_until_date) {
                            TLMethod_stories_activateStealthMode tLMethod_stories_activateStealthMode = new TLMethod_stories_activateStealthMode();
                            tLMethod_stories_activateStealthMode.future = true;
                            tLMethod_stories_activateStealthMode.past = true;
                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode2 = new TL_stories.TL_storiesStealthMode();
                            tL_storiesStealthMode2.flags |= 3;
                            int currentTime = ConnectionsManager.getInstance(wkbVar.a).getCurrentTime();
                            lx2 lx2Var = cq7.w1(wkbVar.a).r4.t3;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            tL_storiesStealthMode2.cooldown_until_date = currentTime + ((int) lx2Var.g(timeUnit));
                            tL_storiesStealthMode2.active_until_date = ConnectionsManager.getInstance(wkbVar.a).getCurrentTime() + ((int) cq7.w1(wkbVar.a).r4.s3.g(timeUnit));
                            S12.h0(tL_storiesStealthMode2);
                            ConnectionsManager.getInstance(wkbVar.a).sendRequest(tLMethod_stories_activateStealthMode, new jj2((byte) 8));
                            try {
                                wkbVar.b.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            wkbVar.dismiss();
                            if (!z2) {
                                wkb.z0();
                            }
                            so3 so3Var2 = wkbVar.n1;
                            if (so3Var2 != null) {
                                so3Var2.a(true);
                                break;
                            }
                        } else if (wkbVar.l1) {
                            wkbVar.dismiss();
                            so3 so3Var3 = wkbVar.n1;
                            if (so3Var3 != null) {
                                so3Var3.a(false);
                                break;
                            }
                        } else {
                            new b61(wkbVar.c, z6cVar).t(cn.W2(uo6.M0(2131744337, null)), null).k(true);
                            break;
                        }
                    }
                } else {
                    wkbVar.dismiss();
                    e R2 = LaunchActivity.R();
                    if (R2 != null) {
                        R2.showDialog(new a19(R2, 14, false));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ hc3(wg8 wg8Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 2;
        this.d = wg8Var;
        this.c = arrayList;
        this.e = tL_secureRequiredType;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hc3(wkb wkbVar, TLRPC.User user, int i, z6c z6cVar) {
        this.a = (byte) 7;
        this.d = wkbVar;
        this.c = user;
        this.b = i;
        this.e = z6cVar;
    }

    public /* synthetic */ hc3(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
