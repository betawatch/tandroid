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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m83 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ m83(j38 j38Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 1;
        this.c = j38Var;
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
                if (!TextUtils.equals(rha.e0, str)) {
                    if (z2) {
                        rha.e0 = str;
                        rha.x();
                        rha.a = false;
                        dataSettingsActivity.s0(dataSettingsActivity.n);
                        dp5.z().e(new j83(dataSettingsActivity, b2));
                        alertDialog$Builder.a.M0.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dataSettingsActivity.getParentActivity());
                        String M0 = nd6.M0(2131751534, null);
                        ie ieVar = alertDialog$Builder2.a;
                        ieVar.S = M0;
                        ieVar.U = nd6.M0(2131745535, null);
                        alertDialog$Builder2.j(nd6.M0(2131746440, null), new kv2(dataSettingsActivity, str, alertDialog$Builder, b3));
                        um8.y(null, 2131753717, alertDialog$Builder2, null);
                        break;
                    }
                }
                break;
            case 1:
                final j38 j38Var = (j38) obj3;
                final ArrayList arrayList = (ArrayList) obj2;
                final TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) obj;
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (0; i2 < size2; i2 + 1) {
                        tL_secureRequiredType = (TLRPC.TL_secureRequiredType) arrayList.get(i2);
                        i2 = (j38Var.l1(tL_secureRequiredType, false) == null && size2 != 1) ? i2 + 1 : 0;
                        secureValueType = tL_secureRequiredType2.type;
                        if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) || (secureValueType instanceof TLRPC.TL_secureValueTypeAddress)) {
                            if (tL_secureRequiredType == null && arrayList != null && !arrayList.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(j38Var.getParentActivity());
                                alertDialog$Builder3.j(nd6.M0(2131752538, null), null);
                                TLRPC.SecureValueType secureValueType2 = tL_secureRequiredType2.type;
                                z = secureValueType2 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                                ie ieVar2 = alertDialog$Builder3.a;
                                if (!z) {
                                    ieVar2.S = nd6.M0(2131747260, null);
                                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeAddress) {
                                    ieVar2.S = nd6.M0(2131747297, null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                size = arrayList.size();
                                for (i = 0; i < size; i++) {
                                    TLRPC.SecureValueType secureValueType3 = ((TLRPC.TL_secureRequiredType) arrayList.get(i)).type;
                                    if (secureValueType3 instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                        arrayList2.add(nd6.M0(2131747310, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassport) {
                                        arrayList2.add(nd6.M0(2131747309, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                        arrayList2.add(nd6.M0(2131747312, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                        arrayList2.add(nd6.M0(2131747315, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                                        arrayList2.add(nd6.M0(2131747317, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                                        arrayList2.add(nd6.M0(2131747319, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                                        arrayList2.add(nd6.M0(2131747321, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                                        arrayList2.add(nd6.M0(2131747305, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                                        arrayList2.add(nd6.M0(2131747307, null));
                                    }
                                }
                                alertDialog$Builder3.e((CharSequence[]) arrayList2.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: h28
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i3) {
                                        ArrayList arrayList3 = arrayList;
                                        j38.this.H1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                                    }
                                });
                                j38Var.showDialog(ieVar2);
                                break;
                            }
                        } else {
                            boolean z3 = secureValueType instanceof TLRPC.TL_secureValueTypePhone;
                            if ((z3 || (secureValueType instanceof TLRPC.TL_secureValueTypeEmail)) && j38Var.l1(tL_secureRequiredType2, false) != null) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(j38Var.getParentActivity());
                                alertDialog$Builder4.j(nd6.M0(2131747526, null), new bi((Object) j38Var, (Object) tL_secureRequiredType2, z2, (byte) 11));
                                alertDialog$Builder4.g(nd6.M0(2131752538, null), null);
                                String M02 = nd6.M0(R.string.AppName, null);
                                ie ieVar3 = alertDialog$Builder4.a;
                                ieVar3.S = M02;
                                ieVar3.U = nd6.M0(z3 ? 2131747280 : 2131747283, null);
                                j38Var.showDialog(ieVar3);
                                break;
                            }
                        }
                        j38Var.H1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                        break;
                    }
                }
                tL_secureRequiredType = null;
                secureValueType = tL_secureRequiredType2.type;
                if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
                }
                if (tL_secureRequiredType == null) {
                    AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(j38Var.getParentActivity());
                    alertDialog$Builder32.j(nd6.M0(2131752538, null), null);
                    TLRPC.SecureValueType secureValueType22 = tL_secureRequiredType2.type;
                    z = secureValueType22 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                    ie ieVar22 = alertDialog$Builder32.a;
                    if (!z) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    size = arrayList.size();
                    while (i < size) {
                    }
                    alertDialog$Builder32.e((CharSequence[]) arrayList22.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: h28
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ArrayList arrayList3 = arrayList;
                            j38.this.H1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                        }
                    });
                    j38Var.showDialog(ieVar22);
                }
                j38Var.H1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                break;
            case 2:
                ((p) obj3).t0((v31) obj2, z2, (TLRPC.Message) obj);
                break;
            case 3:
                ((p) obj3).r0((v31) obj2, z2, (TLRPC.Message[]) obj);
                break;
            case 4:
                r88 r88Var = (r88) obj3;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(storyItem);
                x88 x88Var = r88Var.x;
                z8b P1 = ye7.t1(x88Var.s2).P1();
                long j = x88Var.r1;
                boolean z4 = this.b;
                P1.r0(j, arrayList3, z4, new xw1(r88Var, storyItem, z4, (f73) obj));
                r88 r88Var2 = x88Var.j1;
                if (r88Var2 != null) {
                    r88Var2.a();
                    break;
                }
                break;
            case 5:
                jn8 jn8Var = (jn8) obj3;
                e eVar = (e) obj2;
                fo8 fo8Var = (fo8) obj;
                if (eVar instanceof zv1) {
                    zv1 zv1Var = (zv1) eVar;
                    zv1Var.M5(true);
                    f51 f51Var = zv1Var.Y1;
                    if (f51Var != null) {
                        f51Var.a(true);
                    }
                }
                e Q = LaunchActivity.Q();
                int i3 = 0;
                while (i3 < 2) {
                    e eVar2 = i3 == 0 ? eVar : Q;
                    if (eVar2 != null && eVar2.getLastStoryViewer() != null) {
                        lfb lastStoryViewer = eVar2.getLastStoryViewer();
                        Dialog dialog = lastStoryViewer.v0;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        bh0 bh0Var = lastStoryViewer.w0;
                        if (bh0Var != null) {
                            bh0Var.dismiss();
                        }
                        x88 w = lastStoryViewer.w();
                        if (w != null) {
                            x69 x69Var = w.V1;
                            if (x69Var != null && x69Var.getReactionsWindow() != null) {
                                w.V1.getReactionsWindow().d();
                            }
                            v78 v78Var = w.P2;
                            if (v78Var != null) {
                                v78Var.dismiss();
                            }
                            w.G0();
                        }
                    }
                    if (eVar2 != null && eVar2.getVisibleDialog() != null) {
                        eVar2.getVisibleDialog().dismiss();
                    }
                    i3++;
                }
                if (z2 || jn8Var.z1) {
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(fo8Var.a));
                    if (eVar instanceof stb) {
                        ch0 ch0Var = new ch0();
                        ch0Var.a = true;
                        eVar.showAsSheet(premiumPreviewFragment, ch0Var);
                    } else if (eVar != null) {
                        eVar.presentFragment(premiumPreviewFragment);
                    } else {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.presentFragment(premiumPreviewFragment);
                        }
                    }
                } else {
                    PremiumPreviewFragment.o0(eVar, jn8Var.D1, PremiumPreviewFragment.p0(fo8Var.a), null);
                }
                jn8Var.dismiss();
                break;
            default:
                a5b a5bVar = (a5b) obj3;
                wqb wqbVar = (wqb) obj;
                if (((TLRPC.User) obj2).premium) {
                    if (a5bVar.m1) {
                        a5bVar.dismiss();
                        oj3 oj3Var = a5bVar.o1;
                        if (oj3Var != null) {
                            oj3Var.a(false);
                            break;
                        }
                    } else {
                        z8b P12 = ye7.t1(a5bVar.a).P1();
                        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = P12.B;
                        if (tL_storiesStealthMode == null || ConnectionsManager.getInstance(a5bVar.a).getCurrentTime() > tL_storiesStealthMode.cooldown_until_date) {
                            TL_stories.TL_stories_activateStealthMode tL_stories_activateStealthMode = new TL_stories.TL_stories_activateStealthMode();
                            tL_stories_activateStealthMode.future = true;
                            tL_stories_activateStealthMode.past = true;
                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode2 = new TL_stories.TL_storiesStealthMode();
                            tL_storiesStealthMode2.flags |= 3;
                            int currentTime = ConnectionsManager.getInstance(a5bVar.a).getCurrentTime();
                            ut2 ut2Var = ye7.t1(a5bVar.a).m4.m3;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            tL_storiesStealthMode2.cooldown_until_date = currentTime + ((int) ut2Var.g(timeUnit));
                            tL_storiesStealthMode2.active_until_date = ConnectionsManager.getInstance(a5bVar.a).getCurrentTime() + ((int) ye7.t1(a5bVar.a).m4.l3.g(timeUnit));
                            P12.h0(tL_storiesStealthMode2);
                            ConnectionsManager.getInstance(a5bVar.a).sendRequest(tL_stories_activateStealthMode, new dg2((byte) 8));
                            try {
                                a5bVar.b.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            a5bVar.dismiss();
                            if (!z2) {
                                a5b.E0();
                            }
                            oj3 oj3Var2 = a5bVar.o1;
                            if (oj3Var2 != null) {
                                oj3Var2.a(true);
                                break;
                            }
                        } else if (a5bVar.m1) {
                            a5bVar.dismiss();
                            oj3 oj3Var3 = a5bVar.o1;
                            if (oj3Var3 != null) {
                                oj3Var3.a(false);
                                break;
                            }
                        } else {
                            new d41(a5bVar.c, wqbVar).t(hm.S2(nd6.M0(2131744509, null)), null).k(true);
                            break;
                        }
                    }
                } else {
                    a5bVar.dismiss();
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        Q2.showDialog(new jn8(Q2, 14, false));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m83(a5b a5bVar, TLRPC.User user, int i, wqb wqbVar) {
        this.a = (byte) 6;
        this.c = a5bVar;
        this.d = user;
        this.b = i;
        this.e = wqbVar;
    }

    public /* synthetic */ m83(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
