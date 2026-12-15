// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class th7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ th7(jt7 jt7Var, ft7 ft7Var, int i) {
        this.a = (byte) 11;
        this.c = jt7Var;
        this.d = ft7Var;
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
                ij7 ij7Var = (ij7) obj2;
                String str = (String) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    if (o21.a) {
                        zf4.b("account " + ij7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    ij7Var.getUserConfig().d = true;
                    doa.f = str;
                    doa.e = i2;
                    ij7Var.getUserConfig().u(false);
                }
                bm.f3(new ug7(ij7Var, (byte) 19));
                break;
            case 1:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                qmc qmcVar = (qmc) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < vector.objects.size()) {
                        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) vector.objects.get(i);
                        arrayList.add(tL_premiumGiftCodeOption);
                        String str2 = tL_premiumGiftCodeOption.store_product;
                        if (str2 != null) {
                            s33 s33Var = new s33();
                            s33Var.b = "inapp";
                            s33Var.a = str2;
                            arrayList2.add(s33Var.a());
                        }
                        i++;
                    }
                    boolean isEmpty = arrayList2.isEmpty();
                    int i3 = this.b;
                    if (!isEmpty && xo0.j()) {
                        mj0.h().o(arrayList2, new ao(arrayList, chat, i3, qmcVar));
                        break;
                    } else {
                        bm.f3(new po0(chat, i3, arrayList, qmcVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 2:
                bm.f3(new jv6((e) obj2, tLObject, this.b, obj, (byte) 9));
                break;
            case 3:
                bm.f3(new xd7((Object) tLObject, this.b, obj2, (Object) tL_error, obj, (byte) 6));
                break;
            case 4:
                z5a z5aVar = (z5a) obj2;
                z5aVar.getClass();
                bm.f3(new jv6((zf9) z5aVar, this.b, tLObject, (String) obj, (byte) 21));
                break;
            case 5:
                bm.f3(new wd4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                break;
            case 6:
                ef4 ef4Var = (ef4) obj2;
                df4 df4Var = (df4) obj;
                ef4Var.z0 = false;
                if (!(tLObject instanceof Vector)) {
                    if (tL_error != null) {
                        if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                            ef4Var.h(0, false);
                            break;
                        } else {
                            ef4Var.u0 = false;
                            ef4Var.c(df4Var, false, false);
                            ef4Var.q(i2);
                            break;
                        }
                    }
                } else {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (ef4Var.q0 == null) {
                            ef4Var.q0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector2.objects.get(i);
                            ef4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                            i++;
                        }
                    }
                    ef4Var.q(i2);
                    break;
                }
                break;
            case 7:
                bm.f3(new jv6((e) obj2, tLObject, this.b, obj, (byte) 24));
                break;
            case 8:
                bm.f3(new jv6((zf9) obj2, this.b, tLObject, (String) obj, (byte) 28));
                break;
            case 9:
                my6 my6Var = (my6) obj2;
                qmc qmcVar2 = (qmc) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (!z) {
                    my6Var.B1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new so0(qmcVar2, (byte) 8));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    my6Var.B1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), my6.s(arrayList3), new so0(qmcVar2, (byte) 7));
                    break;
                }
            case 10:
                bm.f3(new la6(obj2, (Object) tLObject, this.b, obj, (byte) 11));
                break;
            case 11:
                bm.f3(new la6(obj2, (Object) tLObject, obj, this.b, (byte) 13));
                break;
            case 12:
                bm.f3(new la6((Object) tLObject, this.b, obj2, obj, (byte) 15));
                break;
            case 13:
                bm.f3(new la6(obj2, this.b, (Object) tLObject, obj, (byte) 27));
                break;
            case 14:
                bm.f3(new mla(obj2, this.b, (Object) tLObject, obj, (byte) 2));
                break;
            case 15:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                break;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ th7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ th7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
