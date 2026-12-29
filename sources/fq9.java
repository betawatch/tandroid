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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fq9 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fq9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ubf
    public final void a(Object obj) {
        String str;
        byte b = this.a;
        osb osbVar = null;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((qq9) obj2).T.Z1((qoc) obj);
                break;
            case 1:
                fs9 fs9Var = (fs9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    fs9Var.W1(pageblockmath);
                    break;
                }
                break;
            case 2:
                g0a g0aVar = (g0a) obj2;
                if (((Boolean) obj).booleanValue() && !g0aVar.w) {
                    g0aVar.n = true;
                    g0aVar.U = true;
                    g0aVar.E(false);
                    wg6.Q = g0aVar;
                    g0aVar.V = NativeInstance.createVideoCapturer(g0aVar.T, g0aVar.U ? 1 : 0);
                    g0aVar.M();
                    g0aVar.I();
                    g0aVar.n();
                    ex7.f(g0aVar.e).k(ex7.H2, Long.valueOf(g0aVar.f.id));
                    break;
                }
                break;
            case 3:
                nbf nbfVar = (nbf) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                nm.i(colorMatrix, yle.I.o() ? 0.04f : 0.25f);
                nm.h(colorMatrix, yle.I.o() ? -0.04f : -0.07f);
                Bitmap l = nm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(yle.I.o() ? 2.0f : 3.0f);
                if (!yle.I.o()) {
                    nm.h(colorMatrix2, yle.I.o() ? -0.2f : -0.07f);
                }
                Bitmap l2 = nm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                nbfVar.a(l, l2);
                break;
            case 4:
                uba ubaVar = (uba) obj2;
                Long l3 = (Long) obj;
                ubaVar.x2 = false;
                k2d b2 = l3 != null ? mk7.w1(ubaVar.a).b2(l3) : null;
                ubaVar.w2 = b2;
                ubaVar.y2 = b2 == null;
                if (b2 != null) {
                    ubaVar.X0();
                    break;
                }
                break;
            case 5:
                HashMap hashMap = ((jca) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 6:
                wda wdaVar = (wda) obj;
                dea deaVar = ((aea) obj2).e;
                while (true) {
                    ArrayList arrayList = deaVar.K;
                    if (i >= arrayList.size()) {
                        break;
                    } else {
                        if (wdaVar != arrayList.get(i)) {
                            ((wda) arrayList.get(i)).getClass();
                        }
                        i++;
                    }
                }
            case 7:
                xo0.j(((xea) obj2).getContext(), (TLRPC.TL_error) obj);
                break;
            case 8:
                rua ruaVar = (rua) obj2;
                Integer num = (Integer) obj;
                ruaVar.h = false;
                w61 w61Var = ruaVar.d;
                if (w61Var != null) {
                    w61Var.setLoading(false);
                }
                if (num.intValue() == 1) {
                    ruaVar.l0();
                    break;
                }
                break;
            case 9:
                nm.h3(new t8a(obj2, obj, (byte) 23));
                break;
            case 10:
                nm.h3(new t8a(obj2, obj, (byte) 24));
                break;
            case 11:
                a1b a1bVar = (a1b) obj2;
                a1bVar.c2.g();
                a1bVar.e2.O(true);
                break;
            case 12:
                f3b f3bVar = (f3b) obj2;
                f3bVar.s = new Matrix();
                f3bVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                f3bVar.r = bitmapShader;
                Paint paint = f3bVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                nm.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                break;
            case 13:
                c5b c5bVar = (c5b) obj2;
                boolean e = tuh.e(131072);
                if (c5bVar.e != e) {
                    c5bVar.e = e;
                    c5bVar.invalidate();
                    break;
                }
                break;
            case 14:
                ((h7b) obj2).T((uid) obj);
                break;
            case 15:
                ((Boolean) obj).getClass();
                ((dz0) obj2).dismiss();
                break;
            case 16:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (!z) {
                        int i3 = starGift.availability_total;
                        textView.setText(i2 <= 0 ? fj6.H(',', "Gift2Availability2ValueNone", i3) : fj6.K("Gift2Availability4Value", i2, ',', fj6.E(i3, ',')));
                        break;
                    } else {
                        textView.setText(i2 <= 0 ? fj6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : fj6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(fj6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                        break;
                    }
                }
                break;
            case 17:
                ((StickersActivity) obj2).y0((View) obj);
                break;
            case 18:
                ugb ugbVar = (ugb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                ugbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    ugbVar.m = true;
                    ugbVar.l = str;
                    ugbVar.f = TextUtils.isEmpty(str);
                    View view = ugbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = ugbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 19:
                oib oibVar = (oib) obj2;
                oibVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                oibVar.s = paint2;
                Bitmap bitmap2 = oibVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                oibVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                nm.i(colorMatrix4, yle.I.o() ? 0.08f : 0.25f);
                nm.h(colorMatrix4, yle.I.o() ? -0.02f : -0.07f);
                oibVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                oibVar.w = new Matrix();
                break;
            case 20:
                uib uibVar = (uib) obj2;
                fd6 fd6Var = (fd6) obj;
                if (fd6Var != null) {
                    uibVar.i2 = fd6Var.e;
                    uibVar.h2 = fd6Var.f;
                    break;
                } else {
                    uibVar.V0();
                    break;
                }
            case 21:
                ((ojb) obj2).n.d0.A1 = ((Integer) obj).intValue();
                break;
            case 22:
                ((skb) obj2).h((ubf) obj);
                break;
            case 23:
                ipb ipbVar = (ipb) obj2;
                osb osbVar2 = (osb) obj;
                tpd tpdVar = new tpd();
                tpdVar.birthday = osbVar2;
                int i4 = ipbVar.a;
                l2d c2 = mk7.w1(i4).c2(t9f.h(i4).e());
                if (c2 != null) {
                    osbVar = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = osbVar2;
                    cn7.c0(i4).r2(c2, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(tpdVar, new pc8((Object) ipbVar, (Object) c2, (Object) osbVar, (byte) 28), 1024);
                mk7.w1(i4).n2();
                mk7.w1(i4).A4(0L, "BIRTHDAY_SETUP");
                ex7.f(i4).k(ex7.u1, new Object[0]);
                break;
            case 24:
                ((ThemeActivity) obj2).J0((z5d) obj);
                break;
            case 25:
                ((os1) obj2).E(((Integer) obj).intValue());
                break;
            case 26:
                ((xxe) obj2).b0 = (ujd) obj;
                break;
            case 27:
                l8f l8fVar = (l8f) obj2;
                l8fVar.j3.R(l8fVar.W((View) obj), l8fVar.n3);
                break;
            case 28:
                ((jlf) obj2).v(true);
                break;
            default:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                break;
        }
    }
}
