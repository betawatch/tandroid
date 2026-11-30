// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class rd7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rd7(int i, Object obj, Object obj2, byte b) {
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
                ef7 ef7Var = (ef7) obj2;
                String str = (String) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    if (g11.a) {
                        ed4.b("account " + ef7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    ef7Var.getUserConfig().d = true;
                    qia.f = str;
                    qia.e = i2;
                    ef7Var.getUserConfig().u(false);
                }
                hl.d3(new zc7(ef7Var, (byte) 18));
                break;
            case 1:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                ngc ngcVar = (ngc) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < vector.objects.size()) {
                        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) vector.objects.get(i);
                        arrayList.add(tL_premiumGiftCodeOption);
                        String str2 = tL_premiumGiftCodeOption.store_product;
                        if (str2 != null) {
                            if3 if3Var = new if3();
                            if3Var.b = "inapp";
                            if3Var.a = str2;
                            arrayList2.add(if3Var.a());
                        }
                        i++;
                    }
                    boolean isEmpty = arrayList2.isEmpty();
                    int i3 = this.b;
                    if (!isEmpty && on0.j()) {
                        di0.h().o(arrayList2, new an(arrayList, chat, i3, ngcVar));
                        break;
                    } else {
                        hl.d3(new gn0(chat, i3, arrayList, ngcVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 2:
                hl.d3(new nr6((e) obj2, tLObject, this.b, obj, (byte) 9));
                break;
            case 3:
                hl.d3(new u97((Object) tLObject, this.b, obj2, (Object) tL_error, obj, (byte) 6));
                break;
            case 4:
                z0a z0aVar = (z0a) obj2;
                z0aVar.getClass();
                hl.d3(new nr6((qa9) z0aVar, this.b, tLObject, (String) obj, (byte) 21));
                break;
            case 5:
                hl.d3(new bb4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                break;
            case 6:
                jc4 jc4Var = (jc4) obj2;
                ic4 ic4Var = (ic4) obj;
                jc4Var.z0 = false;
                if (!(tLObject instanceof Vector)) {
                    if (tL_error != null) {
                        if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                            jc4Var.h(0, false);
                            break;
                        } else {
                            jc4Var.u0 = false;
                            jc4Var.c(ic4Var, false, false);
                            jc4Var.q(i2);
                            break;
                        }
                    }
                } else {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (jc4Var.q0 == null) {
                            jc4Var.q0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector2.objects.get(i);
                            jc4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                            i++;
                        }
                    }
                    jc4Var.q(i2);
                    break;
                }
                break;
            case 7:
                hl.d3(new nr6((e) obj2, tLObject, this.b, obj, (byte) 24));
                break;
            case 8:
                hl.d3(new nr6((qa9) obj2, this.b, tLObject, (String) obj, (byte) 28));
                break;
            case 9:
                qu6 qu6Var = (qu6) obj2;
                ngc ngcVar2 = (ngc) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (!z) {
                    qu6Var.B1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new jn0(ngcVar2, (byte) 8));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    qu6Var.B1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), qu6.s(arrayList3), new jn0(ngcVar2, (byte) 7));
                    break;
                }
            case 10:
                hl.d3(new d66(obj2, (Object) tLObject, this.b, obj, (byte) 11));
                break;
            case 11:
                hl.d3(new d66(obj2, this.b, (Object) tLObject, obj, (byte) 28));
                break;
            case 12:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                break;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ rd7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
