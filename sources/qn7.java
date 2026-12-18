// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class qn7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qn7(pz7 pz7Var, lz7 lz7Var, int i) {
        this.a = (byte) 11;
        this.c = pz7Var;
        this.d = lz7Var;
        this.b = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = 0;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ep7 ep7Var = (ep7) obj2;
                String str = (String) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    if (g31.a) {
                        pj4.b("account " + ep7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    ep7Var.getUserConfig().d = true;
                    hwa.f = str;
                    hwa.e = i2;
                    ep7Var.getUserConfig().u(false);
                }
                cm.f3(new pm7(ep7Var, (byte) 19));
                break;
            case 1:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                yvc yvcVar = (yvc) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < vector.objects.size()) {
                        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) vector.objects.get(i);
                        arrayList.add(tL_premiumGiftCodeOption);
                        String str2 = tL_premiumGiftCodeOption.store_product;
                        if (str2 != null) {
                            pa5 pa5Var = new pa5();
                            pa5Var.c = "inapp";
                            pa5Var.b = str2;
                            arrayList2.add(pa5Var.a());
                        }
                        i++;
                    }
                    boolean isEmpty = arrayList2.isEmpty();
                    int i3 = this.b;
                    if (!isEmpty && np0.j()) {
                        yj0.h().o(arrayList2, new bo(arrayList, chat, i3, yvcVar));
                        break;
                    } else {
                        cm.f3(new fp0(chat, i3, arrayList, yvcVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 2:
                cm.f3(new i17((e) obj2, tLObject, this.b, obj, (byte) 9));
                break;
            case 3:
                cm.f3(new tj7((Object) tLObject, this.b, obj2, (Object) tL_error, obj, (byte) 6));
                break;
            case 4:
                ar3 ar3Var = (ar3) obj2;
                ar3Var.getClass();
                cm.f3(new i17((an9) ar3Var, this.b, tLObject, (String) obj, (byte) 21));
                break;
            case 5:
                cm.f3(new lh4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                break;
            case 6:
                ui4 ui4Var = (ui4) obj2;
                ti4 ti4Var = (ti4) obj;
                ui4Var.z0 = false;
                if (!(tLObject instanceof Vector)) {
                    if (tL_error != null) {
                        if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                            ui4Var.h(0, false);
                            break;
                        } else {
                            ui4Var.u0 = false;
                            ui4Var.c(ti4Var, false, false);
                            ui4Var.q(i2);
                            break;
                        }
                    }
                } else {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (ui4Var.q0 == null) {
                            ui4Var.q0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector2.objects.get(i);
                            ui4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                            i++;
                        }
                    }
                    ui4Var.q(i2);
                    break;
                }
                break;
            case 7:
                cm.f3(new i17((e) obj2, tLObject, this.b, obj, (byte) 24));
                break;
            case 8:
                cm.f3(new i17((an9) obj2, this.b, tLObject, (String) obj, (byte) 28));
                break;
            case 9:
                l47 l47Var = (l47) obj2;
                yvc yvcVar2 = (yvc) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (!z) {
                    l47Var.B1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new ip0(yvcVar2, (byte) 8));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    l47Var.B1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), l47.s(arrayList3), new ip0(yvcVar2, (byte) 7));
                    break;
                }
            case 10:
                cm.f3(new uf6(obj2, (Object) tLObject, this.b, obj, (byte) 11));
                break;
            case 11:
                cm.f3(new uf6(obj2, (Object) tLObject, obj, this.b, (byte) 13));
                break;
            case 12:
                cm.f3(new uf6((Object) tLObject, this.b, obj2, obj, (byte) 15));
                break;
            case 13:
                cm.f3(new uf6(obj2, this.b, (Object) tLObject, obj, (byte) 27));
                break;
            case 14:
                cm.f3(new qta(obj2, this.b, (Object) tLObject, obj, (byte) 2));
                break;
            case 15:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                break;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ qn7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ qn7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
