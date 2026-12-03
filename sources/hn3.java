// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject h;
    public final /* synthetic */ ArrayList n;
    public final /* synthetic */ TLObject r;

    public /* synthetic */ hn3(iw6 iw6Var, TLObject tLObject, ArrayList arrayList, int i, bm6 bm6Var, TLRPC.StickerSet stickerSet, TLRPC.TL_messages_allStickers tL_messages_allStickers, int i2) {
        this.a = (byte) 2;
        this.b = iw6Var;
        this.h = tLObject;
        this.n = arrayList;
        this.c = i;
        this.e = bm6Var;
        this.f = stickerSet;
        this.r = tL_messages_allStickers;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        ArrayList arrayList = this.n;
        int i2 = this.d;
        TLObject tLObject = this.r;
        Object obj = this.f;
        Object obj2 = this.e;
        int i3 = this.c;
        TLObject tLObject2 = this.h;
        Object obj3 = this.b;
        int i4 = 0;
        switch (b) {
            case 0:
                rn3 rn3Var = (rn3) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = (String) obj;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) tLObject;
                kn3 kn3Var = rn3Var.k0;
                ArrayList arrayList2 = rn3Var.I;
                int i5 = rn3Var.t0;
                if (i3 == rn3Var.U && (i2 <= 0 || i2 == rn3Var.e0)) {
                    rn3Var.E0--;
                    if (tL_error == null) {
                        rn3Var.c0 = str;
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        pj7.a0(i5).o1(messages_messages.users, messages_messages.chats, true, true);
                        ah7.s1(i5).k4(messages_messages.users, false);
                        ah7.s1(i5).d4(messages_messages.chats, false);
                        if (tL_messages_search.add_offset == 0) {
                            arrayList2.clear();
                        }
                        rn3Var.d0 = messages_messages.next_rate;
                        for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                            TLRPC.Message message = messages_messages.messages.get(i6);
                            int i7 = ah7.s1(i5).W.get(u87.B0(message));
                            if (i7 == 0 || message.id > i7) {
                                arrayList2.add((u87) arrayList.get(i6));
                            }
                        }
                        rn3Var.O = true;
                        rn3Var.Y = messages_messages.messages.size() != 20;
                        if (i2 > 0) {
                            rn3Var.h0 = i2;
                            if (rn3Var.g0 != i2) {
                                rn3Var.s.clear();
                            }
                            if (rn3Var.f0 != i2) {
                                kn3Var.b();
                            }
                        }
                        kn3Var.f(rn3Var.s, rn3Var.w0);
                        bl3 bl3Var = rn3Var.V;
                        if (bl3Var != null) {
                            bl3Var.d(rn3Var.E0 > 0, true);
                            rn3Var.V.c();
                        }
                        rn3Var.f();
                    }
                }
                rn3Var.R = 0;
                break;
            case 1:
                rn3 rn3Var2 = (rn3) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                String str2 = (String) obj;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) tLObject;
                kn3 kn3Var2 = rn3Var2.k0;
                ArrayList arrayList3 = rn3Var2.J;
                ArrayList arrayList4 = rn3Var2.I;
                int i8 = rn3Var2.t0;
                if (i3 == rn3Var2.Q && (i2 <= 0 || i2 == rn3Var2.e0)) {
                    rn3Var2.E0--;
                    if (tL_error2 == null) {
                        rn3Var2.c0 = str2;
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        pj7.a0(i8).o1(messages_messages2.users, messages_messages2.chats, true, true);
                        ah7.s1(i8).k4(messages_messages2.users, false);
                        ah7.s1(i8).d4(messages_messages2.chats, false);
                        if (tL_messages_searchGlobal.offset_id == 0) {
                            arrayList3.clear();
                        }
                        rn3Var2.d0 = messages_messages2.next_rate;
                        int i9 = 0;
                        while (i9 < messages_messages2.messages.size()) {
                            TLRPC.Message message2 = messages_messages2.messages.get(i9);
                            int i10 = ah7.s1(i8).W.get(u87.B0(message2));
                            if (i10 == 0 || message2.id > i10) {
                                u87 u87Var = (u87) arrayList.get(i9);
                                if (!arrayList4.isEmpty()) {
                                    for (int i11 = i4; i11 < arrayList4.size(); i11++) {
                                        u87 u87Var2 = (u87) arrayList4.get(i11);
                                        if (u87Var2 == null || u87Var == null || u87Var.f1() != u87Var2.f1() || u87.B0(u87Var.k) != u87.B0(u87Var2.k)) {
                                        }
                                    }
                                }
                                arrayList3.add(u87Var);
                                Integer num = (Integer) (message2.out ? ah7.s1(i8).S : ah7.s1(i8).R).get(Long.valueOf(u87.B0(message2)));
                                if (num != null) {
                                    message2.unread = num.intValue() < message2.id;
                                }
                            }
                            i9++;
                            i4 = 0;
                        }
                        rn3Var2.O = true;
                        rn3Var2.X = messages_messages2.messages.size() != 20;
                        if (i2 > 0) {
                            rn3Var2.h0 = i2;
                            if (rn3Var2.g0 != i2) {
                                rn3Var2.s.clear();
                            }
                            if (rn3Var2.f0 != i2) {
                                kn3Var2.b();
                            }
                        }
                        kn3Var2.f(rn3Var2.s, rn3Var2.w0);
                        bl3 bl3Var2 = rn3Var2.V;
                        if (bl3Var2 != null) {
                            bl3Var2.d(rn3Var2.E0 > 0, true);
                            rn3Var2.V.c();
                        }
                        rn3Var2.H0 = true;
                        rn3Var2.I0 = true;
                        i = 0;
                        rn3Var2.d = false;
                        kub kubVar = rn3Var2.F0;
                        if (kubVar != null) {
                            ((TextView) kubVar.b).setText(qf6.a0(null, null, 2131745463, rn3Var2.a0));
                        }
                        rn3Var2.f();
                        rn3Var2.P = i;
                        break;
                    }
                }
                i = 0;
                rn3Var2.P = i;
                break;
            default:
                iw6 iw6Var = (iw6) obj3;
                bm6 bm6Var = (bm6) obj2;
                TLRPC.TL_messages_allStickers tL_messages_allStickers = (TLRPC.TL_messages_allStickers) tLObject;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                ArrayList arrayList5 = this.n;
                arrayList5.set(i3, tL_messages_stickerSet);
                bm6Var.k(((TLRPC.StickerSet) obj).id, tL_messages_stickerSet);
                if (bm6Var.m() == tL_messages_allStickers.sets.size()) {
                    while (i4 < arrayList5.size()) {
                        if (arrayList5.get(i4) == null) {
                            arrayList5.remove(i4);
                            i4--;
                        }
                        i4++;
                    }
                    iw6Var.B1(this.d, arrayList5, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, null);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ hn3(rn3 rn3Var, int i, int i2, TLRPC.TL_error tL_error, String str, TLObject tLObject, TLMethod tLMethod, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = rn3Var;
        this.c = i;
        this.d = i2;
        this.e = tL_error;
        this.f = str;
        this.h = tLObject;
        this.r = tLMethod;
        this.n = arrayList;
    }
}
