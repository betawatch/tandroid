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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pk9 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pk9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yjf
    public final void a(Object obj) {
        String str;
        byte b = this.a;
        elb elbVar = null;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((zk9) obj2).T.Z1((trc) obj);
                break;
            case 1:
                om9 om9Var = (om9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    flc flcVar = new flc();
                    flcVar.source = str2;
                    om9Var.W1(flcVar);
                    break;
                }
                break;
            case 2:
                iu9 iu9Var = (iu9) obj2;
                if (((Boolean) obj).booleanValue() && !iu9Var.w) {
                    iu9Var.n = true;
                    iu9Var.U = true;
                    iu9Var.E(false);
                    id6.Q = iu9Var;
                    iu9Var.V = NativeInstance.createVideoCapturer(iu9Var.T, iu9Var.U ? 1 : 0);
                    iu9Var.M();
                    iu9Var.I();
                    iu9Var.n();
                    ws7.f(iu9Var.e).k(ws7.H2, Long.valueOf(iu9Var.f.id));
                    break;
                }
                break;
            case 3:
                rjf rjfVar = (rjf) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                pm.i(colorMatrix, ave.I.o() ? 0.04f : 0.25f);
                pm.h(colorMatrix, ave.I.o() ? -0.04f : -0.07f);
                Bitmap l = pm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(ave.I.o() ? 2.0f : 3.0f);
                if (!ave.I.o()) {
                    pm.h(colorMatrix2, ave.I.o() ? -0.2f : -0.07f);
                }
                Bitmap l2 = pm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                rjfVar.a(l, l2);
                break;
            case 4:
                u5a u5aVar = (u5a) obj2;
                Long l3 = (Long) obj;
                u5aVar.x2 = false;
                s8d b2 = l3 != null ? gg7.w1(u5aVar.a).b2(l3) : null;
                u5aVar.w2 = b2;
                u5aVar.y2 = b2 == null;
                if (b2 != null) {
                    u5aVar.X0();
                    break;
                }
                break;
            case 5:
                HashMap hashMap = ((j6a) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 6:
                u7a u7aVar = (u7a) obj;
                b8a b8aVar = ((y7a) obj2).e;
                while (true) {
                    ArrayList arrayList = b8aVar.K;
                    if (i >= arrayList.size()) {
                        break;
                    } else {
                        if (u7aVar != arrayList.get(i)) {
                            ((u7a) arrayList.get(i)).getClass();
                        }
                        i++;
                    }
                }
            case 7:
                x3h.j(((t8a) obj2).getContext(), (jxb) obj);
                break;
            case 8:
                aoa aoaVar = (aoa) obj2;
                Integer num = (Integer) obj;
                aoaVar.h = false;
                k61 k61Var = aoaVar.d;
                if (k61Var != null) {
                    k61Var.setLoading(false);
                }
                if (num.intValue() == 1) {
                    aoaVar.k0();
                    break;
                }
                break;
            case 9:
                pm.h3(new s2a(obj2, obj, (byte) 23));
                break;
            case 10:
                pm.h3(new s2a(obj2, obj, (byte) 24));
                break;
            case 11:
                iua iuaVar = (iua) obj2;
                iuaVar.c2.g();
                iuaVar.e2.O(true);
                break;
            case 12:
                lwa lwaVar = (lwa) obj2;
                lwaVar.s = new Matrix();
                lwaVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                lwaVar.r = bitmapShader;
                Paint paint = lwaVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                pm.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                break;
            case 13:
                gya gyaVar = (gya) obj2;
                boolean e = a3i.e(131072);
                if (gyaVar.e != e) {
                    gyaVar.e = e;
                    gyaVar.invalidate();
                    break;
                }
                break;
            case 14:
                ((l0b) obj2).T((nrd) obj);
                break;
            case 15:
                TextView textView = (TextView) obj2;
                fwc fwcVar = (fwc) obj;
                if (fwcVar != null) {
                    boolean z = fwcVar instanceof nxc;
                    int i2 = fwcVar.availability_remains;
                    if (!z) {
                        int i3 = fwcVar.availability_total;
                        textView.setText(i2 <= 0 ? rf6.H(',', "Gift2Availability2ValueNone", i3) : rf6.K("Gift2Availability4Value", i2, ',', rf6.E(i3, ',')));
                        break;
                    } else {
                        textView.setText(i2 <= 0 ? rf6.H(',', "Gift2QuantityIssuedNone", fwcVar.availability_total) : rf6.H(',', "Gift2QuantityIssued1", fwcVar.availability_issued).concat(rf6.H(',', "Gift2QuantityIssued2", fwcVar.availability_total)));
                        break;
                    }
                }
                break;
            case 16:
                ((Boolean) obj).getClass();
                ((sy0) obj2).dismiss();
                break;
            case 17:
                ((StickersActivity) obj2).x0((View) obj);
                break;
            case 18:
                q9b q9bVar = (q9b) obj2;
                e0d e0dVar = (e0d) obj;
                q9bVar.p = true;
                if (e0dVar != null && (str = e0dVar.caption) != null) {
                    q9bVar.m = true;
                    q9bVar.l = str;
                    q9bVar.f = TextUtils.isEmpty(str);
                    View view = q9bVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = q9bVar.s;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 19:
                kbb kbbVar = (kbb) obj2;
                kbbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                kbbVar.s = paint2;
                Bitmap bitmap2 = kbbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                kbbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                pm.i(colorMatrix4, ave.I.o() ? 0.08f : 0.25f);
                pm.h(colorMatrix4, ave.I.o() ? -0.02f : -0.07f);
                kbbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                kbbVar.w = new Matrix();
                break;
            case 20:
                qbb qbbVar = (qbb) obj2;
                r96 r96Var = (r96) obj;
                if (r96Var != null) {
                    qbbVar.i2 = r96Var.e;
                    qbbVar.h2 = r96Var.f;
                    break;
                } else {
                    qbbVar.V0();
                    break;
                }
            case 21:
                ((jcb) obj2).n.d0.A1 = ((Integer) obj).intValue();
                break;
            case 22:
                ((odb) obj2).h((yjf) obj);
                break;
            case 23:
                ae aeVar = (ae) obj2;
                elb elbVar2 = (elb) obj;
                vyd vydVar = new vyd();
                vydVar.birthday = elbVar2;
                int i4 = aeVar.a;
                t8d c2 = gg7.w1(i4).c2(zhf.h(i4).e());
                if (c2 != null) {
                    elbVar = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = elbVar2;
                    wi7.c0(i4).r2(c2, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(vydVar, new z78((Object) aeVar, (Object) c2, (Object) elbVar, (byte) 28), 1024);
                gg7.w1(i4).n2();
                gg7.w1(i4).A4(0L, "BIRTHDAY_SETUP");
                ws7.f(i4).k(ws7.u1, new Object[0]);
                break;
            case 24:
                ((ThemeActivity) obj2).J0((bed) obj);
                break;
            case 25:
                ((tr1) obj2).C(((Integer) obj).intValue());
                break;
            case 26:
                ((l6f) obj2).b0 = (osd) obj;
                break;
            case 27:
                pgf pgfVar = (pgf) obj2;
                pgfVar.j3.R(pgfVar.W((View) obj), pgfVar.n3);
                break;
            case 28:
                ((mtf) obj2).v(true);
                break;
            default:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                break;
        }
    }
}
