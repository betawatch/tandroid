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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo9 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mo9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d8f
    public final void a(Object obj) {
        String str;
        byte b = this.a;
        gqb gqbVar = null;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((xo9) obj2).T.Z1((ylc) obj);
                break;
            case 1:
                mq9 mq9Var = (mq9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    mq9Var.W1(pageblockmath);
                    break;
                }
                break;
            case 2:
                ny9 ny9Var = (ny9) obj2;
                if (((Boolean) obj).booleanValue() && !ny9Var.w) {
                    ny9Var.n = true;
                    ny9Var.U = true;
                    ny9Var.E(false);
                    sg6.Q = ny9Var;
                    ny9Var.V = NativeInstance.createVideoCapturer(ny9Var.T, ny9Var.U ? 1 : 0);
                    ny9Var.M();
                    ny9Var.I();
                    ny9Var.n();
                    yv7.f(ny9Var.e).k(yv7.H2, Long.valueOf(ny9Var.f.id));
                    break;
                }
                break;
            case 3:
                w7f w7fVar = (w7f) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                nm.i(colorMatrix, aje.I.o() ? 0.04f : 0.25f);
                nm.h(colorMatrix, aje.I.o() ? -0.04f : -0.07f);
                Bitmap l = nm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setSaturation(aje.I.o() ? 2.0f : 3.0f);
                if (!aje.I.o()) {
                    nm.h(colorMatrix2, aje.I.o() ? -0.2f : -0.07f);
                }
                Bitmap l2 = nm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                w7fVar.a(l, l2);
                break;
            case 4:
                z9a z9aVar = (z9a) obj2;
                Long l3 = (Long) obj;
                z9aVar.x2 = false;
                qzc b2 = l3 != null ? gj7.w1(z9aVar.a).b2(l3) : null;
                z9aVar.w2 = b2;
                z9aVar.y2 = b2 == null;
                if (b2 != null) {
                    z9aVar.X0();
                    break;
                }
                break;
            case 5:
                HashMap hashMap = ((oaa) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 6:
                cca ccaVar = (cca) obj;
                jca jcaVar = ((gca) obj2).e;
                while (true) {
                    ArrayList arrayList = jcaVar.K;
                    if (i >= arrayList.size()) {
                        break;
                    } else {
                        if (ccaVar != arrayList.get(i)) {
                            ((cca) arrayList.get(i)).getClass();
                        }
                        i++;
                    }
                }
            case 7:
                xo0.j(((dda) obj2).getContext(), (TLRPC.TL_error) obj);
                break;
            case 8:
                ysa ysaVar = (ysa) obj2;
                Integer num = (Integer) obj;
                ysaVar.h = false;
                v61 v61Var = ysaVar.d;
                if (v61Var != null) {
                    v61Var.setLoading(false);
                }
                if (num.intValue() == 1) {
                    ysaVar.l0();
                    break;
                }
                break;
            case 9:
                nm.h3(new mda(obj2, obj, (byte) 18));
                break;
            case 10:
                nm.h3(new mda(obj2, obj, (byte) 19));
                break;
            case 11:
                gza gzaVar = (gza) obj2;
                gzaVar.c2.g();
                gzaVar.e2.O(true);
                break;
            case 12:
                m1b m1bVar = (m1b) obj2;
                m1bVar.s = new Matrix();
                m1bVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                m1bVar.r = bitmapShader;
                Paint paint = m1bVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                nm.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                break;
            case 13:
                j3b j3bVar = (j3b) obj2;
                boolean e = crh.e(131072);
                if (j3bVar.e != e) {
                    j3bVar.e = e;
                    j3bVar.invalidate();
                    break;
                }
                break;
            case 14:
                ((o5b) obj2).T((agd) obj);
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
                        textView.setText(i2 <= 0 ? ki6.H(',', "Gift2Availability2ValueNone", i3) : ki6.K("Gift2Availability4Value", i2, ',', ki6.E(i3, ',')));
                        break;
                    } else {
                        textView.setText(i2 <= 0 ? ki6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : ki6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(ki6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                        break;
                    }
                }
                break;
            case 17:
                ((StickersActivity) obj2).y0((View) obj);
                break;
            case 18:
                bfb bfbVar = (bfb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                bfbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    bfbVar.m = true;
                    bfbVar.l = str;
                    bfbVar.f = TextUtils.isEmpty(str);
                    View view = bfbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = bfbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 19:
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
                nm.i(colorMatrix4, aje.I.o() ? 0.08f : 0.25f);
                nm.h(colorMatrix4, aje.I.o() ? -0.02f : -0.07f);
                tgbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                tgbVar.w = new Matrix();
                break;
            case 20:
                zgb zgbVar = (zgb) obj2;
                bd6 bd6Var = (bd6) obj;
                if (bd6Var != null) {
                    zgbVar.i2 = bd6Var.e;
                    zgbVar.h2 = bd6Var.f;
                    break;
                } else {
                    zgbVar.V0();
                    break;
                }
            case 21:
                ((thb) obj2).n.d0.A1 = ((Integer) obj).intValue();
                break;
            case 22:
                ((xib) obj2).h((d8f) obj);
                break;
            case 23:
                anb anbVar = (anb) obj2;
                gqb gqbVar2 = (gqb) obj;
                ymd ymdVar = new ymd();
                ymdVar.birthday = gqbVar2;
                int i4 = anbVar.a;
                rzc c2 = gj7.w1(i4).c2(b6f.h(i4).e());
                if (c2 != null) {
                    gqbVar = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = gqbVar2;
                    xl7.b0(i4).q2(c2, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(ymdVar, new zv8(anbVar, c2, gqbVar, (byte) 25), 1024);
                gj7.w1(i4).n2();
                gj7.w1(i4).C4(0L, "BIRTHDAY_SETUP");
                yv7.f(i4).k(yv7.u1, new Object[0]);
                break;
            case 24:
                ((ThemeActivity) obj2).J0((f3d) obj);
                break;
            case 25:
                ((ms1) obj2).E(((Integer) obj).intValue());
                break;
            case 26:
                ((uue) obj2).b0 = (ahd) obj;
                break;
            case 27:
                t4f t4fVar = (t4f) obj2;
                t4fVar.j3.R(t4fVar.W((View) obj), t4fVar.n3);
                break;
            case 28:
                ((lhf) obj2).v(true);
                break;
            default:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                break;
        }
    }
}
