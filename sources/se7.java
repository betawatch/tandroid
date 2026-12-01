// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class se7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ se7(int i, Object obj, Object obj2, byte b) {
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
                fg7 fg7Var = (fg7) obj2;
                String str = (String) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    if (r11.a) {
                        ae4.b("account " + fg7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    fg7Var.getUserConfig().d = true;
                    vja.f = str;
                    vja.e = i2;
                    fg7Var.getUserConfig().u(false);
                }
                gl.d3(new ae7(fg7Var, (byte) 18));
                break;
            case 1:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                shc shcVar = (shc) obj;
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
                    if (!isEmpty && zn0.j()) {
                        ni0.h().o(arrayList2, new zm(arrayList, chat, i3, shcVar));
                        break;
                    } else {
                        gl.d3(new rn0(chat, i3, arrayList, shcVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 2:
                gl.d3(new ls6((e) obj2, tLObject, this.b, obj, (byte) 9));
                break;
            case 3:
                gl.d3(new va7((Object) tLObject, this.b, obj2, (Object) tL_error, obj, (byte) 6));
                break;
            case 4:
                ym3 ym3Var = (ym3) obj2;
                ym3Var.getClass();
                gl.d3(new ls6((sb9) ym3Var, this.b, tLObject, (String) obj, (byte) 21));
                break;
            case 5:
                gl.d3(new xb4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                break;
            case 6:
                fd4 fd4Var = (fd4) obj2;
                ed4 ed4Var = (ed4) obj;
                fd4Var.z0 = false;
                if (!(tLObject instanceof Vector)) {
                    if (tL_error != null) {
                        if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                            fd4Var.h(0, false);
                            break;
                        } else {
                            fd4Var.u0 = false;
                            fd4Var.c(ed4Var, false, false);
                            fd4Var.q(i2);
                            break;
                        }
                    }
                } else {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (fd4Var.q0 == null) {
                            fd4Var.q0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector2.objects.get(i);
                            fd4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                            i++;
                        }
                    }
                    fd4Var.q(i2);
                    break;
                }
                break;
            case 7:
                gl.d3(new ls6((e) obj2, tLObject, this.b, obj, (byte) 24));
                break;
            case 8:
                gl.d3(new ls6((sb9) obj2, this.b, tLObject, (String) obj, (byte) 28));
                break;
            case 9:
                ov6 ov6Var = (ov6) obj2;
                shc shcVar2 = (shc) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (!z) {
                    ov6Var.B1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new un0(shcVar2, (byte) 8));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    ov6Var.B1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), ov6.s(arrayList3), new un0(shcVar2, (byte) 7));
                    break;
                }
            case 10:
                gl.d3(new b76(obj2, (Object) tLObject, this.b, obj, (byte) 11));
                break;
            case 11:
                gl.d3(new b76(obj2, this.b, (Object) tLObject, obj, (byte) 28));
                break;
            case 12:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                break;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ se7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
