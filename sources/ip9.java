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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip9 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ip9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zmc
    public final void a(Object obj) {
        String str;
        byte b = this.a;
        TL_account.TL_birthday tL_birthday = null;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((up9) obj2).Q.X1((TL_iv.RichMessage) obj);
                break;
            case 1:
                kr9 kr9Var = (kr9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    kr9Var.U1(pageblockmath);
                    break;
                }
                break;
            case 2:
                cz9 cz9Var = (cz9) obj2;
                if (((Boolean) obj).booleanValue() && !cz9Var.w) {
                    cz9Var.n = true;
                    cz9Var.R = true;
                    cz9Var.E(false);
                    qg6.N = cz9Var;
                    cz9Var.S = NativeInstance.createVideoCapturer(cz9Var.Q, cz9Var.R ? 1 : 0);
                    cz9Var.M();
                    cz9Var.I();
                    cz9Var.n();
                    sv7.f(cz9Var.e).k(sv7.H2, Long.valueOf(cz9Var.f.id));
                    break;
                }
                break;
            case 3:
                smc smcVar = (smc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, eyb.I.o() ? 0.04f : 0.25f);
                bm.h(colorMatrix, eyb.I.o() ? -0.04f : -0.07f);
                Bitmap l = bm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(eyb.I.o() ? 2.0f : 3.0f);
                if (!eyb.I.o()) {
                    bm.h(colorMatrix2, eyb.I.o() ? -0.2f : -0.07f);
                }
                Bitmap l2 = bm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                smcVar.a(l, l2);
                break;
            case 4:
                raa raaVar = (raa) obj2;
                Long l3 = (Long) obj;
                raaVar.u2 = false;
                TLRPC.User X1 = l3 != null ? mj7.s1(raaVar.a).X1(l3) : null;
                raaVar.t2 = X1;
                raaVar.v2 = X1 == null;
                if (X1 != null) {
                    raaVar.W0();
                    break;
                }
                break;
            case 5:
                HashMap hashMap = ((mba) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 6:
                yca ycaVar = (yca) obj;
                fda fdaVar = ((cda) obj2).e;
                while (true) {
                    ArrayList arrayList = fdaVar.H;
                    if (i >= arrayList.size()) {
                        break;
                    } else {
                        if (ycaVar != arrayList.get(i)) {
                            ((yca) arrayList.get(i)).getClass();
                        }
                        i++;
                    }
                }
            case 7:
                ho0.j(((zda) obj2).getContext(), (TLRPC.TL_error) obj);
                break;
            case 8:
                ala alaVar = (ala) obj2;
                im9 im9Var = (im9) obj;
                alaVar.T = null;
                if (alaVar.getParentActivity() != null) {
                    alaVar.l0(im9Var);
                    break;
                }
                break;
            case 9:
                y0b y0bVar = (y0b) obj2;
                y0bVar.Z1.g();
                y0bVar.b2.O(true);
                break;
            case 10:
                c3b c3bVar = (c3b) obj2;
                c3bVar.s = new Matrix();
                c3bVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                c3bVar.r = bitmapShader;
                Paint paint = c3bVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                bm.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                break;
            case 11:
                a5b a5bVar = (a5b) obj2;
                boolean e = ze6.e(131072);
                if (a5bVar.e != e) {
                    a5bVar.e = e;
                    a5bVar.invalidate();
                    break;
                }
                break;
            case 12:
                ((e7b) obj2).T((TL_stars.StarGifts) obj);
                break;
            case 13:
                ((Boolean) obj).getClass();
                ((vy0) obj2).dismiss();
                break;
            case 14:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (!z) {
                        int i3 = starGift.availability_total;
                        textView.setText(i2 <= 0 ? ii6.H(',', "Gift2Availability2ValueNone", i3) : ii6.K("Gift2Availability4Value", i2, ',', ii6.E(i3, ',')));
                        break;
                    } else {
                        textView.setText(i2 <= 0 ? ii6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : ii6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(ii6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                        break;
                    }
                }
                break;
            case 15:
                ((StickersActivity) obj2).r0((View) obj);
                break;
            case 16:
                ahb ahbVar = (ahb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                ahbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    ahbVar.m = true;
                    ahbVar.l = str;
                    ahbVar.f = TextUtils.isEmpty(str);
                    View view = ahbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = ahbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 17:
                pib pibVar = (pib) obj2;
                pibVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                pibVar.s = paint2;
                Bitmap bitmap2 = pibVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                pibVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                bm.i(colorMatrix4, eyb.I.o() ? 0.08f : 0.25f);
                bm.h(colorMatrix4, eyb.I.o() ? -0.02f : -0.07f);
                pibVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                pibVar.w = new Matrix();
                break;
            case 18:
                vib vibVar = (vib) obj2;
                xc6 xc6Var = (xc6) obj;
                if (xc6Var != null) {
                    vibVar.f2 = xc6Var.e;
                    vibVar.e2 = xc6Var.f;
                    break;
                } else {
                    vibVar.U0();
                    break;
                }
            case 19:
                ((rjb) obj2).n.a0.x1 = ((Integer) obj).intValue();
                break;
            case 20:
                ((xkb) obj2).h((zmc) obj);
                break;
            case 21:
                zob zobVar = (zob) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = zobVar.a;
                TLRPC.UserFull Y1 = mj7.s1(i4).Y1(glc.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    am7.a0(i4).p2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new iw8(zobVar, Y1, tL_birthday, (byte) 26), 1024);
                mj7.s1(i4).j2();
                mj7.s1(i4).w4(0L, "BIRTHDAY_SETUP");
                sv7.f(i4).k(sv7.u1, new Object[0]);
                break;
            case 22:
                ((ThemeActivity) obj2).C0((TL_account.contentSettings) obj);
                break;
            case 23:
                ((rs1) obj2).E(((Integer) obj).intValue());
                break;
            case 24:
                ((bac) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                break;
            case 25:
                yjc yjcVar = (yjc) obj2;
                yjcVar.h3.R(yjcVar.V((View) obj), yjcVar.l3);
                break;
            case 26:
                ((yuc) obj2).v(true);
                break;
            case 27:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                break;
            case 28:
                ((hyc) ((aia) obj2).e).n(obj);
                break;
            default:
                bm.f3(new iwc((p3d) obj2, (TLRPC.UserFull) obj, (byte) 18));
                break;
        }
    }
}
