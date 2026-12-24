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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jc3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jc3(g76 g76Var, boolean z, x18 x18Var, String str) {
        this.a = (byte) 1;
        this.d = g76Var;
        this.b = z;
        this.e = x18Var;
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
                if (!TextUtils.equals(yxa.c0, str)) {
                    if (z2) {
                        yxa.c0 = str;
                        yxa.z();
                        yxa.a = false;
                        dataSettingsActivity.A0(dataSettingsActivity.n);
                        wz5.z().e(new gc3(dataSettingsActivity, b2));
                        alertDialog$Builder.a.M0.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dataSettingsActivity.getParentActivity());
                        String M0 = xo6.M0(2131751524, null);
                        ef efVar = alertDialog$Builder2.a;
                        efVar.V = M0;
                        efVar.X = xo6.M0(2131745398, null);
                        alertDialog$Builder2.j(xo6.M0(2131746306, null), new ez2(dataSettingsActivity, str, alertDialog$Builder, b3));
                        j19.z(null, 2131753710, alertDialog$Builder2, null);
                        break;
                    }
                }
                break;
            case 1:
                x18 x18Var = (x18) obj;
                String str2 = (String) obj2;
                ((g76) obj3).v();
                if (!z2 && x18Var != null) {
                    x18Var.a(str2);
                    break;
                }
                break;
            case 2:
                final wh8 wh8Var = (wh8) obj3;
                final ArrayList arrayList = (ArrayList) obj2;
                final TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) obj;
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (0; i2 < size2; i2 + 1) {
                        tL_secureRequiredType = (TLRPC.TL_secureRequiredType) arrayList.get(i2);
                        i2 = (wh8Var.t1(tL_secureRequiredType, false) == null && size2 != 1) ? i2 + 1 : 0;
                        secureValueType = tL_secureRequiredType2.type;
                        if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) || (secureValueType instanceof TLRPC.TL_secureValueTypeAddress)) {
                            if (tL_secureRequiredType == null && arrayList != null && !arrayList.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(wh8Var.getParentActivity());
                                alertDialog$Builder3.j(xo6.M0(2131752532, null), null);
                                TLRPC.SecureValueType secureValueType2 = tL_secureRequiredType2.type;
                                z = secureValueType2 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                                ef efVar2 = alertDialog$Builder3.a;
                                if (!z) {
                                    efVar2.V = xo6.M0(2131747127, null);
                                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeAddress) {
                                    efVar2.V = xo6.M0(2131747164, null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                size = arrayList.size();
                                for (i = 0; i < size; i++) {
                                    TLRPC.SecureValueType secureValueType3 = ((TLRPC.TL_secureRequiredType) arrayList.get(i)).type;
                                    if (secureValueType3 instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                        arrayList2.add(xo6.M0(2131747177, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassport) {
                                        arrayList2.add(xo6.M0(2131747176, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                        arrayList2.add(xo6.M0(2131747179, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                        arrayList2.add(xo6.M0(2131747182, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                                        arrayList2.add(xo6.M0(2131747184, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                                        arrayList2.add(xo6.M0(2131747186, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                                        arrayList2.add(xo6.M0(2131747188, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                                        arrayList2.add(xo6.M0(2131747172, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                                        arrayList2.add(xo6.M0(2131747174, null));
                                    }
                                }
                                alertDialog$Builder3.e((CharSequence[]) arrayList2.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: tg8
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i3) {
                                        ArrayList arrayList3 = arrayList;
                                        wh8.this.P1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                                    }
                                });
                                wh8Var.showDialog(efVar2);
                                break;
                            }
                        } else {
                            boolean z3 = secureValueType instanceof TLRPC.TL_secureValueTypePhone;
                            if ((z3 || (secureValueType instanceof TLRPC.TL_secureValueTypeEmail)) && wh8Var.t1(tL_secureRequiredType2, false) != null) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(wh8Var.getParentActivity());
                                alertDialog$Builder4.j(xo6.M0(2131747393, null), new wi((Object) wh8Var, (Object) tL_secureRequiredType2, z2, (byte) 11));
                                alertDialog$Builder4.g(xo6.M0(2131752532, null), null);
                                String M02 = xo6.M0(R.string.AppName, null);
                                ef efVar3 = alertDialog$Builder4.a;
                                efVar3.V = M02;
                                efVar3.X = xo6.M0(z3 ? 2131747147 : 2131747150, null);
                                wh8Var.showDialog(efVar3);
                                break;
                            }
                        }
                        wh8Var.P1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                        break;
                    }
                }
                tL_secureRequiredType = null;
                secureValueType = tL_secureRequiredType2.type;
                if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
                }
                if (tL_secureRequiredType == null) {
                    AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(wh8Var.getParentActivity());
                    alertDialog$Builder32.j(xo6.M0(2131752532, null), null);
                    TLRPC.SecureValueType secureValueType22 = tL_secureRequiredType2.type;
                    z = secureValueType22 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                    ef efVar22 = alertDialog$Builder32.a;
                    if (!z) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    size = arrayList.size();
                    while (i < size) {
                    }
                    alertDialog$Builder32.e((CharSequence[]) arrayList22.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: tg8
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ArrayList arrayList3 = arrayList;
                            wh8.this.P1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                        }
                    });
                    wh8Var.showDialog(efVar22);
                }
                wh8Var.P1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                break;
            case 3:
                ((p) obj3).B0((w51) obj2, z2, (TLRPC.Message) obj);
                break;
            case 4:
                ((p) obj3).z0((w51) obj2, z2, (TLRPC.Message[]) obj);
                break;
            case 5:
                en8 en8Var = (en8) obj3;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(storyItem);
                jn8 jn8Var = en8Var.x;
                upb R1 = pq7.v1(jn8Var.g2).R1();
                long j = jn8Var.f1;
                boolean z4 = this.b;
                R1.r0(j, arrayList3, z4, new yy1(en8Var, storyItem, z4, (cb3) obj));
                en8 en8Var2 = jn8Var.X0;
                if (en8Var2 != null) {
                    en8Var2.a();
                    break;
                }
                break;
            case 6:
                z19 z19Var = (z19) obj3;
                e eVar = (e) obj2;
                w29 w29Var = (w29) obj;
                if (eVar instanceof yx1) {
                    yx1 yx1Var = (yx1) eVar;
                    yx1Var.S5(true);
                    f71 f71Var = yx1Var.c2;
                    if (f71Var != null) {
                        f71Var.V(true);
                    }
                }
                e R = LaunchActivity.R();
                int i3 = 0;
                while (i3 < 2) {
                    e eVar2 = i3 == 0 ? eVar : R;
                    if (eVar2 != null && eVar2.getLastStoryViewer() != null) {
                        lwb lastStoryViewer = eVar2.getLastStoryViewer();
                        Dialog dialog = lastStoryViewer.y0;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        vi0 vi0Var = lastStoryViewer.z0;
                        if (vi0Var != null) {
                            vi0Var.dismiss();
                        }
                        jn8 w = lastStoryViewer.w();
                        if (w != null) {
                            bm9 bm9Var = w.J1;
                            if (bm9Var != null && bm9Var.getReactionsWindow() != null) {
                                w.J1.getReactionsWindow().d();
                            }
                            jm8 jm8Var = w.D2;
                            if (jm8Var != null) {
                                jm8Var.dismiss();
                            }
                            w.A0();
                        }
                    }
                    if (eVar2 != null && eVar2.getVisibleDialog() != null) {
                        eVar2.getVisibleDialog().dismiss();
                    }
                    i3++;
                }
                if (z2 || z19Var.y1) {
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, PremiumPreviewFragment.x0(w29Var.a));
                    if (eVar instanceof hbc) {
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
                    PremiumPreviewFragment.w0(eVar, z19Var.C1, PremiumPreviewFragment.x0(w29Var.a), null);
                }
                z19Var.dismiss();
                break;
            default:
                vlb vlbVar = (vlb) obj3;
                h8c h8cVar = (h8c) obj;
                if (((TLRPC.User) obj2).premium) {
                    if (vlbVar.l1) {
                        vlbVar.dismiss();
                        uo3 uo3Var = vlbVar.n1;
                        if (uo3Var != null) {
                            uo3Var.a(false);
                            break;
                        }
                    } else {
                        upb R12 = pq7.v1(vlbVar.a).R1();
                        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = R12.B;
                        if (tL_storiesStealthMode == null || ConnectionsManager.getInstance(vlbVar.a).getCurrentTime() > tL_storiesStealthMode.cooldown_until_date) {
                            TLMethod_stories_activateStealthMode tLMethod_stories_activateStealthMode = new TLMethod_stories_activateStealthMode();
                            tLMethod_stories_activateStealthMode.future = true;
                            tLMethod_stories_activateStealthMode.past = true;
                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode2 = new TL_stories.TL_storiesStealthMode();
                            tL_storiesStealthMode2.flags |= 3;
                            int currentTime = ConnectionsManager.getInstance(vlbVar.a).getCurrentTime();
                            nx2 nx2Var = pq7.v1(vlbVar.a).r4.t3;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            tL_storiesStealthMode2.cooldown_until_date = currentTime + ((int) nx2Var.g(timeUnit));
                            tL_storiesStealthMode2.active_until_date = ConnectionsManager.getInstance(vlbVar.a).getCurrentTime() + ((int) pq7.v1(vlbVar.a).r4.s3.g(timeUnit));
                            R12.h0(tL_storiesStealthMode2);
                            ConnectionsManager.getInstance(vlbVar.a).sendRequest(tLMethod_stories_activateStealthMode, new lj2((byte) 8));
                            try {
                                vlbVar.b.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            vlbVar.dismiss();
                            if (!z2) {
                                vlb.z0();
                            }
                            uo3 uo3Var2 = vlbVar.n1;
                            if (uo3Var2 != null) {
                                uo3Var2.a(true);
                                break;
                            }
                        } else if (vlbVar.l1) {
                            vlbVar.dismiss();
                            uo3 uo3Var3 = vlbVar.n1;
                            if (uo3Var3 != null) {
                                uo3Var3.a(false);
                                break;
                            }
                        } else {
                            new d61(vlbVar.c, h8cVar).t(cn.W2(xo6.M0(2131744334, null)), null).k(true);
                            break;
                        }
                    }
                } else {
                    vlbVar.dismiss();
                    e R2 = LaunchActivity.R();
                    if (R2 != null) {
                        R2.showDialog(new z19(R2, 14, false));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ jc3(wh8 wh8Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 2;
        this.d = wh8Var;
        this.c = arrayList;
        this.e = tL_secureRequiredType;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jc3(vlb vlbVar, TLRPC.User user, int i, h8c h8cVar) {
        this.a = (byte) 7;
        this.d = vlbVar;
        this.c = user;
        this.b = i;
        this.e = h8cVar;
    }

    public /* synthetic */ jc3(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
