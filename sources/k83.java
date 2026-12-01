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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k83 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ k83(j58 j58Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 1;
        this.c = j58Var;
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
                if (!TextUtils.equals(vja.e0, str)) {
                    if (z2) {
                        vja.e0 = str;
                        vja.x();
                        vja.a = false;
                        dataSettingsActivity.r0(dataSettingsActivity.n);
                        iq5.z().e(new h83(dataSettingsActivity, b2));
                        alertDialog$Builder.a.M0.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dataSettingsActivity.getParentActivity());
                        String M0 = ve6.M0(2131751558, null);
                        hd hdVar = alertDialog$Builder2.a;
                        hdVar.S = M0;
                        hdVar.U = ve6.M0(2131745559, null);
                        alertDialog$Builder2.j(ve6.M0(2131746464, null), new iv2(dataSettingsActivity, str, alertDialog$Builder, b3));
                        yo8.y(null, 2131753741, alertDialog$Builder2, null);
                        break;
                    }
                }
                break;
            case 1:
                final j58 j58Var = (j58) obj3;
                final ArrayList arrayList = (ArrayList) obj2;
                final TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) obj;
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (0; i2 < size2; i2 + 1) {
                        tL_secureRequiredType = (TLRPC.TL_secureRequiredType) arrayList.get(i2);
                        i2 = (j58Var.k1(tL_secureRequiredType, false) == null && size2 != 1) ? i2 + 1 : 0;
                        secureValueType = tL_secureRequiredType2.type;
                        if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) || (secureValueType instanceof TLRPC.TL_secureValueTypeAddress)) {
                            if (tL_secureRequiredType == null && arrayList != null && !arrayList.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(j58Var.getParentActivity());
                                alertDialog$Builder3.j(ve6.M0(2131752562, null), null);
                                TLRPC.SecureValueType secureValueType2 = tL_secureRequiredType2.type;
                                z = secureValueType2 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                                hd hdVar2 = alertDialog$Builder3.a;
                                if (!z) {
                                    hdVar2.S = ve6.M0(2131747284, null);
                                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeAddress) {
                                    hdVar2.S = ve6.M0(2131747321, null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                size = arrayList.size();
                                for (i = 0; i < size; i++) {
                                    TLRPC.SecureValueType secureValueType3 = ((TLRPC.TL_secureRequiredType) arrayList.get(i)).type;
                                    if (secureValueType3 instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                        arrayList2.add(ve6.M0(2131747334, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassport) {
                                        arrayList2.add(ve6.M0(2131747333, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                        arrayList2.add(ve6.M0(2131747336, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                        arrayList2.add(ve6.M0(2131747339, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                                        arrayList2.add(ve6.M0(2131747341, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                                        arrayList2.add(ve6.M0(2131747343, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                                        arrayList2.add(ve6.M0(2131747345, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                                        arrayList2.add(ve6.M0(2131747329, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                                        arrayList2.add(ve6.M0(2131747331, null));
                                    }
                                }
                                alertDialog$Builder3.e((CharSequence[]) arrayList2.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: h48
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i3) {
                                        ArrayList arrayList3 = arrayList;
                                        j58.this.G1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                                    }
                                });
                                j58Var.showDialog(hdVar2);
                                break;
                            }
                        } else {
                            boolean z3 = secureValueType instanceof TLRPC.TL_secureValueTypePhone;
                            if ((z3 || (secureValueType instanceof TLRPC.TL_secureValueTypeEmail)) && j58Var.k1(tL_secureRequiredType2, false) != null) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(j58Var.getParentActivity());
                                alertDialog$Builder4.j(ve6.M0(2131747550, null), new ah((Object) j58Var, (Object) tL_secureRequiredType2, z2, (byte) 11));
                                alertDialog$Builder4.g(ve6.M0(2131752562, null), null);
                                String M02 = ve6.M0(R.string.AppName, null);
                                hd hdVar3 = alertDialog$Builder4.a;
                                hdVar3.S = M02;
                                hdVar3.U = ve6.M0(z3 ? 2131747304 : 2131747307, null);
                                j58Var.showDialog(hdVar3);
                                break;
                            }
                        }
                        j58Var.G1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                        break;
                    }
                }
                tL_secureRequiredType = null;
                secureValueType = tL_secureRequiredType2.type;
                if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
                }
                if (tL_secureRequiredType == null) {
                    AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(j58Var.getParentActivity());
                    alertDialog$Builder32.j(ve6.M0(2131752562, null), null);
                    TLRPC.SecureValueType secureValueType22 = tL_secureRequiredType2.type;
                    z = secureValueType22 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                    hd hdVar22 = alertDialog$Builder32.a;
                    if (!z) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    size = arrayList.size();
                    while (i < size) {
                    }
                    alertDialog$Builder32.e((CharSequence[]) arrayList22.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: h48
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ArrayList arrayList3 = arrayList;
                            j58.this.G1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                        }
                    });
                    j58Var.showDialog(hdVar22);
                }
                j58Var.G1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                break;
            case 2:
                ((p) obj3).s0((h31) obj2, z2, (TLRPC.Message) obj);
                break;
            case 3:
                ((p) obj3).q0((h31) obj2, z2, (TLRPC.Message[]) obj);
                break;
            case 4:
                ra8 ra8Var = (ra8) obj3;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(storyItem);
                xa8 xa8Var = ra8Var.x;
                dbb O1 = fg7.s1(xa8Var.s2).O1();
                long j = xa8Var.r1;
                boolean z4 = this.b;
                O1.r0(j, arrayList3, z4, new lw1(ra8Var, storyItem, z4, (d73) obj));
                ra8 ra8Var2 = xa8Var.j1;
                if (ra8Var2 != null) {
                    ra8Var2.a();
                    break;
                }
                break;
            case 5:
                np8 np8Var = (np8) obj3;
                e eVar = (e) obj2;
                jq8 jq8Var = (jq8) obj;
                if (eVar instanceof ov1) {
                    ov1 ov1Var = (ov1) eVar;
                    ov1Var.L5(true);
                    r41 r41Var = ov1Var.Y1;
                    if (r41Var != null) {
                        r41Var.W(true);
                    }
                }
                e Q = LaunchActivity.Q();
                int i3 = 0;
                while (i3 < 2) {
                    e eVar2 = i3 == 0 ? eVar : Q;
                    if (eVar2 != null && eVar2.getLastStoryViewer() != null) {
                        nhb lastStoryViewer = eVar2.getLastStoryViewer();
                        Dialog dialog = lastStoryViewer.v0;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        kg0 kg0Var = lastStoryViewer.w0;
                        if (kg0Var != null) {
                            kg0Var.dismiss();
                        }
                        xa8 w = lastStoryViewer.w();
                        if (w != null) {
                            y89 y89Var = w.V1;
                            if (y89Var != null && y89Var.getReactionsWindow() != null) {
                                w.V1.getReactionsWindow().d();
                            }
                            v98 v98Var = w.P2;
                            if (v98Var != null) {
                                v98Var.dismiss();
                            }
                            w.G0();
                        }
                    }
                    if (eVar2 != null && eVar2.getVisibleDialog() != null) {
                        eVar2.getVisibleDialog().dismiss();
                    }
                    i3++;
                }
                if (z2 || np8Var.v1) {
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, PremiumPreviewFragment.o0(jq8Var.a));
                    if (eVar instanceof svb) {
                        lg0 lg0Var = new lg0();
                        lg0Var.a = true;
                        eVar.showAsSheet(premiumPreviewFragment, lg0Var);
                    } else if (eVar != null) {
                        eVar.presentFragment(premiumPreviewFragment);
                    } else {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.presentFragment(premiumPreviewFragment);
                        }
                    }
                } else {
                    PremiumPreviewFragment.n0(eVar, np8Var.z1, PremiumPreviewFragment.o0(jq8Var.a), null);
                }
                np8Var.dismiss();
                break;
            default:
                f7b f7bVar = (f7b) obj3;
                ysb ysbVar = (ysb) obj;
                if (((TLRPC.User) obj2).premium) {
                    if (f7bVar.i1) {
                        f7bVar.dismiss();
                        mj3 mj3Var = f7bVar.k1;
                        if (mj3Var != null) {
                            mj3Var.a(false);
                            break;
                        }
                    } else {
                        dbb O12 = fg7.s1(f7bVar.a).O1();
                        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = O12.B;
                        if (tL_storiesStealthMode == null || ConnectionsManager.getInstance(f7bVar.a).getCurrentTime() > tL_storiesStealthMode.cooldown_until_date) {
                            TL_stories.TL_stories_activateStealthMode tL_stories_activateStealthMode = new TL_stories.TL_stories_activateStealthMode();
                            tL_stories_activateStealthMode.future = true;
                            tL_stories_activateStealthMode.past = true;
                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode2 = new TL_stories.TL_storiesStealthMode();
                            tL_storiesStealthMode2.flags |= 3;
                            int currentTime = ConnectionsManager.getInstance(f7bVar.a).getCurrentTime();
                            rt2 rt2Var = fg7.s1(f7bVar.a).l4.n3;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            tL_storiesStealthMode2.cooldown_until_date = currentTime + ((int) rt2Var.g(timeUnit));
                            tL_storiesStealthMode2.active_until_date = ConnectionsManager.getInstance(f7bVar.a).getCurrentTime() + ((int) fg7.s1(f7bVar.a).l4.m3.g(timeUnit));
                            O12.h0(tL_storiesStealthMode2);
                            ConnectionsManager.getInstance(f7bVar.a).sendRequest(tL_stories_activateStealthMode, new ag2((byte) 8));
                            try {
                                f7bVar.b.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            f7bVar.dismiss();
                            if (!z2) {
                                f7b.y0();
                            }
                            mj3 mj3Var2 = f7bVar.k1;
                            if (mj3Var2 != null) {
                                mj3Var2.a(true);
                                break;
                            }
                        } else if (f7bVar.i1) {
                            f7bVar.dismiss();
                            mj3 mj3Var3 = f7bVar.k1;
                            if (mj3Var3 != null) {
                                mj3Var3.a(false);
                                break;
                            }
                        } else {
                            new p31(f7bVar.c, ysbVar).t(gl.T2(ve6.M0(2131744533, null)), null).k(true);
                            break;
                        }
                    }
                } else {
                    f7bVar.dismiss();
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        Q2.showDialog(new np8(Q2, 14, false));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ k83(f7b f7bVar, TLRPC.User user, int i, ysb ysbVar) {
        this.a = (byte) 6;
        this.c = f7bVar;
        this.d = user;
        this.b = i;
        this.e = ysbVar;
    }

    public /* synthetic */ k83(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
