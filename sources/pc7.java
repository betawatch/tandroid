// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class pc7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pc7(int i, Object obj, Object obj2, byte b) {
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
                ce7 ce7Var = (ce7) obj2;
                String str = (String) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    if (g11.a) {
                        yc4.b("account " + ce7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    ce7Var.getUserConfig().d = true;
                    kha.f = str;
                    kha.e = i2;
                    ce7Var.getUserConfig().u(false);
                }
                gl.d3(new xb7(ce7Var, (byte) 18));
                break;
            case 1:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                gfc gfcVar = (gfc) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < vector.objects.size()) {
                        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) vector.objects.get(i);
                        arrayList.add(tL_premiumGiftCodeOption);
                        String str2 = tL_premiumGiftCodeOption.store_product;
                        if (str2 != null) {
                            ff3 ff3Var = new ff3();
                            ff3Var.b = "inapp";
                            ff3Var.a = str2;
                            arrayList2.add(ff3Var.a());
                        }
                        i++;
                    }
                    boolean isEmpty = arrayList2.isEmpty();
                    int i3 = this.b;
                    if (!isEmpty && on0.j()) {
                        di0.h().o(arrayList2, new zm(arrayList, chat, i3, gfcVar));
                        break;
                    } else {
                        gl.d3(new gn0(chat, i3, arrayList, gfcVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 2:
                gl.d3(new kq6((e) obj2, tLObject, this.b, obj, (byte) 9));
                break;
            case 3:
                gl.d3(new s87((Object) tLObject, this.b, obj2, (Object) tL_error, obj, (byte) 6));
                break;
            case 4:
                sz9 sz9Var = (sz9) obj2;
                sz9Var.getClass();
                gl.d3(new kq6((k99) sz9Var, this.b, tLObject, (String) obj, (byte) 21));
                break;
            case 5:
                gl.d3(new va4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                break;
            case 6:
                dc4 dc4Var = (dc4) obj2;
                cc4 cc4Var = (cc4) obj;
                dc4Var.z0 = false;
                if (!(tLObject instanceof Vector)) {
                    if (tL_error != null) {
                        if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                            dc4Var.h(0, false);
                            break;
                        } else {
                            dc4Var.u0 = false;
                            dc4Var.c(cc4Var, false, false);
                            dc4Var.q(i2);
                            break;
                        }
                    }
                } else {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (dc4Var.q0 == null) {
                            dc4Var.q0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector2.objects.get(i);
                            dc4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                            i++;
                        }
                    }
                    dc4Var.q(i2);
                    break;
                }
                break;
            case 7:
                gl.d3(new kq6((e) obj2, tLObject, this.b, obj, (byte) 24));
                break;
            case 8:
                gl.d3(new kq6((k99) obj2, this.b, tLObject, (String) obj, (byte) 28));
                break;
            case 9:
                ot6 ot6Var = (ot6) obj2;
                gfc gfcVar2 = (gfc) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (!z) {
                    ot6Var.B1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new jn0(gfcVar2, (byte) 8));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    ot6Var.B1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), ot6.s(arrayList3), new jn0(gfcVar2, (byte) 7));
                    break;
                }
            case 10:
                gl.d3(new a56(obj2, (Object) tLObject, this.b, obj, (byte) 11));
                break;
            case 11:
                gl.d3(new a56(obj2, this.b, (Object) tLObject, obj, (byte) 28));
                break;
            case 12:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                break;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ pc7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
