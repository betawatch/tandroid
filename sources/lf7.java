// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class lf7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lf7(xq7 xq7Var, uq7 uq7Var, int i) {
        this.a = (byte) 11;
        this.c = xq7Var;
        this.d = uq7Var;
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
                zg7 zg7Var = (zg7) obj2;
                String str = (String) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    if (d21.a) {
                        ve4.b("account " + zg7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    zg7Var.getUserConfig().d = true;
                    mka.f = str;
                    mka.e = i2;
                    zg7Var.getUserConfig().u(false);
                }
                ol.d3(new te7(zg7Var, (byte) 18));
                break;
            case 1:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                qic qicVar = (qic) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < vector.objects.size()) {
                        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) vector.objects.get(i);
                        arrayList.add(tL_premiumGiftCodeOption);
                        String str2 = tL_premiumGiftCodeOption.store_product;
                        if (str2 != null) {
                            j5 j5Var = new j5();
                            j5Var.b = "inapp";
                            j5Var.a = str2;
                            arrayList2.add(j5Var.a());
                        }
                        i++;
                    }
                    boolean isEmpty = arrayList2.isEmpty();
                    int i3 = this.b;
                    if (!isEmpty && lo0.j()) {
                        aj0.h().o(arrayList2, new mn(arrayList, chat, i3, qicVar));
                        break;
                    } else {
                        ol.d3(new do0(chat, i3, arrayList, qicVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 2:
                ol.d3(new et6((e) obj2, tLObject, this.b, obj, (byte) 9));
                break;
            case 3:
                ol.d3(new ob7((Object) tLObject, this.b, obj2, (Object) tL_error, obj, (byte) 6));
                break;
            case 4:
                s2a s2aVar = (s2a) obj2;
                s2aVar.getClass();
                ol.d3(new et6((lc9) s2aVar, this.b, tLObject, (String) obj, (byte) 21));
                break;
            case 5:
                ol.d3(new rc4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                break;
            case 6:
                ae4 ae4Var = (ae4) obj2;
                zd4 zd4Var = (zd4) obj;
                ae4Var.z0 = false;
                if (!(tLObject instanceof Vector)) {
                    if (tL_error != null) {
                        if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                            ae4Var.h(0, false);
                            break;
                        } else {
                            ae4Var.u0 = false;
                            ae4Var.c(zd4Var, false, false);
                            ae4Var.q(i2);
                            break;
                        }
                    }
                } else {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (ae4Var.q0 == null) {
                            ae4Var.q0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector2.objects.get(i);
                            ae4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                            i++;
                        }
                    }
                    ae4Var.q(i2);
                    break;
                }
                break;
            case 7:
                ol.d3(new et6((e) obj2, tLObject, this.b, obj, (byte) 24));
                break;
            case 8:
                ol.d3(new et6((lc9) obj2, this.b, tLObject, (String) obj, (byte) 28));
                break;
            case 9:
                hw6 hw6Var = (hw6) obj2;
                qic qicVar2 = (qic) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (!z) {
                    hw6Var.B1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new go0(qicVar2, (byte) 8));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    hw6Var.B1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), hw6.s(arrayList3), new go0(qicVar2, (byte) 7));
                    break;
                }
            case 10:
                ol.d3(new v76(obj2, (Object) tLObject, this.b, obj, (byte) 11));
                break;
            case 11:
                ol.d3(new v76(obj2, obj, this.b, (Object) tLObject, (byte) 13));
                break;
            case 12:
                ol.d3(new v76(obj2, this.b, (Object) tLObject, obj, (byte) 29));
                break;
            case 13:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                break;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ lf7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ lf7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
