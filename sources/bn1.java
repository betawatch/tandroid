// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.a;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn1 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bn1(wu1 wu1Var, tq1 tq1Var, hc2 hc2Var, String str, CharacterStyle characterStyle) {
        this.a = (byte) 1;
        this.b = wu1Var;
        this.c = tq1Var;
        this.d = hc2Var;
        this.e = str;
        this.f = characterStyle;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0267  */
    @Override // rjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        boolean z;
        long j;
        boolean z2;
        SpannableString spannableString;
        int i;
        int i2;
        trc trcVar;
        fac facVar;
        String str;
        boolean z3;
        String str2;
        boolean z4;
        String z5;
        String str3;
        boolean z6;
        boolean z7;
        long j2;
        int i3;
        int i4;
        String str4 = "NULL_ERROR";
        byte b = 27;
        byte b2 = 3;
        s8d s8dVar = null;
        r4 = null;
        s8d s8dVar2 = null;
        String str5 = null;
        s8dVar = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                wu1 wu1Var = (wu1) this.b;
                boolean[] zArr = (boolean[]) this.d;
                tq1 tq1Var = (tq1) this.c;
                s8d[] s8dVarArr = (s8d[]) this.e;
                oaa oaaVar = (oaa) this.f;
                mcd mcdVar = (mcd) obj;
                if (!zArr[0]) {
                    if (tq1Var != null) {
                        tq1Var.c(false);
                    }
                    if (mcdVar != null && mcdVar.user_id != 0) {
                        s8dVar = wu1Var.getMessagesController().b2(Long.valueOf(mcdVar.user_id));
                    }
                    s8dVarArr[0] = s8dVar;
                    oaaVar.run();
                    break;
                }
                break;
            case 1:
                boolean z8 = true;
                wu1 wu1Var2 = (wu1) this.b;
                tq1 tq1Var2 = (tq1) this.c;
                hc2 hc2Var = (hc2) this.d;
                String str6 = (String) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                TLObject tLObject = (TLObject) obj;
                Boolean bool = (Boolean) obj2;
                tq1Var2.c(false);
                if (tLObject instanceof s8d) {
                    j = ((s8d) tLObject).id;
                    z = false;
                } else if (tLObject instanceof iqb) {
                    iqb iqbVar = (iqb) tLObject;
                    j = -iqbVar.id;
                    z = gd2.V(iqbVar);
                    z8 = false;
                } else {
                    z = false;
                    z8 = false;
                    j = 0;
                }
                wx5 L = wx5.L(wu1Var2, hc2Var);
                ny9 ny9Var = new ny9(wu1Var2.getParentActivity(), wu1Var2.Na);
                L.p = new wm1(ny9Var, r8 ? (byte) 1 : (byte) 0);
                boolean z9 = z;
                if (j != 0) {
                    if (z) {
                        i = 2131742970;
                        i2 = R.drawable.msg_channel;
                    } else {
                        i = 2131745124;
                        i2 = R.drawable.msg_discussion;
                    }
                    z2 = z8;
                    L.b(i2, rf6.M0(i, null), new op0(wu1Var2, j, (byte) 4), false);
                    str5 = null;
                } else {
                    z2 = z8;
                }
                L.b(R.drawable.msg_copy, rf6.M0(2131746209, str5), new wn1(wu1Var2, ny9Var, str6, (byte) 3), false);
                if (bool.booleanValue()) {
                    L.b(R.drawable.outline_gram_24, rf6.M0(2131752596, str5), new am1(wu1Var2, str6, (byte) 11), false);
                }
                L.k();
                if (j != 0) {
                    spannableString = null;
                    L.n(tLObject, rf6.M0(z2 ? 2131742955 : z9 ? 2131742969 : 2131742962, null), new op0(wu1Var2, j, (byte) 5));
                } else {
                    spannableString = null;
                    L.p(13, pm.M(200.0f), rf6.M0(2131747669, null));
                }
                ny9Var.e(L);
                ny9Var.f(hc2Var, characterStyle, spannableString, false);
                wu1Var2.showDialog(ny9Var);
                break;
            case 2:
                wu1 wu1Var3 = (wu1) this.b;
                uq1 uq1Var = (uq1) this.d;
                int[] iArr = (int[]) this.c;
                hc2 hc2Var2 = (hc2) this.e;
                z77 z77Var = (z77) this.f;
                pnd pndVar = (pnd) obj;
                if (wu1Var3.Kc == uq1Var) {
                    iArr[0] = 0;
                    uq1Var.c(false);
                    if (pndVar != null) {
                        wu1Var3.getMessagesController().o4(pndVar.users, false);
                        wu1Var3.getMessagesController().h4(pndVar.chats, false);
                        int i6 = 0;
                        while (true) {
                            if (i6 < pndVar.messages.size()) {
                                fac facVar2 = pndVar.messages.get(i6);
                                if (facVar2 == null || (trcVar = facVar2.rich_message) == null) {
                                    i6++;
                                }
                            } else {
                                trcVar = null;
                            }
                        }
                        if (trcVar != null && (facVar = z77Var.k) != null) {
                            facVar.rich_message = trcVar;
                            z77Var.o0(null);
                            iu1 iu1Var = wu1Var3.Fd;
                            if (iu1Var != null && hc2Var2 != null) {
                                iu1Var.e(hc2Var2, true, false, true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                c cVar = (c) this.b;
                wo1 wo1Var = (wo1) this.d;
                s75 s75Var = (s75) this.c;
                v75 v75Var = (v75) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                g8d g8dVar = (g8d) obj;
                jxb jxbVar = (jxb) obj2;
                b7d I = c.I(g8dVar);
                if (g8dVar != null) {
                    Utilities.d.b(new hh4(cVar, g8dVar, b));
                }
                if (I != null) {
                    String str7 = I.msg_hash;
                    if (!TextUtils.isEmpty(str7) && c.B0(str7) != null) {
                        c.V("disable backup: transfer is sent, msg_hash=" + I.msg_hash + ", gasless=" + I.gasless);
                        a aVar = new a(cVar);
                        aVar.a = I.msg_hash;
                        aVar.c = s75Var.c;
                        aVar.b = v75Var;
                        if (I.transaction != null) {
                            aVar.a();
                        } else {
                            cVar.s.add(aVar);
                        }
                        cVar.d(wallettransaction, I);
                        break;
                    }
                }
                wo1Var.run();
                if (jxbVar != null && (str = jxbVar.text) != null) {
                    str4 = str;
                }
                c.o("disable backup: sendTransfer: ".concat(str4));
                break;
            case 4:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) this.d;
                hba hbaVar = (hba) this.c;
                z77 z77Var2 = (z77) this.e;
                wo1 wo1Var2 = (wo1) this.f;
                g8d g8dVar2 = (g8d) obj;
                jxb jxbVar2 = (jxb) obj2;
                b7d I2 = c.I(g8dVar2);
                if (jxbVar2 == null && I2 != null) {
                    String str8 = I2.msg_hash;
                    if (!TextUtils.isEmpty(str8) && c.B0(str8) != null) {
                        z3 = true;
                        hbaVar.k(z77Var2, g8dVar2, !z3 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                        if (g8dVar2 != null) {
                            Utilities.d.b(new hh4(cVar2, g8dVar2, b));
                        }
                        if (!z3) {
                            c.V("transfer is sent, msg_hash=" + I2.msg_hash + ", gasless=" + I2.gasless);
                            Runnable runnable = (Runnable) cVar2.r.remove(wallettransaction2);
                            if (runnable != null) {
                                runnable.run();
                            }
                            cVar2.d(wallettransaction2, I2);
                            break;
                        } else {
                            wo1Var2.run();
                            if (jxbVar2 != null && (str2 = jxbVar2.text) != null) {
                                str4 = str2;
                            }
                            c.o("sendTransfer: ".concat(str4));
                            break;
                        }
                    }
                }
                z3 = false;
                hbaVar.k(z77Var2, g8dVar2, !z3 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                if (g8dVar2 != null) {
                }
                if (!z3) {
                }
                break;
            case 5:
                aa5 aa5Var = (aa5) this.b;
                yjf yjfVar = (yjf) this.d;
                x95 x95Var = (x95) this.c;
                v75 v75Var2 = (v75) this.e;
                coe coeVar = (coe) this.f;
                g8d g8dVar3 = (g8d) obj;
                jxb jxbVar3 = (jxb) obj2;
                if (g8dVar3 != null) {
                    z4 = g8dVar3.update instanceof b7d;
                    ArrayList<a2d> arrayList = g8dVar3.updates;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        a2d a2dVar = arrayList.get(i7);
                        i7++;
                        z4 |= a2dVar instanceof b7d;
                    }
                    Utilities.d.b(new b85(aa5Var, g8dVar3, (byte) 1));
                } else {
                    z4 = false;
                }
                if (jxbVar3 != null && "WALLET_KEY_MISMATCH".equals(jxbVar3.text)) {
                    aa5Var.b.O();
                }
                if (jxbVar3 == null) {
                    if (z4) {
                        i5 = -1;
                        str3 = Base64.encodeToString(coeVar.data_normal, 2);
                        z5 = null;
                        aa5Var.y(x95Var, v75Var2, str3, i5, z5, yjfVar);
                        break;
                    }
                    yjfVar.a(aa5.z(jxbVar3, "sendTransfer"));
                    break;
                } else {
                    int i8 = jxbVar3.code;
                    if (i8 >= 0 && i8 < 500) {
                        z5 = aa5.z(jxbVar3, "sendTransfer");
                        str3 = null;
                        aa5Var.y(x95Var, v75Var2, str3, i5, z5, yjfVar);
                    }
                    yjfVar.a(aa5.z(jxbVar3, "sendTransfer"));
                }
                break;
            case 6:
                aa5 aa5Var2 = (aa5) this.b;
                se7 se7Var = (se7) this.d;
                u1d u1dVar = (u1d) this.c;
                String str9 = (String) this.e;
                byte[] bArr = (byte[]) this.f;
                v75 v75Var3 = (v75) obj;
                String str10 = (String) obj2;
                aa5Var2.getClass();
                if (str10 == null) {
                    if (v75Var3 != null) {
                        v75 b3 = v75Var3.b();
                        i75 i75Var = new i75((Object) b3, (Object) se7Var, (byte) 6);
                        joe joeVar = new joe();
                        joeVar.session_id = u1dVar.id;
                        aa5Var2.f.sendRequestTyped(joeVar, new mc(r8 ? (byte) 1 : (byte) 0), new a95(aa5Var2, i75Var, b3, u1dVar, str9, bArr));
                        break;
                    } else {
                        str10 = "Recovery phrase is unavailable";
                    }
                }
                se7Var.a(str10);
                break;
            case 7:
                sca scaVar = (sca) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                fv fvVar = (fv) this.c;
                s8d[] s8dVarArr2 = (s8d[]) this.e;
                oaa oaaVar2 = (oaa) this.f;
                mcd mcdVar2 = (mcd) obj;
                if (!zArr2[0]) {
                    if (fvVar != null) {
                        fvVar.c(false);
                    }
                    if (mcdVar2 != null && mcdVar2.user_id != 0) {
                        s8dVar2 = scaVar.j().b2(Long.valueOf(mcdVar2.user_id));
                    }
                    s8dVarArr2[0] = s8dVar2;
                    oaaVar2.run();
                    break;
                }
                break;
            default:
                sca scaVar2 = (sca) this.b;
                fv fvVar2 = (fv) this.d;
                aa6 aa6Var = (aa6) this.c;
                String str11 = (String) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                TLObject tLObject2 = (TLObject) obj;
                Boolean bool2 = (Boolean) obj2;
                scaVar2.getClass();
                fvVar2.c(false);
                e eVar = (e) scaVar2.b;
                if (eVar.getParentActivity() != null) {
                    if (tLObject2 instanceof s8d) {
                        j2 = ((s8d) tLObject2).id;
                        z6 = false;
                        z7 = true;
                    } else if (tLObject2 instanceof iqb) {
                        iqb iqbVar2 = (iqb) tLObject2;
                        j2 = -iqbVar2.id;
                        z6 = gd2.V(iqbVar2);
                        z7 = false;
                    } else {
                        z6 = false;
                        z7 = false;
                        j2 = 0;
                    }
                    wx5 L2 = wx5.L(eVar, aa6Var);
                    ny9 w = scaVar2.w(L2);
                    if (j2 != 0) {
                        if (z6) {
                            i3 = 2131742970;
                            i4 = R.drawable.msg_channel;
                        } else {
                            i3 = 2131745124;
                            i4 = R.drawable.msg_discussion;
                        }
                        L2.b(i4, rf6.M0(i3, null), new br7(scaVar2, j2, r8 ? (byte) 1 : (byte) 0), false);
                    }
                    L2.b(R.drawable.msg_copy, rf6.M0(2131746209, null), new zq7(scaVar2, w, str11, b2), false);
                    if (bool2.booleanValue()) {
                        L2.b(R.drawable.outline_gram_24, rf6.M0(2131752596, null), new ar7(scaVar2, str11, (byte) 2), false);
                    }
                    L2.k();
                    if (j2 != 0) {
                        L2.n(tLObject2, rf6.M0(z7 ? 2131742955 : z6 ? 2131742969 : 2131742962, null), new br7(scaVar2, j2, (byte) 1));
                    } else {
                        L2.p(13, pm.M(200.0f), rf6.M0(2131747669, null));
                    }
                    scaVar2.K(w, L2, aa6Var, characterStyle2, null);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ bn1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
