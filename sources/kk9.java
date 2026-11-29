// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kk9 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kk9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rfc
    public final void a(Object obj) {
        String str;
        ncc nccVar;
        byte b = this.a;
        TL_account.TL_birthday tL_birthday = null;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                hl9 hl9Var = (hl9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    hl9Var.P1(pageblockmath);
                    break;
                }
                break;
            case 1:
                vs9 vs9Var = (vs9) obj2;
                if (((Boolean) obj).booleanValue() && !vs9Var.w) {
                    vs9Var.n = true;
                    vs9Var.R = true;
                    vs9Var.E(false);
                    wb6.N = vs9Var;
                    vs9Var.S = NativeInstance.createVideoCapturer(vs9Var.Q, vs9Var.R ? 1 : 0);
                    vs9Var.M();
                    vs9Var.I();
                    vs9Var.n();
                    op7.f(vs9Var.e).k(op7.F2, Long.valueOf(vs9Var.f.id));
                    break;
                }
                break;
            case 2:
                kfc kfcVar = (kfc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                hm.i(colorMatrix, brb.I.o() ? 0.04f : 0.25f);
                hm.h(colorMatrix, brb.I.o() ? -0.04f : -0.07f);
                Bitmap l = hm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(brb.I.o() ? 2.0f : 3.0f);
                if (!brb.I.o()) {
                    hm.h(colorMatrix2, brb.I.o() ? -0.2f : -0.07f);
                }
                Bitmap l2 = hm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                kfcVar.a(l, l2);
                break;
            case 3:
                k4a k4aVar = (k4a) obj2;
                Long l3 = (Long) obj;
                k4aVar.y2 = false;
                TLRPC.User Y1 = l3 != null ? ye7.t1(k4aVar.a).Y1(l3) : null;
                k4aVar.x2 = Y1;
                k4aVar.z2 = Y1 == null;
                if (Y1 != null) {
                    k4aVar.c1();
                    break;
                }
                break;
            case 4:
                HashMap hashMap = ((f5a) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 5:
                r6a r6aVar = (r6a) obj;
                y6a y6aVar = ((v6a) obj2).e;
                while (true) {
                    ArrayList arrayList = y6aVar.H;
                    if (i >= arrayList.size()) {
                        break;
                    } else {
                        if (r6aVar != arrayList.get(i)) {
                            ((r6a) arrayList.get(i)).getClass();
                        }
                        i++;
                    }
                }
            case 6:
                yn0.j(((s7a) obj2).getContext(), (TLRPC.TL_error) obj);
                break;
            case 7:
                bua buaVar = (bua) obj2;
                buaVar.d2.g();
                buaVar.f2.O(true);
                break;
            case 8:
                cwa cwaVar = (cwa) obj2;
                cwaVar.s = new Matrix();
                cwaVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                cwaVar.r = bitmapShader;
                Paint paint = cwaVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                hm.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                break;
            case 9:
                zxa zxaVar = (zxa) obj2;
                boolean e = ga6.e(131072);
                if (zxaVar.e != e) {
                    zxaVar.e = e;
                    zxaVar.invalidate();
                    break;
                }
                break;
            case 10:
                ((e0b) obj2).T((TL_stars.StarGifts) obj);
                break;
            case 11:
                ((my0) obj2).a(((Boolean) obj).booleanValue());
                break;
            case 12:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (!z) {
                        int i3 = starGift.availability_total;
                        textView.setText(i2 <= 0 ? nd6.H(',', "Gift2Availability2ValueNone", i3) : nd6.K("Gift2Availability4Value", i2, ',', nd6.E(i3, ',')));
                        break;
                    } else {
                        textView.setText(i2 <= 0 ? nd6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : nd6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(nd6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                        break;
                    }
                }
                break;
            case 13:
                ((StickersActivity) obj2).q0((View) obj);
                break;
            case 14:
                y9b y9bVar = (y9b) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                y9bVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    y9bVar.m = true;
                    y9bVar.l = str;
                    y9bVar.f = TextUtils.isEmpty(str);
                    View view = y9bVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = y9bVar.s;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 15:
                ibb ibbVar = (ibb) obj2;
                ibbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                ibbVar.s = paint2;
                Bitmap bitmap2 = ibbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                ibbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                hm.i(colorMatrix4, brb.I.o() ? 0.08f : 0.25f);
                hm.h(colorMatrix4, brb.I.o() ? -0.02f : -0.07f);
                ibbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                ibbVar.w = new Matrix();
                break;
            case 16:
                pbb pbbVar = (pbb) obj2;
                e86 e86Var = (e86) obj;
                if (e86Var != null) {
                    pbbVar.j2 = e86Var.e;
                    pbbVar.i2 = e86Var.f;
                    break;
                } else {
                    pbbVar.a1();
                    break;
                }
            case 17:
                ((mcb) obj2).n.a0.B1 = ((Integer) obj).intValue();
                break;
            case 18:
                ((sdb) obj2).h((rfc) obj);
                break;
            case 19:
                vhb vhbVar = (vhb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = vhbVar.a;
                TLRPC.UserFull Z1 = ye7.t1(i4).Z1(aec.h(i4).e());
                if (Z1 != null) {
                    tL_birthday = Z1.birthday;
                    Z1.flags2 |= 32;
                    Z1.birthday = tL_birthday2;
                    nh7.a0(i4).l2(Z1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new dq8((Object) vhbVar, (Object) Z1, (Object) tL_birthday, (byte) 23), 1024);
                ye7.t1(i4).k2();
                ye7.t1(i4).w4(0L, "BIRTHDAY_SETUP");
                op7.f(i4).k(op7.s1, new Object[0]);
                break;
            case 20:
                ((ThemeActivity) obj2).B0((TL_account.contentSettings) obj);
                break;
            case 21:
                ((is1) obj2).F(((Integer) obj).intValue());
                break;
            case 22:
                ((u2c) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                break;
            case 23:
                scc sccVar = (scc) obj2;
                sccVar.g3.R(sccVar.U((View) obj), sccVar.k3);
                break;
            case 24:
                ((pnc) obj2).v(true);
                break;
            case 25:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                break;
            case 26:
                ((wqc) ((t1d) obj2).e).m(obj);
                break;
            case 27:
                hm.c3(new xmc(obj2, obj, (byte) 22));
                break;
            case 28:
                gwc gwcVar = (gwc) obj2;
                byte b2 = ((Integer) obj).intValue() == 0 ? (byte) 12 : (byte) 24;
                if (gwcVar.a != b2) {
                    gwcVar.a = b2;
                    gwcVar.Z(gwcVar.getParentActivity());
                    gwcVar.d0();
                    gwcVar.h.setText(gwcVar.s != null ? nd6.V(null, null, 2131742711, Integer.valueOf(b2)) : nd6.V(null, null, 2131742709, Integer.valueOf(b2)));
                    break;
                }
                break;
            default:
                q0d q0dVar = (q0d) obj2;
                q0dVar.r = ((ArrayList) obj).size();
                wa waVar = q0dVar.a;
                if (waVar != null && (nccVar = waVar.g3) != null && waVar.H) {
                    nccVar.O(true);
                    break;
                }
                break;
        }
    }
}
