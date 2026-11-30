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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hl9 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hl9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ngc
    public final void a(Object obj) {
        String str;
        jdc jdcVar;
        byte b = this.a;
        TL_account.TL_birthday tL_birthday = null;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                em9 em9Var = (em9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    em9Var.Q1(pageblockmath);
                    break;
                }
                break;
            case 1:
                ut9 ut9Var = (ut9) obj2;
                if (((Boolean) obj).booleanValue() && !ut9Var.w) {
                    ut9Var.n = true;
                    ut9Var.R = true;
                    ut9Var.E(false);
                    fc6.N = ut9Var;
                    ut9Var.S = NativeInstance.createVideoCapturer(ut9Var.Q, ut9Var.R ? 1 : 0);
                    ut9Var.M();
                    ut9Var.I();
                    ut9Var.n();
                    lq7.f(ut9Var.e).k(lq7.F2, Long.valueOf(ut9Var.f.id));
                    break;
                }
                break;
            case 2:
                ggc ggcVar = (ggc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                hl.i(colorMatrix, xrb.I.o() ? 0.04f : 0.25f);
                hl.h(colorMatrix, xrb.I.o() ? -0.04f : -0.07f);
                Bitmap l = hl.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(xrb.I.o() ? 2.0f : 3.0f);
                if (!xrb.I.o()) {
                    hl.h(colorMatrix2, xrb.I.o() ? -0.2f : -0.07f);
                }
                Bitmap l2 = hl.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                ggcVar.a(l, l2);
                break;
            case 3:
                j5a j5aVar = (j5a) obj2;
                Long l3 = (Long) obj;
                j5aVar.y2 = false;
                TLRPC.User X1 = l3 != null ? ef7.s1(j5aVar.a).X1(l3) : null;
                j5aVar.x2 = X1;
                j5aVar.z2 = X1 == null;
                if (X1 != null) {
                    j5aVar.c1();
                    break;
                }
                break;
            case 4:
                HashMap hashMap = ((f6a) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 5:
                r7a r7aVar = (r7a) obj;
                y7a y7aVar = ((v7a) obj2).e;
                while (true) {
                    ArrayList arrayList = y7aVar.H;
                    if (i >= arrayList.size()) {
                        break;
                    } else {
                        if (r7aVar != arrayList.get(i)) {
                            ((r7a) arrayList.get(i)).getClass();
                        }
                        i++;
                    }
                }
            case 6:
                ym0.j(((s8a) obj2).getContext(), (TLRPC.TL_error) obj);
                break;
            case 7:
                ava avaVar = (ava) obj2;
                avaVar.d2.g();
                avaVar.f2.O(true);
                break;
            case 8:
                dxa dxaVar = (dxa) obj2;
                dxaVar.s = new Matrix();
                dxaVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                dxaVar.r = bitmapShader;
                Paint paint = dxaVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                hl.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                break;
            case 9:
                zya zyaVar = (zya) obj2;
                boolean e = oa6.e(131072);
                if (zyaVar.e != e) {
                    zyaVar.e = e;
                    zyaVar.invalidate();
                    break;
                }
                break;
            case 10:
                ((e1b) obj2).T((TL_stars.StarGifts) obj);
                break;
            case 11:
                ((nx0) obj2).a(((Boolean) obj).booleanValue());
                break;
            case 12:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (!z) {
                        int i3 = starGift.availability_total;
                        textView.setText(i2 <= 0 ? xd6.H(',', "Gift2Availability2ValueNone", i3) : xd6.K("Gift2Availability4Value", i2, ',', xd6.E(i3, ',')));
                        break;
                    } else {
                        textView.setText(i2 <= 0 ? xd6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : xd6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(xd6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                        break;
                    }
                }
                break;
            case 13:
                ((StickersActivity) obj2).p0((View) obj);
                break;
            case 14:
                xab xabVar = (xab) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                xabVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    xabVar.m = true;
                    xabVar.l = str;
                    xabVar.f = TextUtils.isEmpty(str);
                    View view = xabVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = xabVar.s;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 15:
                icb icbVar = (icb) obj2;
                icbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                icbVar.s = paint2;
                Bitmap bitmap2 = icbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                icbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                hl.i(colorMatrix4, xrb.I.o() ? 0.08f : 0.25f);
                hl.h(colorMatrix4, xrb.I.o() ? -0.02f : -0.07f);
                icbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                icbVar.w = new Matrix();
                break;
            case 16:
                ocb ocbVar = (ocb) obj2;
                m86 m86Var = (m86) obj;
                if (m86Var != null) {
                    ocbVar.j2 = m86Var.e;
                    ocbVar.i2 = m86Var.f;
                    break;
                } else {
                    ocbVar.a1();
                    break;
                }
            case 17:
                ((ldb) obj2).n.a0.B1 = ((Integer) obj).intValue();
                break;
            case 18:
                ((qeb) obj2).h((ngc) obj);
                break;
            case 19:
                sib sibVar = (sib) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = sibVar.a;
                TLRPC.UserFull Y1 = ef7.s1(i4).Y1(wec.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    uh7.a0(i4).l2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new yq8(sibVar, Y1, tL_birthday, r2), 1024);
                ef7.s1(i4).j2();
                ef7.s1(i4).v4(0L, "BIRTHDAY_SETUP");
                lq7.f(i4).k(lq7.s1, new Object[0]);
                break;
            case 20:
                ((ThemeActivity) obj2).A0((TL_account.contentSettings) obj);
                break;
            case 21:
                ((kr1) obj2).F(((Integer) obj).intValue());
                break;
            case 22:
                ((r3c) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                break;
            case 23:
                odc odcVar = (odc) obj2;
                odcVar.g3.R(odcVar.U((View) obj), odcVar.k3);
                break;
            case 24:
                ((noc) obj2).v(true);
                break;
            case 25:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                break;
            case 26:
                ((wrc) ((a3d) obj2).e).m(obj);
                break;
            case 27:
                hl.d3(new nnc((dxc) obj2, (TLRPC.UserFull) obj, (byte) 25));
                break;
            case 28:
                hxc hxcVar = (hxc) obj2;
                r2 = ((Integer) obj).intValue() == 0 ? (byte) 12 : (byte) 24;
                if (hxcVar.a != r2) {
                    hxcVar.a = r2;
                    hxcVar.Y(hxcVar.getParentActivity());
                    hxcVar.c0();
                    hxcVar.h.setText(hxcVar.s != null ? xd6.V(null, null, 2131742735, Integer.valueOf(r2)) : xd6.V(null, null, 2131742733, Integer.valueOf(r2)));
                    break;
                }
                break;
            default:
                x1d x1dVar = (x1d) obj2;
                x1dVar.r = ((ArrayList) obj).size();
                wa waVar = x1dVar.a;
                if (waVar != null && (jdcVar = waVar.g3) != null && waVar.H) {
                    jdcVar.O(true);
                    break;
                }
                break;
        }
    }
}
