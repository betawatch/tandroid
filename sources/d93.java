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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d93 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ d93(ny5 ny5Var, boolean z, hs7 hs7Var, String str) {
        this.a = (byte) 1;
        this.d = ny5Var;
        this.b = z;
        this.e = hs7Var;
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
                if (!TextUtils.equals(tla.d0, str)) {
                    if (z2) {
                        tla.d0 = str;
                        tla.x();
                        tla.a = false;
                        dataSettingsActivity.s0(dataSettingsActivity.n);
                        kr5.z().e(new a93(dataSettingsActivity, b2));
                        alertDialog$Builder.a.M0.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dataSettingsActivity.getParentActivity());
                        String M0 = ag6.M0(2131751558, null);
                        qd qdVar = alertDialog$Builder2.a;
                        qdVar.S = M0;
                        qdVar.U = ag6.M0(2131745511, null);
                        alertDialog$Builder2.j(ag6.M0(2131746419, null), new bw2(dataSettingsActivity, str, alertDialog$Builder, b3));
                        xq8.y(null, 2131753741, alertDialog$Builder2, null);
                        break;
                    }
                }
                break;
            case 1:
                hs7 hs7Var = (hs7) obj;
                String str2 = (String) obj2;
                ((ny5) obj3).v();
                if (!z2 && hs7Var != null) {
                    hs7Var.a(str2);
                    break;
                }
                break;
            case 2:
                final k78 k78Var = (k78) obj3;
                final ArrayList arrayList = (ArrayList) obj2;
                final TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) obj;
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (0; i2 < size2; i2 + 1) {
                        tL_secureRequiredType = (TLRPC.TL_secureRequiredType) arrayList.get(i2);
                        i2 = (k78Var.l1(tL_secureRequiredType, false) == null && size2 != 1) ? i2 + 1 : 0;
                        secureValueType = tL_secureRequiredType2.type;
                        if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) || (secureValueType instanceof TLRPC.TL_secureValueTypeAddress)) {
                            if (tL_secureRequiredType == null && arrayList != null && !arrayList.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(k78Var.getParentActivity());
                                alertDialog$Builder3.j(ag6.M0(2131752562, null), null);
                                TLRPC.SecureValueType secureValueType2 = tL_secureRequiredType2.type;
                                z = secureValueType2 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                                qd qdVar2 = alertDialog$Builder3.a;
                                if (!z) {
                                    qdVar2.S = ag6.M0(2131747239, null);
                                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeAddress) {
                                    qdVar2.S = ag6.M0(2131747276, null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                size = arrayList.size();
                                for (i = 0; i < size; i++) {
                                    TLRPC.SecureValueType secureValueType3 = ((TLRPC.TL_secureRequiredType) arrayList.get(i)).type;
                                    if (secureValueType3 instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                        arrayList2.add(ag6.M0(2131747289, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassport) {
                                        arrayList2.add(ag6.M0(2131747288, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                        arrayList2.add(ag6.M0(2131747291, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                        arrayList2.add(ag6.M0(2131747294, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                                        arrayList2.add(ag6.M0(2131747296, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                                        arrayList2.add(ag6.M0(2131747298, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                                        arrayList2.add(ag6.M0(2131747300, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                                        arrayList2.add(ag6.M0(2131747284, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                                        arrayList2.add(ag6.M0(2131747286, null));
                                    }
                                }
                                alertDialog$Builder3.e((CharSequence[]) arrayList2.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: i68
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i3) {
                                        ArrayList arrayList3 = arrayList;
                                        k78.this.H1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                                    }
                                });
                                k78Var.showDialog(qdVar2);
                                break;
                            }
                        } else {
                            boolean z3 = secureValueType instanceof TLRPC.TL_secureValueTypePhone;
                            if ((z3 || (secureValueType instanceof TLRPC.TL_secureValueTypeEmail)) && k78Var.l1(tL_secureRequiredType2, false) != null) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(k78Var.getParentActivity());
                                alertDialog$Builder4.j(ag6.M0(2131747505, null), new jh((Object) k78Var, (Object) tL_secureRequiredType2, z2, (byte) 11));
                                alertDialog$Builder4.g(ag6.M0(2131752562, null), null);
                                String M02 = ag6.M0(R.string.AppName, null);
                                qd qdVar3 = alertDialog$Builder4.a;
                                qdVar3.S = M02;
                                qdVar3.U = ag6.M0(z3 ? 2131747259 : 2131747262, null);
                                k78Var.showDialog(qdVar3);
                                break;
                            }
                        }
                        k78Var.H1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                        break;
                    }
                }
                tL_secureRequiredType = null;
                secureValueType = tL_secureRequiredType2.type;
                if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
                }
                if (tL_secureRequiredType == null) {
                    AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(k78Var.getParentActivity());
                    alertDialog$Builder32.j(ag6.M0(2131752562, null), null);
                    TLRPC.SecureValueType secureValueType22 = tL_secureRequiredType2.type;
                    z = secureValueType22 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                    qd qdVar22 = alertDialog$Builder32.a;
                    if (!z) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    size = arrayList.size();
                    while (i < size) {
                    }
                    alertDialog$Builder32.e((CharSequence[]) arrayList22.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: i68
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ArrayList arrayList3 = arrayList;
                            k78.this.H1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                        }
                    });
                    k78Var.showDialog(qdVar22);
                }
                k78Var.H1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                break;
            case 3:
                ((p) obj3).t0((u31) obj2, z2, (TLRPC.Message) obj);
                break;
            case 4:
                ((p) obj3).r0((u31) obj2, z2, (TLRPC.Message[]) obj);
                break;
            case 5:
                rc8 rc8Var = (rc8) obj3;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(storyItem);
                wc8 wc8Var = rc8Var.x;
                mdb O1 = kh7.s1(wc8Var.w2).O1();
                long j = wc8Var.v1;
                boolean z4 = this.b;
                O1.r0(j, arrayList3, z4, new yw1(rc8Var, storyItem, z4, (w73) obj));
                rc8 rc8Var2 = wc8Var.n1;
                if (rc8Var2 != null) {
                    rc8Var2.a();
                    break;
                }
                break;
            case 6:
                mr8 mr8Var = (mr8) obj3;
                e eVar = (e) obj2;
                is8 is8Var = (is8) obj;
                if (eVar instanceof bw1) {
                    bw1 bw1Var = (bw1) eVar;
                    bw1Var.M5(true);
                    e51 e51Var = bw1Var.Y1;
                    if (e51Var != null) {
                        e51Var.W(true);
                    }
                }
                e Q = LaunchActivity.Q();
                int i3 = 0;
                while (i3 < 2) {
                    e eVar2 = i3 == 0 ? eVar : Q;
                    if (eVar2 != null && eVar2.getLastStoryViewer() != null) {
                        ujb lastStoryViewer = eVar2.getLastStoryViewer();
                        Dialog dialog = lastStoryViewer.v0;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        yg0 yg0Var = lastStoryViewer.w0;
                        if (yg0Var != null) {
                            yg0Var.dismiss();
                        }
                        wc8 x = lastStoryViewer.x();
                        if (x != null) {
                            za9 za9Var = x.Z1;
                            if (za9Var != null && za9Var.getReactionsWindow() != null) {
                                x.Z1.getReactionsWindow().d();
                            }
                            vb8 vb8Var = x.T2;
                            if (vb8Var != null) {
                                vb8Var.dismiss();
                            }
                            x.I0();
                        }
                    }
                    if (eVar2 != null && eVar2.getVisibleDialog() != null) {
                        eVar2.getVisibleDialog().dismiss();
                    }
                    i3++;
                }
                if (z2 || mr8Var.v1) {
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(is8Var.a));
                    if (eVar instanceof cyb) {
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
                    PremiumPreviewFragment.o0(eVar, mr8Var.z1, PremiumPreviewFragment.p0(is8Var.a), null);
                }
                mr8Var.dismiss();
                break;
            default:
                m9b m9bVar = (m9b) obj3;
                hvb hvbVar = (hvb) obj;
                if (((TLRPC.User) obj2).premium) {
                    if (m9bVar.i1) {
                        m9bVar.dismiss();
                        fk3 fk3Var = m9bVar.k1;
                        if (fk3Var != null) {
                            fk3Var.a(false);
                            break;
                        }
                    } else {
                        mdb O12 = kh7.s1(m9bVar.a).O1();
                        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = O12.B;
                        if (tL_storiesStealthMode == null || ConnectionsManager.getInstance(m9bVar.a).getCurrentTime() > tL_storiesStealthMode.cooldown_until_date) {
                            TL_stories.TL_stories_activateStealthMode tL_stories_activateStealthMode = new TL_stories.TL_stories_activateStealthMode();
                            tL_stories_activateStealthMode.future = true;
                            tL_stories_activateStealthMode.past = true;
                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode2 = new TL_stories.TL_storiesStealthMode();
                            tL_storiesStealthMode2.flags |= 3;
                            int currentTime = ConnectionsManager.getInstance(m9bVar.a).getCurrentTime();
                            ku2 ku2Var = kh7.s1(m9bVar.a).n4.p3;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            tL_storiesStealthMode2.cooldown_until_date = currentTime + ((int) ku2Var.g(timeUnit));
                            tL_storiesStealthMode2.active_until_date = ConnectionsManager.getInstance(m9bVar.a).getCurrentTime() + ((int) kh7.s1(m9bVar.a).n4.o3.g(timeUnit));
                            O12.h0(tL_storiesStealthMode2);
                            ConnectionsManager.getInstance(m9bVar.a).sendRequest(tL_stories_activateStealthMode, new ng2((byte) 8));
                            try {
                                m9bVar.b.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            m9bVar.dismiss();
                            if (!z2) {
                                m9b.y0();
                            }
                            fk3 fk3Var2 = m9bVar.k1;
                            if (fk3Var2 != null) {
                                fk3Var2.a(true);
                                break;
                            }
                        } else if (m9bVar.i1) {
                            m9bVar.dismiss();
                            fk3 fk3Var3 = m9bVar.k1;
                            if (fk3Var3 != null) {
                                fk3Var3.a(false);
                                break;
                            }
                        } else {
                            new c41(m9bVar.c, hvbVar).t(pl.U2(ag6.M0(2131744482, null)), null).k(true);
                            break;
                        }
                    }
                } else {
                    m9bVar.dismiss();
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        Q2.showDialog(new mr8(Q2, 14, false));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ d93(k78 k78Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 2;
        this.d = k78Var;
        this.c = arrayList;
        this.e = tL_secureRequiredType;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ d93(m9b m9bVar, TLRPC.User user, int i, hvb hvbVar) {
        this.a = (byte) 7;
        this.d = m9bVar;
        this.c = user;
        this.b = i;
        this.e = hvbVar;
    }

    public /* synthetic */ d93(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
