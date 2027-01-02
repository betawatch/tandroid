// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class df5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ df5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0178  */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, bvb bvbVar) {
        klb klbVar;
        boolean z;
        ?? r16;
        byte b;
        String str;
        int size;
        int i;
        byte b2;
        String[] strArr;
        qwb qwbVar;
        TLObject tLObject2 = tLObject;
        byte b3 = this.a;
        byte b4 = 23;
        String str2 = null;
        byte b5 = 8;
        byte b6 = 13;
        byte b7 = 5;
        byte b8 = 3;
        byte b9 = 2;
        boolean z2 = true;
        boolean z3 = true;
        boolean z4 = true;
        byte b10 = 0;
        int i2 = 0;
        Object obj = this.b;
        switch (b3) {
            case 0:
                pm.h3(new f65((gf5) obj, bvbVar, b5));
                break;
            case 1:
                pm.h3(new f65((ou5) obj, tLObject2, b4));
                break;
            case 2:
                pm.h3(new vt5((xu5) obj, bvbVar, tLObject2, b8));
                break;
            case 3:
                pm.h3(new y06((m76) obj, tLObject2, b6));
                break;
            case 4:
                pm.h3(new hh6((di6) obj, bvbVar, b8));
                break;
            case 5:
                pm.h3(new yh6((ui6) obj, bvbVar, tLObject2, z2 ? 1 : 0));
                break;
            case 6:
                pm.h3(new yh6((zi6) obj, tLObject2, bvbVar, b7));
                break;
            case 7:
                pm.h3(new yh6((m67) obj, bvbVar, tLObject2, b4));
                break;
            case 8:
                ((ConnectionsManager) obj).cleanup(false);
                pm.h3(new ba7(tLObject2, (byte) 0));
                break;
            case 9:
                pm.h3(new ps2((Runnable) obj, b9));
                break;
            case 10:
                fd7 fd7Var = (fd7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject2 instanceof jhd ? ((jhd) tLObject2).participant : null;
                boolean z5 = (bvbVar != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    klb klbVar2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    klbVar = klbVar2;
                } else {
                    klbVar = null;
                }
                fd7Var.a(z5, klbVar, str2);
                break;
            case 11:
                pm.h3(new kd7((ld7) obj, tLObject2, (byte) 0));
                break;
            case 12:
                md7 md7Var = (md7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject2 instanceof nud) {
                    ArrayList<dsb> arrayList2 = ((nud) tLObject2).documents;
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        dsb dsbVar = arrayList2.get(i3);
                        i3++;
                        arrayList.add(md7Var.d(dsbVar));
                    }
                }
                pm.h3(new ka7(md7Var, tLObject2, arrayList, b7));
                break;
            case 13:
                pm.h3(new xp7((NotificationsSettingsActivity) obj, z3 ? 1 : 0));
                break;
            case 14:
                pm.h3(new uv7((hx7) obj, bvbVar, tLObject2, b8));
                break;
            case 15:
                d48 d48Var = (d48) obj;
                if (bvbVar != null && bvbVar.text != null) {
                    pm.h3(new qo7(d48Var, bvbVar, (byte) 28));
                    break;
                }
                break;
            case 16:
                pm.h3(new j58((ul8) obj, tLObject2, (byte) 26));
                break;
            case 17:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                pm.h3(new uv7((Object) premiumPreviewFragment, (Object) bvbVar, (Object) tLObject2, (byte) 24));
                break;
            case 18:
                pm.h3(new xo8((PrivacyControlActivity) obj, tLObject2, z4 ? 1 : 0));
                break;
            case 19:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject2 != null) {
                    pm.h3(new xo8(privacySettingsActivity, (oed) tLObject2, (byte) 4));
                    break;
                }
                break;
            case 20:
                au8 au8Var = (au8) obj;
                int i4 = au8Var.f;
                if (tLObject2 instanceof xpd) {
                    xpd xpdVar = (xpd) tLObject2;
                    rd7.w1(i4).o4(xpdVar.users, false);
                    rd7.w1(i4).h4(xpdVar.chats, false);
                    tLObject2 = xpdVar.webpage;
                }
                if (tLObject2 instanceof xcd) {
                    ArrayList arrayList3 = new ArrayList();
                    xcd xcdVar = (xcd) tLObject2;
                    nic nicVar = xcdVar.cached_page;
                    if (nicVar != null) {
                        int size3 = nicVar.blocks.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size3) {
                                oic oicVar = xcdVar.cached_page.blocks.get(i5);
                                if (oicVar instanceof vjc) {
                                    if (i5 != 0) {
                                        oic oicVar2 = xcdVar.cached_page.blocks.get(i5 - 1);
                                        if (oicVar2 instanceof akc) {
                                            str = l.y(((akc) oicVar2).text).toString();
                                            vjc vjcVar = (vjc) oicVar;
                                            size = vjcVar.items.size();
                                            i = b10;
                                            while (i < size) {
                                                skc skcVar = vjcVar.items.get(i);
                                                if (skcVar instanceof vkc) {
                                                    vkc vkcVar = (vkc) skcVar;
                                                    String C = l.C(vkcVar.text);
                                                    String charSequence = l.y(vkcVar.text).toString();
                                                    if (!TextUtils.isEmpty(C) && !TextUtils.isEmpty(charSequence)) {
                                                        b2 = b10;
                                                        if (str != null) {
                                                            strArr = new String[2];
                                                            strArr[b2] = md6.M0(2131744991, null);
                                                            strArr[1] = str;
                                                        } else {
                                                            strArr = new String[1];
                                                            strArr[b2] = md6.M0(2131744991, null);
                                                        }
                                                        arrayList3.add(new ed7(charSequence, strArr, C));
                                                        i++;
                                                        b10 = b2;
                                                    }
                                                }
                                                b2 = b10;
                                                i++;
                                                b10 = b2;
                                            }
                                            b = b10;
                                        }
                                    }
                                    str = null;
                                    vjc vjcVar2 = (vjc) oicVar;
                                    size = vjcVar2.items.size();
                                    i = b10;
                                    while (i < size) {
                                    }
                                    b = b10;
                                } else {
                                    b = b10;
                                    if (!(oicVar instanceof qic)) {
                                    }
                                }
                                i5++;
                                b10 = b;
                            } else {
                                b = b10;
                            }
                        }
                        au8Var.I = xcdVar;
                        r16 = b;
                    } else {
                        r16 = false;
                    }
                    pm.h3(new xo8(au8Var, arrayList3, (byte) 22));
                    z = r16;
                } else {
                    z = false;
                }
                au8Var.J = z;
                break;
            case 21:
                pm.h3(new u09((p29) obj, tLObject2, (byte) 11));
                break;
            case 22:
                n49 n49Var = (n49) obj;
                if (tLObject2 instanceof snd) {
                    snd sndVar = (snd) tLObject2;
                    int i6 = sndVar.count;
                    sndVar.users.size();
                    n49Var.post(new ft8(n49Var, i6, sndVar, b8));
                    break;
                }
                break;
            case 23:
                pm.h3(new q49((w49) obj, tLObject2, b10));
                break;
            case 24:
                pm.h3(new hf9((if9) obj, tLObject2, b10));
                break;
            case 25:
                pm.h3(new hf9((oj9) obj, tLObject2, b7));
                break;
            case 26:
                pm.h3(new hf9((im9) obj, tLObject2, b5));
                break;
            case 27:
                pm.h3(new qv8((jm9) obj, tLObject2, bvbVar, b6));
                break;
            case 28:
                zp9 zp9Var = (zp9) obj;
                int i7 = zp9Var.e;
                if (tLObject2 instanceof hsd) {
                    hsd hsdVar = (hsd) tLObject2;
                    rd7.w1(i7).o4(hsdVar.users, false);
                    rd7.w1(i7).h4(hsdVar.chats, false);
                    if (zp9Var.S != null && !zp9Var.w) {
                        while (true) {
                            if (i2 < hsdVar.participants.size()) {
                                if (pth.n(hsdVar.participants.get(i2).peer) == zp9Var.b) {
                                    zp9Var.y = hsdVar.participants.get(i2);
                                } else {
                                    i2++;
                                }
                            }
                        }
                        pwb pwbVar = zp9Var.y;
                        if (pwbVar != null && (qwbVar = pwbVar.video) != null) {
                            NativeInstance nativeInstance = zp9Var.S;
                            String str3 = qwbVar.endpoint;
                            NativeInstance.SsrcGroup[] J = zp9.J(qwbVar);
                            zp9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str3, J, zp9Var.T, pth.n(zp9Var.y.peer));
                            pm.h3(new hf9(zp9Var, zp9Var.y.video.endpoint, (byte) 18));
                            break;
                        } else {
                            pm.h3(new vp9(zp9Var, b9));
                            break;
                        }
                    }
                }
                break;
            default:
                pm.h3(new iy9((h1a) obj, tLObject2, b9));
                break;
        }
    }
}
