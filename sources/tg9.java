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
import org.telegram.ui.StickersActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg9 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tg9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xjf
    public final void a(Object obj) {
        String str;
        byte b = this.a;
        wfb wfbVar = null;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ch9) obj2).T.Z1((prc) obj);
                break;
            case 1:
                ni9 ni9Var = (ni9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    xjc xjcVar = new xjc();
                    xjcVar.source = str2;
                    ni9Var.W1(xjcVar);
                    break;
                }
                break;
            case 2:
                zp9 zp9Var = (zp9) obj2;
                if (((Boolean) obj).booleanValue() && !zp9Var.w) {
                    zp9Var.n = true;
                    zp9Var.U = true;
                    zp9Var.E(false);
                    gb6.Q = zp9Var;
                    zp9Var.V = NativeInstance.createVideoCapturer(zp9Var.T, zp9Var.U ? 1 : 0);
                    zp9Var.M();
                    zp9Var.I();
                    zp9Var.n();
                    jq7.f(zp9Var.e).k(jq7.H2, Long.valueOf(zp9Var.f.id));
                    break;
                }
                break;
            case 3:
                qjf qjfVar = (qjf) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                pm.i(colorMatrix, eve.I.o() ? 0.04f : 0.25f);
                pm.h(colorMatrix, eve.I.o() ? -0.04f : -0.07f);
                Bitmap l = pm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(eve.I.o() ? 2.0f : 3.0f);
                if (!eve.I.o()) {
                    pm.h(colorMatrix2, eve.I.o() ? -0.2f : -0.07f);
                }
                Bitmap l2 = pm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                qjfVar.a(l, l2);
                break;
            case 4:
                h1a h1aVar = (h1a) obj2;
                Long l3 = (Long) obj;
                h1aVar.x2 = false;
                w8d b2 = l3 != null ? rd7.w1(h1aVar.a).b2(l3) : null;
                h1aVar.w2 = b2;
                h1aVar.y2 = b2 == null;
                if (b2 != null) {
                    h1aVar.X0();
                    break;
                }
                break;
            case 5:
                HashMap hashMap = ((y1a) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 6:
                i3a i3aVar = (i3a) obj;
                p3a p3aVar = ((m3a) obj2).e;
                while (true) {
                    ArrayList arrayList = p3aVar.K;
                    if (i >= arrayList.size()) {
                        break;
                    } else {
                        if (i3aVar != arrayList.get(i)) {
                            ((i3a) arrayList.get(i)).getClass();
                        }
                        i++;
                    }
                }
            case 7:
                q3h.j(((h4a) obj2).getContext(), (bvb) obj);
                break;
            case 8:
                eja ejaVar = (eja) obj2;
                Integer num = (Integer) obj;
                ejaVar.h = false;
                e61 e61Var = ejaVar.d;
                if (e61Var != null) {
                    e61Var.setLoading(false);
                }
                if (num.intValue() == 1) {
                    ejaVar.j0();
                    break;
                }
                break;
            case 9:
                pm.h3(new iy9(obj2, obj, (byte) 23));
                break;
            case 10:
                pm.h3(new iy9(obj2, obj, (byte) 24));
                break;
            case 11:
                mpa mpaVar = (mpa) obj2;
                mpaVar.c2.g();
                mpaVar.e2.O(true);
                break;
            case 12:
                ora oraVar = (ora) obj2;
                oraVar.s = new Matrix();
                oraVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                oraVar.r = bitmapShader;
                Paint paint = oraVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                pm.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                break;
            case 13:
                ita itaVar = (ita) obj2;
                boolean e = a3i.e(131072);
                if (itaVar.e != e) {
                    itaVar.e = e;
                    itaVar.invalidate();
                    break;
                }
                break;
            case 14:
                ((nva) obj2).T((srd) obj);
                break;
            case 15:
                TextView textView = (TextView) obj2;
                cwc cwcVar = (cwc) obj;
                if (cwcVar != null) {
                    boolean z = cwcVar instanceof kxc;
                    int i2 = cwcVar.availability_remains;
                    if (!z) {
                        int i3 = cwcVar.availability_total;
                        textView.setText(i2 <= 0 ? md6.H(',', "Gift2Availability2ValueNone", i3) : md6.K("Gift2Availability4Value", i2, ',', md6.E(i3, ',')));
                        break;
                    } else {
                        textView.setText(i2 <= 0 ? md6.H(',', "Gift2QuantityIssuedNone", cwcVar.availability_total) : md6.H(',', "Gift2QuantityIssued1", cwcVar.availability_issued).concat(md6.H(',', "Gift2QuantityIssued2", cwcVar.availability_total)));
                        break;
                    }
                }
                break;
            case 16:
                ((Boolean) obj).getClass();
                ((ny0) obj2).dismiss();
                break;
            case 17:
                ((StickersActivity) obj2).y0((View) obj);
                break;
            case 18:
                k4b k4bVar = (k4b) obj2;
                i0d i0dVar = (i0d) obj;
                k4bVar.p = true;
                if (i0dVar != null && (str = i0dVar.caption) != null) {
                    k4bVar.m = true;
                    k4bVar.l = str;
                    k4bVar.f = TextUtils.isEmpty(str);
                    View view = k4bVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = k4bVar.s;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 19:
                b6b b6bVar = (b6b) obj2;
                b6bVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                b6bVar.s = paint2;
                Bitmap bitmap2 = b6bVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                b6bVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                pm.i(colorMatrix4, eve.I.o() ? 0.08f : 0.25f);
                pm.h(colorMatrix4, eve.I.o() ? -0.02f : -0.07f);
                b6bVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                b6bVar.w = new Matrix();
                break;
            case 20:
                h6b h6bVar = (h6b) obj2;
                o76 o76Var = (o76) obj;
                if (o76Var != null) {
                    h6bVar.i2 = o76Var.e;
                    h6bVar.h2 = o76Var.f;
                    break;
                } else {
                    h6bVar.V0();
                    break;
                }
            case 21:
                ((a7b) obj2).n.d0.A1 = ((Integer) obj).intValue();
                break;
            case 22:
                ((f8b) obj2).h((xjf) obj);
                break;
            case 23:
                ae aeVar = (ae) obj2;
                wfb wfbVar2 = (wfb) obj;
                azd azdVar = new azd();
                azdVar.birthday = wfbVar2;
                int i4 = aeVar.a;
                x8d c2 = rd7.w1(i4).c2(yhf.h(i4).e());
                if (c2 != null) {
                    wfbVar = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = wfbVar2;
                    hg7.c0(i4).r2(c2, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(azdVar, new k58((Object) aeVar, (Object) c2, (Object) wfbVar, (byte) 28), 1024);
                rd7.w1(i4).n2();
                rd7.w1(i4).A4(0L, "BIRTHDAY_SETUP");
                jq7.f(i4).k(jq7.u1, new Object[0]);
                break;
            case 24:
                ((ThemeActivity) obj2).J0((eed) obj);
                break;
            case 25:
                ((lr1) obj2).E(((Integer) obj).intValue());
                break;
            case 26:
                ((n6f) obj2).b0 = (usd) obj;
                break;
            case 27:
                ogf ogfVar = (ogf) obj2;
                ogfVar.j3.R(ogfVar.W((View) obj), ogfVar.n3);
                break;
            case 28:
                ((ktf) obj2).v(true);
                break;
            default:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                break;
        }
    }
}
