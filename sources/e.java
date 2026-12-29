// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ e(int i, org.telegram.ui.ActionBar.e eVar, e21 e21Var, ze zeVar) {
        this.a = (byte) 6;
        this.d = i;
        this.b = eVar;
        this.c = e21Var;
        this.e = zeVar;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b;
        byte b2 = this.a;
        byte b3 = 1;
        int i = this.d;
        byte b4 = 0;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b2) {
            case 0:
                a1 a1Var = (a1) obj5;
                bwa bwaVar = (bwa) obj4;
                syd sydVar = (syd) obj3;
                sdd sddVar = (sdd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout = a1Var.C2;
                a1Var.V2 = -1;
                a1Var.W2 = false;
                if (tL_error != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
                        nu8.v(frameLayout, a1Var.K0, tL_error, false);
                        bwaVar.i(null);
                        a1Var.F2 = true;
                        a1Var.G2 = false;
                        a1Var.p1(true);
                        break;
                    } else {
                        new v41(frameLayout, a1Var.K0).I(R.raw.star_premium_2, fj6.M0(2131754986, null), nm.X2(fj6.M0(2131754987, null))).j();
                        a1Var.G2 = true;
                        a1Var.p1(true);
                        break;
                    }
                } else if (sddVar == null) {
                    bwaVar.i(null);
                    a1Var.F2 = true;
                    a1Var.G2 = false;
                    a1Var.p1(true);
                    break;
                } else {
                    bwaVar.i(null);
                    a1Var.G2 = false;
                    a1Var.p1(true);
                    a1Var.X2[i] = sydVar;
                    if (i == 0) {
                        a1Var.T1 = false;
                        a1Var.U1 = dc7.i0(sddVar.result_text, false);
                    } else if (i == 1) {
                        a1Var.W1 = false;
                        a1Var.X1 = dc7.i0(sddVar.result_text, false);
                    } else if (i == 2) {
                        a1Var.Z1 = false;
                        TLRPC.TL_textWithEntities tL_textWithEntities = sddVar.diff_text;
                        if (tL_textWithEntities != null) {
                            a1Var.a2 = dc7.i0(tL_textWithEntities, false);
                            a1Var.c2 = dc7.i0(sddVar.result_text, false);
                        } else {
                            CharSequence i0 = dc7.i0(sddVar.result_text, false);
                            a1Var.c2 = i0;
                            a1Var.a2 = i0;
                        }
                    }
                    a1Var.P2.O(true);
                    break;
                }
                break;
            case 1:
                a1 a1Var2 = (a1) obj5;
                bwa bwaVar2 = (bwa) obj4;
                tyd tydVar = (tyd) obj3;
                tdd tddVar = (tdd) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout2 = a1Var2.C2;
                a1Var2.V2 = -1;
                a1Var2.W2 = false;
                if (tL_error2 != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text)) {
                        nu8.v(frameLayout2, a1Var2.K0, tL_error2, false);
                        bwaVar2.i(null);
                        a1Var2.F2 = true;
                        a1Var2.G2 = false;
                        a1Var2.p1(true);
                        break;
                    } else {
                        new v41(frameLayout2, a1Var2.K0).I(R.raw.star_premium_2, fj6.M0(2131754986, null), nm.X2(fj6.M0(2131754987, null))).j();
                        a1Var2.G2 = true;
                        a1Var2.p1(true);
                        break;
                    }
                } else if (tddVar == null) {
                    bwaVar2.i(null);
                    a1Var2.F2 = true;
                    a1Var2.G2 = false;
                    a1Var2.p1(true);
                    break;
                } else {
                    bwaVar2.i(null);
                    a1Var2.G2 = false;
                    a1Var2.p1(true);
                    a1Var2.Y2[i] = tydVar;
                    if (i == 0) {
                        a1Var2.T1 = false;
                        a1Var2.V1 = tddVar.result;
                    } else if (i == 1) {
                        a1Var2.W1 = false;
                        a1Var2.Y1 = tddVar.result;
                    } else if (i == 2) {
                        a1Var2.Z1 = false;
                        a1Var2.b2 = tddVar.result;
                    }
                    a1Var2.P2.O(true);
                    break;
                }
                break;
            case 2:
                nv nvVar = (nv) obj5;
                xtd xtdVar = (xtd) obj4;
                bxb bxbVar = (bxb) obj3;
                ldd lddVar = (ldd) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                int i2 = this.d;
                if (tL_error3 != null) {
                    nm.h3(new ww6((Object) nvVar, i2, (Object) tL_error3, (Object) xtdVar, (byte) 3));
                    break;
                } else {
                    if (lddVar instanceof mdd) {
                        y1d y1dVar = ((mdd) lddVar).updates;
                        int i3 = 0;
                        while (true) {
                            if (i3 < y1dVar.updates.size()) {
                                rvc rvcVar = y1dVar.updates.get(i3);
                                if ((rvcVar instanceof wyc) && (((wyc) rvcVar).message.action instanceof jec)) {
                                    b = 1;
                                } else {
                                    i3++;
                                }
                            } else {
                                b = 0;
                            }
                        }
                        mk7.w1(i2).d4(y1dVar, false);
                        b4 = b;
                    } else if (lddVar instanceof ndd) {
                        nm.h3(new qm7(i2, lddVar, (Object) bxbVar, (byte) 4));
                        b4 = 1;
                    }
                    if (b4 == 0) {
                        mk7.w1(i2).C0(bxbVar.id, true);
                    }
                    nm.h3(new b1(nvVar, (byte) 22));
                    nm.i3(new xe(i2, (Object) bxbVar, (byte) 3), 1000L);
                    cn7 c0 = cn7.c0(i2);
                    long j = bxbVar.id;
                    c0.Y1(-j, j, new ArrayList(), null);
                    break;
                }
                break;
            case 3:
                ut0 ut0Var = (ut0) obj4;
                ax7[] ax7VarArr = (ax7[]) obj3;
                ((int[]) obj5)[0] = -1;
                TLRPC.MessageMedia messageMedia = ((fhd) obj).media;
                if (!(messageMedia instanceof TLRPC.TL_messageMediaEmpty)) {
                    d5d d5dVar = messageMedia.webpage;
                    if (!(d5dVar instanceof f5d)) {
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            if (d5dVar instanceof j5d) {
                                long j2 = d5dVar.id;
                                int i4 = this.d;
                                yt0 yt0Var = new yt0(j2, ax7VarArr, i4, ut0Var);
                                ax7VarArr[0] = yt0Var;
                                ex7.f(i4).a(yt0Var, 62);
                                break;
                            } else {
                                ut0Var.a(d5dVar instanceof e5d ? d5dVar : null);
                                break;
                            }
                        } else {
                            ut0Var.a(null);
                            break;
                        }
                    }
                }
                ut0Var.a(null);
                break;
            case 4:
                v81 v81Var = (v81) obj5;
                Pair pair = (Pair) obj4;
                Long l = (Long) obj;
                if (v81Var.i(pair)) {
                    Object obj6 = this.e;
                    if (obj2 != null && v81Var.b(obj6)) {
                        v81Var.a(pair, obj2);
                        di diVar = new di((Object) v81Var, (Object) pair, obj2, false, (byte) 2);
                        v81Var = v81Var;
                        pair = pair;
                        nm.h3(diVar);
                    }
                    long longValue = l.longValue();
                    int i5 = this.d;
                    v81Var.f(i5, obj6, longValue, new u81(v81Var, pair, obj2, i5, obj6));
                    break;
                } else {
                    v81Var.a(pair, obj2);
                    nm.h3(new di((Object) v81Var, (Object) pair, obj2, true, (byte) 2));
                    break;
                }
                break;
            case 5:
                ze[] zeVarArr = (ze[]) obj5;
                org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) obj4;
                bxb bxbVar2 = (bxb) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ze zeVar = zeVarArr[0];
                if (zeVar != null) {
                    zeVar.dismiss();
                    zeVarArr[0] = null;
                }
                if (tL_error4 != null) {
                    v41.b0(eVar).g0(tL_error4, false);
                    break;
                } else if (arrayList != null) {
                    if (arrayList.isEmpty()) {
                        eu2.v(null, 2131751828, v41.b0(eVar), R.raw.info, 36);
                        break;
                    } else if (arrayList.isEmpty()) {
                        v41.b0(eVar).Q(R.raw.info, 36, "").j();
                        break;
                    } else {
                        eVar.showDialog(new uq2(eVar, 0L, arrayList, new b81(eVar, bxbVar2, i, b3)));
                        break;
                    }
                }
                break;
            case 6:
                org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) obj5;
                e21 e21Var = (e21) obj4;
                ze zeVar2 = (ze) obj3;
                y1d y1dVar2 = (y1d) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (y1dVar2 != null && tL_error5 == null) {
                    mk7.w1(i).d4(y1dVar2, false);
                }
                nm.h3(new qp1(eVar2, tL_error5, e21Var, zeVar2, false, (byte) 21));
                break;
            case 7:
                ((xu7) obj5).h1(i, (tu7) obj4, (Context) obj3, (ArrayList) obj);
                break;
            case 8:
                Context context = (Context) obj4;
                dz0 dz0Var = (dz0) obj3;
                mkc mkcVar = (mkc) obj;
                String str = (String) obj2;
                ((w61) obj5).setLoading(false);
                if (!"CANCELLED".equalsIgnoreCase(str)) {
                    if ("EMPTY".equalsIgnoreCase(str)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                        String M0 = fj6.M0(2131747164, null);
                        ze zeVar3 = alertDialog$Builder.a;
                        zeVar3.V = M0;
                        zeVar3.X = fj6.M0(2131747165, null);
                        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                        zeVar3.setOnDismissListener(new n1(dz0Var, (byte) 28));
                        alertDialog$Builder.o();
                        break;
                    } else {
                        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
                        if (T != null) {
                            if (str != null) {
                                new v41(dz0Var.H, dz0Var.K0).f0(str, false);
                                break;
                            } else if (mkcVar != null) {
                                mk7.w1(i).A4(0L, "SETUP_PASSKEY");
                                if (T instanceof PasskeysActivity) {
                                    dz0Var.dismiss();
                                    ((PasskeysActivity) T).h0(mkcVar);
                                    break;
                                } else if (T instanceof PrivacySettingsActivity) {
                                    dz0Var.dismiss();
                                    PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) T;
                                    ArrayList arrayList2 = privacySettingsActivity.e;
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList();
                                    }
                                    arrayList2.add(mkcVar);
                                    privacySettingsActivity.N0(true);
                                    T.presentFragment(new PasskeysActivity(arrayList2));
                                    break;
                                } else {
                                    ConnectionsManager.getInstance(i).sendRequestTyped(new cnd((byte) 8), new lc(b4), new p((Object) dz0Var, (Object) mkcVar, (Object) str, (byte) 26));
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 9:
                boolean[] zArr = (boolean[]) obj5;
                Context context2 = (Context) obj4;
                ule uleVar = (ule) obj3;
                Long l2 = (Long) obj;
                String str2 = (String) obj2;
                if (l2 != null && l2.longValue() != 0) {
                    int i6 = this.d;
                    h15.c(i6).j(l2.longValue(), new l86((byte) 1, i6, zArr, context2, uleVar, str2));
                    break;
                } else {
                    zArr[0] = false;
                    break;
                }
                break;
            case 10:
                boolean[] zArr2 = (boolean[]) obj5;
                ArrayList arrayList3 = (ArrayList) obj4;
                nbf nbfVar = (nbf) obj3;
                String str3 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (!zArr2[0]) {
                    if (str3 != null) {
                        arrayList3.set(i, str3);
                        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                            if (arrayList3.get(i7) == null) {
                                break;
                            }
                        }
                        zArr2[0] = true;
                        nbfVar.a(TextUtils.join("", arrayList3), Boolean.FALSE);
                        break;
                    } else {
                        zArr2[0] = true;
                        nbfVar.a(null, bool);
                        break;
                    }
                }
                break;
            default:
                ule uleVar2 = (ule) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                ((Runnable[]) obj5)[0] = null;
                TextView textView = ((TextView[]) obj4)[0];
                if (textView != null && wallettransaction != null) {
                    long j3 = wallettransaction.fee;
                    if (j3 > 0) {
                        textView.setText(wrf.x0(i, j3, uleVar2));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ e(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = i;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ e(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = i;
        this.e = obj3;
    }

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.d = i;
    }
}
