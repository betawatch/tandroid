// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject h;
    public final /* synthetic */ ArrayList n;
    public final /* synthetic */ TLObject r;

    public /* synthetic */ mr3(c57 c57Var, TLObject tLObject, ArrayList arrayList, int i, dv6 dv6Var, TLRPC.StickerSet stickerSet, TLRPC.TL_messages_allStickers tL_messages_allStickers, int i2) {
        this.a = (byte) 2;
        this.b = c57Var;
        this.h = tLObject;
        this.n = arrayList;
        this.c = i;
        this.e = dv6Var;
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
                xr3 xr3Var = (xr3) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = (String) obj;
                i9d i9dVar = (i9d) tLObject;
                qr3 qr3Var = xr3Var.n0;
                ArrayList arrayList2 = xr3Var.M;
                ArrayList arrayList3 = xr3Var.L;
                int i5 = xr3Var.w0;
                if (i3 == xr3Var.T && (i2 <= 0 || i2 == xr3Var.h0)) {
                    xr3Var.H0--;
                    if (tL_error == null) {
                        xr3Var.f0 = str;
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        ms7.b0(i5).r1(messages_messages.users, messages_messages.chats, true, true);
                        wp7.w1(i5).q4(messages_messages.users, false);
                        wp7.w1(i5).j4(messages_messages.chats, false);
                        if (i9dVar.offset_id == 0) {
                            arrayList2.clear();
                        }
                        xr3Var.g0 = messages_messages.next_rate;
                        int i6 = 0;
                        while (i6 < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i6);
                            int i7 = wp7.w1(i5).Z.get(hh7.E0(message));
                            if (i7 == 0 || message.id > i7) {
                                hh7 hh7Var = (hh7) arrayList.get(i6);
                                if (!arrayList3.isEmpty()) {
                                    for (int i8 = i4; i8 < arrayList3.size(); i8++) {
                                        hh7 hh7Var2 = (hh7) arrayList3.get(i8);
                                        if (hh7Var2 == null || hh7Var == null || hh7Var.i1() != hh7Var2.i1() || hh7.E0(hh7Var.k) != hh7.E0(hh7Var2.k)) {
                                        }
                                    }
                                }
                                arrayList2.add(hh7Var);
                                Integer num = (Integer) (message.out ? wp7.w1(i5).V : wp7.w1(i5).U).get(Long.valueOf(hh7.E0(message)));
                                if (num != null) {
                                    message.unread = num.intValue() < message.id;
                                }
                            }
                            i6++;
                            i4 = 0;
                        }
                        xr3Var.R = true;
                        xr3Var.a0 = messages_messages.messages.size() != 20;
                        if (i2 > 0) {
                            xr3Var.k0 = i2;
                            if (xr3Var.j0 != i2) {
                                xr3Var.s.clear();
                            }
                            if (xr3Var.i0 != i2) {
                                qr3Var.b();
                            }
                        }
                        qr3Var.f(xr3Var.s, xr3Var.z0);
                        hp3 hp3Var = xr3Var.Y;
                        if (hp3Var != null) {
                            hp3Var.d(xr3Var.H0 > 0, true);
                            xr3Var.Y.c();
                        }
                        xr3Var.K0 = true;
                        xr3Var.L0 = true;
                        i = 0;
                        xr3Var.d = false;
                        tqd tqdVar = xr3Var.I0;
                        if (tqdVar != null) {
                            ((TextView) tqdVar.b).setText(oo6.a0(null, null, 2131745312, xr3Var.d0));
                        }
                        xr3Var.f();
                        xr3Var.S = i;
                        break;
                    }
                }
                i = 0;
                xr3Var.S = i;
                break;
            case 1:
                xr3 xr3Var2 = (xr3) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                String str2 = (String) obj;
                f9d f9dVar = (f9d) tLObject;
                qr3 qr3Var2 = xr3Var2.n0;
                ArrayList arrayList4 = xr3Var2.L;
                int i9 = xr3Var2.w0;
                if (i3 == xr3Var2.X && (i2 <= 0 || i2 == xr3Var2.h0)) {
                    xr3Var2.H0--;
                    if (tL_error2 == null) {
                        xr3Var2.f0 = str2;
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        ms7.b0(i9).r1(messages_messages2.users, messages_messages2.chats, true, true);
                        wp7.w1(i9).q4(messages_messages2.users, false);
                        wp7.w1(i9).j4(messages_messages2.chats, false);
                        if (f9dVar.add_offset == 0) {
                            arrayList4.clear();
                        }
                        xr3Var2.g0 = messages_messages2.next_rate;
                        for (int i10 = 0; i10 < messages_messages2.messages.size(); i10++) {
                            TLRPC.Message message2 = messages_messages2.messages.get(i10);
                            int i11 = wp7.w1(i9).Z.get(hh7.E0(message2));
                            if (i11 == 0 || message2.id > i11) {
                                arrayList4.add((hh7) arrayList.get(i10));
                            }
                        }
                        xr3Var2.R = true;
                        xr3Var2.b0 = messages_messages2.messages.size() != 20;
                        if (i2 > 0) {
                            xr3Var2.k0 = i2;
                            if (xr3Var2.j0 != i2) {
                                xr3Var2.s.clear();
                            }
                            if (xr3Var2.i0 != i2) {
                                qr3Var2.b();
                            }
                        }
                        qr3Var2.f(xr3Var2.s, xr3Var2.z0);
                        hp3 hp3Var2 = xr3Var2.Y;
                        if (hp3Var2 != null) {
                            hp3Var2.d(xr3Var2.H0 > 0, true);
                            xr3Var2.Y.c();
                        }
                        xr3Var2.f();
                    }
                }
                xr3Var2.U = 0;
                break;
            default:
                c57 c57Var = (c57) obj3;
                dv6 dv6Var = (dv6) obj2;
                TLRPC.TL_messages_allStickers tL_messages_allStickers = (TLRPC.TL_messages_allStickers) tLObject;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                ArrayList arrayList5 = this.n;
                arrayList5.set(i3, tL_messages_stickerSet);
                dv6Var.k(((TLRPC.StickerSet) obj).id, tL_messages_stickerSet);
                if (dv6Var.m() == tL_messages_allStickers.sets.size()) {
                    while (i4 < arrayList5.size()) {
                        if (arrayList5.get(i4) == null) {
                            arrayList5.remove(i4);
                            i4--;
                        }
                        i4++;
                    }
                    c57Var.C1(this.d, arrayList5, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, null);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ mr3(xr3 xr3Var, int i, int i2, TLRPC.TL_error tL_error, String str, TLObject tLObject, TLMethod tLMethod, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = xr3Var;
        this.c = i;
        this.d = i2;
        this.e = tL_error;
        this.f = str;
        this.h = tLObject;
        this.r = tLMethod;
        this.n = arrayList;
    }
}
