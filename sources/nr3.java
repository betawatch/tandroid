// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject h;
    public final /* synthetic */ ArrayList n;
    public final /* synthetic */ TLObject r;

    public /* synthetic */ nr3(q57 q57Var, TLObject tLObject, ArrayList arrayList, int i, fv6 fv6Var, TLRPC.StickerSet stickerSet, TLRPC.TL_messages_allStickers tL_messages_allStickers, int i2) {
        this.a = (byte) 2;
        this.b = q57Var;
        this.h = tLObject;
        this.n = arrayList;
        this.c = i;
        this.e = fv6Var;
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
                yr3 yr3Var = (yr3) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = (String) obj;
                sad sadVar = (sad) tLObject;
                rr3 rr3Var = yr3Var.n0;
                ArrayList arrayList2 = yr3Var.M;
                ArrayList arrayList3 = yr3Var.L;
                int i5 = yr3Var.w0;
                if (i3 == yr3Var.T && (i2 <= 0 || i2 == yr3Var.h0)) {
                    yr3Var.H0--;
                    if (tL_error == null) {
                        yr3Var.f0 = str;
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        at7.b0(i5).r1(messages_messages.users, messages_messages.chats, true, true);
                        kq7.w1(i5).q4(messages_messages.users, false);
                        kq7.w1(i5).j4(messages_messages.chats, false);
                        if (sadVar.offset_id == 0) {
                            arrayList2.clear();
                        }
                        yr3Var.g0 = messages_messages.next_rate;
                        int i6 = 0;
                        while (i6 < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i6);
                            int i7 = kq7.w1(i5).Z.get(vh7.E0(message));
                            if (i7 == 0 || message.id > i7) {
                                vh7 vh7Var = (vh7) arrayList.get(i6);
                                if (!arrayList3.isEmpty()) {
                                    for (int i8 = i4; i8 < arrayList3.size(); i8++) {
                                        vh7 vh7Var2 = (vh7) arrayList3.get(i8);
                                        if (vh7Var2 == null || vh7Var == null || vh7Var.i1() != vh7Var2.i1() || vh7.E0(vh7Var.k) != vh7.E0(vh7Var2.k)) {
                                        }
                                    }
                                }
                                arrayList2.add(vh7Var);
                                Integer num = (Integer) (message.out ? kq7.w1(i5).V : kq7.w1(i5).U).get(Long.valueOf(vh7.E0(message)));
                                if (num != null) {
                                    message.unread = num.intValue() < message.id;
                                }
                            }
                            i6++;
                            i4 = 0;
                        }
                        yr3Var.R = true;
                        yr3Var.a0 = messages_messages.messages.size() != 20;
                        if (i2 > 0) {
                            yr3Var.k0 = i2;
                            if (yr3Var.j0 != i2) {
                                yr3Var.s.clear();
                            }
                            if (yr3Var.i0 != i2) {
                                rr3Var.b();
                            }
                        }
                        rr3Var.f(yr3Var.s, yr3Var.z0);
                        ip3 ip3Var = yr3Var.Y;
                        if (ip3Var != null) {
                            ip3Var.d(yr3Var.H0 > 0, true);
                            yr3Var.Y.c();
                        }
                        yr3Var.K0 = true;
                        yr3Var.L0 = true;
                        i = 0;
                        yr3Var.d = false;
                        csd csdVar = yr3Var.I0;
                        if (csdVar != null) {
                            ((TextView) csdVar.b).setText(qo6.a0(null, null, 2131745312, yr3Var.d0));
                        }
                        yr3Var.f();
                        yr3Var.S = i;
                        break;
                    }
                }
                i = 0;
                yr3Var.S = i;
                break;
            case 1:
                yr3 yr3Var2 = (yr3) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                String str2 = (String) obj;
                pad padVar = (pad) tLObject;
                rr3 rr3Var2 = yr3Var2.n0;
                ArrayList arrayList4 = yr3Var2.L;
                int i9 = yr3Var2.w0;
                if (i3 == yr3Var2.X && (i2 <= 0 || i2 == yr3Var2.h0)) {
                    yr3Var2.H0--;
                    if (tL_error2 == null) {
                        yr3Var2.f0 = str2;
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        at7.b0(i9).r1(messages_messages2.users, messages_messages2.chats, true, true);
                        kq7.w1(i9).q4(messages_messages2.users, false);
                        kq7.w1(i9).j4(messages_messages2.chats, false);
                        if (padVar.add_offset == 0) {
                            arrayList4.clear();
                        }
                        yr3Var2.g0 = messages_messages2.next_rate;
                        for (int i10 = 0; i10 < messages_messages2.messages.size(); i10++) {
                            TLRPC.Message message2 = messages_messages2.messages.get(i10);
                            int i11 = kq7.w1(i9).Z.get(vh7.E0(message2));
                            if (i11 == 0 || message2.id > i11) {
                                arrayList4.add((vh7) arrayList.get(i10));
                            }
                        }
                        yr3Var2.R = true;
                        yr3Var2.b0 = messages_messages2.messages.size() != 20;
                        if (i2 > 0) {
                            yr3Var2.k0 = i2;
                            if (yr3Var2.j0 != i2) {
                                yr3Var2.s.clear();
                            }
                            if (yr3Var2.i0 != i2) {
                                rr3Var2.b();
                            }
                        }
                        rr3Var2.f(yr3Var2.s, yr3Var2.z0);
                        ip3 ip3Var2 = yr3Var2.Y;
                        if (ip3Var2 != null) {
                            ip3Var2.d(yr3Var2.H0 > 0, true);
                            yr3Var2.Y.c();
                        }
                        yr3Var2.f();
                    }
                }
                yr3Var2.U = 0;
                break;
            default:
                q57 q57Var = (q57) obj3;
                fv6 fv6Var = (fv6) obj2;
                TLRPC.TL_messages_allStickers tL_messages_allStickers = (TLRPC.TL_messages_allStickers) tLObject;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                ArrayList arrayList5 = this.n;
                arrayList5.set(i3, tL_messages_stickerSet);
                fv6Var.k(((TLRPC.StickerSet) obj).id, tL_messages_stickerSet);
                if (fv6Var.m() == tL_messages_allStickers.sets.size()) {
                    while (i4 < arrayList5.size()) {
                        if (arrayList5.get(i4) == null) {
                            arrayList5.remove(i4);
                            i4--;
                        }
                        i4++;
                    }
                    q57Var.C1(this.d, arrayList5, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, null);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ nr3(yr3 yr3Var, int i, int i2, TLRPC.TL_error tL_error, String str, TLObject tLObject, TLMethod tLMethod, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = yr3Var;
        this.c = i;
        this.d = i2;
        this.e = tL_error;
        this.f = str;
        this.h = tLObject;
        this.r = tLMethod;
        this.n = arrayList;
    }
}
