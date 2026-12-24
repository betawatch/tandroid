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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_updateBirthday;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gr9 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gr9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // cqc
    public final void a(Object obj) {
        String str;
        byte b = this.a;
        TL_account.TL_birthday tL_birthday = null;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((sr9) obj2).Q.Y1((TL_iv.RichMessage) obj);
                break;
            case 1:
                ht9 ht9Var = (ht9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    ht9Var.V1(pageblockmath);
                    break;
                }
                break;
            case 2:
                x0a x0aVar = (x0a) obj2;
                if (((Boolean) obj).booleanValue() && !x0aVar.w) {
                    x0aVar.n = true;
                    x0aVar.R = true;
                    x0aVar.E(false);
                    eh6.N = x0aVar;
                    x0aVar.S = NativeInstance.createVideoCapturer(x0aVar.Q, x0aVar.R ? 1 : 0);
                    x0aVar.M();
                    x0aVar.I();
                    x0aVar.n();
                    xw7.f(x0aVar.e).k(xw7.H2, Long.valueOf(x0aVar.f.id));
                    break;
                }
                break;
            case 3:
                vpc vpcVar = (vpc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, p0c.I.o() ? 0.04f : 0.25f);
                bm.h(colorMatrix, p0c.I.o() ? -0.04f : -0.07f);
                Bitmap l = bm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(p0c.I.o() ? 2.0f : 3.0f);
                if (!p0c.I.o()) {
                    bm.h(colorMatrix2, p0c.I.o() ? -0.2f : -0.07f);
                }
                Bitmap l2 = bm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                vpcVar.a(l, l2);
                break;
            case 4:
                oca ocaVar = (oca) obj2;
                Long l3 = (Long) obj;
                ocaVar.u2 = false;
                TLRPC.User Z1 = l3 != null ? pk7.u1(ocaVar.a).Z1(l3) : null;
                ocaVar.t2 = Z1;
                ocaVar.v2 = Z1 == null;
                if (Z1 != null) {
                    ocaVar.X0();
                    break;
                }
                break;
            case 5:
                HashMap hashMap = ((jda) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 6:
                wea weaVar = (wea) obj;
                dfa dfaVar = ((afa) obj2).e;
                while (true) {
                    ArrayList arrayList = dfaVar.H;
                    if (i >= arrayList.size()) {
                        break;
                    } else {
                        if (weaVar != arrayList.get(i)) {
                            ((wea) arrayList.get(i)).getClass();
                        }
                        i++;
                    }
                }
            case 7:
                fo0.j(((xfa) obj2).getContext(), (TLRPC.TL_error) obj);
                break;
            case 8:
                bna bnaVar = (bna) obj2;
                ho9 ho9Var = (ho9) obj;
                bnaVar.T = null;
                if (bnaVar.getParentActivity() != null) {
                    bnaVar.k0(ho9Var);
                    break;
                }
                break;
            case 9:
                mwa mwaVar = (mwa) obj2;
                Integer num = (Integer) obj;
                mwaVar.h = false;
                l61 l61Var = mwaVar.d;
                if (l61Var != null) {
                    l61Var.setLoading(false);
                }
                if (num.intValue() == 1) {
                    mwaVar.d0();
                    break;
                }
                break;
            case 10:
                bm.g3(new qma(obj2, obj, (byte) 10));
                break;
            case 11:
                bm.g3(new qma(obj2, obj, (byte) 11));
                break;
            case 12:
                u2b u2bVar = (u2b) obj2;
                u2bVar.Z1.g();
                u2bVar.b2.O(true);
                break;
            case 13:
                y4b y4bVar = (y4b) obj2;
                y4bVar.s = new Matrix();
                y4bVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                y4bVar.r = bitmapShader;
                Paint paint = y4bVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                bm.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                break;
            case 14:
                v6b v6bVar = (v6b) obj2;
                boolean e = nf6.e(131072);
                if (v6bVar.e != e) {
                    v6bVar.e = e;
                    v6bVar.invalidate();
                    break;
                }
                break;
            case 15:
                ((a9b) obj2).T((TL_stars.StarGifts) obj);
                break;
            case 16:
                ((Boolean) obj).getClass();
                ((ry0) obj2).dismiss();
                break;
            case 17:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (!z) {
                        int i3 = starGift.availability_total;
                        textView.setText(i2 <= 0 ? wi6.H(',', "Gift2Availability2ValueNone", i3) : wi6.K("Gift2Availability4Value", i2, ',', wi6.E(i3, ',')));
                        break;
                    } else {
                        textView.setText(i2 <= 0 ? wi6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : wi6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(wi6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                        break;
                    }
                }
                break;
            case 18:
                ((StickersActivity) obj2).r0((View) obj);
                break;
            case 19:
                wib wibVar = (wib) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                wibVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    wibVar.m = true;
                    wibVar.l = str;
                    wibVar.f = TextUtils.isEmpty(str);
                    View view = wibVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = wibVar.s;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 20:
                pkb pkbVar = (pkb) obj2;
                pkbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                pkbVar.s = paint2;
                Bitmap bitmap2 = pkbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                pkbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                bm.i(colorMatrix4, p0c.I.o() ? 0.08f : 0.25f);
                bm.h(colorMatrix4, p0c.I.o() ? -0.02f : -0.07f);
                pkbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                pkbVar.w = new Matrix();
                break;
            case 21:
                vkb vkbVar = (vkb) obj2;
                ld6 ld6Var = (ld6) obj;
                if (ld6Var != null) {
                    vkbVar.f2 = ld6Var.e;
                    vkbVar.e2 = ld6Var.f;
                    break;
                } else {
                    vkbVar.V0();
                    break;
                }
            case 22:
                ((rlb) obj2).n.a0.x1 = ((Integer) obj).intValue();
                break;
            case 23:
                ((xmb) obj2).h((cqc) obj);
                break;
            case 24:
                irb irbVar = (irb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                tLMethod_account_updateBirthday.birthday = tL_birthday2;
                int i4 = irbVar.a;
                TLRPC.UserFull a2 = pk7.u1(i4).a2(znc.h(i4).e());
                if (a2 != null) {
                    tL_birthday = a2.birthday;
                    a2.flags2 |= 32;
                    a2.birthday = tL_birthday2;
                    en7.a0(i4).p2(a2, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(tLMethod_account_updateBirthday, new lc8((Object) irbVar, (Object) a2, (Object) tL_birthday, (byte) 29), 1024);
                pk7.u1(i4).l2();
                pk7.u1(i4).y4(0L, "BIRTHDAY_SETUP");
                xw7.f(i4).k(xw7.u1, new Object[0]);
                break;
            case 25:
                ((ThemeActivity) obj2).C0((TL_account.contentSettings) obj);
                break;
            case 26:
                ((ks1) obj2).E(((Integer) obj).intValue());
                break;
            case 27:
                ((scc) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                break;
            case 28:
                pmc pmcVar = (pmc) obj2;
                pmcVar.g3.R(pmcVar.W((View) obj), pmcVar.k3);
                break;
            default:
                cpc cpcVar = (cpc) obj2;
                String str3 = (String) obj;
                if (str3 != null) {
                    epc.j(cpcVar.o, str3);
                    break;
                }
                break;
        }
    }
}
