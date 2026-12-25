// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class no7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ no7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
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
                cq7 cq7Var = (cq7) obj2;
                String str = (String) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    if (e41.a) {
                        rk4.b("account " + cq7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    cq7Var.getUserConfig().d = true;
                    xwa.f = str;
                    xwa.e = i2;
                    cq7Var.getUserConfig().u(false);
                }
                cn.g3(new ml7(cq7Var, (byte) 2));
                break;
            case 1:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                cxc cxcVar = (cxc) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < vector.objects.size()) {
                        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) vector.objects.get(i);
                        arrayList.add(tL_premiumGiftCodeOption);
                        String str2 = tL_premiumGiftCodeOption.store_product;
                        if (str2 != null) {
                            x53 x53Var = new x53();
                            x53Var.c = "inapp";
                            x53Var.b = str2;
                            arrayList2.add(x53Var.a());
                        }
                        i++;
                    }
                    boolean isEmpty = arrayList2.isEmpty();
                    int i3 = this.b;
                    if (!isEmpty && mq0.j()) {
                        yk0.h().o(arrayList2, new cp(arrayList, chat, i3, cxcVar));
                        break;
                    } else {
                        cn.g3(new eq0(chat, i3, arrayList, cxcVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 2:
                cn.g3(new g27((e) obj2, tLObject, this.b, obj, (byte) 9));
                break;
            case 3:
                cn.g3(new pk7((Object) tLObject, this.b, obj2, (Object) tL_error, obj, (byte) 6));
                break;
            case 4:
                lea leaVar = (lea) obj2;
                leaVar.getClass();
                cn.g3(new g27((tn9) leaVar, this.b, tLObject, (String) obj, (byte) 21));
                break;
            case 5:
                cn.g3(new ni4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                break;
            case 6:
                wj4 wj4Var = (wj4) obj2;
                vj4 vj4Var = (vj4) obj;
                wj4Var.A0 = false;
                if (!(tLObject instanceof Vector)) {
                    if (tL_error != null) {
                        if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                            wj4Var.h(0, false);
                            break;
                        } else {
                            wj4Var.v0 = false;
                            wj4Var.c(vj4Var, false, false);
                            wj4Var.q(i2);
                            break;
                        }
                    }
                } else {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (wj4Var.r0 == null) {
                            wj4Var.r0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector2.objects.get(i);
                            wj4Var.r0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                            i++;
                        }
                    }
                    wj4Var.q(i2);
                    break;
                }
                break;
            case 7:
                cn.g3(new g27((e) obj2, tLObject, this.b, obj, (byte) 24));
                break;
            case 8:
                cn.g3(new g27((tn9) obj2, this.b, tLObject, (String) obj, (byte) 28));
                break;
            case 9:
                i57 i57Var = (i57) obj2;
                cxc cxcVar2 = (cxc) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (!z) {
                    i57Var.C1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new hq0(cxcVar2, (byte) 8));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    i57Var.C1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), i57.t(arrayList3), new hq0(cxcVar2, (byte) 7));
                    break;
                }
            case 10:
                cn.g3(new bh6(obj2, (Object) tLObject, this.b, obj, (byte) 11));
                break;
            case 11:
                cn.g3(new bh6((Object) tLObject, this.b, obj2, obj, (byte) 13));
                break;
            case 12:
                cn.g3(new bh6(obj2, this.b, (Object) tLObject, obj, (byte) 25));
                break;
            case 13:
                cn.g3(new qwa(obj2, this.b, (Object) tLObject, obj, (byte) 0));
                break;
            case 14:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                break;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ no7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
