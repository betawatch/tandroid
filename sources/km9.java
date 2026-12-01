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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class km9 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ km9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // shc
    public final void a(Object obj) {
        String str;
        oec oecVar;
        byte b = this.a;
        TL_account.TL_birthday tL_birthday = null;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                hn9 hn9Var = (hn9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    hn9Var.T1(pageblockmath);
                    break;
                }
                break;
            case 1:
                wu9 wu9Var = (wu9) obj2;
                if (((Boolean) obj).booleanValue() && !wu9Var.w) {
                    wu9Var.n = true;
                    wu9Var.R = true;
                    wu9Var.E(false);
                    dd6.N = wu9Var;
                    wu9Var.S = NativeInstance.createVideoCapturer(wu9Var.Q, wu9Var.R ? 1 : 0);
                    wu9Var.M();
                    wu9Var.I();
                    wu9Var.n();
                    nr7.f(wu9Var.e).k(nr7.F2, Long.valueOf(wu9Var.f.id));
                    break;
                }
                break;
            case 2:
                lhc lhcVar = (lhc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                gl.i(colorMatrix, ctb.I.o() ? 0.04f : 0.25f);
                gl.h(colorMatrix, ctb.I.o() ? -0.04f : -0.07f);
                Bitmap l = gl.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(ctb.I.o() ? 2.0f : 3.0f);
                if (!ctb.I.o()) {
                    gl.h(colorMatrix2, ctb.I.o() ? -0.2f : -0.07f);
                }
                Bitmap l2 = gl.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                lhcVar.a(l, l2);
                break;
            case 3:
                l6a l6aVar = (l6a) obj2;
                Long l3 = (Long) obj;
                l6aVar.u2 = false;
                TLRPC.User X1 = l3 != null ? fg7.s1(l6aVar.a).X1(l3) : null;
                l6aVar.t2 = X1;
                l6aVar.v2 = X1 == null;
                if (X1 != null) {
                    l6aVar.W0();
                    break;
                }
                break;
            case 4:
                HashMap hashMap = ((i7a) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 5:
                u8a u8aVar = (u8a) obj;
                b9a b9aVar = ((y8a) obj2).e;
                while (true) {
                    ArrayList arrayList = b9aVar.H;
                    if (i >= arrayList.size()) {
                        break;
                    } else {
                        if (u8aVar != arrayList.get(i)) {
                            ((u8a) arrayList.get(i)).getClass();
                        }
                        i++;
                    }
                }
            case 6:
                jn0.j(((v9a) obj2).getContext(), (TLRPC.TL_error) obj);
                break;
            case 7:
                ewa ewaVar = (ewa) obj2;
                ewaVar.Z1.g();
                ewaVar.b2.O(true);
                break;
            case 8:
                hya hyaVar = (hya) obj2;
                hyaVar.s = new Matrix();
                hyaVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                hyaVar.r = bitmapShader;
                Paint paint = hyaVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                gl.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                break;
            case 9:
                d0b d0bVar = (d0b) obj2;
                boolean e = mb6.e(131072);
                if (d0bVar.e != e) {
                    d0bVar.e = e;
                    d0bVar.invalidate();
                    break;
                }
                break;
            case 10:
                ((i2b) obj2).T((TL_stars.StarGifts) obj);
                break;
            case 11:
                ((Boolean) obj).getClass();
                ((yx0) obj2).dismiss();
                break;
            case 12:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (!z) {
                        int i3 = starGift.availability_total;
                        textView.setText(i2 <= 0 ? ve6.H(',', "Gift2Availability2ValueNone", i3) : ve6.K("Gift2Availability4Value", i2, ',', ve6.E(i3, ',')));
                        break;
                    } else {
                        textView.setText(i2 <= 0 ? ve6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : ve6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(ve6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                        break;
                    }
                }
                break;
            case 13:
                ((StickersActivity) obj2).p0((View) obj);
                break;
            case 14:
                ccb ccbVar = (ccb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                ccbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    ccbVar.m = true;
                    ccbVar.l = str;
                    ccbVar.f = TextUtils.isEmpty(str);
                    View view = ccbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = ccbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 15:
                ldb ldbVar = (ldb) obj2;
                ldbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                ldbVar.s = paint2;
                Bitmap bitmap2 = ldbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                ldbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                gl.i(colorMatrix4, ctb.I.o() ? 0.08f : 0.25f);
                gl.h(colorMatrix4, ctb.I.o() ? -0.02f : -0.07f);
                ldbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                ldbVar.w = new Matrix();
                break;
            case 16:
                rdb rdbVar = (rdb) obj2;
                k96 k96Var = (k96) obj;
                if (k96Var != null) {
                    rdbVar.f2 = k96Var.e;
                    rdbVar.e2 = k96Var.f;
                    break;
                } else {
                    rdbVar.U0();
                    break;
                }
            case 17:
                ((oeb) obj2).n.a0.x1 = ((Integer) obj).intValue();
                break;
            case 18:
                ((ufb) obj2).h((shc) obj);
                break;
            case 19:
                xjb xjbVar = (xjb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = xjbVar.a;
                TLRPC.UserFull Y1 = fg7.s1(i4).Y1(bgc.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    vi7.a0(i4).l2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new cs8(xjbVar, Y1, tL_birthday, r2), 1024);
                fg7.s1(i4).j2();
                fg7.s1(i4).v4(0L, "BIRTHDAY_SETUP");
                nr7.f(i4).k(nr7.s1, new Object[0]);
                break;
            case 20:
                ((ThemeActivity) obj2).A0((TL_account.contentSettings) obj);
                break;
            case 21:
                ((vr1) obj2).E(((Integer) obj).intValue());
                break;
            case 22:
                ((w4c) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                break;
            case 23:
                tec tecVar = (tec) obj2;
                tecVar.g3.R(tecVar.U((View) obj), tecVar.k3);
                break;
            case 24:
                ((spc) obj2).v(true);
                break;
            case 25:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                break;
            case 26:
                ((zsc) ((d4d) obj2).e).m(obj);
                break;
            case 27:
                gl.d3(new roc((hyc) obj2, (TLRPC.UserFull) obj, (byte) 25));
                break;
            case 28:
                lyc lycVar = (lyc) obj2;
                r2 = ((Integer) obj).intValue() == 0 ? (byte) 12 : (byte) 24;
                if (lycVar.a != r2) {
                    lycVar.a = r2;
                    lycVar.Y(lycVar.getParentActivity());
                    lycVar.c0();
                    lycVar.h.setText(lycVar.s != null ? ve6.V(null, null, 2131742735, Integer.valueOf(r2)) : ve6.V(null, null, 2131742733, Integer.valueOf(r2)));
                    break;
                }
                break;
            default:
                a3d a3dVar = (a3d) obj2;
                a3dVar.r = ((ArrayList) obj).size();
                va vaVar = a3dVar.a;
                if (vaVar != null && (oecVar = vaVar.g3) != null && vaVar.H) {
                    oecVar.O(true);
                    break;
                }
                break;
        }
    }
}
