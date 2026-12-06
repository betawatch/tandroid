// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dg7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dg7(rr7 rr7Var, nr7 nr7Var, int i) {
        this.a = (byte) 11;
        this.c = rr7Var;
        this.d = nr7Var;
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
                qh7 qh7Var = (qh7) obj2;
                String str = (String) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    if (j21.a) {
                        if4.b("account " + qh7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    qh7Var.getUserConfig().d = true;
                    fma.f = str;
                    fma.e = i2;
                    qh7Var.getUserConfig().u(false);
                }
                ul.e3(new ef7(qh7Var, (byte) 19));
                break;
            case 1:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                mkc mkcVar = (mkc) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < vector.objects.size()) {
                        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) vector.objects.get(i);
                        arrayList.add(tL_premiumGiftCodeOption);
                        String str2 = tL_premiumGiftCodeOption.store_product;
                        if (str2 != null) {
                            b33 b33Var = new b33();
                            b33Var.b = "inapp";
                            b33Var.a = str2;
                            arrayList2.add(b33Var.a());
                        }
                        i++;
                    }
                    boolean isEmpty = arrayList2.isEmpty();
                    int i3 = this.b;
                    if (!isEmpty && ro0.j()) {
                        gj0.h().o(arrayList2, new sn(arrayList, chat, i3, mkcVar));
                        break;
                    } else {
                        ul.e3(new jo0(chat, i3, arrayList, mkcVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 2:
                ul.e3(new vt6((e) obj2, tLObject, this.b, obj, (byte) 9));
                break;
            case 3:
                ul.e3(new hc7((Object) tLObject, this.b, obj2, (Object) tL_error, obj, (byte) 6));
                break;
            case 4:
                j4a j4aVar = (j4a) obj2;
                j4aVar.getClass();
                ul.e3(new vt6((be9) j4aVar, this.b, tLObject, (String) obj, (byte) 21));
                break;
            case 5:
                ul.e3(new fd4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                break;
            case 6:
                ne4 ne4Var = (ne4) obj2;
                me4 me4Var = (me4) obj;
                ne4Var.z0 = false;
                if (!(tLObject instanceof Vector)) {
                    if (tL_error != null) {
                        if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                            ne4Var.h(0, false);
                            break;
                        } else {
                            ne4Var.u0 = false;
                            ne4Var.c(me4Var, false, false);
                            ne4Var.q(i2);
                            break;
                        }
                    }
                } else {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (ne4Var.q0 == null) {
                            ne4Var.q0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector2.objects.get(i);
                            ne4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                            i++;
                        }
                    }
                    ne4Var.q(i2);
                    break;
                }
                break;
            case 7:
                ul.e3(new vt6((e) obj2, tLObject, this.b, obj, (byte) 24));
                break;
            case 8:
                ul.e3(new vt6((be9) obj2, this.b, tLObject, (String) obj, (byte) 28));
                break;
            case 9:
                yw6 yw6Var = (yw6) obj2;
                mkc mkcVar2 = (mkc) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (!z) {
                    yw6Var.B1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new mo0(mkcVar2, (byte) 8));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    yw6Var.B1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), yw6.s(arrayList3), new mo0(mkcVar2, (byte) 7));
                    break;
                }
            case 10:
                ul.e3(new l86(obj2, (Object) tLObject, this.b, obj, (byte) 11));
                break;
            case 11:
                ul.e3(new l86(obj2, (Object) tLObject, obj, this.b, (byte) 13));
                break;
            case 12:
                ul.e3(new l86((Object) tLObject, this.b, obj2, obj, (byte) 14));
                break;
            case 13:
                ul.e3(new xla(obj2, this.b, (Object) tLObject, obj, (byte) 0));
                break;
            case 14:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                break;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ dg7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ dg7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
