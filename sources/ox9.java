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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ox9 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ox9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xkc
    public final void a(Object obj) {
        String str;
        rhc rhcVar;
        byte b = this.a;
        TL_account.TL_birthday tL_birthday = null;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                tx9 tx9Var = (tx9) obj2;
                if (((Boolean) obj).booleanValue() && !tx9Var.w) {
                    tx9Var.n = true;
                    tx9Var.R = true;
                    tx9Var.E(false);
                    rf6.N = tx9Var;
                    tx9Var.S = NativeInstance.createVideoCapturer(tx9Var.Q, tx9Var.R ? 1 : 0);
                    tx9Var.M();
                    tx9Var.I();
                    tx9Var.n();
                    ru7.f(tx9Var.e).k(ru7.H2, Long.valueOf(tx9Var.f.id));
                    break;
                }
                break;
            case 1:
                qkc qkcVar = (qkc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                am.i(colorMatrix, jwb.I.o() ? 0.04f : 0.25f);
                am.h(colorMatrix, jwb.I.o() ? -0.04f : -0.07f);
                Bitmap l = am.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(jwb.I.o() ? 2.0f : 3.0f);
                if (!jwb.I.o()) {
                    am.h(colorMatrix2, jwb.I.o() ? -0.2f : -0.07f);
                }
                Bitmap l2 = am.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                qkcVar.a(l, l2);
                break;
            case 2:
                i9a i9aVar = (i9a) obj2;
                Long l3 = (Long) obj;
                i9aVar.u2 = false;
                TLRPC.User X1 = l3 != null ? li7.s1(i9aVar.a).X1(l3) : null;
                i9aVar.t2 = X1;
                i9aVar.v2 = X1 == null;
                if (X1 != null) {
                    i9aVar.W0();
                    break;
                }
                break;
            case 3:
                HashMap hashMap = ((daa) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 4:
                qba qbaVar = (qba) obj;
                xba xbaVar = ((uba) obj2).e;
                while (true) {
                    ArrayList arrayList = xbaVar.H;
                    if (i >= arrayList.size()) {
                        break;
                    } else {
                        if (qbaVar != arrayList.get(i)) {
                            ((qba) arrayList.get(i)).getClass();
                        }
                        i++;
                    }
                }
            case 5:
                ho0.j(((rca) obj2).getContext(), (TLRPC.TL_error) obj);
                break;
            case 6:
                mja mjaVar = (mja) obj2;
                bl9 bl9Var = (bl9) obj;
                mjaVar.T = null;
                if (mjaVar.getParentActivity() != null) {
                    mjaVar.l0(bl9Var);
                    break;
                }
                break;
            case 7:
                kza kzaVar = (kza) obj2;
                kzaVar.Z1.g();
                kzaVar.b2.O(true);
                break;
            case 8:
                n1b n1bVar = (n1b) obj2;
                n1bVar.s = new Matrix();
                n1bVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                n1bVar.r = bitmapShader;
                Paint paint = n1bVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                am.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                break;
            case 9:
                k3b k3bVar = (k3b) obj2;
                boolean e = ae6.e(131072);
                if (k3bVar.e != e) {
                    k3bVar.e = e;
                    k3bVar.invalidate();
                    break;
                }
                break;
            case 10:
                ((o5b) obj2).T((TL_stars.StarGifts) obj);
                break;
            case 11:
                ((Boolean) obj).getClass();
                ((vy0) obj2).dismiss();
                break;
            case 12:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (!z) {
                        int i3 = starGift.availability_total;
                        textView.setText(i2 <= 0 ? jh6.H(',', "Gift2Availability2ValueNone", i3) : jh6.K("Gift2Availability4Value", i2, ',', jh6.E(i3, ',')));
                        break;
                    } else {
                        textView.setText(i2 <= 0 ? jh6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : jh6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(jh6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                        break;
                    }
                }
                break;
            case 13:
                ((StickersActivity) obj2).r0((View) obj);
                break;
            case 14:
                kfb kfbVar = (kfb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                kfbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    kfbVar.m = true;
                    kfbVar.l = str;
                    kfbVar.f = TextUtils.isEmpty(str);
                    View view = kfbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = kfbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 15:
                tgb tgbVar = (tgb) obj2;
                tgbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                tgbVar.s = paint2;
                Bitmap bitmap2 = tgbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                tgbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                am.i(colorMatrix4, jwb.I.o() ? 0.08f : 0.25f);
                am.h(colorMatrix4, jwb.I.o() ? -0.02f : -0.07f);
                tgbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                tgbVar.w = new Matrix();
                break;
            case 16:
                zgb zgbVar = (zgb) obj2;
                yb6 yb6Var = (yb6) obj;
                if (yb6Var != null) {
                    zgbVar.f2 = yb6Var.e;
                    zgbVar.e2 = yb6Var.f;
                    break;
                } else {
                    zgbVar.U0();
                    break;
                }
            case 17:
                ((vhb) obj2).n.a0.x1 = ((Integer) obj).intValue();
                break;
            case 18:
                ((bjb) obj2).h((xkc) obj);
                break;
            case 19:
                enb enbVar = (enb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = enbVar.a;
                TLRPC.UserFull Y1 = li7.s1(i4).Y1(djc.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    zk7.a0(i4).m2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new fv8(enbVar, Y1, tL_birthday, (byte) 26), 1024);
                li7.s1(i4).j2();
                li7.s1(i4).w4(0L, "BIRTHDAY_SETUP");
                ru7.f(i4).k(ru7.u1, new Object[0]);
                break;
            case 20:
                ((ThemeActivity) obj2).C0((TL_account.contentSettings) obj);
                break;
            case 21:
                ((rs1) obj2).C(((Integer) obj).intValue());
                break;
            case 22:
                ((z7c) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                break;
            case 23:
                whc whcVar = (whc) obj2;
                whcVar.h3.R(whcVar.U((View) obj), whcVar.l3);
                break;
            case 24:
                ((vsc) obj2).v(true);
                break;
            case 25:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                break;
            case 26:
                ((dwc) ((mga) obj2).e).m(obj);
                break;
            case 27:
                am.f3(new xvc((k1d) obj2, (TLRPC.UserFull) obj, (byte) 17));
                break;
            case 28:
                n1d n1dVar = (n1d) obj2;
                byte b2 = ((Integer) obj).intValue() == 0 ? (byte) 12 : (byte) 24;
                if (n1dVar.a != b2) {
                    n1dVar.a = b2;
                    n1dVar.a0(n1dVar.getParentActivity());
                    n1dVar.e0();
                    n1dVar.h.setText(n1dVar.s != null ? jh6.V(null, null, 2131742662, Integer.valueOf(b2)) : jh6.V(null, null, 2131742660, Integer.valueOf(b2)));
                    break;
                }
                break;
            default:
                f6d f6dVar = (f6d) obj2;
                f6dVar.r = ((ArrayList) obj).size();
                ya yaVar = f6dVar.a;
                if (yaVar != null && (rhcVar = yaVar.h3) != null && yaVar.H) {
                    rhcVar.O(true);
                    break;
                }
                break;
        }
    }
}
