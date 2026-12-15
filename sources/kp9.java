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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp9 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kp9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // cnc
    public final void a(Object obj) {
        String str;
        byte b = this.a;
        TL_account.TL_birthday tL_birthday = null;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((wp9) obj2).Q.X1((TL_iv.RichMessage) obj);
                break;
            case 1:
                mr9 mr9Var = (mr9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    mr9Var.U1(pageblockmath);
                    break;
                }
                break;
            case 2:
                ez9 ez9Var = (ez9) obj2;
                if (((Boolean) obj).booleanValue() && !ez9Var.w) {
                    ez9Var.n = true;
                    ez9Var.R = true;
                    ez9Var.E(false);
                    sg6.N = ez9Var;
                    ez9Var.S = NativeInstance.createVideoCapturer(ez9Var.Q, ez9Var.R ? 1 : 0);
                    ez9Var.M();
                    ez9Var.I();
                    ez9Var.n();
                    uv7.f(ez9Var.e).k(uv7.H2, Long.valueOf(ez9Var.f.id));
                    break;
                }
                break;
            case 3:
                vmc vmcVar = (vmc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, gyb.I.o() ? 0.04f : 0.25f);
                bm.h(colorMatrix, gyb.I.o() ? -0.04f : -0.07f);
                Bitmap l = bm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(gyb.I.o() ? 2.0f : 3.0f);
                if (!gyb.I.o()) {
                    bm.h(colorMatrix2, gyb.I.o() ? -0.2f : -0.07f);
                }
                Bitmap l2 = bm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                vmcVar.a(l, l2);
                break;
            case 4:
                taa taaVar = (taa) obj2;
                Long l3 = (Long) obj;
                taaVar.u2 = false;
                TLRPC.User X1 = l3 != null ? oj7.s1(taaVar.a).X1(l3) : null;
                taaVar.t2 = X1;
                taaVar.v2 = X1 == null;
                if (X1 != null) {
                    taaVar.W0();
                    break;
                }
                break;
            case 5:
                HashMap hashMap = ((oba) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 6:
                ada adaVar = (ada) obj;
                hda hdaVar = ((eda) obj2).e;
                while (true) {
                    ArrayList arrayList = hdaVar.H;
                    if (i >= arrayList.size()) {
                        break;
                    } else {
                        if (adaVar != arrayList.get(i)) {
                            ((ada) arrayList.get(i)).getClass();
                        }
                        i++;
                    }
                }
            case 7:
                ho0.j(((bea) obj2).getContext(), (TLRPC.TL_error) obj);
                break;
            case 8:
                cla claVar = (cla) obj2;
                km9 km9Var = (km9) obj;
                claVar.T = null;
                if (claVar.getParentActivity() != null) {
                    claVar.l0(km9Var);
                    break;
                }
                break;
            case 9:
                a1b a1bVar = (a1b) obj2;
                a1bVar.Z1.g();
                a1bVar.b2.O(true);
                break;
            case 10:
                e3b e3bVar = (e3b) obj2;
                e3bVar.s = new Matrix();
                e3bVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                e3bVar.r = bitmapShader;
                Paint paint = e3bVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                bm.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                break;
            case 11:
                c5b c5bVar = (c5b) obj2;
                boolean e = bf6.e(131072);
                if (c5bVar.e != e) {
                    c5bVar.e = e;
                    c5bVar.invalidate();
                    break;
                }
                break;
            case 12:
                ((g7b) obj2).T((TL_stars.StarGifts) obj);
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
                        textView.setText(i2 <= 0 ? ki6.H(',', "Gift2Availability2ValueNone", i3) : ki6.K("Gift2Availability4Value", i2, ',', ki6.E(i3, ',')));
                        break;
                    } else {
                        textView.setText(i2 <= 0 ? ki6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : ki6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(ki6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                        break;
                    }
                }
                break;
            case 15:
                ((StickersActivity) obj2).r0((View) obj);
                break;
            case 16:
                chb chbVar = (chb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                chbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    chbVar.m = true;
                    chbVar.l = str;
                    chbVar.f = TextUtils.isEmpty(str);
                    View view = chbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = chbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 17:
                rib ribVar = (rib) obj2;
                ribVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                ribVar.s = paint2;
                Bitmap bitmap2 = ribVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                ribVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                bm.i(colorMatrix4, gyb.I.o() ? 0.08f : 0.25f);
                bm.h(colorMatrix4, gyb.I.o() ? -0.02f : -0.07f);
                ribVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                ribVar.w = new Matrix();
                break;
            case 18:
                xib xibVar = (xib) obj2;
                zc6 zc6Var = (zc6) obj;
                if (zc6Var != null) {
                    xibVar.f2 = zc6Var.e;
                    xibVar.e2 = zc6Var.f;
                    break;
                } else {
                    xibVar.U0();
                    break;
                }
            case 19:
                ((tjb) obj2).n.a0.x1 = ((Integer) obj).intValue();
                break;
            case 20:
                ((zkb) obj2).h((cnc) obj);
                break;
            case 21:
                bpb bpbVar = (bpb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = bpbVar.a;
                TLRPC.UserFull Y1 = oj7.s1(i4).Y1(ilc.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    cm7.a0(i4).p2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new kw8(bpbVar, Y1, tL_birthday, (byte) 26), 1024);
                oj7.s1(i4).j2();
                oj7.s1(i4).w4(0L, "BIRTHDAY_SETUP");
                uv7.f(i4).k(uv7.u1, new Object[0]);
                break;
            case 22:
                ((ThemeActivity) obj2).C0((TL_account.contentSettings) obj);
                break;
            case 23:
                ((rs1) obj2).E(((Integer) obj).intValue());
                break;
            case 24:
                ((dac) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                break;
            case 25:
                akc akcVar = (akc) obj2;
                akcVar.h3.R(akcVar.V((View) obj), akcVar.l3);
                break;
            case 26:
                ((avc) obj2).v(true);
                break;
            case 27:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                break;
            case 28:
                ((jyc) ((cia) obj2).e).n(obj);
                break;
            default:
                bm.f3(new kwc((r3d) obj2, (TLRPC.UserFull) obj, (byte) 18));
                break;
        }
    }
}
