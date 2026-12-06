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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class i93 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ i93(sy5 sy5Var, boolean z, ns7 ns7Var, String str) {
        this.a = (byte) 1;
        this.d = sy5Var;
        this.b = z;
        this.e = ns7Var;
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
                if (!TextUtils.equals(fma.d0, str)) {
                    if (z2) {
                        fma.d0 = str;
                        fma.x();
                        fma.a = false;
                        dataSettingsActivity.s0(dataSettingsActivity.n);
                        rr5.z().e(new f93(dataSettingsActivity, b2));
                        alertDialog$Builder.a.J0.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dataSettingsActivity.getParentActivity());
                        String M0 = fg6.M0(2131751559, null);
                        wd wdVar = alertDialog$Builder2.a;
                        wdVar.S = M0;
                        wdVar.U = fg6.M0(2131745512, null);
                        alertDialog$Builder2.j(fg6.M0(2131746420, null), new gw2(dataSettingsActivity, str, alertDialog$Builder, b3));
                        er8.y(null, 2131753741, alertDialog$Builder2, null);
                        break;
                    }
                }
                break;
            case 1:
                ns7 ns7Var = (ns7) obj;
                String str2 = (String) obj2;
                ((sy5) obj3).v();
                if (!z2 && ns7Var != null) {
                    ns7Var.a(str2);
                    break;
                }
                break;
            case 2:
                final r78 r78Var = (r78) obj3;
                final ArrayList arrayList = (ArrayList) obj2;
                final TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) obj;
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (0; i2 < size2; i2 + 1) {
                        tL_secureRequiredType = (TLRPC.TL_secureRequiredType) arrayList.get(i2);
                        i2 = (r78Var.l1(tL_secureRequiredType, false) == null && size2 != 1) ? i2 + 1 : 0;
                        secureValueType = tL_secureRequiredType2.type;
                        if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) || (secureValueType instanceof TLRPC.TL_secureValueTypeAddress)) {
                            if (tL_secureRequiredType == null && arrayList != null && !arrayList.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(r78Var.getParentActivity());
                                alertDialog$Builder3.j(fg6.M0(2131752563, null), null);
                                TLRPC.SecureValueType secureValueType2 = tL_secureRequiredType2.type;
                                z = secureValueType2 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                                wd wdVar2 = alertDialog$Builder3.a;
                                if (!z) {
                                    wdVar2.S = fg6.M0(2131747240, null);
                                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeAddress) {
                                    wdVar2.S = fg6.M0(2131747277, null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                size = arrayList.size();
                                for (i = 0; i < size; i++) {
                                    TLRPC.SecureValueType secureValueType3 = ((TLRPC.TL_secureRequiredType) arrayList.get(i)).type;
                                    if (secureValueType3 instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                        arrayList2.add(fg6.M0(2131747290, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassport) {
                                        arrayList2.add(fg6.M0(2131747289, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                        arrayList2.add(fg6.M0(2131747292, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                        arrayList2.add(fg6.M0(2131747295, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                                        arrayList2.add(fg6.M0(2131747297, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                                        arrayList2.add(fg6.M0(2131747299, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                                        arrayList2.add(fg6.M0(2131747301, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                                        arrayList2.add(fg6.M0(2131747285, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                                        arrayList2.add(fg6.M0(2131747287, null));
                                    }
                                }
                                alertDialog$Builder3.e((CharSequence[]) arrayList2.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: p68
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i3) {
                                        ArrayList arrayList3 = arrayList;
                                        r78.this.H1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                                    }
                                });
                                r78Var.showDialog(wdVar2);
                                break;
                            }
                        } else {
                            boolean z3 = secureValueType instanceof TLRPC.TL_secureValueTypePhone;
                            if ((z3 || (secureValueType instanceof TLRPC.TL_secureValueTypeEmail)) && r78Var.l1(tL_secureRequiredType2, false) != null) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(r78Var.getParentActivity());
                                alertDialog$Builder4.j(fg6.M0(2131747506, null), new ph((Object) r78Var, (Object) tL_secureRequiredType2, z2, (byte) 11));
                                alertDialog$Builder4.g(fg6.M0(2131752563, null), null);
                                String M02 = fg6.M0(R.string.AppName, null);
                                wd wdVar3 = alertDialog$Builder4.a;
                                wdVar3.S = M02;
                                wdVar3.U = fg6.M0(z3 ? 2131747260 : 2131747263, null);
                                r78Var.showDialog(wdVar3);
                                break;
                            }
                        }
                        r78Var.H1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                        break;
                    }
                }
                tL_secureRequiredType = null;
                secureValueType = tL_secureRequiredType2.type;
                if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
                }
                if (tL_secureRequiredType == null) {
                    AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(r78Var.getParentActivity());
                    alertDialog$Builder32.j(fg6.M0(2131752563, null), null);
                    TLRPC.SecureValueType secureValueType22 = tL_secureRequiredType2.type;
                    z = secureValueType22 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                    wd wdVar22 = alertDialog$Builder32.a;
                    if (!z) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    size = arrayList.size();
                    while (i < size) {
                    }
                    alertDialog$Builder32.e((CharSequence[]) arrayList22.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: p68
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ArrayList arrayList3 = arrayList;
                            r78.this.H1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                        }
                    });
                    r78Var.showDialog(wdVar22);
                }
                r78Var.H1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                break;
            case 3:
                ((p) obj3).t0((z31) obj2, z2, (TLRPC.Message) obj);
                break;
            case 4:
                ((p) obj3).r0((z31) obj2, z2, (TLRPC.Message[]) obj);
                break;
            case 5:
                yc8 yc8Var = (yc8) obj3;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(storyItem);
                dd8 dd8Var = yc8Var.x;
                vdb O1 = qh7.s1(dd8Var.c2).O1();
                long j = dd8Var.b1;
                boolean z4 = this.b;
                O1.r0(j, arrayList3, z4, new dx1(yc8Var, storyItem, z4, (b83) obj));
                yc8 yc8Var2 = dd8Var.T0;
                if (yc8Var2 != null) {
                    yc8Var2.a();
                    break;
                }
                break;
            case 6:
                tr8 tr8Var = (tr8) obj3;
                e eVar = (e) obj2;
                ps8 ps8Var = (ps8) obj;
                if (eVar instanceof gw1) {
                    gw1 gw1Var = (gw1) eVar;
                    gw1Var.M5(true);
                    j51 j51Var = gw1Var.Y1;
                    if (j51Var != null) {
                        j51Var.W(true);
                    }
                }
                e Q = LaunchActivity.Q();
                int i3 = 0;
                while (i3 < 2) {
                    e eVar2 = i3 == 0 ? eVar : Q;
                    if (eVar2 != null && eVar2.getLastStoryViewer() != null) {
                        dkb lastStoryViewer = eVar2.getLastStoryViewer();
                        Dialog dialog = lastStoryViewer.v0;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        dh0 dh0Var = lastStoryViewer.w0;
                        if (dh0Var != null) {
                            dh0Var.dismiss();
                        }
                        dd8 w = lastStoryViewer.w();
                        if (w != null) {
                            ib9 ib9Var = w.F1;
                            if (ib9Var != null && ib9Var.getReactionsWindow() != null) {
                                w.F1.getReactionsWindow().d();
                            }
                            cc8 cc8Var = w.z2;
                            if (cc8Var != null) {
                                cc8Var.dismiss();
                            }
                            w.A0();
                        }
                    }
                    if (eVar2 != null && eVar2.getVisibleDialog() != null) {
                        eVar2.getVisibleDialog().dismiss();
                    }
                    i3++;
                }
                if (z2 || tr8Var.v1) {
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(ps8Var.a));
                    if (eVar instanceof jyb) {
                        eh0 eh0Var = new eh0();
                        eh0Var.a = true;
                        eVar.showAsSheet(premiumPreviewFragment, eh0Var);
                    } else if (eVar != null) {
                        eVar.presentFragment(premiumPreviewFragment);
                    } else {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.presentFragment(premiumPreviewFragment);
                        }
                    }
                } else {
                    PremiumPreviewFragment.o0(eVar, tr8Var.z1, PremiumPreviewFragment.p0(ps8Var.a), null);
                }
                tr8Var.dismiss();
                break;
            default:
                v9b v9bVar = (v9b) obj3;
                nvb nvbVar = (nvb) obj;
                if (((TLRPC.User) obj2).premium) {
                    if (v9bVar.i1) {
                        v9bVar.dismiss();
                        lk3 lk3Var = v9bVar.k1;
                        if (lk3Var != null) {
                            lk3Var.a(false);
                            break;
                        }
                    } else {
                        vdb O12 = qh7.s1(v9bVar.a).O1();
                        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = O12.B;
                        if (tL_storiesStealthMode == null || ConnectionsManager.getInstance(v9bVar.a).getCurrentTime() > tL_storiesStealthMode.cooldown_until_date) {
                            TL_stories.TL_stories_activateStealthMode tL_stories_activateStealthMode = new TL_stories.TL_stories_activateStealthMode();
                            tL_stories_activateStealthMode.future = true;
                            tL_stories_activateStealthMode.past = true;
                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode2 = new TL_stories.TL_storiesStealthMode();
                            tL_storiesStealthMode2.flags |= 3;
                            int currentTime = ConnectionsManager.getInstance(v9bVar.a).getCurrentTime();
                            ou2 ou2Var = qh7.s1(v9bVar.a).n4.p3;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            tL_storiesStealthMode2.cooldown_until_date = currentTime + ((int) ou2Var.g(timeUnit));
                            tL_storiesStealthMode2.active_until_date = ConnectionsManager.getInstance(v9bVar.a).getCurrentTime() + ((int) qh7.s1(v9bVar.a).n4.o3.g(timeUnit));
                            O12.h0(tL_storiesStealthMode2);
                            ConnectionsManager.getInstance(v9bVar.a).sendRequest(tL_stories_activateStealthMode, new sg2((byte) 8));
                            try {
                                v9bVar.b.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            v9bVar.dismiss();
                            if (!z2) {
                                v9b.y0();
                            }
                            lk3 lk3Var2 = v9bVar.k1;
                            if (lk3Var2 != null) {
                                lk3Var2.a(true);
                                break;
                            }
                        } else if (v9bVar.i1) {
                            v9bVar.dismiss();
                            lk3 lk3Var3 = v9bVar.k1;
                            if (lk3Var3 != null) {
                                lk3Var3.a(false);
                                break;
                            }
                        } else {
                            new h41(v9bVar.c, nvbVar).t(ul.U2(fg6.M0(2131744483, null)), null).k(true);
                            break;
                        }
                    }
                } else {
                    v9bVar.dismiss();
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        Q2.showDialog(new tr8(Q2, 14, false));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ i93(r78 r78Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 2;
        this.d = r78Var;
        this.c = arrayList;
        this.e = tL_secureRequiredType;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ i93(v9b v9bVar, TLRPC.User user, int i, nvb nvbVar) {
        this.a = (byte) 7;
        this.d = v9bVar;
        this.c = user;
        this.b = i;
        this.e = nvbVar;
    }

    public /* synthetic */ i93(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
