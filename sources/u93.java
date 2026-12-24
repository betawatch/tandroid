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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u93 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ u93(g16 g16Var, boolean z, nv7 nv7Var, String str) {
        this.a = (byte) 1;
        this.d = g16Var;
        this.b = z;
        this.e = nv7Var;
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
                if (!TextUtils.equals(hqa.c0, str)) {
                    if (z2) {
                        hqa.c0 = str;
                        hqa.z();
                        hqa.a = false;
                        dataSettingsActivity.t0(dataSettingsActivity.n);
                        fu5.z().e(new r93(dataSettingsActivity, b2));
                        alertDialog$Builder.a.J0.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dataSettingsActivity.getParentActivity());
                        String M0 = wi6.M0(2131751557, null);
                        de deVar = alertDialog$Builder2.a;
                        deVar.S = M0;
                        deVar.U = wi6.M0(2131745429, null);
                        alertDialog$Builder2.j(wi6.M0(2131746337, null), new tw2(dataSettingsActivity, str, alertDialog$Builder, b3));
                        vu8.z(null, 2131753742, alertDialog$Builder2, null);
                        break;
                    }
                }
                break;
            case 1:
                nv7 nv7Var = (nv7) obj;
                String str2 = (String) obj2;
                ((g16) obj3).v();
                if (!z2 && nv7Var != null) {
                    nv7Var.a(str2);
                    break;
                }
                break;
            case 2:
                final jb8 jb8Var = (jb8) obj3;
                final ArrayList arrayList = (ArrayList) obj2;
                final TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) obj;
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (0; i2 < size2; i2 + 1) {
                        tL_secureRequiredType = (TLRPC.TL_secureRequiredType) arrayList.get(i2);
                        i2 = (jb8Var.m1(tL_secureRequiredType, false) == null && size2 != 1) ? i2 + 1 : 0;
                        secureValueType = tL_secureRequiredType2.type;
                        if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) || (secureValueType instanceof TLRPC.TL_secureValueTypeAddress)) {
                            if (tL_secureRequiredType == null && arrayList != null && !arrayList.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(jb8Var.getParentActivity());
                                alertDialog$Builder3.j(wi6.M0(2131752564, null), null);
                                TLRPC.SecureValueType secureValueType2 = tL_secureRequiredType2.type;
                                z = secureValueType2 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                                de deVar2 = alertDialog$Builder3.a;
                                if (!z) {
                                    deVar2.S = wi6.M0(2131747158, null);
                                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeAddress) {
                                    deVar2.S = wi6.M0(2131747195, null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                size = arrayList.size();
                                for (i = 0; i < size; i++) {
                                    TLRPC.SecureValueType secureValueType3 = ((TLRPC.TL_secureRequiredType) arrayList.get(i)).type;
                                    if (secureValueType3 instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                        arrayList2.add(wi6.M0(2131747208, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassport) {
                                        arrayList2.add(wi6.M0(2131747207, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                        arrayList2.add(wi6.M0(2131747210, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                        arrayList2.add(wi6.M0(2131747213, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                                        arrayList2.add(wi6.M0(2131747215, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                                        arrayList2.add(wi6.M0(2131747217, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                                        arrayList2.add(wi6.M0(2131747219, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                                        arrayList2.add(wi6.M0(2131747203, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                                        arrayList2.add(wi6.M0(2131747205, null));
                                    }
                                }
                                alertDialog$Builder3.e((CharSequence[]) arrayList2.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: ga8
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i3) {
                                        ArrayList arrayList3 = arrayList;
                                        jb8.this.I1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                                    }
                                });
                                jb8Var.showDialog(deVar2);
                                break;
                            }
                        } else {
                            boolean z3 = secureValueType instanceof TLRPC.TL_secureValueTypePhone;
                            if ((z3 || (secureValueType instanceof TLRPC.TL_secureValueTypeEmail)) && jb8Var.m1(tL_secureRequiredType2, false) != null) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(jb8Var.getParentActivity());
                                alertDialog$Builder4.j(wi6.M0(2131747424, null), new vh((Object) jb8Var, (Object) tL_secureRequiredType2, z2, (byte) 11));
                                alertDialog$Builder4.g(wi6.M0(2131752564, null), null);
                                String M02 = wi6.M0(R.string.AppName, null);
                                de deVar3 = alertDialog$Builder4.a;
                                deVar3.S = M02;
                                deVar3.U = wi6.M0(z3 ? 2131747178 : 2131747181, null);
                                jb8Var.showDialog(deVar3);
                                break;
                            }
                        }
                        jb8Var.I1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                        break;
                    }
                }
                tL_secureRequiredType = null;
                secureValueType = tL_secureRequiredType2.type;
                if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
                }
                if (tL_secureRequiredType == null) {
                    AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(jb8Var.getParentActivity());
                    alertDialog$Builder32.j(wi6.M0(2131752564, null), null);
                    TLRPC.SecureValueType secureValueType22 = tL_secureRequiredType2.type;
                    z = secureValueType22 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                    de deVar22 = alertDialog$Builder32.a;
                    if (!z) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    size = arrayList.size();
                    while (i < size) {
                    }
                    alertDialog$Builder32.e((CharSequence[]) arrayList22.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: ga8
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ArrayList arrayList3 = arrayList;
                            jb8.this.I1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                        }
                    });
                    jb8Var.showDialog(deVar22);
                }
                jb8Var.I1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                break;
            case 3:
                ((p) obj3).u0((b41) obj2, z2, (TLRPC.Message) obj);
                break;
            case 4:
                ((p) obj3).s0((b41) obj2, z2, (TLRPC.Message[]) obj);
                break;
            case 5:
                qg8 qg8Var = (qg8) obj3;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(storyItem);
                vg8 vg8Var = qg8Var.x;
                yhb Q1 = pk7.u1(vg8Var.d2).Q1();
                long j = vg8Var.c1;
                boolean z4 = this.b;
                Q1.r0(j, arrayList3, z4, new xw1(qg8Var, storyItem, z4, (n83) obj));
                qg8 qg8Var2 = vg8Var.U0;
                if (qg8Var2 != null) {
                    qg8Var2.a();
                    break;
                }
                break;
            case 6:
                lv8 lv8Var = (lv8) obj3;
                e eVar = (e) obj2;
                iw8 iw8Var = (iw8) obj;
                if (eVar instanceof zv1) {
                    zv1 zv1Var = (zv1) eVar;
                    zv1Var.L5(true);
                    l51 l51Var = zv1Var.Z1;
                    if (l51Var != null) {
                        l51Var.V(true);
                    }
                }
                e R = LaunchActivity.R();
                int i3 = 0;
                while (i3 < 2) {
                    e eVar2 = i3 == 0 ? eVar : R;
                    if (eVar2 != null && eVar2.getLastStoryViewer() != null) {
                        qob lastStoryViewer = eVar2.getLastStoryViewer();
                        Dialog dialog = lastStoryViewer.v0;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        jh0 jh0Var = lastStoryViewer.w0;
                        if (jh0Var != null) {
                            jh0Var.dismiss();
                        }
                        vg8 x = lastStoryViewer.x();
                        if (x != null) {
                            hf9 hf9Var = x.G1;
                            if (hf9Var != null && hf9Var.getReactionsWindow() != null) {
                                x.G1.getReactionsWindow().d();
                            }
                            vf8 vf8Var = x.A2;
                            if (vf8Var != null) {
                                vf8Var.dismiss();
                            }
                            x.A0();
                        }
                    }
                    if (eVar2 != null && eVar2.getVisibleDialog() != null) {
                        eVar2.getVisibleDialog().dismiss();
                    }
                    i3++;
                }
                if (z2 || lv8Var.v1) {
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, PremiumPreviewFragment.q0(iw8Var.a));
                    if (eVar instanceof k3c) {
                        kh0 kh0Var = new kh0();
                        kh0Var.a = true;
                        eVar.showAsSheet(premiumPreviewFragment, kh0Var);
                    } else if (eVar != null) {
                        eVar.presentFragment(premiumPreviewFragment);
                    } else {
                        e T = LaunchActivity.T();
                        if (T != null) {
                            T.presentFragment(premiumPreviewFragment);
                        }
                    }
                } else {
                    PremiumPreviewFragment.p0(eVar, lv8Var.z1, PremiumPreviewFragment.q0(iw8Var.a), null);
                }
                lv8Var.dismiss();
                break;
            default:
                ydb ydbVar = (ydb) obj3;
                k0c k0cVar = (k0c) obj;
                if (((TLRPC.User) obj2).premium) {
                    if (ydbVar.i1) {
                        ydbVar.dismiss();
                        bl3 bl3Var = ydbVar.k1;
                        if (bl3Var != null) {
                            bl3Var.a(false);
                            break;
                        }
                    } else {
                        yhb Q12 = pk7.u1(ydbVar.a).Q1();
                        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = Q12.B;
                        if (tL_storiesStealthMode == null || ConnectionsManager.getInstance(ydbVar.a).getCurrentTime() > tL_storiesStealthMode.cooldown_until_date) {
                            TLMethod_stories_activateStealthMode tLMethod_stories_activateStealthMode = new TLMethod_stories_activateStealthMode();
                            tLMethod_stories_activateStealthMode.future = true;
                            tLMethod_stories_activateStealthMode.past = true;
                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode2 = new TL_stories.TL_storiesStealthMode();
                            tL_storiesStealthMode2.flags |= 3;
                            int currentTime = ConnectionsManager.getInstance(ydbVar.a).getCurrentTime();
                            cv2 cv2Var = pk7.u1(ydbVar.a).n4.t3;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            tL_storiesStealthMode2.cooldown_until_date = currentTime + ((int) cv2Var.g(timeUnit));
                            tL_storiesStealthMode2.active_until_date = ConnectionsManager.getInstance(ydbVar.a).getCurrentTime() + ((int) pk7.u1(ydbVar.a).n4.s3.g(timeUnit));
                            Q12.h0(tL_storiesStealthMode2);
                            ConnectionsManager.getInstance(ydbVar.a).sendRequest(tLMethod_stories_activateStealthMode, new eh2((byte) 8));
                            try {
                                ydbVar.b.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            ydbVar.dismiss();
                            if (!z2) {
                                ydb.z0();
                            }
                            bl3 bl3Var2 = ydbVar.k1;
                            if (bl3Var2 != null) {
                                bl3Var2.a(true);
                                break;
                            }
                        } else if (ydbVar.i1) {
                            ydbVar.dismiss();
                            bl3 bl3Var3 = ydbVar.k1;
                            if (bl3Var3 != null) {
                                bl3Var3.a(false);
                                break;
                            }
                        } else {
                            new j41(ydbVar.c, k0cVar).t(bm.W2(wi6.M0(2131744365, null)), null).k(true);
                            break;
                        }
                    }
                } else {
                    ydbVar.dismiss();
                    e R2 = LaunchActivity.R();
                    if (R2 != null) {
                        R2.showDialog(new lv8(R2, 14, false));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ u93(jb8 jb8Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 2;
        this.d = jb8Var;
        this.c = arrayList;
        this.e = tL_secureRequiredType;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ u93(ydb ydbVar, TLRPC.User user, int i, k0c k0cVar) {
        this.a = (byte) 7;
        this.d = ydbVar;
        this.c = user;
        this.b = i;
        this.e = k0cVar;
    }

    public /* synthetic */ u93(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
