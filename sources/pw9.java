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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pw9 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pw9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fkc
    public final void a(Object obj) {
        String str;
        ahc ahcVar;
        byte b;
        byte b2 = this.a;
        TL_account.TL_birthday tL_birthday = null;
        int i = 0;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                uw9 uw9Var = (uw9) obj2;
                if (((Boolean) obj).booleanValue() && !uw9Var.w) {
                    uw9Var.n = true;
                    uw9Var.R = true;
                    uw9Var.E(false);
                    ie6.N = uw9Var;
                    uw9Var.S = NativeInstance.createVideoCapturer(uw9Var.Q, uw9Var.R ? 1 : 0);
                    uw9Var.M();
                    uw9Var.I();
                    uw9Var.n();
                    rt7.f(uw9Var.e).k(rt7.H2, Long.valueOf(uw9Var.f.id));
                    break;
                }
                break;
            case 1:
                yjc yjcVar = (yjc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                pl.i(colorMatrix, lvb.I.o() ? 0.04f : 0.25f);
                pl.h(colorMatrix, lvb.I.o() ? -0.04f : -0.07f);
                Bitmap l = pl.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(lvb.I.o() ? 2.0f : 3.0f);
                if (!lvb.I.o()) {
                    pl.h(colorMatrix2, lvb.I.o() ? -0.2f : -0.07f);
                }
                Bitmap l2 = pl.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                yjcVar.a(l, l2);
                break;
            case 2:
                k8a k8aVar = (k8a) obj2;
                Long l3 = (Long) obj;
                k8aVar.u2 = false;
                TLRPC.User X1 = l3 != null ? kh7.s1(k8aVar.a).X1(l3) : null;
                k8aVar.t2 = X1;
                k8aVar.v2 = X1 == null;
                if (X1 != null) {
                    k8aVar.W0();
                    break;
                }
                break;
            case 3:
                HashMap hashMap = ((f9a) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 4:
                raa raaVar = (raa) obj;
                zaa zaaVar = ((waa) obj2).e;
                while (true) {
                    ArrayList arrayList = zaaVar.H;
                    if (i >= arrayList.size()) {
                        break;
                    } else {
                        if (raaVar != arrayList.get(i)) {
                            ((raa) arrayList.get(i)).getClass();
                        }
                        i++;
                    }
                }
            case 5:
                wn0.j(((tba) obj2).getContext(), (TLRPC.TL_error) obj);
                break;
            case 6:
                mya myaVar = (mya) obj2;
                myaVar.Z1.g();
                myaVar.b2.O(true);
                break;
            case 7:
                o0b o0bVar = (o0b) obj2;
                o0bVar.s = new Matrix();
                o0bVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                o0bVar.r = bitmapShader;
                Paint paint = o0bVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                pl.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                break;
            case 8:
                k2b k2bVar = (k2b) obj2;
                boolean e = rc6.e(131072);
                if (k2bVar.e != e) {
                    k2bVar.e = e;
                    k2bVar.invalidate();
                    break;
                }
                break;
            case 9:
                ((o4b) obj2).T((TL_stars.StarGifts) obj);
                break;
            case 10:
                ((Boolean) obj).getClass();
                ((ly0) obj2).dismiss();
                break;
            case 11:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (!z) {
                        int i3 = starGift.availability_total;
                        textView.setText(i2 <= 0 ? ag6.H(',', "Gift2Availability2ValueNone", i3) : ag6.K("Gift2Availability4Value", i2, ',', ag6.E(i3, ',')));
                        break;
                    } else {
                        textView.setText(i2 <= 0 ? ag6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : ag6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(ag6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                        break;
                    }
                }
                break;
            case 12:
                ((StickersActivity) obj2).q0((View) obj);
                break;
            case 13:
                leb lebVar = (leb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                lebVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    lebVar.m = true;
                    lebVar.l = str;
                    lebVar.f = TextUtils.isEmpty(str);
                    View view = lebVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = lebVar.s;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 14:
                ufb ufbVar = (ufb) obj2;
                ufbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                ufbVar.s = paint2;
                Bitmap bitmap2 = ufbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                ufbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                pl.i(colorMatrix4, lvb.I.o() ? 0.08f : 0.25f);
                pl.h(colorMatrix4, lvb.I.o() ? -0.02f : -0.07f);
                ufbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                ufbVar.w = new Matrix();
                break;
            case 15:
                agb agbVar = (agb) obj2;
                pa6 pa6Var = (pa6) obj;
                if (pa6Var != null) {
                    agbVar.f2 = pa6Var.e;
                    agbVar.e2 = pa6Var.f;
                    break;
                } else {
                    agbVar.U0();
                    break;
                }
            case 16:
                ((wgb) obj2).n.a0.x1 = ((Integer) obj).intValue();
                break;
            case 17:
                ((bib) obj2).h((fkc) obj);
                break;
            case 18:
                emb embVar = (emb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = embVar.a;
                TLRPC.UserFull Y1 = kh7.s1(i4).Y1(nic.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    ak7.a0(i4).m2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new du8(embVar, Y1, tL_birthday, (byte) 25), 1024);
                kh7.s1(i4).j2();
                kh7.s1(i4).w4(0L, "BIRTHDAY_SETUP");
                rt7.f(i4).k(rt7.u1, new Object[0]);
                break;
            case 19:
                ((ThemeActivity) obj2).B0((TL_account.contentSettings) obj);
                break;
            case 20:
                ((is1) obj2).D(((Integer) obj).intValue());
                break;
            case 21:
                ((f7c) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                break;
            case 22:
                fhc fhcVar = (fhc) obj2;
                fhcVar.g3.R(fhcVar.U((View) obj), fhcVar.k3);
                break;
            case 23:
                ((esc) obj2).v(true);
                break;
            case 24:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                break;
            case 25:
                ((lvc) ((s6d) obj2).e).m(obj);
                break;
            case 26:
                pl.e3(new ixc((t0d) obj2, (TLRPC.UserFull) obj, (byte) 7));
                break;
            case 27:
                w0d w0dVar = (w0d) obj2;
                byte b3 = ((Integer) obj).intValue() == 0 ? (byte) 12 : (byte) 24;
                if (w0dVar.a != b3) {
                    w0dVar.a = b3;
                    w0dVar.Z(w0dVar.getParentActivity());
                    w0dVar.d0();
                    w0dVar.h.setText(w0dVar.s != null ? ag6.V(null, null, 2131742684, Integer.valueOf(b3)) : ag6.V(null, null, 2131742682, Integer.valueOf(b3)));
                    break;
                }
                break;
            case 28:
                p5d p5dVar = (p5d) obj2;
                p5dVar.r = ((ArrayList) obj).size();
                wa waVar = p5dVar.a;
                if (waVar != null && (ahcVar = waVar.g3) != null && waVar.H) {
                    ahcVar.O(true);
                    break;
                }
                break;
            default:
                cbd cbdVar = (cbd) obj2;
                if (((y16) obj) == y16.d && ((b = cbdVar.s) == 2 || b == 3)) {
                    cbdVar.s = (byte) 1;
                }
                cbdVar.h.run();
                break;
        }
    }
}
