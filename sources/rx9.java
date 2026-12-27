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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rx9 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rx9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qhe
    public final void a(Object obj) {
        String str;
        byte b = this.a;
        TL_account.TL_birthday tL_birthday = null;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ey9) obj2).T.Z1((r7c) obj);
                break;
            case 1:
                uz9 uz9Var = (uz9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    uz9Var.W1(pageblockmath);
                    break;
                }
                break;
            case 2:
                x7a x7aVar = (x7a) obj2;
                if (((Boolean) obj).booleanValue() && !x7aVar.w) {
                    x7aVar.n = true;
                    x7aVar.U = true;
                    x7aVar.E(false);
                    ym6.Q = x7aVar;
                    x7aVar.V = NativeInstance.createVideoCapturer(x7aVar.T, x7aVar.U ? 1 : 0);
                    x7aVar.M();
                    x7aVar.I();
                    x7aVar.n();
                    e38.f(x7aVar.e).k(e38.H2, Long.valueOf(x7aVar.f.id));
                    break;
                }
                break;
            case 3:
                jhe jheVar = (jhe) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                an.i(colorMatrix, ord.I.o() ? 0.04f : 0.25f);
                an.h(colorMatrix, ord.I.o() ? -0.04f : -0.07f);
                Bitmap l = an.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(ord.I.o() ? 2.0f : 3.0f);
                if (!ord.I.o()) {
                    an.h(colorMatrix2, ord.I.o() ? -0.2f : -0.07f);
                }
                Bitmap l2 = an.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                jheVar.a(l, l2);
                break;
            case 4:
                vja vjaVar = (vja) obj2;
                Long l3 = (Long) obj;
                vjaVar.x2 = false;
                TLRPC.User b2 = l3 != null ? kq7.w1(vjaVar.a).b2(l3) : null;
                vjaVar.w2 = b2;
                vjaVar.y2 = b2 == null;
                if (b2 != null) {
                    vjaVar.X0();
                    break;
                }
                break;
            case 5:
                HashMap hashMap = ((ska) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 6:
                ema emaVar = (ema) obj;
                lma lmaVar = ((ima) obj2).e;
                while (true) {
                    ArrayList arrayList = lmaVar.K;
                    if (i >= arrayList.size()) {
                        break;
                    } else {
                        if (emaVar != arrayList.get(i)) {
                            ((ema) arrayList.get(i)).getClass();
                        }
                        i++;
                    }
                }
            case 7:
                tp0.j(((fna) obj2).getContext(), (TLRPC.TL_error) obj);
                break;
            case 8:
                w3b w3bVar = (w3b) obj2;
                Integer num = (Integer) obj;
                w3bVar.h = false;
                z71 z71Var = w3bVar.d;
                if (z71Var != null) {
                    z71Var.setLoading(false);
                }
                if (num.intValue() == 1) {
                    w3bVar.l0();
                    break;
                }
                break;
            case 9:
                an.h3(new tja(obj2, obj, (byte) 21));
                break;
            case 10:
                an.h3(new tja(obj2, obj, (byte) 22));
                break;
            case 11:
                iab iabVar = (iab) obj2;
                iabVar.c2.g();
                iabVar.e2.O(true);
                break;
            case 12:
                ocb ocbVar = (ocb) obj2;
                ocbVar.s = new Matrix();
                ocbVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                ocbVar.r = bitmapShader;
                Paint paint = ocbVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                an.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                break;
            case 13:
                neb nebVar = (neb) obj2;
                boolean e = il6.e(131072);
                if (nebVar.e != e) {
                    nebVar.e = e;
                    nebVar.invalidate();
                    break;
                }
                break;
            case 14:
                ((sgb) obj2).T((yoc) obj);
                break;
            case 15:
                ((Boolean) obj).getClass();
                ((d01) obj2).dismiss();
                break;
            case 16:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (!z) {
                        int i3 = starGift.availability_total;
                        textView.setText(i2 <= 0 ? qo6.H(',', "Gift2Availability2ValueNone", i3) : qo6.K("Gift2Availability4Value", i2, ',', qo6.E(i3, ',')));
                        break;
                    } else {
                        textView.setText(i2 <= 0 ? qo6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : qo6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(qo6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                        break;
                    }
                }
                break;
            case 17:
                ((StickersActivity) obj2).y0((View) obj);
                break;
            case 18:
                lqb lqbVar = (lqb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                lqbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    lqbVar.m = true;
                    lqbVar.l = str;
                    lqbVar.f = TextUtils.isEmpty(str);
                    View view = lqbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = lqbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 19:
                esb esbVar = (esb) obj2;
                esbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                esbVar.s = paint2;
                Bitmap bitmap2 = esbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                esbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                an.i(colorMatrix4, ord.I.o() ? 0.08f : 0.25f);
                an.h(colorMatrix4, ord.I.o() ? -0.02f : -0.07f);
                esbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                esbVar.w = new Matrix();
                break;
            case 20:
                ksb ksbVar = (ksb) obj2;
                gj6 gj6Var = (gj6) obj;
                if (gj6Var != null) {
                    ksbVar.i2 = gj6Var.e;
                    ksbVar.h2 = gj6Var.f;
                    break;
                } else {
                    ksbVar.V0();
                    break;
                }
            case 21:
                ((gtb) obj2).n.d0.A1 = ((Integer) obj).intValue();
                break;
            case 22:
                ((lub) obj2).h((qhe) obj);
                break;
            case 23:
                xyb xybVar = (xyb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                tuc tucVar = new tuc();
                tucVar.birthday = tL_birthday2;
                int i4 = xybVar.a;
                TLRPC.UserFull c2 = kq7.w1(i4).c2(mfe.h(i4).e());
                if (c2 != null) {
                    tL_birthday = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = tL_birthday2;
                    at7.b0(i4).q2(c2, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(tucVar, new ui8((Object) xybVar, (Object) c2, (Object) tL_birthday, (byte) 28), 1024);
                kq7.w1(i4).n2();
                kq7.w1(i4).C4(0L, "BIRTHDAY_SETUP");
                e38.f(i4).k(e38.u1, new Object[0]);
                break;
            case 24:
                ((ThemeActivity) obj2).J0((ahc) obj);
                break;
            case 25:
                ((zt1) obj2).E(((Integer) obj).intValue());
                break;
            case 26:
                ((u3e) obj2).b0 = (opc) obj;
                break;
            case 27:
                cee ceeVar = (cee) obj2;
                ceeVar.j3.R(ceeVar.W((View) obj), ceeVar.n3);
                break;
            case 28:
                ((yqe) obj2).v(true);
                break;
            default:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                break;
        }
    }
}
