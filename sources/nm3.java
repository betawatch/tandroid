// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject h;
    public final /* synthetic */ ArrayList n;
    public final /* synthetic */ TLObject r;

    public /* synthetic */ nm3(nv6 nv6Var, TLObject tLObject, ArrayList arrayList, int i, fl6 fl6Var, TLRPC.StickerSet stickerSet, TLRPC.TL_messages_allStickers tL_messages_allStickers, int i2) {
        this.a = (byte) 2;
        this.b = nv6Var;
        this.h = tLObject;
        this.n = arrayList;
        this.c = i;
        this.e = fl6Var;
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
                xm3 xm3Var = (xm3) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = (String) obj;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) tLObject;
                qm3 qm3Var = xm3Var.k0;
                ArrayList arrayList2 = xm3Var.I;
                int i5 = xm3Var.t0;
                if (i3 == xm3Var.U && (i2 <= 0 || i2 == xm3Var.e0)) {
                    xm3Var.E0--;
                    if (tL_error == null) {
                        xm3Var.c0 = str;
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        vi7.a0(i5).n1(messages_messages.users, messages_messages.chats, true, true);
                        fg7.s1(i5).j4(messages_messages.users, false);
                        fg7.s1(i5).c4(messages_messages.chats, false);
                        if (tL_messages_search.add_offset == 0) {
                            arrayList2.clear();
                        }
                        xm3Var.d0 = messages_messages.next_rate;
                        for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                            TLRPC.Message message = messages_messages.messages.get(i6);
                            int i7 = fg7.s1(i5).U.get(z77.B0(message));
                            if (i7 == 0 || message.id > i7) {
                                arrayList2.add((z77) arrayList.get(i6));
                            }
                        }
                        xm3Var.O = true;
                        xm3Var.Y = messages_messages.messages.size() != 20;
                        if (i2 > 0) {
                            xm3Var.h0 = i2;
                            if (xm3Var.g0 != i2) {
                                xm3Var.s.clear();
                            }
                            if (xm3Var.f0 != i2) {
                                qm3Var.b();
                            }
                        }
                        qm3Var.f(xm3Var.s, xm3Var.w0);
                        hk3 hk3Var = xm3Var.V;
                        if (hk3Var != null) {
                            hk3Var.d(xm3Var.E0 > 0, true);
                            xm3Var.V.c();
                        }
                        xm3Var.f();
                    }
                }
                xm3Var.R = 0;
                break;
            case 1:
                xm3 xm3Var2 = (xm3) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                String str2 = (String) obj;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) tLObject;
                qm3 qm3Var2 = xm3Var2.k0;
                ArrayList arrayList3 = xm3Var2.J;
                ArrayList arrayList4 = xm3Var2.I;
                int i8 = xm3Var2.t0;
                if (i3 == xm3Var2.Q && (i2 <= 0 || i2 == xm3Var2.e0)) {
                    xm3Var2.E0--;
                    if (tL_error2 == null) {
                        xm3Var2.c0 = str2;
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        vi7.a0(i8).n1(messages_messages2.users, messages_messages2.chats, true, true);
                        fg7.s1(i8).j4(messages_messages2.users, false);
                        fg7.s1(i8).c4(messages_messages2.chats, false);
                        if (tL_messages_searchGlobal.offset_id == 0) {
                            arrayList3.clear();
                        }
                        xm3Var2.d0 = messages_messages2.next_rate;
                        int i9 = 0;
                        while (i9 < messages_messages2.messages.size()) {
                            TLRPC.Message message2 = messages_messages2.messages.get(i9);
                            int i10 = fg7.s1(i8).U.get(z77.B0(message2));
                            if (i10 == 0 || message2.id > i10) {
                                z77 z77Var = (z77) arrayList.get(i9);
                                if (!arrayList4.isEmpty()) {
                                    for (int i11 = i4; i11 < arrayList4.size(); i11++) {
                                        z77 z77Var2 = (z77) arrayList4.get(i11);
                                        if (z77Var2 == null || z77Var == null || z77Var.e1() != z77Var2.e1() || z77.B0(z77Var.k) != z77.B0(z77Var2.k)) {
                                        }
                                    }
                                }
                                arrayList3.add(z77Var);
                                Integer num = (Integer) (message2.out ? fg7.s1(i8).Q : fg7.s1(i8).P).get(Long.valueOf(z77.B0(message2)));
                                if (num != null) {
                                    message2.unread = num.intValue() < message2.id;
                                }
                            }
                            i9++;
                            i4 = 0;
                        }
                        xm3Var2.O = true;
                        xm3Var2.X = messages_messages2.messages.size() != 20;
                        if (i2 > 0) {
                            xm3Var2.h0 = i2;
                            if (xm3Var2.g0 != i2) {
                                xm3Var2.s.clear();
                            }
                            if (xm3Var2.f0 != i2) {
                                qm3Var2.b();
                            }
                        }
                        qm3Var2.f(xm3Var2.s, xm3Var2.w0);
                        hk3 hk3Var2 = xm3Var2.V;
                        if (hk3Var2 != null) {
                            hk3Var2.d(xm3Var2.E0 > 0, true);
                            xm3Var2.V.c();
                        }
                        xm3Var2.H0 = true;
                        xm3Var2.I0 = true;
                        i = 0;
                        xm3Var2.d = false;
                        stb stbVar = xm3Var2.F0;
                        if (stbVar != null) {
                            ((TextView) stbVar.b).setText(ue6.a0(null, null, 2131745465, xm3Var2.a0));
                        }
                        xm3Var2.f();
                        xm3Var2.P = i;
                        break;
                    }
                }
                i = 0;
                xm3Var2.P = i;
                break;
            default:
                nv6 nv6Var = (nv6) obj3;
                fl6 fl6Var = (fl6) obj2;
                TLRPC.TL_messages_allStickers tL_messages_allStickers = (TLRPC.TL_messages_allStickers) tLObject;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                ArrayList arrayList5 = this.n;
                arrayList5.set(i3, tL_messages_stickerSet);
                fl6Var.k(((TLRPC.StickerSet) obj).id, tL_messages_stickerSet);
                if (fl6Var.m() == tL_messages_allStickers.sets.size()) {
                    while (i4 < arrayList5.size()) {
                        if (arrayList5.get(i4) == null) {
                            arrayList5.remove(i4);
                            i4--;
                        }
                        i4++;
                    }
                    nv6Var.B1(this.d, arrayList5, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, null);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ nm3(xm3 xm3Var, int i, int i2, TLRPC.TL_error tL_error, String str, TLObject tLObject, TLMethod tLMethod, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = xm3Var;
        this.c = i;
        this.d = i2;
        this.e = tL_error;
        this.f = str;
        this.h = tLObject;
        this.r = tLMethod;
        this.n = arrayList;
    }
}
