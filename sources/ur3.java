// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ur3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject h;
    public final /* synthetic */ ArrayList n;
    public final /* synthetic */ TLObject r;

    public /* synthetic */ ur3(x57 x57Var, TLObject tLObject, ArrayList arrayList, int i, mv6 mv6Var, TLRPC.StickerSet stickerSet, TLRPC.TL_messages_allStickers tL_messages_allStickers, int i2) {
        this.a = (byte) 2;
        this.b = x57Var;
        this.h = tLObject;
        this.n = arrayList;
        this.c = i;
        this.e = mv6Var;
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
                es3 es3Var = (es3) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = (String) obj;
                TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal = (TLMethod_messages_searchGlobal) tLObject;
                xr3 xr3Var = es3Var.n0;
                ArrayList arrayList2 = es3Var.M;
                ArrayList arrayList3 = es3Var.L;
                int i5 = es3Var.w0;
                if (i3 == es3Var.T && (i2 <= 0 || i2 == es3Var.h0)) {
                    es3Var.H0--;
                    if (tL_error == null) {
                        es3Var.f0 = str;
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        et7.a0(i5).q1(messages_messages.users, messages_messages.chats, true, true);
                        pq7.v1(i5).o4(messages_messages.users, false);
                        pq7.v1(i5).h4(messages_messages.chats, false);
                        if (tLMethod_messages_searchGlobal.offset_id == 0) {
                            arrayList2.clear();
                        }
                        es3Var.g0 = messages_messages.next_rate;
                        int i6 = 0;
                        while (i6 < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i6);
                            int i7 = pq7.v1(i5).Z.get(fi7.E0(message));
                            if (i7 == 0 || message.id > i7) {
                                fi7 fi7Var = (fi7) arrayList.get(i6);
                                if (!arrayList3.isEmpty()) {
                                    for (int i8 = i4; i8 < arrayList3.size(); i8++) {
                                        fi7 fi7Var2 = (fi7) arrayList3.get(i8);
                                        if (fi7Var2 == null || fi7Var == null || fi7Var.i1() != fi7Var2.i1() || fi7.E0(fi7Var.k) != fi7.E0(fi7Var2.k)) {
                                        }
                                    }
                                }
                                arrayList2.add(fi7Var);
                                Integer num = (Integer) (message.out ? pq7.v1(i5).V : pq7.v1(i5).U).get(Long.valueOf(fi7.E0(message)));
                                if (num != null) {
                                    message.unread = num.intValue() < message.id;
                                }
                            }
                            i6++;
                            i4 = 0;
                        }
                        es3Var.R = true;
                        es3Var.a0 = messages_messages.messages.size() != 20;
                        if (i2 > 0) {
                            es3Var.k0 = i2;
                            if (es3Var.j0 != i2) {
                                es3Var.s.clear();
                            }
                            if (es3Var.i0 != i2) {
                                xr3Var.b();
                            }
                        }
                        xr3Var.f(es3Var.s, es3Var.z0);
                        pp3 pp3Var = es3Var.Y;
                        if (pp3Var != null) {
                            pp3Var.d(es3Var.H0 > 0, true);
                            es3Var.Y.c();
                        }
                        es3Var.K0 = true;
                        es3Var.L0 = true;
                        i = 0;
                        es3Var.d = false;
                        z8c z8cVar = es3Var.I0;
                        if (z8cVar != null) {
                            ((TextView) z8cVar.b).setText(xo6.a0(null, null, 2131745309, es3Var.d0));
                        }
                        es3Var.f();
                        es3Var.S = i;
                        break;
                    }
                }
                i = 0;
                es3Var.S = i;
                break;
            case 1:
                es3 es3Var2 = (es3) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                String str2 = (String) obj;
                TLMethod_messages_search tLMethod_messages_search = (TLMethod_messages_search) tLObject;
                xr3 xr3Var2 = es3Var2.n0;
                ArrayList arrayList4 = es3Var2.L;
                int i9 = es3Var2.w0;
                if (i3 == es3Var2.X && (i2 <= 0 || i2 == es3Var2.h0)) {
                    es3Var2.H0--;
                    if (tL_error2 == null) {
                        es3Var2.f0 = str2;
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        et7.a0(i9).q1(messages_messages2.users, messages_messages2.chats, true, true);
                        pq7.v1(i9).o4(messages_messages2.users, false);
                        pq7.v1(i9).h4(messages_messages2.chats, false);
                        if (tLMethod_messages_search.add_offset == 0) {
                            arrayList4.clear();
                        }
                        es3Var2.g0 = messages_messages2.next_rate;
                        for (int i10 = 0; i10 < messages_messages2.messages.size(); i10++) {
                            TLRPC.Message message2 = messages_messages2.messages.get(i10);
                            int i11 = pq7.v1(i9).Z.get(fi7.E0(message2));
                            if (i11 == 0 || message2.id > i11) {
                                arrayList4.add((fi7) arrayList.get(i10));
                            }
                        }
                        es3Var2.R = true;
                        es3Var2.b0 = messages_messages2.messages.size() != 20;
                        if (i2 > 0) {
                            es3Var2.k0 = i2;
                            if (es3Var2.j0 != i2) {
                                es3Var2.s.clear();
                            }
                            if (es3Var2.i0 != i2) {
                                xr3Var2.b();
                            }
                        }
                        xr3Var2.f(es3Var2.s, es3Var2.z0);
                        pp3 pp3Var2 = es3Var2.Y;
                        if (pp3Var2 != null) {
                            pp3Var2.d(es3Var2.H0 > 0, true);
                            es3Var2.Y.c();
                        }
                        es3Var2.f();
                    }
                }
                es3Var2.U = 0;
                break;
            default:
                x57 x57Var = (x57) obj3;
                mv6 mv6Var = (mv6) obj2;
                TLRPC.TL_messages_allStickers tL_messages_allStickers = (TLRPC.TL_messages_allStickers) tLObject;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                ArrayList arrayList5 = this.n;
                arrayList5.set(i3, tL_messages_stickerSet);
                mv6Var.k(((TLRPC.StickerSet) obj).id, tL_messages_stickerSet);
                if (mv6Var.m() == tL_messages_allStickers.sets.size()) {
                    while (i4 < arrayList5.size()) {
                        if (arrayList5.get(i4) == null) {
                            arrayList5.remove(i4);
                            i4--;
                        }
                        i4++;
                    }
                    x57Var.C1(this.d, arrayList5, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, null);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ur3(es3 es3Var, int i, int i2, TLRPC.TL_error tL_error, String str, TLObject tLObject, TLMethod tLMethod, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = es3Var;
        this.c = i;
        this.d = i2;
        this.e = tL_error;
        this.f = str;
        this.h = tLObject;
        this.r = tLMethod;
        this.n = arrayList;
    }
}
