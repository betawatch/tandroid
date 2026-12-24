// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class aj7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ aj7(int i, Object obj, Object obj2, byte b) {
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
                pk7 pk7Var = (pk7) obj2;
                String str = (String) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    if (l21.a) {
                        zf4.b("account " + pk7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    pk7Var.getUserConfig().d = true;
                    hqa.f = str;
                    hqa.e = i2;
                    pk7Var.getUserConfig().u(false);
                }
                bm.g3(new cg7(pk7Var, (byte) 2));
                break;
            case 1:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                cqc cqcVar = (cqc) obj;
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
                    if (!isEmpty && vo0.j()) {
                        mj0.h().o(arrayList2, new ao(arrayList, chat, i3, cqcVar));
                        break;
                    } else {
                        bm.g3(new no0(chat, i3, arrayList, cqcVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 2:
                bm.g3(new rw6((e) obj2, tLObject, this.b, obj, (byte) 9));
                break;
            case 3:
                bm.g3(new ef7((Object) tLObject, this.b, obj2, (Object) tL_error, obj, (byte) 6));
                break;
            case 4:
                mo3 mo3Var = (mo3) obj2;
                mo3Var.getClass();
                bm.g3(new rw6((ai9) mo3Var, this.b, tLObject, (String) obj, (byte) 21));
                break;
            case 5:
                bm.g3(new wd4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                break;
            case 6:
                ef4 ef4Var = (ef4) obj2;
                df4 df4Var = (df4) obj;
                ef4Var.A0 = false;
                if (!(tLObject instanceof Vector)) {
                    if (tL_error != null) {
                        if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                            ef4Var.h(0, false);
                            break;
                        } else {
                            ef4Var.v0 = false;
                            ef4Var.c(df4Var, false, false);
                            ef4Var.q(i2);
                            break;
                        }
                    }
                } else {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (ef4Var.r0 == null) {
                            ef4Var.r0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector2.objects.get(i);
                            ef4Var.r0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                            i++;
                        }
                    }
                    ef4Var.q(i2);
                    break;
                }
                break;
            case 7:
                bm.g3(new rw6((e) obj2, tLObject, this.b, obj, (byte) 24));
                break;
            case 8:
                bm.g3(new rw6((ai9) obj2, this.b, tLObject, (String) obj, (byte) 28));
                break;
            case 9:
                uz6 uz6Var = (uz6) obj2;
                cqc cqcVar2 = (cqc) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (!z) {
                    uz6Var.C1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new qo0(cqcVar2, (byte) 8));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    uz6Var.C1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), uz6.t(arrayList3), new qo0(cqcVar2, (byte) 7));
                    break;
                }
            case 10:
                bm.g3(new cb6(obj2, (Object) tLObject, this.b, obj, (byte) 11));
                break;
            case 11:
                bm.g3(new cb6((Object) tLObject, this.b, obj2, obj, (byte) 13));
                break;
            case 12:
                bm.g3(new cb6(obj2, this.b, (Object) tLObject, obj, (byte) 25));
                break;
            case 13:
                bm.g3(new aqa(obj2, this.b, (Object) tLObject, obj, (byte) 0));
                break;
            case 14:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                break;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ aj7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
