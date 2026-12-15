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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kq9 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kq9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qmc
    public final void a(Object obj) {
        String str;
        byte b = this.a;
        TL_account.TL_birthday tL_birthday = null;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                gr9 gr9Var = (gr9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    gr9Var.U1(pageblockmath);
                    break;
                }
                break;
            case 1:
                yy9 yy9Var = (yy9) obj2;
                if (((Boolean) obj).booleanValue() && !yy9Var.w) {
                    yy9Var.n = true;
                    yy9Var.R = true;
                    yy9Var.E(false);
                    ng6.N = yy9Var;
                    yy9Var.S = NativeInstance.createVideoCapturer(yy9Var.Q, yy9Var.R ? 1 : 0);
                    yy9Var.M();
                    yy9Var.I();
                    yy9Var.n();
                    ov7.f(yy9Var.e).k(ov7.H2, Long.valueOf(yy9Var.f.id));
                    break;
                }
                break;
            case 2:
                jmc jmcVar = (jmc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, vxb.I.o() ? 0.04f : 0.25f);
                bm.h(colorMatrix, vxb.I.o() ? -0.04f : -0.07f);
                Bitmap l = bm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(vxb.I.o() ? 2.0f : 3.0f);
                if (!vxb.I.o()) {
                    bm.h(colorMatrix2, vxb.I.o() ? -0.2f : -0.07f);
                }
                Bitmap l2 = bm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                jmcVar.a(l, l2);
                break;
            case 3:
                naa naaVar = (naa) obj2;
                Long l3 = (Long) obj;
                naaVar.u2 = false;
                TLRPC.User X1 = l3 != null ? ij7.s1(naaVar.a).X1(l3) : null;
                naaVar.t2 = X1;
                naaVar.v2 = X1 == null;
                if (X1 != null) {
                    naaVar.W0();
                    break;
                }
                break;
            case 4:
                HashMap hashMap = ((iba) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 5:
                uca ucaVar = (uca) obj;
                bda bdaVar = ((yca) obj2).e;
                while (true) {
                    ArrayList arrayList = bdaVar.H;
                    if (i >= arrayList.size()) {
                        break;
                    } else {
                        if (ucaVar != arrayList.get(i)) {
                            ((uca) arrayList.get(i)).getClass();
                        }
                        i++;
                    }
                }
            case 6:
                ho0.j(((vda) obj2).getContext(), (TLRPC.TL_error) obj);
                break;
            case 7:
                wka wkaVar = (wka) obj2;
                em9 em9Var = (em9) obj;
                wkaVar.T = null;
                if (wkaVar.getParentActivity() != null) {
                    wkaVar.l0(em9Var);
                    break;
                }
                break;
            case 8:
                u0b u0bVar = (u0b) obj2;
                u0bVar.Z1.g();
                u0bVar.b2.O(true);
                break;
            case 9:
                y2b y2bVar = (y2b) obj2;
                y2bVar.s = new Matrix();
                y2bVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                y2bVar.r = bitmapShader;
                Paint paint = y2bVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                bm.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                break;
            case 10:
                w4b w4bVar = (w4b) obj2;
                boolean e = we6.e(131072);
                if (w4bVar.e != e) {
                    w4bVar.e = e;
                    w4bVar.invalidate();
                    break;
                }
                break;
            case 11:
                ((a7b) obj2).T((TL_stars.StarGifts) obj);
                break;
            case 12:
                ((Boolean) obj).getClass();
                ((vy0) obj2).dismiss();
                break;
            case 13:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (!z) {
                        int i3 = starGift.availability_total;
                        textView.setText(i2 <= 0 ? fi6.H(',', "Gift2Availability2ValueNone", i3) : fi6.K("Gift2Availability4Value", i2, ',', fi6.E(i3, ',')));
                        break;
                    } else {
                        textView.setText(i2 <= 0 ? fi6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : fi6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(fi6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                        break;
                    }
                }
                break;
            case 14:
                ((StickersActivity) obj2).r0((View) obj);
                break;
            case 15:
                wgb wgbVar = (wgb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                wgbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    wgbVar.m = true;
                    wgbVar.l = str;
                    wgbVar.f = TextUtils.isEmpty(str);
                    View view = wgbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = wgbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 16:
                fib fibVar = (fib) obj2;
                fibVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                fibVar.s = paint2;
                Bitmap bitmap2 = fibVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                fibVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                bm.i(colorMatrix4, vxb.I.o() ? 0.08f : 0.25f);
                bm.h(colorMatrix4, vxb.I.o() ? -0.02f : -0.07f);
                fibVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                fibVar.w = new Matrix();
                break;
            case 17:
                lib libVar = (lib) obj2;
                uc6 uc6Var = (uc6) obj;
                if (uc6Var != null) {
                    libVar.f2 = uc6Var.e;
                    libVar.e2 = uc6Var.f;
                    break;
                } else {
                    libVar.U0();
                    break;
                }
            case 18:
                ((hjb) obj2).n.a0.x1 = ((Integer) obj).intValue();
                break;
            case 19:
                ((nkb) obj2).h((qmc) obj);
                break;
            case 20:
                pob pobVar = (pob) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = pobVar.a;
                TLRPC.UserFull Y1 = ij7.s1(i4).Y1(wkc.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    wl7.a0(i4).o2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new ew8(pobVar, Y1, tL_birthday, (byte) 26), 1024);
                ij7.s1(i4).j2();
                ij7.s1(i4).w4(0L, "BIRTHDAY_SETUP");
                ov7.f(i4).k(ov7.u1, new Object[0]);
                break;
            case 21:
                ((ThemeActivity) obj2).C0((TL_account.contentSettings) obj);
                break;
            case 22:
                ((rs1) obj2).E(((Integer) obj).intValue());
                break;
            case 23:
                ((s9c) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                break;
            case 24:
                pjc pjcVar = (pjc) obj2;
                pjcVar.h3.R(pjcVar.V((View) obj), pjcVar.l3);
                break;
            case 25:
                ((ouc) obj2).v(true);
                break;
            case 26:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                break;
            case 27:
                ((wxc) ((wha) obj2).e).m(obj);
                break;
            case 28:
                bm.f3(new qxc((e3d) obj2, (TLRPC.UserFull) obj, (byte) 17));
                break;
            default:
                h3d h3dVar = (h3d) obj2;
                byte b2 = ((Integer) obj).intValue() == 0 ? (byte) 12 : (byte) 24;
                if (h3dVar.a != b2) {
                    h3dVar.a = b2;
                    h3dVar.a0(h3dVar.getParentActivity());
                    h3dVar.e0();
                    h3dVar.h.setText(h3dVar.s != null ? fi6.V(null, null, 2131742645, Integer.valueOf(b2)) : fi6.V(null, null, 2131742643, Integer.valueOf(b2)));
                    break;
                }
                break;
        }
    }
}
