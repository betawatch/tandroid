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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bn9 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bn9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qic
    public final void a(Object obj) {
        String str;
        lfc lfcVar;
        byte b = this.a;
        TL_account.TL_birthday tL_birthday = null;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                yn9 yn9Var = (yn9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    yn9Var.U1(pageblockmath);
                    break;
                }
                break;
            case 1:
                nv9 nv9Var = (nv9) obj2;
                if (((Boolean) obj).booleanValue() && !nv9Var.w) {
                    nv9Var.n = true;
                    nv9Var.R = true;
                    nv9Var.E(false);
                    xd6.N = nv9Var;
                    nv9Var.S = NativeInstance.createVideoCapturer(nv9Var.Q, nv9Var.R ? 1 : 0);
                    nv9Var.M();
                    nv9Var.I();
                    nv9Var.n();
                    es7.f(nv9Var.e).k(es7.F2, Long.valueOf(nv9Var.f.id));
                    break;
                }
                break;
            case 2:
                jic jicVar = (jic) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                ol.i(colorMatrix, xtb.I.o() ? 0.04f : 0.25f);
                ol.h(colorMatrix, xtb.I.o() ? -0.04f : -0.07f);
                Bitmap l = ol.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(xtb.I.o() ? 2.0f : 3.0f);
                if (!xtb.I.o()) {
                    ol.h(colorMatrix2, xtb.I.o() ? -0.2f : -0.07f);
                }
                Bitmap l2 = ol.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                jicVar.a(l, l2);
                break;
            case 3:
                c7a c7aVar = (c7a) obj2;
                Long l3 = (Long) obj;
                c7aVar.u2 = false;
                TLRPC.User X1 = l3 != null ? zg7.s1(c7aVar.a).X1(l3) : null;
                c7aVar.t2 = X1;
                c7aVar.v2 = X1 == null;
                if (X1 != null) {
                    c7aVar.W0();
                    break;
                }
                break;
            case 4:
                HashMap hashMap = ((y7a) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 5:
                k9a k9aVar = (k9a) obj;
                r9a r9aVar = ((o9a) obj2).e;
                while (true) {
                    ArrayList arrayList = r9aVar.H;
                    if (i >= arrayList.size()) {
                        break;
                    } else {
                        if (k9aVar != arrayList.get(i)) {
                            ((k9a) arrayList.get(i)).getClass();
                        }
                        i++;
                    }
                }
            case 6:
                vn0.j(((laa) obj2).getContext(), (TLRPC.TL_error) obj);
                break;
            case 7:
                ywa ywaVar = (ywa) obj2;
                ywaVar.Z1.g();
                ywaVar.b2.O(true);
                break;
            case 8:
                bza bzaVar = (bza) obj2;
                bzaVar.s = new Matrix();
                bzaVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                bzaVar.r = bitmapShader;
                Paint paint = bzaVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                ol.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                break;
            case 9:
                x0b x0bVar = (x0b) obj2;
                boolean e = gc6.e(131072);
                if (x0bVar.e != e) {
                    x0bVar.e = e;
                    x0bVar.invalidate();
                    break;
                }
                break;
            case 10:
                ((c3b) obj2).T((TL_stars.StarGifts) obj);
                break;
            case 11:
                ((Boolean) obj).getClass();
                ((ky0) obj2).dismiss();
                break;
            case 12:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (!z) {
                        int i3 = starGift.availability_total;
                        textView.setText(i2 <= 0 ? pf6.H(',', "Gift2Availability2ValueNone", i3) : pf6.K("Gift2Availability4Value", i2, ',', pf6.E(i3, ',')));
                        break;
                    } else {
                        textView.setText(i2 <= 0 ? pf6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : pf6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(pf6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                        break;
                    }
                }
                break;
            case 13:
                ((StickersActivity) obj2).q0((View) obj);
                break;
            case 14:
                wcb wcbVar = (wcb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                wcbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    wcbVar.m = true;
                    wcbVar.l = str;
                    wcbVar.f = TextUtils.isEmpty(str);
                    View view = wcbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = wcbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 15:
                feb febVar = (feb) obj2;
                febVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                febVar.s = paint2;
                Bitmap bitmap2 = febVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                febVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                ol.i(colorMatrix4, xtb.I.o() ? 0.08f : 0.25f);
                ol.h(colorMatrix4, xtb.I.o() ? -0.02f : -0.07f);
                febVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                febVar.w = new Matrix();
                break;
            case 16:
                meb mebVar = (meb) obj2;
                ea6 ea6Var = (ea6) obj;
                if (ea6Var != null) {
                    mebVar.f2 = ea6Var.e;
                    mebVar.e2 = ea6Var.f;
                    break;
                } else {
                    mebVar.U0();
                    break;
                }
            case 17:
                ((ifb) obj2).n.a0.x1 = ((Integer) obj).intValue();
                break;
            case 18:
                ((ogb) obj2).h((qic) obj);
                break;
            case 19:
                rkb rkbVar = (rkb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = rkbVar.a;
                TLRPC.UserFull Y1 = zg7.s1(i4).Y1(ygc.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    pj7.a0(i4).l2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new ts8(rkbVar, Y1, tL_birthday, r2), 1024);
                zg7.s1(i4).j2();
                zg7.s1(i4).u4(0L, "BIRTHDAY_SETUP");
                es7.f(i4).k(es7.s1, new Object[0]);
                break;
            case 20:
                ((ThemeActivity) obj2).B0((TL_account.contentSettings) obj);
                break;
            case 21:
                ((is1) obj2).D(((Integer) obj).intValue());
                break;
            case 22:
                ((r5c) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                break;
            case 23:
                qfc qfcVar = (qfc) obj2;
                qfcVar.g3.R(qfcVar.U((View) obj), qfcVar.k3);
                break;
            case 24:
                ((qqc) obj2).v(true);
                break;
            case 25:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                break;
            case 26:
                ((wtc) ((d5d) obj2).e).m(obj);
                break;
            case 27:
                ol.d3(new jmc((ezc) obj2, (TLRPC.UserFull) obj, (byte) 26));
                break;
            case 28:
                hzc hzcVar = (hzc) obj2;
                r2 = ((Integer) obj).intValue() == 0 ? (byte) 12 : (byte) 24;
                if (hzcVar.a != r2) {
                    hzcVar.a = r2;
                    hzcVar.Z(hzcVar.getParentActivity());
                    hzcVar.d0();
                    hzcVar.h.setText(hzcVar.s != null ? pf6.V(null, null, 2131742729, Integer.valueOf(r2)) : pf6.V(null, null, 2131742727, Integer.valueOf(r2)));
                    break;
                }
                break;
            default:
                a4d a4dVar = (a4d) obj2;
                a4dVar.r = ((ArrayList) obj).size();
                wa waVar = a4dVar.a;
                if (waVar != null && (lfcVar = waVar.g3) != null && waVar.H) {
                    lfcVar.O(true);
                    break;
                }
                break;
        }
    }
}
