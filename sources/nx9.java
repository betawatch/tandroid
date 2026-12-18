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
import org.telegram.messenger.beta.R;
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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx9 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nx9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yvc
    public final void a(Object obj) {
        String str;
        byte b = this.a;
        TL_account.TL_birthday tL_birthday = null;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ky9 ky9Var = (ky9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    ky9Var.U1(pageblockmath);
                    break;
                }
                break;
            case 1:
                q6a q6aVar = (q6a) obj2;
                if (((Boolean) obj).booleanValue() && !q6aVar.w) {
                    q6aVar.n = true;
                    q6aVar.U = true;
                    q6aVar.E(false);
                    wl6.Q = q6aVar;
                    q6aVar.V = NativeInstance.createVideoCapturer(q6aVar.T, q6aVar.U ? 1 : 0);
                    q6aVar.M();
                    q6aVar.I();
                    q6aVar.n();
                    v18.f(q6aVar.e).k(v18.H2, Long.valueOf(q6aVar.f.id));
                    break;
                }
                break;
            case 2:
                rvc rvcVar = (rvc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                cm.i(colorMatrix, j6c.I.o() ? 0.04f : 0.25f);
                cm.h(colorMatrix, j6c.I.o() ? -0.04f : -0.07f);
                Bitmap l = cm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(j6c.I.o() ? 2.0f : 3.0f);
                if (!j6c.I.o()) {
                    cm.h(colorMatrix2, j6c.I.o() ? -0.2f : -0.07f);
                }
                Bitmap l2 = cm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                rvcVar.a(l, l2);
                break;
            case 3:
                mia miaVar = (mia) obj2;
                Long l3 = (Long) obj;
                miaVar.x2 = false;
                TLRPC.User X1 = l3 != null ? ep7.s1(miaVar.a).X1(l3) : null;
                miaVar.w2 = X1;
                miaVar.y2 = X1 == null;
                if (X1 != null) {
                    miaVar.W0();
                    break;
                }
                break;
            case 4:
                HashMap hashMap = ((hja) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 5:
                uka ukaVar = (uka) obj;
                bla blaVar = ((yka) obj2).e;
                while (true) {
                    ArrayList arrayList = blaVar.K;
                    if (i >= arrayList.size()) {
                        break;
                    } else {
                        if (ukaVar != arrayList.get(i)) {
                            ((uka) arrayList.get(i)).getClass();
                        }
                        i++;
                    }
                }
            case 6:
                xo0.j(((wla) obj2).getContext(), (TLRPC.TL_error) obj);
                break;
            case 7:
                ata ataVar = (ata) obj2;
                it9 it9Var = (it9) obj;
                ataVar.W = null;
                if (ataVar.getParentActivity() != null) {
                    ataVar.r0(it9Var);
                    break;
                }
                break;
            case 8:
                t8b t8bVar = (t8b) obj2;
                t8bVar.c2.g();
                t8bVar.e2.O(true);
                break;
            case 9:
                yab yabVar = (yab) obj2;
                yabVar.s = new Matrix();
                yabVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                yabVar.r = bitmapShader;
                Paint paint = yabVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                cm.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                break;
            case 10:
                wcb wcbVar = (wcb) obj2;
                boolean e = fk6.e(131072);
                if (wcbVar.e != e) {
                    wcbVar.e = e;
                    wcbVar.invalidate();
                    break;
                }
                break;
            case 11:
                ((afb) obj2).T((TL_stars.StarGifts) obj);
                break;
            case 12:
                ((Boolean) obj).getClass();
                ((jz0) obj2).dismiss();
                break;
            case 13:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (!z) {
                        int i3 = starGift.availability_total;
                        textView.setText(i2 <= 0 ? on6.H(',', "Gift2Availability2ValueNone", i3) : on6.K("Gift2Availability4Value", i2, ',', on6.E(i3, ',')));
                        break;
                    } else {
                        textView.setText(i2 <= 0 ? on6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : on6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(on6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                        break;
                    }
                }
                break;
            case 14:
                ((StickersActivity) obj2).x0((View) obj);
                break;
            case 15:
                uob uobVar = (uob) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                uobVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    uobVar.m = true;
                    uobVar.l = str;
                    uobVar.f = TextUtils.isEmpty(str);
                    View view = uobVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = uobVar.s;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 16:
                iqb iqbVar = (iqb) obj2;
                iqbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                iqbVar.s = paint2;
                Bitmap bitmap2 = iqbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                iqbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                cm.i(colorMatrix4, j6c.I.o() ? 0.08f : 0.25f);
                cm.h(colorMatrix4, j6c.I.o() ? -0.02f : -0.07f);
                iqbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                iqbVar.w = new Matrix();
                break;
            case 17:
                oqb oqbVar = (oqb) obj2;
                di6 di6Var = (di6) obj;
                if (di6Var != null) {
                    oqbVar.i2 = di6Var.e;
                    oqbVar.h2 = di6Var.f;
                    break;
                } else {
                    oqbVar.U0();
                    break;
                }
            case 18:
                ((lrb) obj2).n.d0.A1 = ((Integer) obj).intValue();
                break;
            case 19:
                ((rsb) obj2).h((yvc) obj);
                break;
            case 20:
                bxb bxbVar = (bxb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = bxbVar.a;
                TLRPC.UserFull Y1 = ep7.s1(i4).Y1(ztc.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    sr7.a0(i4).p2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new nh8((Object) bxbVar, (Object) Y1, (Object) tL_birthday, (byte) 29), 1024);
                ep7.s1(i4).j2();
                ep7.s1(i4).w4(0L, "BIRTHDAY_SETUP");
                v18.f(i4).k(v18.u1, new Object[0]);
                break;
            case 21:
                ((ThemeActivity) obj2).J0((TL_account.contentSettings) obj);
                break;
            case 22:
                ((jt1) obj2).E(((Integer) obj).intValue());
                break;
            case 23:
                ((lic) obj2).b0 = (TL_stories.TL_premium_boostsStatus) obj;
                break;
            case 24:
                qsc qscVar = (qsc) obj2;
                qscVar.k3.R(qscVar.W((View) obj), qscVar.o3);
                break;
            case 25:
                yuc yucVar = (yuc) obj2;
                String str3 = (String) obj;
                if (str3 != null) {
                    bvc.h(yucVar.m, str3);
                    break;
                }
                break;
            case 26:
                Boolean bool = (Boolean) obj;
                y40.w(on6.a0(null, null, bool.booleanValue() ? 2131750455 : 2131750454, (String) obj2), d51.Y(), bool.booleanValue() ? R.raw.contact_check : R.raw.error, 36);
                break;
            case 27:
                ((i5d) obj2).v(true);
                break;
            case 28:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                break;
            default:
                ((s8d) ((zpa) obj2).e).l(obj);
                break;
        }
    }
}
