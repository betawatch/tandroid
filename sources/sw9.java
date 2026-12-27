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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sw9 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sw9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ege
    public final void a(Object obj) {
        String str;
        byte b = this.a;
        TL_account.TL_birthday tL_birthday = null;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((fx9) obj2).T.Z1((j6c) obj);
                break;
            case 1:
                uy9 uy9Var = (uy9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    uy9Var.W1(pageblockmath);
                    break;
                }
                break;
            case 2:
                y6a y6aVar = (y6a) obj2;
                if (((Boolean) obj).booleanValue() && !y6aVar.w) {
                    y6aVar.n = true;
                    y6aVar.U = true;
                    y6aVar.E(false);
                    wm6.Q = y6aVar;
                    y6aVar.V = NativeInstance.createVideoCapturer(y6aVar.T, y6aVar.U ? 1 : 0);
                    y6aVar.M();
                    y6aVar.I();
                    y6aVar.n();
                    q28.f(y6aVar.e).k(q28.H2, Long.valueOf(y6aVar.f.id));
                    break;
                }
                break;
            case 3:
                xfe xfeVar = (xfe) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                an.i(colorMatrix, fqd.I.o() ? 0.04f : 0.25f);
                an.h(colorMatrix, fqd.I.o() ? -0.04f : -0.07f);
                Bitmap l = an.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(fqd.I.o() ? 2.0f : 3.0f);
                if (!fqd.I.o()) {
                    an.h(colorMatrix2, fqd.I.o() ? -0.2f : -0.07f);
                }
                Bitmap l2 = an.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                xfeVar.a(l, l2);
                break;
            case 4:
                uia uiaVar = (uia) obj2;
                Long l3 = (Long) obj;
                uiaVar.x2 = false;
                TLRPC.User b2 = l3 != null ? wp7.w1(uiaVar.a).b2(l3) : null;
                uiaVar.w2 = b2;
                uiaVar.y2 = b2 == null;
                if (b2 != null) {
                    uiaVar.X0();
                    break;
                }
                break;
            case 5:
                HashMap hashMap = ((rja) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 6:
                ela elaVar = (ela) obj;
                lla llaVar = ((ila) obj2).e;
                while (true) {
                    ArrayList arrayList = llaVar.K;
                    if (i >= arrayList.size()) {
                        break;
                    } else {
                        if (elaVar != arrayList.get(i)) {
                            ((ela) arrayList.get(i)).getClass();
                        }
                        i++;
                    }
                }
            case 7:
                tp0.j(((fma) obj2).getContext(), (TLRPC.TL_error) obj);
                break;
            case 8:
                x2b x2bVar = (x2b) obj2;
                Integer num = (Integer) obj;
                x2bVar.h = false;
                y71 y71Var = x2bVar.d;
                if (y71Var != null) {
                    y71Var.setLoading(false);
                }
                if (num.intValue() == 1) {
                    x2bVar.l0();
                    break;
                }
                break;
            case 9:
                an.h3(new oma(obj2, obj, (byte) 18));
                break;
            case 10:
                an.h3(new oma(obj2, obj, (byte) 19));
                break;
            case 11:
                j9b j9bVar = (j9b) obj2;
                j9bVar.c2.g();
                j9bVar.e2.O(true);
                break;
            case 12:
                pbb pbbVar = (pbb) obj2;
                pbbVar.s = new Matrix();
                pbbVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                pbbVar.r = bitmapShader;
                Paint paint = pbbVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                an.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                break;
            case 13:
                odb odbVar = (odb) obj2;
                boolean e = gl6.e(131072);
                if (odbVar.e != e) {
                    odbVar.e = e;
                    odbVar.invalidate();
                    break;
                }
                break;
            case 14:
                ((tfb) obj2).T((qnc) obj);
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
                        textView.setText(i2 <= 0 ? oo6.H(',', "Gift2Availability2ValueNone", i3) : oo6.K("Gift2Availability4Value", i2, ',', oo6.E(i3, ',')));
                        break;
                    } else {
                        textView.setText(i2 <= 0 ? oo6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : oo6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(oo6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                        break;
                    }
                }
                break;
            case 17:
                ((StickersActivity) obj2).y0((View) obj);
                break;
            case 18:
                mpb mpbVar = (mpb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                mpbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    mpbVar.m = true;
                    mpbVar.l = str;
                    mpbVar.f = TextUtils.isEmpty(str);
                    View view = mpbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = mpbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 19:
                frb frbVar = (frb) obj2;
                frbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                frbVar.s = paint2;
                Bitmap bitmap2 = frbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                frbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                an.i(colorMatrix4, fqd.I.o() ? 0.08f : 0.25f);
                an.h(colorMatrix4, fqd.I.o() ? -0.02f : -0.07f);
                frbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                frbVar.w = new Matrix();
                break;
            case 20:
                lrb lrbVar = (lrb) obj2;
                ej6 ej6Var = (ej6) obj;
                if (ej6Var != null) {
                    lrbVar.i2 = ej6Var.e;
                    lrbVar.h2 = ej6Var.f;
                    break;
                } else {
                    lrbVar.V0();
                    break;
                }
            case 21:
                ((hsb) obj2).n.d0.A1 = ((Integer) obj).intValue();
                break;
            case 22:
                ((mtb) obj2).h((ege) obj);
                break;
            case 23:
                qxb qxbVar = (qxb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                ltc ltcVar = new ltc();
                ltcVar.birthday = tL_birthday2;
                int i4 = qxbVar.a;
                TLRPC.UserFull c2 = wp7.w1(i4).c2(aee.h(i4).e());
                if (c2 != null) {
                    tL_birthday = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = tL_birthday2;
                    ms7.b0(i4).q2(c2, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(ltcVar, new l39(qxbVar, c2, tL_birthday, (byte) 25), 1024);
                wp7.w1(i4).n2();
                wp7.w1(i4).C4(0L, "BIRTHDAY_SETUP");
                q28.f(i4).k(q28.u1, new Object[0]);
                break;
            case 24:
                ((ThemeActivity) obj2).J0((sfc) obj);
                break;
            case 25:
                ((yt1) obj2).E(((Integer) obj).intValue());
                break;
            case 26:
                ((h2e) obj2).b0 = (goc) obj;
                break;
            case 27:
                qce qceVar = (qce) obj2;
                qceVar.j3.R(qceVar.W((View) obj), qceVar.n3);
                break;
            case 28:
                ((jpe) obj2).v(true);
                break;
            default:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                break;
        }
    }
}
