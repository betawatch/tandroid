// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class joa {
    public ArrayList A;
    public ArrayList B;
    public ArrayList C;
    public ArrayList D;
    public HashMap E;
    public long F;
    public int G;
    public boolean H;
    public boolean I;
    public boolean J;
    public Object K;
    public final /* synthetic */ xoa L;
    public final long a;
    public ArrayList b;
    public TLMethod c;
    public TLObject d;
    public byte e;
    public String f;
    public TLRPC.PhotoSize g;
    public TLObject h;
    public TLRPC.PhotoSize i;
    public TLRPC.InputFile j;
    public boolean k;
    public String l;
    public hh7 m;
    public TLRPC.EncryptedChat n;
    public die o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean[] s;
    public TLRPC.InputMedia t;
    public ArrayList u;
    public ArrayList v;
    public ArrayList w;
    public ArrayList x;
    public ArrayList y;
    public ArrayList z;

    public joa(xoa xoaVar, long j) {
        this.L = xoaVar;
        this.a = j;
    }

    public final void a(TLMethod tLMethod, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, joa joaVar, boolean z) {
        koa koaVar = new koa();
        koaVar.a = tLMethod;
        koaVar.c = arrayList;
        koaVar.e = arrayList2;
        koaVar.g = joaVar;
        koaVar.f = arrayList3;
        koaVar.i = z;
        ArrayList arrayList4 = this.b;
        if (arrayList4 == null) {
            arrayList4 = new ArrayList();
            this.b = arrayList4;
        }
        arrayList4.add(koaVar);
    }

    public final void b(long j) {
        this.e = (byte) 4;
        this.F = j;
        this.x = new ArrayList();
        this.z = new ArrayList();
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.y = new ArrayList();
        this.E = new HashMap();
        this.u = new ArrayList();
        this.v = new ArrayList();
        this.w = new ArrayList();
        this.C = new ArrayList();
        this.D = new ArrayList();
    }

    public final void c() {
        byte b = this.e;
        int i = q28.L;
        xoa xoaVar = this.L;
        if (b == 4) {
            for (int i2 = 0; i2 < this.x.size(); i2++) {
                hh7 hh7Var = (hh7) this.x.get(i2);
                xoaVar.getMessagesStorage().R0(hh7Var.r1 ? 1 : 0, hh7Var.k);
                TLRPC.Message message = hh7Var.k;
                message.send_state = 2;
                message.errorAllowedPriceStars = 0L;
                message.errorNewPriceStars = 0L;
                xoaVar.getNotificationCenter().k(i, Integer.valueOf(hh7Var.i1()));
                xoaVar.c0(hh7Var.i1());
                xoaVar.i0(hh7Var.i1(), this.H);
            }
            xoaVar.a.remove("group_" + this.F);
        } else {
            ms7 messagesStorage = xoaVar.getMessagesStorage();
            hh7 hh7Var2 = this.m;
            messagesStorage.R0(hh7Var2.r1 ? 1 : 0, hh7Var2.k);
            TLRPC.Message message2 = this.m.k;
            message2.send_state = 2;
            message2.errorAllowedPriceStars = 0L;
            message2.errorNewPriceStars = 0L;
            xoaVar.getNotificationCenter().k(i, Integer.valueOf(this.m.i1()));
            xoaVar.c0(this.m.i1());
            xoaVar.i0(this.m.i1(), this.H);
        }
        d();
    }

    public final void d() {
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            byte b = this.e;
            if (b == 4 || b == 0) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    koa koaVar = (koa) this.b.get(i);
                    TLMethod tLMethod = koaVar.a;
                    boolean z = tLMethod instanceof TLRPC.TL_messages_sendEncryptedMultiMedia;
                    xoa xoaVar = this.L;
                    if (z) {
                        xoaVar.getSecretChatHelper().k((TLRPC.TL_messages_sendEncryptedMultiMedia) koaVar.a, this);
                    } else if (tLMethod instanceof q9d) {
                        xoaVar.O((q9d) tLMethod, koaVar.c, koaVar.e, koaVar.f, koaVar.g, koaVar.i);
                    } else {
                        if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
                            if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaPaidMedia) {
                                xoaVar.O(tL_messages_sendMedia, koaVar.c, koaVar.e, koaVar.f, koaVar.g, koaVar.i);
                            } else {
                                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod;
                                if (tL_messages_sendMedia2.media instanceof TLRPC.TL_inputMediaPoll) {
                                    xoaVar.O(tL_messages_sendMedia2, koaVar.c, koaVar.e, koaVar.f, koaVar.g, koaVar.i);
                                }
                            }
                        }
                        xoaVar.M(tLMethod, koaVar.b, koaVar.d, koaVar.g, koaVar.h, null, koaVar.i);
                    }
                }
                this.b = null;
            }
        }
    }
}
