// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject h;
    public final /* synthetic */ ArrayList n;
    public final /* synthetic */ TLObject r;

    public /* synthetic */ bo3(uz6 uz6Var, TLObject tLObject, ArrayList arrayList, int i, kp6 kp6Var, TLRPC.StickerSet stickerSet, TLRPC.TL_messages_allStickers tL_messages_allStickers, int i2) {
        this.a = (byte) 2;
        this.b = uz6Var;
        this.h = tLObject;
        this.n = arrayList;
        this.c = i;
        this.e = kp6Var;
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
                mo3 mo3Var = (mo3) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = (String) obj;
                TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal = (TLMethod_messages_searchGlobal) tLObject;
                fo3 fo3Var = mo3Var.k0;
                ArrayList arrayList2 = mo3Var.J;
                ArrayList arrayList3 = mo3Var.I;
                int i5 = mo3Var.t0;
                if (i3 == mo3Var.Q && (i2 <= 0 || i2 == mo3Var.e0)) {
                    mo3Var.E0--;
                    if (tL_error == null) {
                        mo3Var.c0 = str;
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        en7.a0(i5).q1(messages_messages.users, messages_messages.chats, true, true);
                        pk7.u1(i5).m4(messages_messages.users, false);
                        pk7.u1(i5).f4(messages_messages.chats, false);
                        if (tLMethod_messages_searchGlobal.offset_id == 0) {
                            arrayList2.clear();
                        }
                        mo3Var.d0 = messages_messages.next_rate;
                        int i6 = 0;
                        while (i6 < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i6);
                            int i7 = pk7.u1(i5).W.get(fc7.E0(message));
                            if (i7 == 0 || message.id > i7) {
                                fc7 fc7Var = (fc7) arrayList.get(i6);
                                if (!arrayList3.isEmpty()) {
                                    for (int i8 = i4; i8 < arrayList3.size(); i8++) {
                                        fc7 fc7Var2 = (fc7) arrayList3.get(i8);
                                        if (fc7Var2 == null || fc7Var == null || fc7Var.i1() != fc7Var2.i1() || fc7.E0(fc7Var.k) != fc7.E0(fc7Var2.k)) {
                                        }
                                    }
                                }
                                arrayList2.add(fc7Var);
                                Integer num = (Integer) (message.out ? pk7.u1(i5).S : pk7.u1(i5).R).get(Long.valueOf(fc7.E0(message)));
                                if (num != null) {
                                    message.unread = num.intValue() < message.id;
                                }
                            }
                            i6++;
                            i4 = 0;
                        }
                        mo3Var.O = true;
                        mo3Var.X = messages_messages.messages.size() != 20;
                        if (i2 > 0) {
                            mo3Var.h0 = i2;
                            if (mo3Var.g0 != i2) {
                                mo3Var.s.clear();
                            }
                            if (mo3Var.f0 != i2) {
                                fo3Var.b();
                            }
                        }
                        fo3Var.f(mo3Var.s, mo3Var.w0);
                        wl3 wl3Var = mo3Var.V;
                        if (wl3Var != null) {
                            wl3Var.d(mo3Var.E0 > 0, true);
                            mo3Var.V.c();
                        }
                        mo3Var.H0 = true;
                        mo3Var.I0 = true;
                        i = 0;
                        mo3Var.d = false;
                        d1c d1cVar = mo3Var.F0;
                        if (d1cVar != null) {
                            ((TextView) d1cVar.b).setText(wi6.a0(null, null, 2131745340, mo3Var.a0));
                        }
                        mo3Var.f();
                        mo3Var.P = i;
                        break;
                    }
                }
                i = 0;
                mo3Var.P = i;
                break;
            case 1:
                mo3 mo3Var2 = (mo3) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                String str2 = (String) obj;
                TLMethod_messages_search tLMethod_messages_search = (TLMethod_messages_search) tLObject;
                fo3 fo3Var2 = mo3Var2.k0;
                ArrayList arrayList4 = mo3Var2.I;
                int i9 = mo3Var2.t0;
                if (i3 == mo3Var2.U && (i2 <= 0 || i2 == mo3Var2.e0)) {
                    mo3Var2.E0--;
                    if (tL_error2 == null) {
                        mo3Var2.c0 = str2;
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        en7.a0(i9).q1(messages_messages2.users, messages_messages2.chats, true, true);
                        pk7.u1(i9).m4(messages_messages2.users, false);
                        pk7.u1(i9).f4(messages_messages2.chats, false);
                        if (tLMethod_messages_search.add_offset == 0) {
                            arrayList4.clear();
                        }
                        mo3Var2.d0 = messages_messages2.next_rate;
                        for (int i10 = 0; i10 < messages_messages2.messages.size(); i10++) {
                            TLRPC.Message message2 = messages_messages2.messages.get(i10);
                            int i11 = pk7.u1(i9).W.get(fc7.E0(message2));
                            if (i11 == 0 || message2.id > i11) {
                                arrayList4.add((fc7) arrayList.get(i10));
                            }
                        }
                        mo3Var2.O = true;
                        mo3Var2.Y = messages_messages2.messages.size() != 20;
                        if (i2 > 0) {
                            mo3Var2.h0 = i2;
                            if (mo3Var2.g0 != i2) {
                                mo3Var2.s.clear();
                            }
                            if (mo3Var2.f0 != i2) {
                                fo3Var2.b();
                            }
                        }
                        fo3Var2.f(mo3Var2.s, mo3Var2.w0);
                        wl3 wl3Var2 = mo3Var2.V;
                        if (wl3Var2 != null) {
                            wl3Var2.d(mo3Var2.E0 > 0, true);
                            mo3Var2.V.c();
                        }
                        mo3Var2.f();
                    }
                }
                mo3Var2.R = 0;
                break;
            default:
                uz6 uz6Var = (uz6) obj3;
                kp6 kp6Var = (kp6) obj2;
                TLRPC.TL_messages_allStickers tL_messages_allStickers = (TLRPC.TL_messages_allStickers) tLObject;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                ArrayList arrayList5 = this.n;
                arrayList5.set(i3, tL_messages_stickerSet);
                kp6Var.k(((TLRPC.StickerSet) obj).id, tL_messages_stickerSet);
                if (kp6Var.m() == tL_messages_allStickers.sets.size()) {
                    while (i4 < arrayList5.size()) {
                        if (arrayList5.get(i4) == null) {
                            arrayList5.remove(i4);
                            i4--;
                        }
                        i4++;
                    }
                    uz6Var.C1(this.d, arrayList5, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, null);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ bo3(mo3 mo3Var, int i, int i2, TLRPC.TL_error tL_error, String str, TLObject tLObject, TLMethod tLMethod, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = mo3Var;
        this.c = i;
        this.d = i2;
        this.e = tL_error;
        this.f = str;
        this.h = tLObject;
        this.r = tLMethod;
        this.n = arrayList;
    }
}
