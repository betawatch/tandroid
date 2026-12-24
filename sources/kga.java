// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kga implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ kga(oj0 oj0Var, Bitmap bitmap, int i, int i2, String str, boolean z) {
        this.e = oj0Var;
        this.f = bitmap;
        this.b = i;
        this.c = i2;
        this.h = str;
        this.d = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) != false) goto L18;
     */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        pia piaVar;
        int i;
        int i2;
        int i3;
        byte b = this.a;
        int i4 = 5;
        int i5 = this.b;
        int i6 = this.c;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = null;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                pia piaVar2 = (pia) obj3;
                TLRPC.Message message = (TLRPC.Message) obj2;
                ArrayList arrayList = (ArrayList) obj;
                boolean n5 = fc7.n5(message);
                boolean z = this.d;
                if (n5) {
                    i4 = 9;
                } else if (message.quick_reply_shortcut_id == 0 && message.quick_reply_shortcut == null) {
                    i4 = z ? 1 : 0;
                }
                en7 messagesStorage = piaVar2.getMessagesStorage();
                long j = message.random_id;
                long F1 = fc7.F1(message.peer_id);
                int i7 = this.b;
                messagesStorage.f2(j, F1, Integer.valueOf(i7), message.id, 0, z ? 1 : 0, message.quick_reply_shortcut_id);
                int i8 = i4;
                piaVar2.getMessagesStorage().n1(arrayList, true, false, false, 0, false, i8, message.quick_reply_shortcut_id);
                if (fc7.o3(message)) {
                    long F12 = fc7.F1(message.peer_id);
                    ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(Integer.valueOf(message.id));
                    piaVar2.getMessagesStorage().S0(F12, arrayList2, false, false, i8, (int) fc7.d2(piaVar2.currentAccount, message, 0));
                    piaVar2.getMessagesStorage().W1(F12, -F12, arrayList2, null);
                    piaVar = piaVar2;
                    bm.g3(new aga(piaVar, F12, arrayList2, (byte) 1));
                } else {
                    piaVar = piaVar2;
                }
                bm.g3(new k31(piaVar, message, i7, this.c, z));
                break;
            case 1:
                oj0 oj0Var = (oj0) obj3;
                Bitmap bitmap = (Bitmap) obj2;
                String str = (String) obj;
                Paint paint = (Paint) oj0Var.d;
                ?? r1 = oj0Var.b;
                if (bitmap != null && !bitmap.isRecycled()) {
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    int round = (int) Math.round(Math.sqrt(width * 324.0f));
                    int round2 = (int) Math.round(Math.sqrt(324.0f / width));
                    if (i5 == 90 || i5 == 270) {
                        i = round2;
                        i2 = round;
                    } else {
                        i2 = round2;
                        i = round;
                    }
                    int i9 = (r1 == true ? 1 : 0) << 1;
                    Bitmap createBitmap = Bitmap.createBitmap(i9 + i, i9 + i2, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                    int i10 = (r1 == true ? 1 : 0) + round;
                    int i11 = (r1 == true ? 1 : 0) + round2;
                    Rect rect2 = new Rect(r1 == true ? 1 : 0, r1 == true ? 1 : 0, i10, i11);
                    float f = r1 == true ? 1.0f : 0.0f;
                    canvas.translate((i / 2.0f) + f, (i2 / 2.0f) + f);
                    if (i6 == 1) {
                        canvas.scale(-1.0f, 1.0f);
                    } else if (i6 == 2) {
                        canvas.scale(1.0f, -1.0f);
                    }
                    canvas.rotate(i5);
                    float f2 = -(r1 == true ? 1 : 0);
                    nu9.n(round2, 2.0f, f2, f2 - (round / 2.0f), canvas);
                    try {
                        canvas.drawBitmap(bitmap, rect, rect2, (Paint) null);
                    } catch (Exception unused) {
                    }
                    Utilities.stackBlurBitmap(createBitmap, 6);
                    if (r1 > 0) {
                        float f3 = i10;
                        canvas.drawRect(0.0f, 0.0f, f3, f, paint);
                        float f4 = i11;
                        canvas.drawRect(0.0f, f, f, f4, paint);
                        float f5 = i10 + (r1 == true ? 1 : 0);
                        canvas.drawRect(f3, f, f5, f4, paint);
                        canvas.drawRect(0.0f, f4, f5, i11 + (r1 == true ? 1 : 0), paint);
                    }
                    bm.g3(new oi7((Object) oj0Var, (Object) str, (Object) createBitmap, this.d, (Object) bitmap, (byte) 2));
                    break;
                }
                break;
            case 2:
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = (ArrayList) obj2;
                zv1 zv1Var = ((qt1) obj3).b;
                if (this.d) {
                    i3 = ((e) zv1Var).currentAccount;
                    pk7.u1(i3).Z3.edit().remove("pin_" + zv1Var.m6).commit();
                    zv1Var.ld(0, true);
                } else {
                    zv1Var.getNotificationCenter().k(59, Long.valueOf(zv1Var.m6), arrayList3, Boolean.TRUE, arrayList4, null, 0, Integer.valueOf(i5), Boolean.valueOf(zv1Var.h5));
                }
                if (i6 == zv1Var.S3) {
                    zv1Var.Q3 = null;
                    break;
                }
                break;
            default:
                TLObject tLObject = (TLObject) obj3;
                String str2 = (String) obj2;
                ir2 ir2Var = (ir2) obj;
                boolean z2 = tLObject instanceof TL_stars.TL_payments_uniqueStarGift;
                int i12 = this.b;
                if (z2) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    pk7.u1(i12).m4(tL_payments_uniqueStarGift.users, false);
                    pk7.u1(i12).f4(tL_payments_uniqueStarGift.chats, false);
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    }
                }
                boolean z3 = this.d;
                if (tL_starGiftUnique != null) {
                    String str3 = tL_starGiftUnique.owner_address;
                    if (!z3) {
                        break;
                    } else if (c.b(str3, c.F(i12).A())) {
                        c.F(i12).D().j(tL_starGiftUnique);
                        a9b.v(i12, false).b0(tL_starGiftUnique);
                        a9b.v(i12, false).M(znc.h(i12).e());
                        if (ir2Var != null) {
                            ir2Var.a(Boolean.TRUE);
                            break;
                        }
                    }
                }
                int i13 = i6 + 1;
                if (i13 >= l38.c.length) {
                    if (ir2Var != null) {
                        ir2Var.a(Boolean.FALSE);
                        break;
                    }
                } else {
                    bm.h3(new k31(i12, i13, ir2Var, str2, z3), r6[i13]);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ kga(qt1 qt1Var, boolean z, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.e = qt1Var;
        this.d = z;
        this.h = arrayList;
        this.f = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ kga(pia piaVar, boolean z, TLRPC.Message message, int i, ArrayList arrayList, int i2) {
        this.e = piaVar;
        this.d = z;
        this.f = message;
        this.b = i;
        this.h = arrayList;
        this.c = i2;
    }

    public /* synthetic */ kga(TLObject tLObject, int i, boolean z, int i2, String str, ir2 ir2Var) {
        this.e = tLObject;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = str;
        this.h = ir2Var;
    }
}
