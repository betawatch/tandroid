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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n73 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ n73(z28 z28Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 1;
        this.c = z28Var;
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
                if (!TextUtils.equals(kha.e0, str)) {
                    if (z2) {
                        kha.e0 = str;
                        kha.x();
                        kha.a = false;
                        dataSettingsActivity.q0(dataSettingsActivity.n);
                        ho5.z().e(new k73(dataSettingsActivity, b2));
                        alertDialog$Builder.a.M0.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dataSettingsActivity.getParentActivity());
                        String M0 = sc6.M0(2131751558, null);
                        hd hdVar = alertDialog$Builder2.a;
                        hdVar.S = M0;
                        hdVar.U = sc6.M0(2131745559, null);
                        alertDialog$Builder2.j(sc6.M0(2131746464, null), new ou2(dataSettingsActivity, str, alertDialog$Builder, b3));
                        km8.y(null, 2131753741, alertDialog$Builder2, null);
                        break;
                    }
                }
                break;
            case 1:
                final z28 z28Var = (z28) obj3;
                final ArrayList arrayList = (ArrayList) obj2;
                final TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) obj;
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (0; i2 < size2; i2 + 1) {
                        tL_secureRequiredType = (TLRPC.TL_secureRequiredType) arrayList.get(i2);
                        i2 = (z28Var.k1(tL_secureRequiredType, false) == null && size2 != 1) ? i2 + 1 : 0;
                        secureValueType = tL_secureRequiredType2.type;
                        if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) || (secureValueType instanceof TLRPC.TL_secureValueTypeAddress)) {
                            if (tL_secureRequiredType == null && arrayList != null && !arrayList.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(z28Var.getParentActivity());
                                alertDialog$Builder3.j(sc6.M0(2131752562, null), null);
                                TLRPC.SecureValueType secureValueType2 = tL_secureRequiredType2.type;
                                z = secureValueType2 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                                hd hdVar2 = alertDialog$Builder3.a;
                                if (!z) {
                                    hdVar2.S = sc6.M0(2131747284, null);
                                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeAddress) {
                                    hdVar2.S = sc6.M0(2131747321, null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                size = arrayList.size();
                                for (i = 0; i < size; i++) {
                                    TLRPC.SecureValueType secureValueType3 = ((TLRPC.TL_secureRequiredType) arrayList.get(i)).type;
                                    if (secureValueType3 instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                        arrayList2.add(sc6.M0(2131747334, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassport) {
                                        arrayList2.add(sc6.M0(2131747333, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                        arrayList2.add(sc6.M0(2131747336, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                        arrayList2.add(sc6.M0(2131747339, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                                        arrayList2.add(sc6.M0(2131747341, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                                        arrayList2.add(sc6.M0(2131747343, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                                        arrayList2.add(sc6.M0(2131747345, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                                        arrayList2.add(sc6.M0(2131747329, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                                        arrayList2.add(sc6.M0(2131747331, null));
                                    }
                                }
                                alertDialog$Builder3.e((CharSequence[]) arrayList2.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: x18
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i3) {
                                        ArrayList arrayList3 = arrayList;
                                        z28.this.G1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                                    }
                                });
                                z28Var.showDialog(hdVar2);
                                break;
                            }
                        } else {
                            boolean z3 = secureValueType instanceof TLRPC.TL_secureValueTypePhone;
                            if ((z3 || (secureValueType instanceof TLRPC.TL_secureValueTypeEmail)) && z28Var.k1(tL_secureRequiredType2, false) != null) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(z28Var.getParentActivity());
                                alertDialog$Builder4.j(sc6.M0(2131747550, null), new ah((Object) z28Var, (Object) tL_secureRequiredType2, z2, (byte) 11));
                                alertDialog$Builder4.g(sc6.M0(2131752562, null), null);
                                String M02 = sc6.M0(R.string.AppName, null);
                                hd hdVar3 = alertDialog$Builder4.a;
                                hdVar3.S = M02;
                                hdVar3.U = sc6.M0(z3 ? 2131747304 : 2131747307, null);
                                z28Var.showDialog(hdVar3);
                                break;
                            }
                        }
                        z28Var.G1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                        break;
                    }
                }
                tL_secureRequiredType = null;
                secureValueType = tL_secureRequiredType2.type;
                if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
                }
                if (tL_secureRequiredType == null) {
                    AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(z28Var.getParentActivity());
                    alertDialog$Builder32.j(sc6.M0(2131752562, null), null);
                    TLRPC.SecureValueType secureValueType22 = tL_secureRequiredType2.type;
                    z = secureValueType22 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                    hd hdVar22 = alertDialog$Builder32.a;
                    if (!z) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    size = arrayList.size();
                    while (i < size) {
                    }
                    alertDialog$Builder32.e((CharSequence[]) arrayList22.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: x18
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ArrayList arrayList3 = arrayList;
                            z28.this.G1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                        }
                    });
                    z28Var.showDialog(hdVar22);
                }
                z28Var.G1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                break;
            case 2:
                ((p) obj3).r0((w21) obj2, z2, (TLRPC.Message) obj);
                break;
            case 3:
                ((p) obj3).p0((w21) obj2, z2, (TLRPC.Message[]) obj);
                break;
            case 4:
                h88 h88Var = (h88) obj3;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(storyItem);
                m88 m88Var = h88Var.x;
                s8b O1 = ce7.s1(m88Var.m2).O1();
                long j = m88Var.l1;
                boolean z4 = this.b;
                O1.r0(j, arrayList3, z4, new zv1(h88Var, storyItem, z4, (g63) obj));
                h88 h88Var2 = m88Var.d1;
                if (h88Var2 != null) {
                    h88Var2.a();
                    break;
                }
                break;
            case 5:
                an8 an8Var = (an8) obj3;
                e eVar = (e) obj2;
                xn8 xn8Var = (xn8) obj;
                if (eVar instanceof cv1) {
                    cv1 cv1Var = (cv1) eVar;
                    cv1Var.L5(true);
                    g41 g41Var = cv1Var.Y1;
                    if (g41Var != null) {
                        g41Var.a(true);
                    }
                }
                e Q = LaunchActivity.Q();
                int i3 = 0;
                while (i3 < 2) {
                    e eVar2 = i3 == 0 ? eVar : Q;
                    if (eVar2 != null && eVar2.getLastStoryViewer() != null) {
                        cfb lastStoryViewer = eVar2.getLastStoryViewer();
                        Dialog dialog = lastStoryViewer.v0;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        ag0 ag0Var = lastStoryViewer.w0;
                        if (ag0Var != null) {
                            ag0Var.dismiss();
                        }
                        m88 w = lastStoryViewer.w();
                        if (w != null) {
                            q69 q69Var = w.P1;
                            if (q69Var != null && q69Var.getReactionsWindow() != null) {
                                w.P1.getReactionsWindow().d();
                            }
                            l78 l78Var = w.J2;
                            if (l78Var != null) {
                                l78Var.dismiss();
                            }
                            w.G0();
                        }
                    }
                    if (eVar2 != null && eVar2.getVisibleDialog() != null) {
                        eVar2.getVisibleDialog().dismiss();
                    }
                    i3++;
                }
                if (z2 || an8Var.z1) {
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, PremiumPreviewFragment.n0(xn8Var.a));
                    if (eVar instanceof ftb) {
                        bg0 bg0Var = new bg0();
                        bg0Var.a = true;
                        eVar.showAsSheet(premiumPreviewFragment, bg0Var);
                    } else if (eVar != null) {
                        eVar.presentFragment(premiumPreviewFragment);
                    } else {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.presentFragment(premiumPreviewFragment);
                        }
                    }
                } else {
                    PremiumPreviewFragment.m0(eVar, an8Var.D1, PremiumPreviewFragment.n0(xn8Var.a), null);
                }
                an8Var.dismiss();
                break;
            default:
                u4b u4bVar = (u4b) obj3;
                kqb kqbVar = (kqb) obj;
                if (((TLRPC.User) obj2).premium) {
                    if (u4bVar.m1) {
                        u4bVar.dismiss();
                        qi3 qi3Var = u4bVar.o1;
                        if (qi3Var != null) {
                            qi3Var.a(false);
                            break;
                        }
                    } else {
                        s8b O12 = ce7.s1(u4bVar.a).O1();
                        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = O12.B;
                        if (tL_storiesStealthMode == null || ConnectionsManager.getInstance(u4bVar.a).getCurrentTime() > tL_storiesStealthMode.cooldown_until_date) {
                            TL_stories.TL_stories_activateStealthMode tL_stories_activateStealthMode = new TL_stories.TL_stories_activateStealthMode();
                            tL_stories_activateStealthMode.future = true;
                            tL_stories_activateStealthMode.past = true;
                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode2 = new TL_stories.TL_storiesStealthMode();
                            tL_storiesStealthMode2.flags |= 3;
                            int currentTime = ConnectionsManager.getInstance(u4bVar.a).getCurrentTime();
                            xs2 xs2Var = ce7.s1(u4bVar.a).l4.m3;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            tL_storiesStealthMode2.cooldown_until_date = currentTime + ((int) xs2Var.g(timeUnit));
                            tL_storiesStealthMode2.active_until_date = ConnectionsManager.getInstance(u4bVar.a).getCurrentTime() + ((int) ce7.s1(u4bVar.a).l4.l3.g(timeUnit));
                            O12.h0(tL_storiesStealthMode2);
                            ConnectionsManager.getInstance(u4bVar.a).sendRequest(tL_stories_activateStealthMode, new gf2((byte) 8));
                            try {
                                u4bVar.b.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            u4bVar.dismiss();
                            if (!z2) {
                                u4b.E0();
                            }
                            qi3 qi3Var2 = u4bVar.o1;
                            if (qi3Var2 != null) {
                                qi3Var2.a(true);
                                break;
                            }
                        } else if (u4bVar.m1) {
                            u4bVar.dismiss();
                            qi3 qi3Var3 = u4bVar.o1;
                            if (qi3Var3 != null) {
                                qi3Var3.a(false);
                                break;
                            }
                        } else {
                            new e31(u4bVar.c, kqbVar).t(gl.T2(sc6.M0(2131744533, null)), null).k(true);
                            break;
                        }
                    }
                } else {
                    u4bVar.dismiss();
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        Q2.showDialog(new an8(Q2, 14, false));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n73(u4b u4bVar, TLRPC.User user, int i, kqb kqbVar) {
        this.a = (byte) 6;
        this.c = u4bVar;
        this.d = user;
        this.b = i;
        this.e = kqbVar;
    }

    public /* synthetic */ n73(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
