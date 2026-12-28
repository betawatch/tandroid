// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uh7(int i, Object obj, Object obj2, byte b) {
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
                gj7 gj7Var = (gj7) obj2;
                String str = (String) obj;
                if (emb.d(hqb.b, tLObject)) {
                    if (y21.a) {
                        tg4.b("account " + gj7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    gj7Var.getUserConfig().d = true;
                    fna.f = str;
                    fna.e = i2;
                    gj7Var.getUserConfig().u(false);
                }
                nm.h3(new sd7(gj7Var, (byte) 2));
                break;
            case 1:
                tub tubVar = (tub) obj2;
                d8f d8fVar = (d8f) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < vector.objects.size()) {
                        ckc ckcVar = (ckc) vector.objects.get(i);
                        arrayList.add(ckcVar);
                        String str2 = ckcVar.store_product;
                        if (str2 != null) {
                            q75 q75Var = new q75();
                            q75Var.b = "inapp";
                            q75Var.a = str2;
                            arrayList2.add(q75Var.a());
                        }
                        i++;
                    }
                    boolean isEmpty = arrayList2.isEmpty();
                    int i3 = this.b;
                    if (!isEmpty && mp0.j()) {
                        ck0.h().o(arrayList2, new no(arrayList, tubVar, i3, d8fVar));
                        break;
                    } else {
                        nm.h3(new fp0(tubVar, i3, arrayList, d8fVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 2:
                nm.h3(new qv6((e) obj2, tLObject, this.b, obj, (byte) 9));
                break;
            case 3:
                nm.h3(new qd7((Object) tLObject, this.b, obj2, (Object) tL_error, obj, (byte) 6));
                break;
            case 4:
                i5a i5aVar = (i5a) obj2;
                i5aVar.getClass();
                nm.h3(new qv6((jf9) i5aVar, this.b, tLObject, (String) obj, (byte) 21));
                break;
            case 5:
                nm.h3(new pe4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                break;
            case 6:
                zf4 zf4Var = (zf4) obj2;
                yf4 yf4Var = (yf4) obj;
                zf4Var.y0 = false;
                if (!(tLObject instanceof Vector)) {
                    if (tL_error != null) {
                        if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                            zf4Var.j(0, false);
                            break;
                        } else {
                            zf4Var.t0 = false;
                            zf4Var.e(yf4Var, false, false);
                            zf4Var.s(i2);
                            break;
                        }
                    }
                } else {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (zf4Var.p0 == null) {
                            zf4Var.p0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            o0c o0cVar = (o0c) vector2.objects.get(i);
                            zf4Var.p0.put(Long.valueOf(o0cVar.offset), o0cVar);
                            i++;
                        }
                    }
                    zf4Var.s(i2);
                    break;
                }
                break;
            case 7:
                nm.h3(new qv6((e) obj2, tLObject, this.b, obj, (byte) 24));
                break;
            case 8:
                nm.h3(new qv6((jf9) obj2, this.b, tLObject, (String) obj, (byte) 28));
                break;
            case 9:
                sy6 sy6Var = (sy6) obj2;
                d8f d8fVar2 = (d8f) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (!z) {
                    sy6Var.C1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new gp0(d8fVar2, (byte) 8));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    sy6Var.C1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), sy6.t(arrayList3), new gp0(d8fVar2, (byte) 7));
                    break;
                }
            case 10:
                nm.h3(new ua6(obj2, (Object) tLObject, this.b, obj, (byte) 10));
                break;
            case 11:
                nm.h3(new ua6((Object) tLObject, this.b, obj2, obj, (byte) 13));
                break;
            case 12:
                nm.h3(new ua6(obj2, this.b, (Object) tLObject, obj, (byte) 25));
                break;
            case 13:
                nm.h3(new yma(obj2, this.b, (Object) tLObject, obj, (byte) 0));
                break;
            case 14:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                break;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ uh7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
