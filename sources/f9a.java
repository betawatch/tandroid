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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class f9a implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ f9a(yj0 yj0Var, Bitmap bitmap, int i, int i2, String str, boolean z) {
        this.e = yj0Var;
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
        hba hbaVar;
        int i;
        int i2;
        int i3;
        byte b = this.a;
        int i4 = 5;
        int i5 = this.b;
        int i6 = this.c;
        nxc nxcVar = null;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                hba hbaVar2 = (hba) obj3;
                fac facVar = (fac) obj2;
                ArrayList arrayList = (ArrayList) obj;
                boolean r5 = z77.r5(facVar);
                boolean z = this.d;
                if (r5) {
                    i4 = 9;
                } else if (facVar.quick_reply_shortcut_id == 0 && facVar.quick_reply_shortcut == null) {
                    i4 = z ? 1 : 0;
                }
                wi7 messagesStorage = hbaVar2.getMessagesStorage();
                long j = facVar.random_id;
                long G1 = z77.G1(facVar.peer_id);
                int i7 = this.b;
                messagesStorage.h2(j, G1, Integer.valueOf(i7), facVar.id, 0, z ? 1 : 0, facVar.quick_reply_shortcut_id);
                int i8 = i4;
                hbaVar2.getMessagesStorage().p1(arrayList, true, false, false, 0, false, i8, facVar.quick_reply_shortcut_id);
                if (z77.s3(facVar)) {
                    long G12 = z77.G1(facVar.peer_id);
                    ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(Integer.valueOf(facVar.id));
                    hbaVar2.getMessagesStorage().U0(G12, arrayList2, false, false, i8, (int) z77.h2(hbaVar2.currentAccount, facVar, 0));
                    hbaVar2.getMessagesStorage().Y1(G12, -G12, arrayList2, null);
                    hbaVar = hbaVar2;
                    pm.h3(new y8a(hbaVar, G12, arrayList2, (byte) 1));
                } else {
                    hbaVar = hbaVar2;
                }
                pm.h3(new l31(hbaVar, facVar, i7, this.c, z));
                break;
            case 1:
                yj0 yj0Var = (yj0) obj3;
                Bitmap bitmap = (Bitmap) obj2;
                String str = (String) obj;
                Paint paint = (Paint) yj0Var.d;
                ?? r1 = yj0Var.b;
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
                    loa.r(round2, 2.0f, f2, f2 - (round / 2.0f), canvas);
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
                    pm.h3(new sd7((Object) yj0Var, (Object) str, (Object) createBitmap, this.d, (Object) bitmap, (byte) 2));
                    break;
                }
                break;
            case 2:
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = (ArrayList) obj2;
                wu1 wu1Var = (wu1) ((e17) obj3).c;
                if (this.d) {
                    i3 = ((e) wu1Var).currentAccount;
                    gg7.w1(i3).c4.edit().remove("pin_" + wu1Var.q6).commit();
                    wu1Var.Bd(0, true);
                } else {
                    wu1Var.getNotificationCenter().k(59, Long.valueOf(wu1Var.q6), arrayList3, Boolean.TRUE, arrayList4, null, 0, Integer.valueOf(i5), Boolean.valueOf(wu1Var.l5));
                }
                if (i6 == wu1Var.V3) {
                    wu1Var.T3 = null;
                    break;
                }
                break;
            default:
                TLObject tLObject = (TLObject) obj3;
                String str2 = (String) obj2;
                hp2 hp2Var = (hp2) obj;
                boolean z2 = tLObject instanceof xrd;
                int i12 = this.b;
                if (z2) {
                    xrd xrdVar = (xrd) tLObject;
                    gg7.w1(i12).o4(xrdVar.users, false);
                    gg7.w1(i12).h4(xrdVar.chats, false);
                    fwc fwcVar = xrdVar.gift;
                    if (fwcVar instanceof nxc) {
                        nxcVar = (nxc) fwcVar;
                    }
                }
                boolean z3 = this.d;
                if (nxcVar != null) {
                    String str3 = nxcVar.owner_address;
                    if (!z3) {
                        break;
                    } else if (c.b(str3, c.F(i12).A())) {
                        c.F(i12).D().j(nxcVar);
                        l0b.v(i12, false).b0(nxcVar);
                        l0b.v(i12, false).M(zhf.h(i12).e());
                        if (hp2Var != null) {
                            hp2Var.a(Boolean.TRUE);
                            break;
                        }
                    }
                }
                int i13 = i6 + 1;
                if (i13 >= mz7.c.length) {
                    if (hp2Var != null) {
                        hp2Var.a(Boolean.FALSE);
                        break;
                    }
                } else {
                    pm.i3(new l31(i12, i13, hp2Var, str2, z3), r6[i13]);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ f9a(e17 e17Var, boolean z, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.e = e17Var;
        this.d = z;
        this.h = arrayList;
        this.f = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ f9a(hba hbaVar, boolean z, fac facVar, int i, ArrayList arrayList, int i2) {
        this.e = hbaVar;
        this.d = z;
        this.f = facVar;
        this.b = i;
        this.h = arrayList;
        this.c = i2;
    }

    public /* synthetic */ f9a(TLObject tLObject, int i, boolean z, int i2, String str, hp2 hp2Var) {
        this.e = tLObject;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = str;
        this.h = hp2Var;
    }
}
