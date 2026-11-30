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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q73 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ q73(g48 g48Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 1;
        this.c = g48Var;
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
                if (!TextUtils.equals(qia.e0, str)) {
                    if (z2) {
                        qia.e0 = str;
                        qia.x();
                        qia.a = false;
                        dataSettingsActivity.r0(dataSettingsActivity.n);
                        lp5.z().e(new n73(dataSettingsActivity, b2));
                        alertDialog$Builder.a.M0.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dataSettingsActivity.getParentActivity());
                        String M0 = xd6.M0(2131751558, null);
                        id idVar = alertDialog$Builder2.a;
                        idVar.S = M0;
                        idVar.U = xd6.M0(2131745559, null);
                        alertDialog$Builder2.j(xd6.M0(2131746464, null), new pu2(dataSettingsActivity, str, alertDialog$Builder, b3));
                        tn8.y(null, 2131753741, alertDialog$Builder2, null);
                        break;
                    }
                }
                break;
            case 1:
                final g48 g48Var = (g48) obj3;
                final ArrayList arrayList = (ArrayList) obj2;
                final TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) obj;
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (0; i2 < size2; i2 + 1) {
                        tL_secureRequiredType = (TLRPC.TL_secureRequiredType) arrayList.get(i2);
                        i2 = (g48Var.k1(tL_secureRequiredType, false) == null && size2 != 1) ? i2 + 1 : 0;
                        secureValueType = tL_secureRequiredType2.type;
                        if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) || (secureValueType instanceof TLRPC.TL_secureValueTypeAddress)) {
                            if (tL_secureRequiredType == null && arrayList != null && !arrayList.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(g48Var.getParentActivity());
                                alertDialog$Builder3.j(xd6.M0(2131752562, null), null);
                                TLRPC.SecureValueType secureValueType2 = tL_secureRequiredType2.type;
                                z = secureValueType2 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                                id idVar2 = alertDialog$Builder3.a;
                                if (!z) {
                                    idVar2.S = xd6.M0(2131747284, null);
                                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeAddress) {
                                    idVar2.S = xd6.M0(2131747321, null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                size = arrayList.size();
                                for (i = 0; i < size; i++) {
                                    TLRPC.SecureValueType secureValueType3 = ((TLRPC.TL_secureRequiredType) arrayList.get(i)).type;
                                    if (secureValueType3 instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                        arrayList2.add(xd6.M0(2131747334, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassport) {
                                        arrayList2.add(xd6.M0(2131747333, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                        arrayList2.add(xd6.M0(2131747336, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                        arrayList2.add(xd6.M0(2131747339, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                                        arrayList2.add(xd6.M0(2131747341, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                                        arrayList2.add(xd6.M0(2131747343, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                                        arrayList2.add(xd6.M0(2131747345, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                                        arrayList2.add(xd6.M0(2131747329, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                                        arrayList2.add(xd6.M0(2131747331, null));
                                    }
                                }
                                alertDialog$Builder3.e((CharSequence[]) arrayList2.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: e38
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i3) {
                                        ArrayList arrayList3 = arrayList;
                                        g48.this.G1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                                    }
                                });
                                g48Var.showDialog(idVar2);
                                break;
                            }
                        } else {
                            boolean z3 = secureValueType instanceof TLRPC.TL_secureValueTypePhone;
                            if ((z3 || (secureValueType instanceof TLRPC.TL_secureValueTypeEmail)) && g48Var.k1(tL_secureRequiredType2, false) != null) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(g48Var.getParentActivity());
                                alertDialog$Builder4.j(xd6.M0(2131747550, null), new bh((Object) g48Var, (Object) tL_secureRequiredType2, z2, (byte) 11));
                                alertDialog$Builder4.g(xd6.M0(2131752562, null), null);
                                String M02 = xd6.M0(R.string.AppName, null);
                                id idVar3 = alertDialog$Builder4.a;
                                idVar3.S = M02;
                                idVar3.U = xd6.M0(z3 ? 2131747304 : 2131747307, null);
                                g48Var.showDialog(idVar3);
                                break;
                            }
                        }
                        g48Var.G1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                        break;
                    }
                }
                tL_secureRequiredType = null;
                secureValueType = tL_secureRequiredType2.type;
                if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
                }
                if (tL_secureRequiredType == null) {
                    AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(g48Var.getParentActivity());
                    alertDialog$Builder32.j(xd6.M0(2131752562, null), null);
                    TLRPC.SecureValueType secureValueType22 = tL_secureRequiredType2.type;
                    z = secureValueType22 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                    id idVar22 = alertDialog$Builder32.a;
                    if (!z) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    size = arrayList.size();
                    while (i < size) {
                    }
                    alertDialog$Builder32.e((CharSequence[]) arrayList22.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: e38
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ArrayList arrayList3 = arrayList;
                            g48.this.G1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                        }
                    });
                    g48Var.showDialog(idVar22);
                }
                g48Var.G1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                break;
            case 2:
                ((p) obj3).s0((w21) obj2, z2, (TLRPC.Message) obj);
                break;
            case 3:
                ((p) obj3).q0((w21) obj2, z2, (TLRPC.Message[]) obj);
                break;
            case 4:
                o98 o98Var = (o98) obj3;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(storyItem);
                t98 t98Var = o98Var.x;
                z9b O1 = ef7.s1(t98Var.s2).O1();
                long j = t98Var.r1;
                boolean z4 = this.b;
                O1.r0(j, arrayList3, z4, new zv1(o98Var, storyItem, z4, (j63) obj));
                o98 o98Var2 = t98Var.j1;
                if (o98Var2 != null) {
                    o98Var2.a();
                    break;
                }
                break;
            case 5:
                io8 io8Var = (io8) obj3;
                e eVar = (e) obj2;
                fp8 fp8Var = (fp8) obj;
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
                        jgb lastStoryViewer = eVar2.getLastStoryViewer();
                        Dialog dialog = lastStoryViewer.v0;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        ag0 ag0Var = lastStoryViewer.w0;
                        if (ag0Var != null) {
                            ag0Var.dismiss();
                        }
                        t98 w = lastStoryViewer.w();
                        if (w != null) {
                            w79 w79Var = w.V1;
                            if (w79Var != null && w79Var.getReactionsWindow() != null) {
                                w.V1.getReactionsWindow().d();
                            }
                            s88 s88Var = w.P2;
                            if (s88Var != null) {
                                s88Var.dismiss();
                            }
                            w.G0();
                        }
                    }
                    if (eVar2 != null && eVar2.getVisibleDialog() != null) {
                        eVar2.getVisibleDialog().dismiss();
                    }
                    i3++;
                }
                if (z2 || io8Var.z1) {
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, PremiumPreviewFragment.o0(fp8Var.a));
                    if (eVar instanceof nub) {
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
                    PremiumPreviewFragment.n0(eVar, io8Var.D1, PremiumPreviewFragment.o0(fp8Var.a), null);
                }
                io8Var.dismiss();
                break;
            default:
                a6b a6bVar = (a6b) obj3;
                trb trbVar = (trb) obj;
                if (((TLRPC.User) obj2).premium) {
                    if (a6bVar.m1) {
                        a6bVar.dismiss();
                        ti3 ti3Var = a6bVar.o1;
                        if (ti3Var != null) {
                            ti3Var.a(false);
                            break;
                        }
                    } else {
                        z9b O12 = ef7.s1(a6bVar.a).O1();
                        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = O12.B;
                        if (tL_storiesStealthMode == null || ConnectionsManager.getInstance(a6bVar.a).getCurrentTime() > tL_storiesStealthMode.cooldown_until_date) {
                            TL_stories.TL_stories_activateStealthMode tL_stories_activateStealthMode = new TL_stories.TL_stories_activateStealthMode();
                            tL_stories_activateStealthMode.future = true;
                            tL_stories_activateStealthMode.past = true;
                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode2 = new TL_stories.TL_storiesStealthMode();
                            tL_storiesStealthMode2.flags |= 3;
                            int currentTime = ConnectionsManager.getInstance(a6bVar.a).getCurrentTime();
                            ys2 ys2Var = ef7.s1(a6bVar.a).l4.n3;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            tL_storiesStealthMode2.cooldown_until_date = currentTime + ((int) ys2Var.g(timeUnit));
                            tL_storiesStealthMode2.active_until_date = ConnectionsManager.getInstance(a6bVar.a).getCurrentTime() + ((int) ef7.s1(a6bVar.a).l4.m3.g(timeUnit));
                            O12.h0(tL_storiesStealthMode2);
                            ConnectionsManager.getInstance(a6bVar.a).sendRequest(tL_stories_activateStealthMode, new hf2((byte) 8));
                            try {
                                a6bVar.b.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            a6bVar.dismiss();
                            if (!z2) {
                                a6b.E0();
                            }
                            ti3 ti3Var2 = a6bVar.o1;
                            if (ti3Var2 != null) {
                                ti3Var2.a(true);
                                break;
                            }
                        } else if (a6bVar.m1) {
                            a6bVar.dismiss();
                            ti3 ti3Var3 = a6bVar.o1;
                            if (ti3Var3 != null) {
                                ti3Var3.a(false);
                                break;
                            }
                        } else {
                            new e31(a6bVar.c, trbVar).t(hl.T2(xd6.M0(2131744533, null)), null).k(true);
                            break;
                        }
                    }
                } else {
                    a6bVar.dismiss();
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        Q2.showDialog(new io8(Q2, 14, false));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q73(a6b a6bVar, TLRPC.User user, int i, trb trbVar) {
        this.a = (byte) 6;
        this.c = a6bVar;
        this.d = user;
        this.b = i;
        this.e = trbVar;
    }

    public /* synthetic */ q73(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
