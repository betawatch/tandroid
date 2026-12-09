// default package

import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jh7(zs7 zs7Var, vs7 vs7Var, int i) {
        this.a = (byte) 11;
        this.c = zs7Var;
        this.d = vs7Var;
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
                xi7 xi7Var = (xi7) obj2;
                String str = (String) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    if (o21.a) {
                        mf4.b("account " + xi7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    xi7Var.getUserConfig().d = true;
                    bna.f = str;
                    bna.e = i2;
                    xi7Var.getUserConfig().u(false);
                }
                bm.f3(new kg7(xi7Var, (byte) 19));
                break;
            case 1:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                glc glcVar = (glc) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < vector.objects.size()) {
                        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) vector.objects.get(i);
                        arrayList.add(tL_premiumGiftCodeOption);
                        String str2 = tL_premiumGiftCodeOption.store_product;
                        if (str2 != null) {
                            h33 h33Var = new h33();
                            h33Var.b = "inapp";
                            h33Var.a = str2;
                            arrayList2.add(h33Var.a());
                        }
                        i++;
                    }
                    boolean isEmpty = arrayList2.isEmpty();
                    int i3 = this.b;
                    if (!isEmpty && wo0.j()) {
                        lj0.h().o(arrayList2, new zn(arrayList, chat, i3, glcVar));
                        break;
                    } else {
                        bm.f3(new oo0(chat, i3, arrayList, glcVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 2:
                bm.f3(new av6((e) obj2, tLObject, this.b, obj, (byte) 9));
                break;
            case 3:
                bm.f3(new md7((Object) tLObject, this.b, obj2, (Object) tL_error, obj, (byte) 6));
                break;
            case 4:
                d5a d5aVar = (d5a) obj2;
                d5aVar.getClass();
                bm.f3(new av6((gf9) d5aVar, this.b, tLObject, (String) obj, (byte) 21));
                break;
            case 5:
                bm.f3(new jd4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                break;
            case 6:
                re4 re4Var = (re4) obj2;
                qe4 qe4Var = (qe4) obj;
                re4Var.z0 = false;
                if (!(tLObject instanceof Vector)) {
                    if (tL_error != null) {
                        if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                            re4Var.h(0, false);
                            break;
                        } else {
                            re4Var.u0 = false;
                            re4Var.c(qe4Var, false, false);
                            re4Var.q(i2);
                            break;
                        }
                    }
                } else {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (re4Var.q0 == null) {
                            re4Var.q0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector2.objects.get(i);
                            re4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                            i++;
                        }
                    }
                    re4Var.q(i2);
                    break;
                }
                break;
            case 7:
                bm.f3(new av6((e) obj2, tLObject, this.b, obj, (byte) 24));
                break;
            case 8:
                bm.f3(new av6((gf9) obj2, this.b, tLObject, (String) obj, (byte) 28));
                break;
            case 9:
                dy6 dy6Var = (dy6) obj2;
                glc glcVar2 = (glc) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (!z) {
                    dy6Var.B1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new ro0(glcVar2, (byte) 8));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    dy6Var.B1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), dy6.s(arrayList3), new ro0(glcVar2, (byte) 7));
                    break;
                }
            case 10:
                bm.f3(new r96(obj2, (Object) tLObject, this.b, obj, (byte) 11));
                break;
            case 11:
                bm.f3(new r96(obj2, (Object) tLObject, obj, this.b, (byte) 13));
                break;
            case 12:
                bm.f3(new r96((Object) tLObject, this.b, obj2, obj, (byte) 15));
                break;
            case 13:
                bm.f3(new wka((FrameLayout) obj2, this.b, (Object) tLObject, obj, (byte) 1));
                break;
            case 14:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                break;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ jh7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ jh7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
