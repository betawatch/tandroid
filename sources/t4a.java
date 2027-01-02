// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class t4a implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ t4a(xj0 xj0Var, Bitmap bitmap, int i, int i2, String str, boolean z) {
        this.e = xj0Var;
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
        u6a u6aVar;
        int i;
        int i2;
        int i3;
        byte b = this.a;
        int i4 = 5;
        int i5 = this.b;
        int i6 = this.c;
        kxc kxcVar = null;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                u6a u6aVar2 = (u6a) obj3;
                a9c a9cVar = (a9c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                boolean r5 = n57.r5(a9cVar);
                boolean z = this.d;
                if (r5) {
                    i4 = 9;
                } else if (a9cVar.quick_reply_shortcut_id == 0 && a9cVar.quick_reply_shortcut == null) {
                    i4 = z ? 1 : 0;
                }
                hg7 messagesStorage = u6aVar2.getMessagesStorage();
                long j = a9cVar.random_id;
                long G1 = n57.G1(a9cVar.peer_id);
                int i7 = this.b;
                messagesStorage.h2(j, G1, Integer.valueOf(i7), a9cVar.id, 0, z ? 1 : 0, a9cVar.quick_reply_shortcut_id);
                int i8 = i4;
                u6aVar2.getMessagesStorage().p1(arrayList, true, false, false, 0, false, i8, a9cVar.quick_reply_shortcut_id);
                if (n57.s3(a9cVar)) {
                    long G12 = n57.G1(a9cVar.peer_id);
                    ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(Integer.valueOf(a9cVar.id));
                    u6aVar2.getMessagesStorage().U0(G12, arrayList2, false, false, i8, (int) n57.h2(u6aVar2.currentAccount, a9cVar, 0));
                    u6aVar2.getMessagesStorage().Y1(G12, -G12, arrayList2, null);
                    u6aVar = u6aVar2;
                    pm.h3(new m4a(u6aVar, G12, arrayList2, (byte) 1));
                } else {
                    u6aVar = u6aVar2;
                }
                pm.h3(new g31(u6aVar, a9cVar, i7, this.c, z));
                break;
            case 1:
                xj0 xj0Var = (xj0) obj3;
                Bitmap bitmap = (Bitmap) obj2;
                String str = (String) obj;
                Paint paint = (Paint) xj0Var.d;
                ?? r1 = xj0Var.b;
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
                    dja.q(round2, 2.0f, f2, f2 - (round / 2.0f), canvas);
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
                    pm.h3(new fb7((Object) xj0Var, (Object) str, (Object) createBitmap, this.d, (Object) bitmap, (byte) 2));
                    break;
                }
                break;
            case 2:
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = (ArrayList) obj2;
                ku1 ku1Var = (ku1) ((xy6) obj3).c;
                if (this.d) {
                    i3 = ((e) ku1Var).currentAccount;
                    rd7.w1(i3).c4.edit().remove("pin_" + ku1Var.q6).commit();
                    ku1Var.Bd(0, true);
                } else {
                    ku1Var.getNotificationCenter().k(59, Long.valueOf(ku1Var.q6), arrayList3, Boolean.TRUE, arrayList4, null, 0, Integer.valueOf(i5), Boolean.valueOf(ku1Var.l5));
                }
                if (i6 == ku1Var.V3) {
                    ku1Var.T3 = null;
                    break;
                }
                break;
            default:
                TLObject tLObject = (TLObject) obj3;
                String str2 = (String) obj2;
                lo2 lo2Var = (lo2) obj;
                boolean z2 = tLObject instanceof csd;
                int i12 = this.b;
                if (z2) {
                    csd csdVar = (csd) tLObject;
                    rd7.w1(i12).o4(csdVar.users, false);
                    rd7.w1(i12).h4(csdVar.chats, false);
                    cwc cwcVar = csdVar.gift;
                    if (cwcVar instanceof kxc) {
                        kxcVar = (kxc) cwcVar;
                    }
                }
                boolean z3 = this.d;
                if (kxcVar != null) {
                    String str3 = kxcVar.owner_address;
                    if (!z3) {
                        break;
                    } else if (c.b(str3, c.F(i12).A())) {
                        c.F(i12).D().j(kxcVar);
                        nva.v(i12, false).b0(kxcVar);
                        nva.v(i12, false).M(yhf.h(i12).e());
                        if (lo2Var != null) {
                            lo2Var.a(Boolean.TRUE);
                            break;
                        }
                    }
                }
                int i13 = i6 + 1;
                if (i13 >= ww7.c.length) {
                    if (lo2Var != null) {
                        lo2Var.a(Boolean.FALSE);
                        break;
                    }
                } else {
                    pm.i3(new g31(i12, i13, lo2Var, str2, z3), r6[i13]);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ t4a(xy6 xy6Var, boolean z, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.e = xy6Var;
        this.d = z;
        this.h = arrayList;
        this.f = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ t4a(u6a u6aVar, boolean z, a9c a9cVar, int i, ArrayList arrayList, int i2) {
        this.e = u6aVar;
        this.d = z;
        this.f = a9cVar;
        this.b = i;
        this.h = arrayList;
        this.c = i2;
    }

    public /* synthetic */ t4a(TLObject tLObject, int i, boolean z, int i2, String str, lo2 lo2Var) {
        this.e = tLObject;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = str;
        this.h = lo2Var;
    }
}
