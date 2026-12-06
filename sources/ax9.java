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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class ax9 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ax9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mkc
    public final void a(Object obj) {
        String str;
        hhc hhcVar;
        byte b;
        byte b2 = this.a;
        TL_account.TL_birthday tL_birthday = null;
        int i = 0;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                fx9 fx9Var = (fx9) obj2;
                if (((Boolean) obj).booleanValue() && !fx9Var.w) {
                    fx9Var.n = true;
                    fx9Var.R = true;
                    fx9Var.E(false);
                    ne6.N = fx9Var;
                    fx9Var.S = NativeInstance.createVideoCapturer(fx9Var.Q, fx9Var.R ? 1 : 0);
                    fx9Var.M();
                    fx9Var.I();
                    fx9Var.n();
                    yt7.f(fx9Var.e).k(yt7.H2, Long.valueOf(fx9Var.f.id));
                    break;
                }
                break;
            case 1:
                fkc fkcVar = (fkc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                ul.i(colorMatrix, svb.I.o() ? 0.04f : 0.25f);
                ul.h(colorMatrix, svb.I.o() ? -0.04f : -0.07f);
                Bitmap l = ul.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(svb.I.o() ? 2.0f : 3.0f);
                if (!svb.I.o()) {
                    ul.h(colorMatrix2, svb.I.o() ? -0.2f : -0.07f);
                }
                Bitmap l2 = ul.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                fkcVar.a(l, l2);
                break;
            case 2:
                v8a v8aVar = (v8a) obj2;
                Long l3 = (Long) obj;
                v8aVar.u2 = false;
                TLRPC.User X1 = l3 != null ? qh7.s1(v8aVar.a).X1(l3) : null;
                v8aVar.t2 = X1;
                v8aVar.v2 = X1 == null;
                if (X1 != null) {
                    v8aVar.W0();
                    break;
                }
                break;
            case 3:
                HashMap hashMap = ((q9a) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 4:
                cba cbaVar = (cba) obj;
                kba kbaVar = ((hba) obj2).e;
                while (true) {
                    ArrayList arrayList = kbaVar.H;
                    if (i >= arrayList.size()) {
                        break;
                    } else {
                        if (cbaVar != arrayList.get(i)) {
                            ((cba) arrayList.get(i)).getClass();
                        }
                        i++;
                    }
                }
            case 5:
                bo0.j(((eca) obj2).getContext(), (TLRPC.TL_error) obj);
                break;
            case 6:
                vya vyaVar = (vya) obj2;
                vyaVar.Z1.g();
                vyaVar.b2.O(true);
                break;
            case 7:
                x0b x0bVar = (x0b) obj2;
                x0bVar.s = new Matrix();
                x0bVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                x0bVar.r = bitmapShader;
                Paint paint = x0bVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                ul.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                break;
            case 8:
                t2b t2bVar = (t2b) obj2;
                boolean e = wc6.e(131072);
                if (t2bVar.e != e) {
                    t2bVar.e = e;
                    t2bVar.invalidate();
                    break;
                }
                break;
            case 9:
                ((x4b) obj2).T((TL_stars.StarGifts) obj);
                break;
            case 10:
                ((Boolean) obj).getClass();
                ((qy0) obj2).dismiss();
                break;
            case 11:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (!z) {
                        int i3 = starGift.availability_total;
                        textView.setText(i2 <= 0 ? fg6.H(',', "Gift2Availability2ValueNone", i3) : fg6.K("Gift2Availability4Value", i2, ',', fg6.E(i3, ',')));
                        break;
                    } else {
                        textView.setText(i2 <= 0 ? fg6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : fg6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(fg6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                        break;
                    }
                }
                break;
            case 12:
                ((StickersActivity) obj2).q0((View) obj);
                break;
            case 13:
                ueb uebVar = (ueb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                uebVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    uebVar.m = true;
                    uebVar.l = str;
                    uebVar.f = TextUtils.isEmpty(str);
                    View view = uebVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = uebVar.s;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 14:
                dgb dgbVar = (dgb) obj2;
                dgbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                dgbVar.s = paint2;
                Bitmap bitmap2 = dgbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                dgbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                ul.i(colorMatrix4, svb.I.o() ? 0.08f : 0.25f);
                ul.h(colorMatrix4, svb.I.o() ? -0.02f : -0.07f);
                dgbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                dgbVar.w = new Matrix();
                break;
            case 15:
                jgb jgbVar = (jgb) obj2;
                ua6 ua6Var = (ua6) obj;
                if (ua6Var != null) {
                    jgbVar.f2 = ua6Var.e;
                    jgbVar.e2 = ua6Var.f;
                    break;
                } else {
                    jgbVar.U0();
                    break;
                }
            case 16:
                ((fhb) obj2).n.a0.x1 = ((Integer) obj).intValue();
                break;
            case 17:
                ((kib) obj2).h((mkc) obj);
                break;
            case 18:
                mmb mmbVar = (mmb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = mmbVar.a;
                TLRPC.UserFull Y1 = qh7.s1(i4).Y1(uic.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    gk7.a0(i4).m2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new ju8(mmbVar, Y1, tL_birthday, (byte) 25), 1024);
                qh7.s1(i4).j2();
                qh7.s1(i4).w4(0L, "BIRTHDAY_SETUP");
                yt7.f(i4).k(yt7.u1, new Object[0]);
                break;
            case 19:
                ((ThemeActivity) obj2).B0((TL_account.contentSettings) obj);
                break;
            case 20:
                ((os1) obj2).E(((Integer) obj).intValue());
                break;
            case 21:
                ((l7c) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                break;
            case 22:
                mhc mhcVar = (mhc) obj2;
                mhcVar.h3.R(mhcVar.U((View) obj), mhcVar.l3);
                break;
            case 23:
                ((msc) obj2).v(true);
                break;
            case 24:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                break;
            case 25:
                ((svc) ((z6d) obj2).e).m(obj);
                break;
            case 26:
                ul.e3(new pxc((a1d) obj2, (TLRPC.UserFull) obj, (byte) 7));
                break;
            case 27:
                d1d d1dVar = (d1d) obj2;
                byte b3 = ((Integer) obj).intValue() == 0 ? (byte) 12 : (byte) 24;
                if (d1dVar.a != b3) {
                    d1dVar.a = b3;
                    d1dVar.Z(d1dVar.getParentActivity());
                    d1dVar.d0();
                    d1dVar.h.setText(d1dVar.s != null ? fg6.V(null, null, 2131742685, Integer.valueOf(b3)) : fg6.V(null, null, 2131742683, Integer.valueOf(b3)));
                    break;
                }
                break;
            case 28:
                w5d w5dVar = (w5d) obj2;
                w5dVar.r = ((ArrayList) obj).size();
                ya yaVar = w5dVar.a;
                if (yaVar != null && (hhcVar = yaVar.h3) != null && yaVar.H) {
                    hhcVar.O(true);
                    break;
                }
                break;
            default:
                ibd ibdVar = (ibd) obj2;
                if (((d26) obj) == d26.d && ((b = ibdVar.s) == 2 || b == 3)) {
                    ibdVar.s = (byte) 1;
                }
                ibdVar.h.run();
                break;
        }
    }
}
